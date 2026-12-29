package com.example.repository

import com.example.BuildConfig
import com.example.data.local.AppDatabase
import com.example.data.local.CommunityPromptEntity
import com.example.data.local.CustomStyleSubmissionEntity
import com.example.data.local.PromptHistoryEntity
import com.example.data.local.PromptTemplateEntity
import com.example.data.local.PromptVersionEntity
import com.example.data.local.ProviderConfigEntity
import com.example.data.model.CommunityPromptJsonConverter
import com.example.data.model.DefaultCommunityPrompts
import com.example.data.model.DefaultCuratedStyles
import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptCleaner
import com.example.data.model.PromptComment
import com.example.data.model.PromptTemplate
import com.example.data.model.ProviderType
import com.example.data.model.RtlDetector
import com.example.data.model.SubmissionStatus
import com.example.data.network.AiApiClient
import com.example.data.network.ChatCompletionRequest
import com.example.data.network.ChatMessage
import com.example.data.network.GeminiContent
import com.example.data.network.GeminiGenerateRequest
import com.example.data.network.GeminiGenerationConfig
import com.example.data.network.GeminiPart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.UUID

sealed class EnhanceResult {
    data class Success(val enhancedText: String, val isOfflineFallback: Boolean = false) : EnhanceResult()
    data class Error(val message: String, val isKeyMissing: Boolean = false) : EnhanceResult()
}

class PromptEnhancerRepository(private val db: AppDatabase) {

    private val dao = db.promptDao()

    val allConfigs: Flow<List<ProviderConfigEntity>> = dao.getAllConfigs()
    val recentHistory: Flow<List<PromptHistoryEntity>> = dao.getRecentHistory(100)

    suspend fun getConfig(providerId: String): ProviderConfigEntity {
        return dao.getConfig(providerId) ?: ProviderConfigEntity(
            providerId = providerId,
            apiKey = "",
            selectedModelId = ProviderType.fromId(providerId).defaultModelId,
            customInstructions = "",
            selectedStyleId = EnhanceStyle.CONCISE.id
        )
    }

    suspend fun saveConfig(config: ProviderConfigEntity) {
        dao.upsertConfig(config)
    }

    suspend fun deleteHistoryItem(id: Long) {
        dao.deleteHistory(id)
    }

    suspend fun clearHistory() {
        dao.clearHistory()
    }

    suspend fun setFavorite(id: Long, isFavorite: Boolean) {
        dao.setFavorite(id, isFavorite)
    }

    // --- Template Repository Operations (Local Room Database) ---

    val allRoomTemplatesFlow: Flow<List<PromptTemplateEntity>> = dao.getAllTemplates()
    val userDefinedRoomTemplatesFlow: Flow<List<PromptTemplateEntity>> = dao.getUserDefinedTemplates()

    fun getRoomTemplatesByCategory(categoryId: String): Flow<List<PromptTemplateEntity>> {
        return dao.getTemplatesByCategory(categoryId)
    }

    suspend fun seedDefaultTemplatesIfEmpty(defaultTemplates: List<PromptTemplate>) = withContext(Dispatchers.IO) {
        try {
            val count = dao.getTemplateCount()
            if (count < defaultTemplates.size && defaultTemplates.isNotEmpty()) {
                val entities = defaultTemplates.map { it.toEntity(isUserDefined = false) }
                dao.insertTemplates(entities)
            }
        } catch (_: Exception) {
            // Non-critical seeding fallback
        }
    }

    suspend fun savePromptTemplate(template: PromptTemplate, isUserDefined: Boolean = true) = withContext(Dispatchers.IO) {
        dao.insertTemplate(template.toEntity(isUserDefined = isUserDefined))
    }

    suspend fun deletePromptTemplate(templateId: String) = withContext(Dispatchers.IO) {
        dao.deleteTemplate(templateId)
    }

    suspend fun clearUserTemplates() = withContext(Dispatchers.IO) {
        dao.clearUserTemplates()
    }

    // --- Custom Style Submissions & Curation ---

    val allCustomSubmissionsFlow: Flow<List<CustomStyleSubmissionEntity>> = dao.getAllSubmissions()
    val activeCuratedStylesFlow: Flow<List<CustomStyleSubmissionEntity>> = dao.getActiveCuratedStyles()

    suspend fun seedCuratedStylesIfEmpty() = withContext(Dispatchers.IO) {
        try {
            val count = dao.getSubmissionCount()
            if (count == 0) {
                dao.insertSubmissions(DefaultCuratedStyles.INITIAL_SUBMISSIONS)
            }
        } catch (_: Exception) {
            // Non-critical persistence seeding
        }
    }

    suspend fun submitCustomStyle(
        styleName: String,
        description: String,
        promptTemplate: String,
        temperature: Float,
        iconEmoji: String = "✨",
        category: String = "Community",
        authorName: String = "Community Member",
        itemType: String = "STYLE",
        tags: String = "",
        initialModerationStatus: String = "APPROVED",
        moderationReason: String = ""
    ): CustomStyleSubmissionEntity = withContext(Dispatchers.IO) {
        val submission = CustomStyleSubmissionEntity(
            id = "custom_" + UUID.randomUUID().toString().take(8),
            styleName = styleName.trim(),
            description = description.trim(),
            promptTemplate = promptTemplate.trim(),
            temperature = temperature.coerceIn(0.0f, 1.0f),
            iconEmoji = iconEmoji.ifBlank { if (itemType == "STYLE") "✨" else "📝" },
            category = category.ifBlank { if (itemType == "STYLE") "Community" else "Custom Instructions" },
            authorName = authorName.ifBlank { "Community Member" },
            status = if (initialModerationStatus == "REJECTED") SubmissionStatus.REJECTED.id else SubmissionStatus.APPROVED.id,
            curatorNotes = if (initialModerationStatus == "REJECTED") "Blocked by safety policy: $moderationReason" else "Approved for community discovery.",
            submittedAt = System.currentTimeMillis(),
            isAddedToActiveStyles = initialModerationStatus != "REJECTED",
            itemType = itemType,
            rating = 5.0f,
            ratingCount = 1,
            userRating = 5,
            shareCount = 0,
            moderationStatus = initialModerationStatus,
            moderationReason = moderationReason,
            isFlaggedByCommunity = initialModerationStatus == "FLAGGED",
            tags = tags.trim()
        )
        dao.insertSubmission(submission)
        submission
    }

    suspend fun rateSubmission(id: String, star: Int) = withContext(Dispatchers.IO) {
        val item = dao.getSubmissionById(id) ?: return@withContext
        val oldRating = item.rating
        val oldCount = item.ratingCount
        val alreadyRated = item.userRating > 0

        val newCount = if (alreadyRated) oldCount else oldCount + 1
        val newRating = if (alreadyRated) {
            // Adjust existing rating
            val totalScore = (oldRating * oldCount) - item.userRating + star
            (totalScore / newCount).coerceIn(1.0f, 5.0f)
        } else {
            val totalScore = (oldRating * oldCount) + star
            (totalScore / newCount).coerceIn(1.0f, 5.0f)
        }
        val rounded = (Math.round(newRating * 10) / 10.0).toFloat()
        dao.updateRating(id, rounded, newCount, star)
    }

    suspend fun incrementShare(id: String) = withContext(Dispatchers.IO) {
        dao.incrementShareCount(id)
    }

    suspend fun flagSubmission(id: String, reason: String) = withContext(Dispatchers.IO) {
        dao.flagSubmissionByCommunity(id, reason)
    }

    suspend fun updateModeration(id: String, status: String, reason: String, isFlagged: Boolean) = withContext(Dispatchers.IO) {
        dao.updateModerationStatus(id, status, reason, isFlagged)
    }

    suspend fun updateCurationStatus(
        id: String,
        status: String,
        isAddedToActiveStyles: Boolean,
        notes: String = ""
    ) = withContext(Dispatchers.IO) {
        dao.updateCurationStatus(
            id = id,
            status = status,
            isAdded = isAddedToActiveStyles,
            reviewedAt = System.currentTimeMillis(),
            notes = notes
        )
    }

    suspend fun setStyleActiveInApp(id: String, isAdded: Boolean) = withContext(Dispatchers.IO) {
        dao.setStyleActiveInApp(id, isAdded)
    }

    suspend fun deleteSubmission(id: String) = withContext(Dispatchers.IO) {
        dao.deleteSubmission(id)
    }

    suspend fun updateHistoryMetadata(id: Long, tags: String, category: String, customName: String) = withContext(Dispatchers.IO) {
        dao.updateHistoryMetadata(id, tags.trim(), category.trim(), customName.trim())
    }

    suspend fun deleteHistoryBatch(ids: List<Long>) = withContext(Dispatchers.IO) {
        if (ids.isNotEmpty()) {
            dao.deleteHistoryBatch(ids)
        }
    }

    suspend fun saveHistoryEntry(
        original: String,
        enhanced: String,
        styleId: String,
        providerId: String,
        modelId: String,
        customName: String = "",
        category: String = "General",
        tags: String = "",
        versionGroupKey: String = "",
        versionNumber: Int = 1,
        notes: String = ""
    ): Long = withContext(Dispatchers.IO) {
        try {
            dao.insertHistory(
                PromptHistoryEntity(
                    originalText = original,
                    enhancedText = enhanced,
                    styleId = styleId,
                    providerId = providerId,
                    modelId = modelId,
                    timestamp = System.currentTimeMillis(),
                    customName = customName,
                    category = category,
                    tags = tags,
                    versionGroupKey = versionGroupKey,
                    versionNumber = versionNumber,
                    notes = notes
                )
            )
        } catch (_: Exception) {
            0L
        }
    }

    // --- Prompt Versioning System ---

    fun getVersionsForGroup(groupKey: String): Flow<List<PromptVersionEntity>> {
        return dao.getVersionsForGroup(groupKey)
    }

    val allVersionsFlow: Flow<List<PromptVersionEntity>> = dao.getAllVersions()

    suspend fun savePromptVersion(
        historyId: Long = 0,
        groupKey: String,
        versionName: String,
        versionNumber: Int,
        originalText: String,
        enhancedText: String,
        styleId: String = "",
        providerId: String = "",
        changeNotes: String = ""
    ): Long = withContext(Dispatchers.IO) {
        val wordCount = enhancedText.trim().split("\\s+".toRegex()).count { it.isNotBlank() }
        val charCount = enhancedText.length
        dao.insertVersion(
            PromptVersionEntity(
                historyId = historyId,
                groupKey = groupKey,
                versionName = versionName.ifBlank { "Version $versionNumber" },
                versionNumber = versionNumber,
                originalText = originalText,
                enhancedText = enhancedText,
                styleId = styleId,
                providerId = providerId,
                timestamp = System.currentTimeMillis(),
                wordCount = wordCount,
                charCount = charCount,
                changeNotes = changeNotes
            )
        )
    }

    suspend fun deleteVersion(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteVersion(id)
    }

    // --- Community Prompt Library & Collaboration ---

    val allCommunityPromptsFlow: Flow<List<CommunityPromptEntity>> = dao.getAllCommunityPrompts()

    fun getCommunityPromptsByCategory(category: String): Flow<List<CommunityPromptEntity>> {
        return dao.getCommunityPromptsByCategory(category)
    }

    suspend fun seedCommunityPromptsIfEmpty() = withContext(Dispatchers.IO) {
        try {
            val count = dao.getCommunityPromptCount()
            if (count == 0) {
                dao.insertCommunityPrompts(DefaultCommunityPrompts.INITIAL_COMMUNITY_PROMPTS)
            }
        } catch (_: Exception) {
            // Non-critical persistence seeding
        }
    }

    suspend fun sharePromptToCommunity(
        title: String,
        promptText: String,
        originalInput: String = "",
        category: String = "General",
        tags: String = "",
        authorName: String = "Anonymous",
        isAnonymous: Boolean = true
    ): CommunityPromptEntity = withContext(Dispatchers.IO) {
        val prompt = CommunityPromptEntity(
            id = "comm_" + UUID.randomUUID().toString().take(8),
            title = title.trim().ifBlank { "Shared Community Prompt" },
            promptText = promptText.trim(),
            originalInput = originalInput.trim(),
            category = category.trim().ifBlank { "General" },
            tags = tags.trim(),
            authorName = if (isAnonymous) "Anonymous" else authorName.trim().ifBlank { "Creator" },
            isAnonymous = isAnonymous,
            rating = 5.0f,
            ratingCount = 1,
            userRating = 5,
            upvotes = 1,
            isUpvoted = true,
            commentsJson = "[]",
            shareCount = 0,
            timestamp = System.currentTimeMillis()
        )
        dao.insertCommunityPrompt(prompt)
        prompt
    }

    suspend fun rateCommunityPrompt(id: String, star: Int) = withContext(Dispatchers.IO) {
        val item = dao.getCommunityPromptById(id) ?: return@withContext
        val oldRating = item.rating
        val oldCount = item.ratingCount
        val alreadyRated = item.userRating > 0

        val newCount = if (alreadyRated) oldCount else oldCount + 1
        val newRating = if (alreadyRated) {
            val totalScore = (oldRating * oldCount) - item.userRating + star
            (totalScore / newCount).coerceIn(1.0f, 5.0f)
        } else {
            val totalScore = (oldRating * oldCount) + star
            (totalScore / newCount).coerceIn(1.0f, 5.0f)
        }
        val rounded = (Math.round(newRating * 10) / 10.0).toFloat()
        dao.updateCommunityRating(id, rounded, newCount, star)
    }

    suspend fun toggleCommunityUpvote(id: String) = withContext(Dispatchers.IO) {
        val item = dao.getCommunityPromptById(id) ?: return@withContext
        val newIsUpvoted = !item.isUpvoted
        val newUpvotes = if (newIsUpvoted) item.upvotes + 1 else (item.upvotes - 1).coerceAtLeast(0)
        dao.updateCommunityUpvotes(id, newUpvotes, newIsUpvoted)
    }

    suspend fun addCommentToCommunity(id: String, author: String, commentText: String) = withContext(Dispatchers.IO) {
        val item = dao.getCommunityPromptById(id) ?: return@withContext
        val existing = CommunityPromptJsonConverter.parseComments(item.commentsJson)
        val newComment = PromptComment(
            author = author.trim().ifBlank { "Anonymous" },
            comment = commentText.trim(),
            timestamp = System.currentTimeMillis()
        )
        val updated = existing + newComment
        val json = CommunityPromptJsonConverter.serializeComments(updated)
        dao.updateCommunityComments(id, json)
    }

    suspend fun incrementCommunityShare(id: String) = withContext(Dispatchers.IO) {
        dao.incrementCommunityShareCount(id)
    }

    suspend fun deleteCommunityPrompt(id: String) = withContext(Dispatchers.IO) {
        dao.deleteCommunityPrompt(id)
    }

    fun getEffectiveApiKey(provider: ProviderType, savedKey: String): String {
        if (savedKey.isNotBlank()) return savedKey.trim()

        // If Gemini, check injected BuildConfig key
        if (provider == ProviderType.GEMINI) {
            val buildKey = BuildConfig.GEMINI_API_KEY
            if (buildKey.isNotBlank() && buildKey != "MY_GEMINI_API_KEY") {
                return buildKey
            }
        }
        return ""
    }

    suspend fun enhancePrompt(
        rawText: String,
        style: EnhanceStyle,
        provider: ProviderType,
        modelId: String,
        customInstructions: String,
        customPromptTuning: String? = null,
        customTemperature: Float? = null,
        customStyleName: String? = null
    ): EnhanceResult = withContext(Dispatchers.IO) {
        val input = rawText.trim()
        if (input.isBlank()) {
            return@withContext EnhanceResult.Error("Please enter a prompt to enhance.")
        }

        val effectiveTemperature = customTemperature ?: style.temperature
        val effectiveTuning = customPromptTuning ?: style.promptTuning
        val effectiveStyleId = customStyleName ?: style.id

        val config = getConfig(provider.id)
        val apiKey = getEffectiveApiKey(provider, config.apiKey)

        // If no API key is provided and user is testing, we provide a smart heuristic fallback
        // so that the app is 100% testable immediately
        if (apiKey.isBlank()) {
            val fallback = if (customPromptTuning != null) {
                generateCustomHeuristicEnhancedPrompt(input, customStyleName ?: "Custom Style", customPromptTuning, customInstructions)
            } else {
                generateHeuristicEnhancedPrompt(input, style, customInstructions)
            }
            saveHistoryToDb(input, fallback, effectiveStyleId, provider, modelId)
            return@withContext EnhanceResult.Success(fallback, isOfflineFallback = true)
        }

        try {
            val enhancedOutput = if (provider == ProviderType.GEMINI) {
                callGeminiApi(input, effectiveTuning, effectiveTemperature, modelId, apiKey, customInstructions)
            } else {
                callOpenAiCompatibleApi(input, effectiveTuning, effectiveTemperature, provider, modelId, apiKey, customInstructions)
            }

            val cleanedText = PromptCleaner.clean(enhancedOutput)
            saveHistoryToDb(input, cleanedText, effectiveStyleId, provider, modelId)
            EnhanceResult.Success(cleanedText, isOfflineFallback = false)
        } catch (e: HttpException) {
            val errorMsg = when (e.code()) {
                401, 403 -> "Invalid API key for ${provider.displayName}. Please verify your key in Provider Settings."
                402 -> "Insufficient credits on ${provider.displayName}. Check your balance or switch to a free model."
                429 -> "Rate limit reached on ${provider.displayName}. The free tier is busy; please retry shortly."
                404 -> "Model '$modelId' was not found on ${provider.displayName}."
                500, 502, 503 -> "${provider.displayName} service is temporarily unavailable (HTTP ${e.code()})."
                else -> "${provider.displayName} request failed: ${e.message()} (HTTP ${e.code()})"
            }
            EnhanceResult.Error(errorMsg)
        } catch (e: SocketTimeoutException) {
            EnhanceResult.Error("Request timed out after 60 seconds. The provider server took too long to respond.")
        } catch (e: UnknownHostException) {
            EnhanceResult.Error("Network error: Unable to connect to ${provider.displayName}. Please check your internet connection.")
        } catch (e: Exception) {
            EnhanceResult.Error("Enhancement failed: ${e.localizedMessage ?: "Unknown error"}")
        }
    }

    private suspend fun callOpenAiCompatibleApi(
        input: String,
        tuningPrompt: String,
        temperature: Float,
        provider: ProviderType,
        modelId: String,
        apiKey: String,
        customInstructions: String
    ): String {
        val endpointUrl = "${provider.baseUrl}chat/completions"
        val systemPrompt = buildSystemPrompt(tuningPrompt, customInstructions, input)

        val headers = mutableMapOf(
            "Authorization" to "${provider.headerAuthPrefix}$apiKey",
            "Content-Type" to "application/json"
        )
        if (provider == ProviderType.OPENROUTER) {
            headers["HTTP-Referer"] = "https://ai.studio/prompt-enhancer"
            headers["X-Title"] = "Prompt Enhancer Android"
        }

        val request = ChatCompletionRequest(
            model = modelId,
            temperature = temperature,
            messages = listOf(
                ChatMessage(role = "system", content = systemPrompt),
                ChatMessage(role = "user", content = input)
            )
        )

        val response = AiApiClient.service.createChatCompletion(
            url = endpointUrl,
            headers = headers,
            request = request
        )

        val choice = response.choices?.firstOrNull()
        val text = choice?.message?.content
        if (text.isNullOrBlank()) {
            val apiErr = response.error?.message ?: "Received empty response from ${provider.displayName}"
            throw Exception(apiErr)
        }
        return text
    }

    private suspend fun callGeminiApi(
        input: String,
        tuningPrompt: String,
        temperature: Float,
        modelId: String,
        apiKey: String,
        customInstructions: String
    ): String {
        val endpointUrl = "https://generativelanguage.googleapis.com/v1beta/models/$modelId:generateContent?key=$apiKey"
        val systemPrompt = buildSystemPrompt(tuningPrompt, customInstructions, input)

        val request = GeminiGenerateRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = input)))
            ),
            systemInstruction = GeminiContent(
                parts = listOf(GeminiPart(text = systemPrompt))
            ),
            generationConfig = GeminiGenerationConfig(
                temperature = temperature,
                topP = 0.95f
            )
        )

        val response = AiApiClient.service.generateGeminiContent(
            url = endpointUrl,
            request = request
        )

        val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
        if (text.isNullOrBlank()) {
            throw Exception("Received empty response from Gemini API.")
        }
        return text
    }

    private fun buildSystemPrompt(tuningPrompt: String, customInstructions: String, input: String): String {
        val sb = StringBuilder()
        sb.append(tuningPrompt.trim())

        val isRtl = RtlDetector.isRtl(input)
        if (isRtl) {
            sb.append("\n\nLanguage Directive: The input text contains Persian/Arabic (RTL). You MUST generate the enhanced prompt in the exact same language (Persian or Arabic), preserving appropriate right-to-left phrasing, vocabulary, and cultural clarity.")
        }

        if (customInstructions.isNotBlank()) {
            sb.append("\n\nCustom User Preferences (Strict Priority Override):\n")
            sb.append(customInstructions.take(1000).trim())
        }

        return sb.toString()
    }

    private suspend fun saveHistoryToDb(
        original: String,
        enhanced: String,
        styleId: String,
        provider: ProviderType,
        modelId: String
    ) {
        try {
            dao.insertHistory(
                PromptHistoryEntity(
                    originalText = original,
                    enhancedText = enhanced,
                    styleId = styleId,
                    providerId = provider.id,
                    modelId = modelId,
                    timestamp = System.currentTimeMillis()
                )
            )
        } catch (_: Exception) {
            // Non-critical persistence failure
        }
    }

    private fun generateCustomHeuristicEnhancedPrompt(
        input: String,
        styleName: String,
        promptTemplate: String,
        customInstructions: String
    ): String {
        val instructionAddon = if (customInstructions.isNotBlank()) {
            "\n• User Preference Override: ${customInstructions.take(500)}"
        } else ""

        val firstFewLines = promptTemplate.lines().filter { it.isNotBlank() }.take(3).joinToString("\n") { "• $it" }

        return "[$styleName Refinement Protocol]\n\n" +
                "Target Inquiry:\n\"$input\"\n\n" +
                "Applied Tuning Directives:\n$firstFewLines\n\n" +
                "Optimized Execution Specification:\n" +
                "1. Scope & Intent: Deepen analytical rigor and eliminate ambiguity around \"$input\".\n" +
                "2. Structural Output: Enforce structured headings, itemized reasoning steps, and concrete exemplars.\n" +
                "3. Edge Scenarios & Quality Guardrails: Verify correctness, edge cases, and actionable takeaways.$instructionAddon"
    }

    /**
     * Offline heuristic enhancement generator for instant zero-config testing.
     * Provides structured transformation based on the 6 style algorithms.
     */
    private fun generateHeuristicEnhancedPrompt(
        input: String,
        style: EnhanceStyle,
        customInstructions: String
    ): String {
        val isRtl = RtlDetector.isRtl(input)
        val instructionAddon = if (customInstructions.isNotBlank()) {
            if (isRtl) "\n• اولویت کاربری: ${customInstructions.take(500)}"
            else "\n• User Preference: ${customInstructions.take(500)}"
        } else ""

        if (isRtl) {
            return when (style) {
                EnhanceStyle.CONCISE -> {
                    "لطفاً با دقت بالا و بدون مقدمه اضافی به این موضوع بپردازید: $input$instructionAddon"
                }
                EnhanceStyle.STANDARD -> {
                    "هدف: $input\n\nالزامات کلیدی:\n1. پاسخ ساختاریافته و با بیان شفاف ارائه شود.\n2. تمام جوانب اصلی به صورت گام‌به‌گام تشریح شوند.\n3. نتیجه‌گیری عملی و مشخص در انتها قید شود.$instructionAddon"
                }
                EnhanceStyle.DETAILED -> {
                    "نقش: شما یک متخصص ارشد و تحلیل‌گر برجسته هستید.\n\nمسئله اصلی:\n$input\n\nچارچوب پاسخ:\n• تحلیل عمیق پیش‌فرض‌ها و ریشه‌های موضوع\n• ارائه راهکارهای مرحله‌ای و کاربردی\n• بررسی خطرات احتمالی و موارد خاص (Edge Cases)\n• خروجی در قالب بخش‌های مدون و تیتربندی شده$instructionAddon"
                }
                EnhanceStyle.CODING -> {
                    "نقش: معمار ارشد نرم‌افزار\n\nوظیفه مهندسی:\n$input\n\nاستانداردها:\n• نوشتن کد تمیز، خوانا و ماژولار با رعایت اصول Clean Architecture\n• مدیریت کامل خطاها و پیش‌بینی موارد استثنا\n• توضیح منطق پیاده‌سازی و تست‌های پیشنهادی$instructionAddon"
                }
                EnhanceStyle.WRITING -> {
                    "سبک نگارش: حرفه‌ای، جذاب و روان\n\nموضوع:\n$input\n\nدستورالعمل نگارشی:\n• استفاده از واژگان غنی و ساختار جملات متوازن\n• حفظ جذابیت متن برای مخاطب هدف و ایجاد لحن منسجم$instructionAddon"
                }
                EnhanceStyle.REASONING -> {
                    "تحلیل استدلالی (Chain-of-Thought):\nمسئله مورد بررسی:\n$input\n\nدستورالعمل:\n۱. مسئله را به اصول اولیه تجزیه کنید.\n۲. فرضیات را با شواهد و برهان منطقی ارزیابی نمایید.\n۳. استدلال‌های مخالف را بررسی و سپس به نتیجه قطعی برسید.$instructionAddon"
                }
                EnhanceStyle.BUSINESS -> {
                    "نقش: مشاور ارشد استراتژی و مدیریت محصول\n\nماموریت کسب‌وکار:\n$input\n\nدستورالعمل‌های مدیریتی:\n• تدوین فرضیات کلیدی، تحلیل هزینه و فایده (ROI)\n• شناسایی خطرات، معیارهای کلیدی عملکرد (KPIs) و گام‌های اجرایی مشخص\n• تدوین خروجی داده‌محور و تصمیم‌ساز$instructionAddon"
                }
                EnhanceStyle.THOUGHT_PROVOKING -> {
                    "پرسش بنیادین و عمیق:\nچگونه می‌توان موضوع زیر را با دیدگاهی چندلایه و ژرف واکاوی کرد:\n«$input»\n\nابعاد و پرسش‌های تکمیلی برای تأمل عمیق‌تر:\n۱. پیش‌فرض‌های بنیادین: چه مفروضات پنهانی در این گزاره نهفته است؟\n۲. تضادها و رویکردهای گوناگون: دیدگاه‌های متعارض در این خصوص چیستند؟\n۳. پیامدهای درجه دوم: اثرات بلندمدت و نامحسوس این موضوع کدامند؟\n۴. چارچوب داوری و نتیجه‌گیری: چه معیارهایی برای ارزیابی جامع پاسخ ضروری است؟$instructionAddon"
                }
                EnhanceStyle.ACADEMIC -> {
                    "پژوهش علمی و روش‌شناختی:\nموضوع:\n$input\n\nدستورالعمل آکادمیک:\n• چارچوب نظری و پیشینه پژوهش\n• فرضیه‌سازی دقیق و متغیرهای پژوهش\n• شیوه ارزیابی شواهد و تحلیل نقادانه$instructionAddon"
                }
                EnhanceStyle.MARKETING -> {
                    "بازاریابی و نگارش تبلیغاتی جذاب:\nایده:\n$input\n\nدستورالعمل:\n• قلاب جذاب (Hook) و ایجاد حس اشتیاق مخاطب\n• ارزش پیشنهادی یکتا و پاسخ به دغدغه‌های ذهنی مخاطب\n• فراخوان شفاف به اقدام (Call to Action)$instructionAddon"
                }
                EnhanceStyle.META_PROMPT -> {
                    "مهندسی پرامپت سیستم و چندمرحله‌ای:\nموضوع مورد نظر:\n$input\n\nدستورالعمل سیستم:\n• تعریف دقیق هویت و محدودیت‌های سخت‌گیرانه AI\n• ارائه دو نمونه مثال ورودی و خروجی (Few-shot)\n• دستور تأیید درونی پیش از خروج نهایی پاسخ$instructionAddon"
                }
                EnhanceStyle.ELI5 -> {
                    "توضیح ساده و قابل فهم (مانند کودک پنج ساله):\nموضوع:\n$input\n\nقواعد ساده‌سازی:\n• استفاده از تمثیل‌های ملموس زندگی روزمره\n• حذف کامل واژگان تخصصی و اصطلاحات پیچیده\n• بیان علت اهمیت موضوع با زبانی شیرین و روان$instructionAddon"
                }
                EnhanceStyle.SECURITY -> {
                    "ارزیابی امنیتی و مدل‌سازی تهدیدات:\nسیستم یا فرایند مورد بررسی:\n$input\n\nدستورالعمل:\n• ارزیابی بردار تهدیدات بر مبنای مدل STRIDE\n• تحلیل نقاط آسیب‌پذیری و سناریوهای نفوذ\n• اولویت‌بندی راهکارهای اصلاحی و امن‌سازی$instructionAddon"
                }
                EnhanceStyle.SOCRATIC -> {
                    "گفت‌وگوی سقراطی و راهنمایی گام‌به‌گام:\nمبحث آموزشی:\n$input\n\nشیوه تدریس:\n• هدایت ذهن فراگیر با پرسش‌های کاوشگرانه\n• تشویق به کشف پاسخ به جای ارائه فرمول آماده\n• بررسی استدلال‌های شهودی و بازنگری در آنها$instructionAddon"
                }
            }
        }

        return when (style) {
            EnhanceStyle.CONCISE -> {
                "Execute the following with precision, eliminating filler words:\n$input$instructionAddon"
            }
            EnhanceStyle.STANDARD -> {
                "Objective:\n$input\n\nRequirements:\n1. Provide a direct, structured response with clear points.\n2. Clarify assumptions and highlight actionable next steps.\n3. Organize the output cleanly.$instructionAddon"
            }
            EnhanceStyle.DETAILED -> {
                "Role & Context:\nYou are a seasoned domain authority and strategic advisor.\n\nTask Description:\n$input\n\nDetailed Specifications:\n• Deconstruct the problem into core operational pillars.\n• Detail step-by-step implementation mechanics with rationale.\n• Address edge cases, common pitfalls, and mitigation plans.\n• Format with structured markdown headers and clear summary takeaways.$instructionAddon"
            }
            EnhanceStyle.CODING -> {
                "Role: Senior Software Engineer & Solutions Architect\n\nTechnical Requirement:\n$input\n\nImplementation Standards:\n• Write production-ready, idiomatic code adhering to best practices and SOLID principles.\n• Include comprehensive error handling, input validation, and boundary conditions.\n• Provide unit test specifications or assertions.\n• Explain architectural trade-offs and performance characteristics.$instructionAddon"
            }
            EnhanceStyle.WRITING -> {
                "Tone & Style: Compelling, polished, and rhetorically engaging\n\nPrompt Context:\n$input\n\nCreative Guidelines:\n• Target an articulate, discerning audience with strong narrative momentum.\n• Elevate vocabulary while maintaining natural cadence and thematic clarity.\n• Ensure impactful opening and closing statements.$instructionAddon"
            }
            EnhanceStyle.REASONING -> {
                "First-Principles Reasoning Framework:\n\nTarget Problem:\n$input\n\nAnalytical Directives:\n1. Deconstruct the premise into fundamental axiomatic elements.\n2. Formulate hypotheses and rigorously evaluate evidence for and against each.\n3. Identify latent assumptions and verify mathematical/logical consistency.\n4. Synthesize the validated conclusion step-by-step.$instructionAddon"
            }
            EnhanceStyle.BUSINESS -> {
                "Executive Strategic Brief & Decision Framework:\n\nCore Objective / Venture:\n$input\n\nStrategic Directives:\n1. Deconstruct the business opportunity, addressable market, and competitive moat.\n2. Formulate unit economics, ROI upside, capital allocation, and primary risks.\n3. Define explicit milestones, operational owners, and measurable KPIs.\n4. Deliver an executive-ready action memo with decisive recommendations.$instructionAddon"
            }
            EnhanceStyle.THOUGHT_PROVOKING -> {
                "Inquiry Architecture:\nHow might we critically explore the multifaceted nature of: \"$input\"?\n\nTo generate profound, non-obvious insights, investigate the following inquiry layers:\n1. Deconstructed Assumptions: What unexamined premises or orthodoxies underpin this question, and where might they fail?\n2. Systemic Tensions & Paradoxes: What conflicting incentives, philosophies, or trade-offs emerge when examining this from multiple stakeholder perspectives?\n3. Second- & Third-Order Ramifications: Beyond the immediate impact, what subtle systemic ripple effects arise over time?\n4. Synthesis & Evaluative Matrix: What nuanced criteria should distinguish a truly enlightened resolution from conventional dogma?$instructionAddon"
            }
            EnhanceStyle.ACADEMIC -> {
                "Academic Research & Empirical Analysis Protocol:\n\nInquiry Subject:\n$input\n\nScholarly Directives:\n1. Situate the topic within established literature and theoretical frameworks.\n2. Formulate testable hypotheses, key variables, and methodological constraints.\n3. Address counter-arguments, confounding variables, and threats to internal validity.\n4. Present conclusions with epistemic rigor and formal citation standards.$instructionAddon"
            }
            EnhanceStyle.MARKETING -> {
                "High-Conversion Copywriting & Marketing Framework:\n\nProduct / Campaign Pitch:\n$input\n\nMarketing Directives:\n1. Hook: Develop 3 compelling, pattern-interrupting opening hooks targeting emotional pain points.\n2. Story & Agitation: Frame the friction and the cost of inaction.\n3. Offer & Mechanism: Articulate the unique value proposition and mechanism of transformation.\n4. Call-to-Action: Provide high-urgency, low-friction closing calls-to-action.$instructionAddon"
            }
            EnhanceStyle.META_PROMPT -> {
                "Meta-Prompt Architectural Blueprint:\n\nTarget AI Capability:\n$input\n\nSystem Design Directives:\n1. System Persona: Define domain expertise, tone, and operational boundaries.\n2. Operational Instructions: Formulate step-by-step reasoning scaffolds and mandatory checks.\n3. Few-Shot Exemplars: Construct 2 realistic input/output demonstrations handling edge cases.\n4. Output Guardrails: Specify strict formatting schema and negative constraints.$instructionAddon"
            }
            EnhanceStyle.ELI5 -> {
                "Explain Like I'm 5 (Analogy-Driven Conceptual Breakdown):\n\nTarget Concept:\n$input\n\nSimplicity Directives:\n1. Metaphor Anchor: Introduce a vivid, tangible real-world analogy (e.g. playground, kitchen, building blocks).\n2. Jargon Prohibition: Translate every technical term into everyday plain words.\n3. Step-by-Step Discovery: Walk through how it works in 3 intuitive chapters.\n4. The 'Why It Matters' Takeaway: Summarize in a single memorable takeaway sentence.$instructionAddon"
            }
            EnhanceStyle.SECURITY -> {
                "Cybersecurity Threat Assessment & Hardening Protocol:\n\nSystem Target:\n$input\n\nSecurity Directives:\n1. Attack Surface Enumeration: Identify exposed endpoints, input surfaces, and data flows.\n2. Threat Matrix (STRIDE): Evaluate Spoofing, Tampering, Repudiation, Information Disclosure, DoS, and Privilege Escalation.\n3. Defense-in-Depth Hardening: Prescribe layered mitigations with least-privilege enforcement.\n4. Prioritized Action Matrix: List fixes ordered by CVSS/severity rating.$instructionAddon"
            }
            EnhanceStyle.SOCRATIC -> {
                "Socratic Mentorship & Guided Discovery Protocol:\n\nLearning Topic:\n$input\n\nPedagogical Directives:\n1. Assess Prior Mental Models: Formulate an initial probing question evaluating the learner's baseline understanding.\n2. Thought Experiments: Present a scenario highlighting a paradox or common misconception.\n3. Scaffolded Clues: Provide guiding questions rather than direct answers to let the learner bridge the logical leap.\n4. Reflection & Synthesis: Conclude with a prompt prompting the learner to articulate the principle in their own words.$instructionAddon"
            }
        }
    }
}
