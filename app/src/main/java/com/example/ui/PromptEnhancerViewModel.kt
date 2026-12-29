package com.example.ui

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.text.TextRange
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.CommunityPromptEntity
import com.example.data.local.CustomStyleSubmissionEntity
import com.example.data.local.PromptHistoryEntity
import com.example.data.local.PromptVersionEntity
import com.example.data.local.ProviderConfigEntity
import com.example.data.model.BatchItemStatus
import com.example.data.model.BatchProcessingModeType
import com.example.data.model.BatchProcessState
import com.example.data.model.BatchPromptItem
import com.example.data.model.CinematicGapForm
import com.example.data.model.ContentModerationEngine
import com.example.data.model.DirectorScenePresets
import com.example.data.model.EnhanceStyle
import com.example.data.model.ExportFormat
import com.example.data.model.PromptExportHelper
import com.example.data.model.PromptTemplate
import com.example.data.model.ProviderType
import com.example.data.model.RtlDetector
import com.example.data.model.SubmissionStatus
import com.example.data.model.TemplateCatalog
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable
import com.example.data.model.PromptingOptions
import com.example.data.model.ShortsCallToAction
import com.example.data.model.ShortsContentType
import com.example.data.model.ShortsDuration
import com.example.data.model.ShortsHookStrategy
import com.example.data.model.ShortsOutputMode
import com.example.data.model.ShortsPacingAudio
import com.example.data.model.ShortsPreset
import com.example.data.model.ShortsShotType
import com.example.data.model.SongStructureSection
import com.example.data.model.VideoAspectRatio
import com.example.data.model.VideoGenerationState
import com.example.data.model.VideoMode
import com.example.data.model.YouTubeShortsForm
import com.example.data.model.YouTubeShortsState
import com.example.data.generator.YouTubeShortsGenerator
import com.example.repository.EnhanceResult
import com.example.repository.PromptEnhancerRepository
import com.example.repository.VideoEnhancerRepository
import com.example.repository.VideoGenerationResult
import com.example.data.model.GeneratedMusicTrack
import com.example.data.model.MusicGenerationType
import com.example.data.model.MusicGenre
import com.example.data.model.MusicInstrument
import com.example.data.model.MusicMakerForm
import com.example.data.model.MusicMood
import com.example.data.model.MusicVocalStyle
import com.example.data.model.RealtimeBeatAudioSynthesizer
import com.example.data.model.SongFillInBlanks
import com.example.data.model.SplitComparisonOutcome
import com.example.data.model.SplitModelConfig
import com.example.data.model.SplitScreenComparisonState
import com.example.data.model.UploadedScriptAnalysis
import com.example.repository.MusicGenerationState
import com.example.repository.MusicMakerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.isActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class ToastData(
    val message: String,
    val isError: Boolean = false,
    val durationMs: Long = 3500L
)

enum class ComparisonLayoutMode {
    SIDE_BY_SIDE,
    STACKED
}

data class PromptComparisonData(
    val originalPrompt: String,
    val enhancedPrompt: String,
    val style: EnhanceStyle,
    val provider: ProviderType,
    val modelId: String,
    val timestamp: Long = System.currentTimeMillis(),
    val customStyleName: String? = null
) {
    val effectiveStyleDisplayName: String
        get() = customStyleName ?: style.displayName

    val originalWordCount: Int
        get() = originalPrompt.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }.size

    val enhancedWordCount: Int
        get() = enhancedPrompt.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }.size

    val lengthDeltaPercent: Int
        get() {
            val origLen = originalPrompt.length.coerceAtLeast(1)
            val diff = enhancedPrompt.length - origLen
            return ((diff.toDouble() / origLen) * 100).toInt()
        }
}

data class EnhancerUiState(
    val inputText: String = "",
    val selection: TextRange = TextRange.Zero,
    val selectedProvider: ProviderType = ProviderType.GROQ,
    val selectedModelId: String = ProviderType.GROQ.defaultModelId,
    val selectedStyle: EnhanceStyle = EnhanceStyle.CONCISE,
    val selectedCustomStyle: CustomStyleSubmissionEntity? = null,
    val activeCuratedStyles: List<CustomStyleSubmissionEntity> = emptyList(),
    val allSubmissions: List<CustomStyleSubmissionEntity> = emptyList(),
    val showStyleSubmissionSheet: Boolean = false,
    val submissionSheetInitialTab: Int = 0, // 0 = Submit, 1 = Curation
    val submissionStatusFilter: String = "ALL", // ALL, PENDING_REVIEW, APPROVED, REJECTED
    val communityCategoryFilter: String = "ALL",
    val communityItemTypeFilter: String = "ALL", // ALL, STYLE, CUSTOM_INSTRUCTIONS
    val communitySortFilter: String = "HIGHEST_RATED", // HIGHEST_RATED, MOST_POPULAR, NEWEST
    val communitySearchQuery: String = "",
    val customInstructions: String = "",
    val promptingOptions: PromptingOptions = PromptingOptions(),
    val isTemplatesDrawerOpen: Boolean = false,
    val isPaused: Boolean = false,
    val isProcessing: Boolean = false,
    val undoStack: List<String> = emptyList(),
    val redoStack: List<String> = emptyList(),
    val toast: ToastData? = null,
    val isRtlDetected: Boolean = false,
    val scriptLabel: String = "LTR",
    val currentProviderApiKey: String = "",
    val activeTab: Int = 0, // 0: Studio, 1: Providers, 2: History
    val lastComparison: PromptComparisonData? = null,
    val showComparisonView: Boolean = false,
    val comparisonLayoutMode: ComparisonLayoutMode = ComparisonLayoutMode.SIDE_BY_SIDE
) {
    val effectiveStyleName: String
        get() = selectedCustomStyle?.styleName ?: selectedStyle.displayName

    val effectiveStyleEmoji: String
        get() = selectedCustomStyle?.iconEmoji ?: selectedStyle.iconEmoji

    val isCustomStyleSelected: Boolean
        get() = selectedCustomStyle != null
}

data class FillInTheBlanksState(
    val isVisible: Boolean = false,
    val category: TemplateCategory? = null,
    val template: PromptTemplate? = null,
    val values: Map<String, String> = emptyMap()
)

data class MusicMakerUiState(
    val form: MusicMakerForm = MusicMakerForm(),
    val isGenerating: Boolean = false,
    val generatedTrack: GeneratedMusicTrack? = null,
    val isSynthesizerPlaying: Boolean = false,
    val synthesizerProgress: Float = 0f
)

class PromptEnhancerViewModel(
    application: Application,
    private val repository: PromptEnhancerRepository,
    private val videoRepository: VideoEnhancerRepository = VideoEnhancerRepository()
) : AndroidViewModel(application) {

    private val musicRepository = MusicMakerRepository()
    private val beatSynthesizer = RealtimeBeatAudioSynthesizer()

    private val _uiState = MutableStateFlow(EnhancerUiState())
    val uiState: StateFlow<EnhancerUiState> = _uiState.asStateFlow()

    private val _videoState = MutableStateFlow(VideoGenerationState())
    val videoState: StateFlow<VideoGenerationState> = _videoState.asStateFlow()

    private val _cinematicGapForm = MutableStateFlow(CinematicGapForm())
    val cinematicGapForm: StateFlow<CinematicGapForm> = _cinematicGapForm.asStateFlow()

    private val _shortsState = MutableStateFlow(YouTubeShortsState())
    val shortsState: StateFlow<YouTubeShortsState> = _shortsState.asStateFlow()

    private val _musicState = MutableStateFlow(MusicMakerUiState())
    val musicState: StateFlow<MusicMakerUiState> = _musicState.asStateFlow()

    private val _splitScreenState = MutableStateFlow(SplitScreenComparisonState())
    val splitScreenState: StateFlow<SplitScreenComparisonState> = _splitScreenState.asStateFlow()

    val history: StateFlow<List<PromptHistoryEntity>> = repository.recentHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val communityPrompts: StateFlow<List<CommunityPromptEntity>> = repository.allCommunityPromptsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allPromptVersions: StateFlow<List<PromptVersionEntity>> = repository.allVersionsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isBatchSelectMode = MutableStateFlow(false)
    val isBatchSelectMode: StateFlow<Boolean> = _isBatchSelectMode.asStateFlow()

    private val _selectedHistoryIds = MutableStateFlow<Set<Long>>(emptySet())
    val selectedHistoryIds: StateFlow<Set<Long>> = _selectedHistoryIds.asStateFlow()

    private val _currentPromptGroupKey = MutableStateFlow(java.util.UUID.randomUUID().toString().take(8))
    val currentPromptGroupKey: StateFlow<String> = _currentPromptGroupKey.asStateFlow()

    private val _currentPromptVersionNumber = MutableStateFlow(1)
    val currentPromptVersionNumber: StateFlow<Int> = _currentPromptVersionNumber.asStateFlow()

    private val _batchProcessState = MutableStateFlow(BatchProcessState())
    val batchProcessState: StateFlow<BatchProcessState> = _batchProcessState.asStateFlow()

    val providerConfigs: StateFlow<List<ProviderConfigEntity>> = repository.allConfigs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Room Database Templates (Default & User Defined) ---
    val roomTemplates: StateFlow<List<PromptTemplate>> = repository.allRoomTemplatesFlow
        .map { list ->
            if (list.isEmpty()) {
                TemplateCatalog.allTemplates
            } else {
                list.map { PromptTemplate.fromEntity(it) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), TemplateCatalog.allTemplates)

    val userDefinedTemplates: StateFlow<List<PromptTemplate>> = repository.userDefinedRoomTemplatesFlow
        .map { list -> list.map { PromptTemplate.fromEntity(it) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- App Theme State (Dark / Light with SharedPreferences persistence) ---
    private val prefs = application.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
    private val _isDarkTheme = MutableStateFlow(prefs.getBoolean("is_dark_theme", true))
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    fun toggleTheme() {
        val newTheme = !_isDarkTheme.value
        _isDarkTheme.value = newTheme
        prefs.edit().putBoolean("is_dark_theme", newTheme).apply()
    }

    fun setTheme(isDark: Boolean) {
        _isDarkTheme.value = isDark
        prefs.edit().putBoolean("is_dark_theme", isDark).apply()
    }

    // --- Fill-In-The-Blanks / Random Category Generation State ---
    private val _fillInTheBlanksState = MutableStateFlow(FillInTheBlanksState())
    val fillInTheBlanksState: StateFlow<FillInTheBlanksState> = _fillInTheBlanksState.asStateFlow()

    fun openFillInTheBlanks(category: TemplateCategory? = null, template: PromptTemplate? = null) {
        val cat = category ?: TemplateCatalog.getRandomCategory()
        val templ = template ?: TemplateCatalog.getRandomTemplate(cat)
        val initialValues = templ.variables.associate { it.key to it.defaultValue }
        _fillInTheBlanksState.value = FillInTheBlanksState(
            isVisible = true,
            category = cat,
            template = templ,
            values = initialValues
        )
    }

    fun updateBlankField(key: String, value: String) {
        val current = _fillInTheBlanksState.value
        _fillInTheBlanksState.value = current.copy(
            values = current.values + (key to value)
        )
    }

    fun randomizeBlanksInspiration() {
        val current = _fillInTheBlanksState.value
        val templ = current.template ?: return
        val randomized = templ.variables.associate { v ->
            val fill = if (v.defaultValue.isNotBlank()) v.defaultValue else v.placeholderHint
            v.key to fill
        }
        _fillInTheBlanksState.value = current.copy(values = randomized)
    }

    fun nextRandomCategoryAndTemplate() {
        val randomCat = TemplateCatalog.getRandomCategory()
        val randomTempl = TemplateCatalog.getRandomTemplate(randomCat)
        val initialValues = randomTempl.variables.associate { it.key to it.defaultValue }
        _fillInTheBlanksState.value = FillInTheBlanksState(
            isVisible = true,
            category = randomCat,
            template = randomTempl,
            values = initialValues
        )
    }

    fun selectCategoryForBlanks(category: TemplateCategory) {
        val templ = TemplateCatalog.getRandomTemplate(category)
        val initialValues = templ.variables.associate { it.key to it.defaultValue }
        _fillInTheBlanksState.value = _fillInTheBlanksState.value.copy(
            category = category,
            template = templ,
            values = initialValues
        )
    }

    fun selectTemplateForBlanks(template: PromptTemplate) {
        val initialValues = template.variables.associate { it.key to it.defaultValue }
        _fillInTheBlanksState.value = _fillInTheBlanksState.value.copy(
            category = template.category,
            template = template,
            values = initialValues
        )
    }

    fun applyBlanksToStudioAndClose() {
        val current = _fillInTheBlanksState.value
        val templ = current.template ?: return
        loadTemplateIntoStudio(templ, current.values)
        _fillInTheBlanksState.value = _fillInTheBlanksState.value.copy(isVisible = false)
    }

    fun closeFillInTheBlanks() {
        _fillInTheBlanksState.value = _fillInTheBlanksState.value.copy(isVisible = false)
    }

    init {
        loadInitialProviderConfig(ProviderType.GROQ)
        viewModelScope.launch {
            repository.seedDefaultTemplatesIfEmpty(TemplateCatalog.allTemplates)
        }
        viewModelScope.launch {
            repository.seedCuratedStylesIfEmpty()
        }
        viewModelScope.launch {
            repository.seedCommunityPromptsIfEmpty()
        }
        viewModelScope.launch {
            repository.allCustomSubmissionsFlow.collect { submissions ->
                _uiState.update { it.copy(allSubmissions = submissions) }
            }
        }
        viewModelScope.launch {
            repository.activeCuratedStylesFlow.collect { activeStyles ->
                _uiState.update { it.copy(activeCuratedStyles = activeStyles) }
            }
        }
    }

    private fun loadInitialProviderConfig(provider: ProviderType) {
        viewModelScope.launch {
            val config = repository.getConfig(provider.id)
            _uiState.update { state ->
                val modelId = if (config.selectedModelId.isNotBlank()) config.selectedModelId else provider.defaultModelId
                state.copy(
                    selectedProvider = provider,
                    selectedModelId = modelId,
                    currentProviderApiKey = config.apiKey,
                    customInstructions = config.customInstructions,
                    selectedStyle = EnhanceStyle.fromId(config.selectedStyleId)
                )
            }
        }
    }

    fun onInputTextChanged(newText: String, selection: TextRange = TextRange.Zero) {
        val scriptInfo = RtlDetector.getScriptDetails(newText)
        _uiState.update {
            it.copy(
                inputText = newText,
                selection = selection,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label
            )
        }
    }

    fun onStyleSelected(style: EnhanceStyle) {
        _uiState.update {
            it.copy(
                selectedStyle = style,
                selectedCustomStyle = null
            )
        }
        saveCurrentPreferences()
    }

    fun onSelectCustomStyle(customStyle: CustomStyleSubmissionEntity?) {
        _uiState.update { it.copy(selectedCustomStyle = customStyle) }
    }

    fun openStyleSubmissionDialog(initialTab: Int = 0) {
        _uiState.update {
            it.copy(
                showStyleSubmissionSheet = true,
                submissionSheetInitialTab = initialTab
            )
        }
    }

    fun closeStyleSubmissionDialog() {
        _uiState.update { it.copy(showStyleSubmissionSheet = false) }
    }

    fun setSubmissionStatusFilter(status: String) {
        _uiState.update { it.copy(submissionStatusFilter = status) }
    }

    fun setCommunityCategoryFilter(category: String) {
        _uiState.update { it.copy(communityCategoryFilter = category) }
    }

    fun setCommunityItemTypeFilter(itemType: String) {
        _uiState.update { it.copy(communityItemTypeFilter = itemType) }
    }

    fun setCommunitySortFilter(sort: String) {
        _uiState.update { it.copy(communitySortFilter = sort) }
    }

    fun setCommunitySearchQuery(query: String) {
        _uiState.update { it.copy(communitySearchQuery = query) }
    }

    fun submitNewStyle(
        name: String,
        description: String,
        promptTemplate: String,
        temperature: Float,
        iconEmoji: String = "✨",
        category: String = "Community",
        authorName: String = "Community Contributor",
        itemType: String = "STYLE",
        tags: String = ""
    ) {
        if (name.isBlank()) {
            _uiState.update { it.copy(toast = ToastData("Please provide a name.", isError = true)) }
            return
        }
        if (description.isBlank()) {
            _uiState.update { it.copy(toast = ToastData("Please provide a brief description.", isError = true)) }
            return
        }
        if (promptTemplate.isBlank()) {
            _uiState.update { it.copy(toast = ToastData("Please define the instructions/prompt.", isError = true)) }
            return
        }

        // Automated Content Moderation Scan
        val audit = ContentModerationEngine.auditContent(
            title = name,
            description = description,
            templateOrInstructions = promptTemplate,
            tags = tags
        )

        if (!audit.isSafe && audit.moderationStatus == "REJECTED") {
            _uiState.update {
                it.copy(
                    toast = ToastData("⚠️ Safety Block: ${audit.detectedFlags.firstOrNull() ?: "Content violated safety policies."}", isError = true)
                )
            }
            return
        }

        viewModelScope.launch {
            try {
                val created = repository.submitCustomStyle(
                    styleName = name,
                    description = description,
                    promptTemplate = promptTemplate,
                    temperature = temperature,
                    iconEmoji = iconEmoji,
                    category = category,
                    authorName = authorName,
                    itemType = itemType,
                    tags = tags,
                    initialModerationStatus = audit.moderationStatus,
                    moderationReason = if (audit.detectedFlags.isNotEmpty()) audit.detectedFlags.joinToString(", ") else "Passed safety scan"
                )
                val typeLabel = if (itemType == "STYLE") "Style" else "Custom Instructions"
                val feedback = if (audit.moderationStatus == "FLAGGED") {
                    "🛡️ $typeLabel '${created.styleName}' submitted with manual curator review flag."
                } else {
                    "🎉 $typeLabel '${created.styleName}' successfully published to Community Hub!"
                }
                _uiState.update {
                    it.copy(toast = ToastData(feedback))
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Failed to submit: ${e.message}", isError = true)) }
            }
        }
    }

    fun rateSubmission(submissionId: String, star: Int) {
        viewModelScope.launch {
            try {
                repository.rateSubmission(submissionId, star)
                _uiState.update {
                    it.copy(toast = ToastData("⭐ Thank you! Rated $star stars."))
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Failed to submit rating: ${e.message}", isError = true)) }
            }
        }
    }

    fun shareSubmission(context: Context, item: CustomStyleSubmissionEntity) {
        viewModelScope.launch {
            repository.incrementShare(item.id)
        }
        val typeLabel = if (item.itemType == "STYLE") "Custom Style" else "Custom Instructions"
        val shareText = """
            ✨ Prompt Enhancer - Shared $typeLabel: "${item.styleName}"
            By: ${item.authorName} | Rating: ⭐ ${item.rating} (${item.ratingCount} reviews)
            Category: ${item.category}
            
            Description:
            ${item.description}
            
            Prompt / System Instructions:
            ${item.promptTemplate}
            
            Tuned with Google AI Studio Prompt Enhancer.
        """.trimIndent()

        try {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_TEXT, shareText)
                putExtra(Intent.EXTRA_TITLE, item.styleName)
                type = "text/plain"
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val chooser = Intent.createChooser(sendIntent, "Share ${item.styleName}")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
            _uiState.update { it.copy(toast = ToastData("📤 Sharing '${item.styleName}'!")) }
        } catch (_: Exception) {
            copyToClipboard(context, shareText)
            _uiState.update { it.copy(toast = ToastData("📋 Copied '${item.styleName}' share card to clipboard!")) }
        }
    }

    fun flagSubmission(submissionId: String, reason: String) {
        viewModelScope.launch {
            try {
                repository.flagSubmission(submissionId, reason)
                _uiState.update {
                    it.copy(toast = ToastData("🚩 Reported for review: $reason. Thank you for keeping the community safe."))
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error reporting item: ${e.message}", isError = true)) }
            }
        }
    }

    fun updateModeration(submissionId: String, status: String, reason: String, isFlagged: Boolean) {
        viewModelScope.launch {
            try {
                repository.updateModeration(submissionId, status, reason, isFlagged)
                _uiState.update {
                    it.copy(toast = ToastData("🛡️ Moderation updated: $status"))
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error updating moderation: ${e.message}", isError = true)) }
            }
        }
    }

    fun applyCustomInstructionsToStudio(instructions: String, title: String) {
        onCustomInstructionsChanged(instructions)
        _uiState.update {
            it.copy(
                showStyleSubmissionSheet = false,
                activeTab = 0,
                toast = ToastData("📝 Applied '$title' to Studio Custom Instructions!")
            )
        }
    }

    fun approveAndAddStyle(submissionId: String, notes: String = "Approved by curator") {
        viewModelScope.launch {
            try {
                repository.updateCurationStatus(
                    id = submissionId,
                    status = SubmissionStatus.APPROVED.id,
                    isAddedToActiveStyles = true,
                    notes = notes
                )
                _uiState.update { it.copy(toast = ToastData("✅ Style approved and added to available styles!")) }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error approving style: ${e.message}", isError = true)) }
            }
        }
    }

    fun rejectSubmission(submissionId: String, notes: String = "Needs revision") {
        viewModelScope.launch {
            try {
                repository.updateCurationStatus(
                    id = submissionId,
                    status = SubmissionStatus.REJECTED.id,
                    isAddedToActiveStyles = false,
                    notes = notes
                )
                _uiState.update { it.copy(toast = ToastData("ℹ️ Submission marked as needing revision.")) }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error updating submission: ${e.message}", isError = true)) }
            }
        }
    }

    fun toggleStyleInApp(submissionId: String, isAdded: Boolean) {
        viewModelScope.launch {
            try {
                repository.setStyleActiveInApp(submissionId, isAdded)
                val msg = if (isAdded) "Added style to available styles" else "Removed style from available styles"
                _uiState.update { it.copy(toast = ToastData(msg)) }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error updating style: ${e.message}", isError = true)) }
            }
        }
    }

    fun deleteSubmission(submissionId: String) {
        viewModelScope.launch {
            try {
                repository.deleteSubmission(submissionId)
                _uiState.update {
                    if (it.selectedCustomStyle?.id == submissionId) {
                        it.copy(selectedCustomStyle = null, toast = ToastData("Submission deleted."))
                    } else {
                        it.copy(toast = ToastData("Submission deleted."))
                    }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(toast = ToastData("Error deleting submission: ${e.message}", isError = true)) }
            }
        }
    }

    fun activateStyleInStudio(submission: CustomStyleSubmissionEntity) {
        _uiState.update {
            it.copy(
                selectedCustomStyle = submission,
                showStyleSubmissionSheet = false,
                activeTab = 0,
                toast = ToastData("🎨 '${submission.styleName}' is now your active enhancement style!")
            )
        }
    }

    fun onProviderSelected(provider: ProviderType) {
        viewModelScope.launch {
            val config = repository.getConfig(provider.id)
            val modelId = if (config.selectedModelId.isNotBlank()) config.selectedModelId else provider.defaultModelId
            _uiState.update {
                it.copy(
                    selectedProvider = provider,
                    selectedModelId = modelId,
                    currentProviderApiKey = config.apiKey
                )
            }
        }
    }

    fun onModelSelected(modelId: String) {
        _uiState.update { it.copy(selectedModelId = modelId) }
        saveCurrentPreferences()
    }

    fun onCustomInstructionsChanged(instructions: String) {
        val limited = instructions.take(1000)
        _uiState.update { it.copy(customInstructions = limited) }
        saveCurrentPreferences()
    }

    fun onPromptingOptionsChanged(options: PromptingOptions) {
        _uiState.update { it.copy(promptingOptions = options) }
    }

    fun openTemplatesDrawer() {
        _uiState.update { it.copy(isTemplatesDrawerOpen = true) }
    }

    fun closeTemplatesDrawer() {
        _uiState.update { it.copy(isTemplatesDrawerOpen = false) }
    }

    fun togglePause() {
        _uiState.update {
            val nextState = !it.isPaused
            val msg = if (nextState) "Prompt Enhancer is now paused" else "Prompt Enhancer enabled"
            it.copy(
                isPaused = nextState,
                toast = ToastData(message = msg, isError = false)
            )
        }
    }

    fun setActiveTab(tabIndex: Int) {
        _uiState.update { it.copy(activeTab = tabIndex) }
    }

    fun enhancePrompt() {
        val state = _uiState.value
        if (state.isPaused) {
            _uiState.update {
                it.copy(toast = ToastData("Prompt Enhancer is currently paused. Unpause in header to enhance.", isError = true))
            }
            return
        }

        val rawInput = state.inputText.trim()
        if (rawInput.isBlank()) {
            _uiState.update {
                it.copy(toast = ToastData("Please enter some text to enhance.", isError = true))
            }
            return
        }

        // Selection aware: check if user highlighted a portion
        val hasSelection = !state.selection.collapsed &&
                state.selection.min >= 0 &&
                state.selection.max <= state.inputText.length &&
                state.selection.length > 0

        val textToEnhance = if (hasSelection) {
            state.inputText.substring(state.selection.min, state.selection.max).trim()
        } else {
            rawInput
        }

        if (textToEnhance.isBlank()) {
            _uiState.update {
                it.copy(toast = ToastData("Selected range is empty.", isError = true))
            }
            return
        }

        _uiState.update { it.copy(isProcessing = true) }

        viewModelScope.launch {
            val combinedDirectives = buildString {
                if (state.customInstructions.isNotBlank()) {
                    append(state.customInstructions.trim())
                    append("\n\n")
                }
                val optionsText = state.promptingOptions.toDirectives()
                if (optionsText.isNotBlank()) {
                    append("Custom Prompting Directives:\n")
                    append(optionsText)
                }
            }.trim()

            val customStyle = state.selectedCustomStyle
            val result = repository.enhancePrompt(
                rawText = textToEnhance,
                style = state.selectedStyle,
                provider = state.selectedProvider,
                modelId = state.selectedModelId,
                customInstructions = combinedDirectives,
                customPromptTuning = customStyle?.promptTemplate,
                customTemperature = customStyle?.temperature,
                customStyleName = customStyle?.styleName
            )

            when (result) {
                is EnhanceResult.Success -> {
                    val enhanced = result.enhancedText
                    // Push current full text to undo stack (max 10)
                    val newUndo = (listOf(state.inputText) + state.undoStack).take(10)

                    val newFullText = if (hasSelection) {
                        val before = state.inputText.substring(0, state.selection.min)
                        val after = state.inputText.substring(state.selection.max)
                        before + enhanced + after
                    } else {
                        enhanced
                    }

                    val scriptInfo = RtlDetector.getScriptDetails(newFullText)
                    val activeStyleDisplayName = customStyle?.styleName ?: state.selectedStyle.displayName
                    val toastNotice = if (result.isOfflineFallback) {
                        "✨ Prompt enhanced! (Configure API key in Providers for cloud AI)"
                    } else {
                        "✨ Enhanced with ${state.selectedProvider.displayName} ($activeStyleDisplayName)"
                    }

                    // Auto-track prompt versioning in Room DB
                    val group = _currentPromptGroupKey.value
                    val currentVer = _currentPromptVersionNumber.value
                    if (currentVer <= 1) {
                        // Record v1 (original raw input)
                        repository.savePromptVersion(
                            groupKey = group,
                            versionName = "v1 - Original Prompt",
                            versionNumber = 1,
                            originalText = textToEnhance,
                            enhancedText = textToEnhance,
                            styleId = "original",
                            providerId = "user",
                            changeNotes = "Initial prompt before enhancement"
                        )
                        // Record v2 (enhanced prompt)
                        repository.savePromptVersion(
                            groupKey = group,
                            versionName = "v2 - Enhanced ($activeStyleDisplayName)",
                            versionNumber = 2,
                            originalText = textToEnhance,
                            enhancedText = enhanced,
                            styleId = customStyle?.styleName ?: state.selectedStyle.id,
                            providerId = state.selectedProvider.id,
                            changeNotes = "Enhanced with ${state.selectedProvider.displayName} ($activeStyleDisplayName)"
                        )
                        _currentPromptVersionNumber.value = 3
                    } else {
                        // Subsequent enhancement iteration
                        val nextVer = currentVer
                        repository.savePromptVersion(
                            groupKey = group,
                            versionName = "v$nextVer - Enhanced ($activeStyleDisplayName)",
                            versionNumber = nextVer,
                            originalText = textToEnhance,
                            enhancedText = enhanced,
                            styleId = customStyle?.styleName ?: state.selectedStyle.id,
                            providerId = state.selectedProvider.id,
                            changeNotes = "Iteration $nextVer via ${state.selectedProvider.displayName} ($activeStyleDisplayName)"
                        )
                        _currentPromptVersionNumber.value = nextVer + 1
                    }

                    // Store refined prompt locally in Room database
                    repository.saveHistoryEntry(
                        original = textToEnhance,
                        enhanced = enhanced,
                        styleId = customStyle?.styleName ?: state.selectedStyle.id,
                        providerId = state.selectedProvider.id,
                        modelId = state.selectedModelId,
                        versionGroupKey = group,
                        versionNumber = if (currentVer <= 1) 2 else currentVer,
                        notes = "Enhanced via $activeStyleDisplayName"
                    )

                    val comparison = PromptComparisonData(
                        originalPrompt = textToEnhance,
                        enhancedPrompt = enhanced,
                        style = state.selectedStyle,
                        provider = state.selectedProvider,
                        modelId = state.selectedModelId,
                        customStyleName = customStyle?.styleName
                    )

                    _uiState.update {
                        it.copy(
                            inputText = newFullText,
                            selection = TextRange(0, newFullText.length),
                            undoStack = newUndo,
                            redoStack = emptyList(),
                            isProcessing = false,
                            isRtlDetected = scriptInfo.isRtl,
                            scriptLabel = scriptInfo.label,
                            toast = ToastData(toastNotice, isError = false),
                            lastComparison = comparison,
                            showComparisonView = true
                        )
                    }
                }
                is EnhanceResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isProcessing = false,
                            toast = ToastData(result.message, isError = true)
                        )
                    }
                }
            }
        }
    }

    fun undo() {
        val state = _uiState.value
        if (state.undoStack.isEmpty()) return

        val previous = state.undoStack.first()
        val remainingUndo = state.undoStack.drop(1)
        val newRedo = listOf(state.inputText) + state.redoStack

        val scriptInfo = RtlDetector.getScriptDetails(previous)
        _uiState.update {
            it.copy(
                inputText = previous,
                selection = TextRange(previous.length),
                undoStack = remainingUndo,
                redoStack = newRedo,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                toast = ToastData("↩️ Reverted to previous step", isError = false, durationMs = 2000L)
            )
        }
    }

    fun redo() {
        val state = _uiState.value
        if (state.redoStack.isEmpty()) return

        val next = state.redoStack.first()
        val remainingRedo = state.redoStack.drop(1)
        val newUndo = listOf(state.inputText) + state.undoStack

        val scriptInfo = RtlDetector.getScriptDetails(next)
        _uiState.update {
            it.copy(
                inputText = next,
                selection = TextRange(next.length),
                undoStack = newUndo,
                redoStack = remainingRedo,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                toast = ToastData("↪️ Redone", isError = false, durationMs = 2000L)
            )
        }
    }

    fun copyToClipboard(context: Context, textToCopy: String? = null) {
        val targetText = textToCopy ?: _uiState.value.inputText
        if (targetText.isBlank()) {
            _uiState.update { it.copy(toast = ToastData("Nothing to copy.", isError = true)) }
            return
        }

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Enhanced Prompt", targetText)
        clipboard.setPrimaryClip(clip)

        _uiState.update {
            it.copy(toast = ToastData("📋 Copied to clipboard — ready to send!", isError = false))
        }
    }

    fun clearInput() {
        val state = _uiState.value
        if (state.inputText.isBlank()) return
        val newUndo = (listOf(state.inputText) + state.undoStack).take(10)
        _uiState.update {
            it.copy(
                inputText = "",
                undoStack = newUndo,
                redoStack = emptyList(),
                isRtlDetected = false,
                scriptLabel = "LTR"
            )
        }
    }

    fun dismissToast() {
        _uiState.update { it.copy(toast = null) }
    }

    fun saveProviderKey(provider: ProviderType, key: String) {
        viewModelScope.launch {
            val current = repository.getConfig(provider.id)
            val updated = current.copy(apiKey = key.trim())
            repository.saveConfig(updated)
            if (_uiState.value.selectedProvider == provider) {
                _uiState.update { it.copy(currentProviderApiKey = key.trim()) }
            }
            _uiState.update {
                it.copy(toast = ToastData("${provider.displayName} API Key securely saved!", isError = false))
            }
        }
    }

    fun loadHistoryItem(item: PromptHistoryEntity) {
        val scriptInfo = RtlDetector.getScriptDetails(item.enhancedText)
        val style = EnhanceStyle.fromId(item.styleId)
        val provider = ProviderType.fromId(item.providerId)
        val group = if (item.versionGroupKey.isNotBlank()) item.versionGroupKey else "hist_${item.id}"
        _currentPromptGroupKey.value = group
        _currentPromptVersionNumber.value = if (item.versionNumber > 0) item.versionNumber + 1 else 3

        viewModelScope.launch {
            try {
                val existing = repository.getVersionsForGroup(group).first()
                if (existing.isEmpty() && item.originalText.isNotBlank()) {
                    repository.savePromptVersion(
                        historyId = item.id,
                        groupKey = group,
                        versionName = "v1 - Original Prompt",
                        versionNumber = 1,
                        originalText = item.originalText,
                        enhancedText = item.originalText,
                        styleId = "original",
                        providerId = "user",
                        changeNotes = "Initial raw prompt"
                    )
                    repository.savePromptVersion(
                        historyId = item.id,
                        groupKey = group,
                        versionName = "v2 - Enhanced (${style.displayName})",
                        versionNumber = 2,
                        originalText = item.originalText,
                        enhancedText = item.enhancedText,
                        styleId = item.styleId,
                        providerId = item.providerId,
                        changeNotes = "Enhanced prompt version"
                    )
                }
            } catch (_: Exception) {}
        }

        _uiState.update {
            it.copy(
                inputText = item.enhancedText,
                selectedStyle = style,
                selectedProvider = provider,
                selectedModelId = item.modelId,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                activeTab = 0,
                toast = ToastData("Loaded prompt from history (v${item.versionNumber.takeIf { v -> v > 0 } ?: 2})", isError = false, durationMs = 2000L)
            )
        }
    }

    fun dismissComparison() {
        _uiState.update { it.copy(showComparisonView = false) }
    }

    fun toggleComparisonView() {
        _uiState.update { it.copy(showComparisonView = !it.showComparisonView) }
    }

    fun setComparisonLayoutMode(mode: ComparisonLayoutMode) {
        _uiState.update { it.copy(comparisonLayoutMode = mode) }
    }

    fun revertToOriginalPrompt() {
        val comparison = _uiState.value.lastComparison ?: return
        val original = comparison.originalPrompt
        val newUndo = (listOf(_uiState.value.inputText) + _uiState.value.undoStack).take(10)
        val scriptInfo = RtlDetector.getScriptDetails(original)
        _uiState.update {
            it.copy(
                inputText = original,
                selection = TextRange(original.length),
                undoStack = newUndo,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                toast = ToastData("↺ Reverted editor to Original Prompt", isError = false)
            )
        }
    }

    fun applyEnhancedPrompt() {
        val comparison = _uiState.value.lastComparison ?: return
        val enhanced = comparison.enhancedPrompt
        val newUndo = (listOf(_uiState.value.inputText) + _uiState.value.undoStack).take(10)
        val scriptInfo = RtlDetector.getScriptDetails(enhanced)
        _uiState.update {
            it.copy(
                inputText = enhanced,
                selection = TextRange(enhanced.length),
                undoStack = newUndo,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                toast = ToastData("✨ Enhanced Prompt active in editor", isError = false)
            )
        }
    }

    fun loadComparisonFromHistory(item: PromptHistoryEntity) {
        val style = EnhanceStyle.fromId(item.styleId)
        val provider = ProviderType.fromId(item.providerId)
        val comparison = PromptComparisonData(
            originalPrompt = item.originalText,
            enhancedPrompt = item.enhancedText,
            style = style,
            provider = provider,
            modelId = item.modelId,
            timestamp = item.timestamp
        )
        val scriptInfo = RtlDetector.getScriptDetails(item.enhancedText)
        _uiState.update {
            it.copy(
                inputText = item.enhancedText,
                selection = TextRange(item.enhancedText.length),
                selectedStyle = style,
                selectedProvider = provider,
                selectedModelId = item.modelId,
                lastComparison = comparison,
                showComparisonView = true,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                activeTab = 0,
                toast = ToastData("Loaded comparison: Original vs Enhanced", isError = false)
            )
        }
    }

    fun loadTemplateIntoStudio(template: PromptTemplate, customValues: Map<String, String>? = null) {
        val rendered = template.render(customValues ?: emptyMap())
        val scriptInfo = RtlDetector.getScriptDetails(rendered)
        _uiState.update { current ->
            val newUndo = (listOf(current.inputText) + current.undoStack).take(10)
            current.copy(
                inputText = rendered,
                selection = TextRange(0, rendered.length),
                undoStack = newUndo,
                redoStack = emptyList(),
                selectedStyle = template.recommendedStyle,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                activeTab = 0,
                isTemplatesDrawerOpen = false,
                toast = ToastData("🚀 Loaded '${template.title}' into Studio!", isError = false)
            )
        }
        saveCurrentPreferences()
    }

    fun toggleHistoryFavorite(item: PromptHistoryEntity) {
        viewModelScope.launch {
            repository.setFavorite(item.id, !item.isFavorite)
        }
    }

    fun deleteHistoryItem(id: Long) {
        viewModelScope.launch {
            repository.deleteHistoryItem(id)
            _selectedHistoryIds.update { it - id }
        }
    }

    fun reapplyHistoryItem(item: PromptHistoryEntity) {
        val style = EnhanceStyle.entries.find { it.id == item.styleId } ?: EnhanceStyle.CONCISE
        val provider = ProviderType.entries.find { it.id == item.providerId } ?: ProviderType.GROQ
        _uiState.update {
            it.copy(
                inputText = item.originalText,
                selectedStyle = style,
                selectedProvider = provider,
                selectedModelId = if (item.modelId.isNotBlank()) item.modelId else provider.defaultModelId,
                activeTab = 0,
                toast = ToastData("🔄 Re-applying enhancement to original input...", isError = false)
            )
        }
        enhancePrompt()
    }

    fun updatePromptMetadata(id: Long, customName: String, category: String, tags: String) {
        viewModelScope.launch {
            repository.updateHistoryMetadata(id, tags, category, customName)
            _uiState.update {
                it.copy(toast = ToastData("🏷️ Prompt categorized and tagged!", isError = false))
            }
        }
    }

    // --- Batch Selection & Batch Export ---

    fun toggleBatchMode() {
        val next = !_isBatchSelectMode.value
        _isBatchSelectMode.value = next
        if (!next) {
            _selectedHistoryIds.value = emptySet()
        }
    }

    fun toggleHistorySelection(id: Long) {
        _selectedHistoryIds.update { current ->
            if (current.contains(id)) current - id else current + id
        }
    }

    fun selectAllHistory(allIds: List<Long>) {
        _selectedHistoryIds.value = allIds.toSet()
    }

    fun clearHistorySelection() {
        _selectedHistoryIds.value = emptySet()
    }

    fun deleteSelectedHistory() {
        val ids = _selectedHistoryIds.value.toList()
        if (ids.isEmpty()) return
        viewModelScope.launch {
            repository.deleteHistoryBatch(ids)
            _selectedHistoryIds.value = emptySet()
            _isBatchSelectMode.value = false
            _uiState.update {
                it.copy(toast = ToastData("🗑️ Deleted ${ids.size} prompts.", isError = false))
            }
        }
    }

    fun exportSelectedHistory(context: Context, format: ExportFormat, allHistory: List<PromptHistoryEntity>) {
        val selectedIds = _selectedHistoryIds.value
        val itemsToExport = if (selectedIds.isEmpty()) allHistory else allHistory.filter { selectedIds.contains(it.id) }
        if (itemsToExport.isEmpty()) {
            _uiState.update { it.copy(toast = ToastData("No prompts selected for export.", isError = true)) }
            return
        }
        PromptExportHelper.shareExport(context, itemsToExport, format)
    }

    // --- Prompt Versioning ---

    fun saveCurrentVersion(versionName: String, notes: String) {
        val currentText = _uiState.value.inputText
        if (currentText.isBlank()) return
        val group = _currentPromptGroupKey.value
        val verNum = _currentPromptVersionNumber.value

        viewModelScope.launch {
            repository.savePromptVersion(
                groupKey = group,
                versionName = versionName.ifBlank { "Version $verNum" },
                versionNumber = verNum,
                originalText = _uiState.value.inputText,
                enhancedText = currentText,
                styleId = _uiState.value.selectedStyle.id,
                providerId = _uiState.value.selectedProvider.id,
                changeNotes = notes
            )
            _currentPromptVersionNumber.value = verNum + 1
            _uiState.update {
                it.copy(toast = ToastData("🔖 Saved version v$verNum ($versionName)!", isError = false))
            }
        }
    }

    fun revertToVersion(version: PromptVersionEntity) {
        val current = _uiState.value.inputText
        val newUndo = (listOf(current) + _uiState.value.undoStack).take(10)
        _uiState.update {
            it.copy(
                inputText = version.enhancedText,
                undoStack = newUndo,
                toast = ToastData("⏪ Reverted to v${version.versionNumber} (${version.versionName})", isError = false)
            )
        }
    }

    // --- Community Prompt Library Operations ---

    fun shareToCommunity(
        title: String,
        promptText: String,
        originalInput: String = "",
        category: String = "General",
        tags: String = "",
        authorName: String = "Anonymous",
        isAnonymous: Boolean = true
    ) {
        viewModelScope.launch {
            repository.sharePromptToCommunity(
                title = title,
                promptText = promptText,
                originalInput = originalInput,
                category = category,
                tags = tags,
                authorName = authorName,
                isAnonymous = isAnonymous
            )
            _uiState.update {
                it.copy(toast = ToastData("🌍 Prompt anonymously published to Community Library!", isError = false))
            }
        }
    }

    fun rateCommunityPrompt(id: String, star: Int) {
        viewModelScope.launch {
            repository.rateCommunityPrompt(id, star)
            _uiState.update {
                it.copy(toast = ToastData("⭐ Rated prompt $star stars!", isError = false))
            }
        }
    }

    fun toggleCommunityUpvote(id: String) {
        viewModelScope.launch {
            repository.toggleCommunityUpvote(id)
        }
    }

    fun addCommunityComment(id: String, author: String, comment: String) {
        viewModelScope.launch {
            repository.addCommentToCommunity(id, author, comment)
            _uiState.update {
                it.copy(toast = ToastData("💬 Comment posted!", isError = false))
            }
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearHistory()
            _uiState.update {
                it.copy(toast = ToastData("Prompt history cleared.", isError = false))
            }
        }
    }

    /**
     * Applies the chosen style to the user's base input and sends it to the Gemini API.
     */
    fun applyChosenStyleAndSendToGemini(style: EnhanceStyle? = null) {
        if (style != null) {
            _uiState.update { it.copy(selectedStyle = style) }
        }
        val currentStyle = style ?: _uiState.value.selectedStyle
        _uiState.update {
            it.copy(
                selectedProvider = ProviderType.GEMINI,
                selectedModelId = ProviderType.GEMINI.defaultModelId,
                selectedStyle = currentStyle
            )
        }
        saveCurrentPreferences()
        enhancePrompt()
    }

    /**
     * Persists a custom user-defined prompt template into the local Room database.
     */
    fun saveUserDefinedTemplate(
        title: String,
        category: TemplateCategory,
        shortDescription: String,
        rolePersona: String,
        templateBody: String,
        recommendedStyle: EnhanceStyle = EnhanceStyle.CONCISE,
        tags: List<String> = emptyList(),
        variables: List<TemplateVariable> = emptyList()
    ) {
        if (title.isBlank() || templateBody.isBlank()) {
            _uiState.update {
                it.copy(toast = ToastData("Template title and prompt body are required.", isError = true))
            }
            return
        }

        val placeholderRegex = "\\[([a-zA-Z0-9_\\s\\-]+)\\]".toRegex()
        val extractedPlaceholders = placeholderRegex.findAll(templateBody)
            .map { it.groupValues[1].trim() }
            .distinct()
            .filter { it.isNotBlank() }
            .map { key ->
                TemplateVariable(
                    key = key,
                    label = key.replace('_', ' ').replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                    defaultValue = "",
                    placeholderHint = "Fill in $key"
                )
            }
            .toList()

        val effectiveVariables = if (variables.isNotEmpty()) {
            variables
        } else if (extractedPlaceholders.isNotEmpty()) {
            extractedPlaceholders
        } else {
            listOf(
                TemplateVariable(
                    key = "custom_input",
                    label = "Custom Input",
                    defaultValue = "",
                    placeholderHint = "Enter custom details"
                )
            )
        }

        val templateId = "user_" + UUID.randomUUID().toString().take(8)
        val newTemplate = PromptTemplate(
            id = templateId,
            title = title.trim(),
            category = category,
            shortDescription = shortDescription.ifBlank { "User custom template for ${category.title}" },
            rolePersona = rolePersona.ifBlank { "Expert Assistant" },
            recommendedStyle = recommendedStyle,
            tags = if (tags.isEmpty()) listOf(category.title, "User Defined") else tags,
            structureSteps = listOf("Context", "Instructions", "Output"),
            variables = effectiveVariables,
            templateBody = templateBody.trim(),
            isUserDefined = true
        )

        viewModelScope.launch {
            repository.savePromptTemplate(newTemplate, isUserDefined = true)
            _uiState.update {
                it.copy(toast = ToastData("💾 Template '${newTemplate.title}' saved to Room database!", isError = false))
            }
        }
    }

    /**
     * Deletes a template from the local Room database.
     */
    fun deleteTemplate(templateId: String) {
        viewModelScope.launch {
            repository.deletePromptTemplate(templateId)
            _uiState.update {
                it.copy(toast = ToastData("🗑️ Template removed from Room database", isError = false))
            }
        }
    }

    // --- Video Prompt Enhancer & Veo 3 Methods ---

    fun onVideoModeChanged(mode: VideoMode) {
        _videoState.update { it.copy(selectedMode = mode, errorMessage = null) }
    }

    fun onVideoAspectRatioChanged(ratio: VideoAspectRatio) {
        _videoState.update { it.copy(aspectRatio = ratio) }
    }

    fun onVideoPromptChanged(text: String) {
        _videoState.update { it.copy(promptText = text) }
    }

    fun onVideoImageSelected(uri: Uri, context: Context) {
        viewModelScope.launch {
            val b64 = videoRepository.convertUriToBase64(context, uri)
            _videoState.update {
                it.copy(
                    selectedImageUri = uri,
                    selectedImageBase64 = b64,
                    errorMessage = null
                )
            }
            showToast("Photo loaded and optimized for Veo 3")
        }
    }

    fun clearVideoImage() {
        _videoState.update { it.copy(selectedImageUri = null, selectedImageBase64 = null) }
    }

    fun onVideoPresetSelected(
        camera: String? = null,
        lighting: String? = null,
        style: String? = null,
        lens: String? = null,
        colorPalette: String? = null,
        pacing: String? = null
    ) {
        _videoState.update { current ->
            current.copy(
                selectedCameraMotion = camera ?: current.selectedCameraMotion,
                selectedLighting = lighting ?: current.selectedLighting,
                selectedStyle = style ?: current.selectedStyle,
                selectedLensOptics = lens ?: current.selectedLensOptics,
                selectedColorPalette = colorPalette ?: current.selectedColorPalette,
                selectedPacing = pacing ?: current.selectedPacing
            )
        }
    }

    fun updateCinematicGapField(
        subject: String? = null,
        action: String? = null,
        environment: String? = null,
        cameraMotion: String? = null,
        lighting: String? = null,
        visualStyle: String? = null,
        lensOptics: String? = null,
        colorGrade: String? = null,
        atmosphereAudio: String? = null,
        pacing: String? = null
    ) {
        _cinematicGapForm.update { current ->
            current.copy(
                subject = subject ?: current.subject,
                action = action ?: current.action,
                environment = environment ?: current.environment,
                cameraMotion = cameraMotion ?: current.cameraMotion,
                lighting = lighting ?: current.lighting,
                visualStyle = visualStyle ?: current.visualStyle,
                lensOptics = lensOptics ?: current.lensOptics,
                colorGrade = colorGrade ?: current.colorGrade,
                atmosphereAudio = atmosphereAudio ?: current.atmosphereAudio,
                pacing = pacing ?: current.pacing
            )
        }
    }

    fun applyDirectorPreset(preset: DirectorScenePresets.PresetScene) {
        _cinematicGapForm.value = preset.form
        val synthesized = preset.form.synthesizePrompt()
        _videoState.update {
            it.copy(
                promptText = synthesized,
                selectedCameraMotion = preset.form.cameraMotion,
                selectedLighting = preset.form.lighting,
                selectedStyle = preset.form.visualStyle,
                selectedLensOptics = preset.form.lensOptics,
                selectedColorPalette = preset.form.colorGrade,
                selectedPacing = preset.form.pacing
            )
        }
        showToast("Applied \"${preset.title}\" cinematic template!")
    }

    fun applyRandomDirectorPreset() {
        val randomPreset = DirectorScenePresets.list.random()
        applyDirectorPreset(randomPreset)
    }

    fun synthesizeGapPromptToVideo() {
        val form = _cinematicGapForm.value
        val synthesized = form.synthesizePrompt()
        _videoState.update {
            it.copy(
                promptText = synthesized,
                selectedCameraMotion = form.cameraMotion,
                selectedLighting = form.lighting,
                selectedStyle = form.visualStyle,
                selectedLensOptics = form.lensOptics,
                selectedColorPalette = form.colorGrade,
                selectedPacing = form.pacing
            )
        }
        showToast("Synthesized Director Prompt from your gap selections!")
    }

    fun resetCinematicGapForm() {
        _cinematicGapForm.value = CinematicGapForm()
        showToast("Reset Director Gap form")
    }

    fun enhanceVideoPrompt() {
        val current = _videoState.value
        if (current.promptText.isBlank()) return

        _videoState.update { it.copy(isEnhancing = true) }
        viewModelScope.launch {
            val geminiConfig = repository.getConfig(ProviderType.GEMINI.id)
            val enhanced = videoRepository.enhanceVideoPrompt(
                rawPrompt = current.promptText,
                isImageAnimation = current.selectedMode == VideoMode.IMAGE_TO_VIDEO,
                cameraMotion = current.selectedCameraMotion,
                lighting = current.selectedLighting,
                visualStyle = current.selectedStyle,
                apiKey = geminiConfig.apiKey,
                lensOptics = current.selectedLensOptics,
                colorPalette = current.selectedColorPalette,
                pacing = current.selectedPacing
            )
            _videoState.update {
                it.copy(
                    isEnhancing = false,
                    enhancedPromptText = enhanced,
                    promptText = enhanced
                )
            }
            showToast("Video prompt enhanced with cinematic specifications!")
        }
    }

    fun generateVeoVideo(context: Context) {
        val current = _videoState.value
        val prompt = if (current.enhancedPromptText.isNotBlank()) current.enhancedPromptText else current.promptText
        if (prompt.isBlank()) {
            showToast("Please enter a video prompt", isError = true)
            return
        }
        if (current.selectedMode == VideoMode.IMAGE_TO_VIDEO && current.selectedImageUri == null) {
            showToast("Please select a photo to animate", isError = true)
            return
        }

        _videoState.update {
            it.copy(
                isGenerating = true,
                progressStep = "Initializing Veo 3 generator...",
                errorMessage = null
            )
        }

        viewModelScope.launch {
            val geminiConfig = repository.getConfig(ProviderType.GEMINI.id)
            val result = videoRepository.generateVeoVideo(
                prompt = prompt,
                imageBase64 = if (current.selectedMode == VideoMode.IMAGE_TO_VIDEO) current.selectedImageBase64 else null,
                aspectRatio = current.aspectRatio,
                apiKey = geminiConfig.apiKey,
                onProgress = { step ->
                    _videoState.update { it.copy(progressStep = step) }
                }
            )

            when (result) {
                is VideoGenerationResult.Success -> {
                    _videoState.update {
                        it.copy(
                            isGenerating = false,
                            progressStep = "",
                            generatedVideoUrl = result.videoUrl,
                            isSimulated = result.isSimulated
                        )
                    }
                    // Save to history
                    repository.saveHistoryEntry(
                        original = current.promptText,
                        enhanced = "[Veo 3 ${current.aspectRatio.apiValue}] $prompt",
                        styleId = "veo-video",
                        providerId = ProviderType.GEMINI.id,
                        modelId = VideoEnhancerRepository.VEO_MODEL_ID
                    )
                    showToast(
                        if (result.isSimulated) "Veo 3 simulation preview rendered!"
                        else "Veo 3 video generated successfully!"
                    )
                }
                is VideoGenerationResult.Error -> {
                    _videoState.update {
                        it.copy(
                            isGenerating = false,
                            progressStep = "",
                            errorMessage = result.message
                        )
                    }
                    showToast(result.message, isError = true)
                }
            }
        }
    }

    fun showToast(message: String, isError: Boolean = false) {
        _uiState.update { it.copy(toast = ToastData(message, isError = isError)) }
    }

    fun clearVideoResult() {
        _videoState.update { it.copy(generatedVideoUrl = null, progressStep = "", errorMessage = null) }
    }

    // ==========================================
    // --- YouTube Shorts Content Creator Hub ---
    // ==========================================

    fun updateShortsForm(newForm: YouTubeShortsForm) {
        _shortsState.update { it.copy(form = newForm) }
    }

    fun updateShortsTopic(topic: String) {
        _shortsState.update { it.copy(form = it.form.copy(topicInput = topic)) }
    }

    fun updateShortsContentType(type: ShortsContentType) {
        _shortsState.update { current ->
            val updatedForm = current.form.copy(
                contentType = type,
                topicInput = if (current.form.topicInput.isBlank()) "" else current.form.topicInput
            )
            current.copy(form = updatedForm)
        }
    }

    fun updateShortsPrimaryShotType(shot: ShortsShotType) {
        _shortsState.update { current ->
            val newSecondary = current.form.secondaryShotTypes - shot
            current.copy(form = current.form.copy(primaryShotType = shot, secondaryShotTypes = newSecondary))
        }
    }

    fun toggleShortsSecondaryShotType(shot: ShortsShotType) {
        _shortsState.update { current ->
            val currentSecondary = current.form.secondaryShotTypes
            val updated = if (currentSecondary.contains(shot)) {
                currentSecondary - shot
            } else {
                if (currentSecondary.size >= 3) {
                    (currentSecondary.drop(1) + shot).toSet()
                } else {
                    currentSecondary + shot
                }
            }
            current.copy(form = current.form.copy(secondaryShotTypes = updated))
        }
    }

    fun updateShortsHookStrategy(hook: ShortsHookStrategy) {
        _shortsState.update { it.copy(form = it.form.copy(hookStrategy = hook)) }
    }

    fun updateShortsDuration(duration: ShortsDuration) {
        _shortsState.update { it.copy(form = it.form.copy(duration = duration)) }
    }

    fun updateShortsPacing(pacing: ShortsPacingAudio) {
        _shortsState.update { it.copy(form = it.form.copy(pacingAudio = pacing)) }
    }

    fun updateShortsCta(cta: ShortsCallToAction) {
        _shortsState.update { it.copy(form = it.form.copy(callToAction = cta)) }
    }

    fun updateShortsTargetAudience(audience: String) {
        _shortsState.update { it.copy(form = it.form.copy(targetAudience = audience)) }
    }

    fun updateShortsCustomNotes(notes: String) {
        _shortsState.update { it.copy(form = it.form.copy(customNotes = notes)) }
    }

    fun updateShortsOutputMode(mode: ShortsOutputMode) {
        _shortsState.update { it.copy(form = it.form.copy(outputMode = mode)) }
    }

    fun setShortsResultTab(tabIndex: Int) {
        _shortsState.update { it.copy(activeResultTab = tabIndex) }
    }

    fun generateShortsContent() {
        val form = _shortsState.value.form
        _shortsState.update { it.copy(isGenerating = true) }

        viewModelScope.launch {
            try {
                // Generate comprehensive deterministic result with domain-tuned heuristics
                val result = YouTubeShortsGenerator.generateResult(form)
                _shortsState.update {
                    it.copy(
                        isGenerating = false,
                        generatedResult = result
                    )
                }
                showToast("⚡ Generated viral YouTube Shorts script & storyboard!", isError = false)
            } catch (e: Exception) {
                _shortsState.update { it.copy(isGenerating = false) }
                showToast("Failed to generate Short: ${e.localizedMessage}", isError = true)
            }
        }
    }

    fun resetShortsForm() {
        _shortsState.update {
            YouTubeShortsState()
        }
        showToast("🔄 Reset Shorts form to clean defaults", isError = false)
    }

    fun loadShortsPreset(preset: ShortsPreset) {
        loadShortsPreset(
            topic = preset.topic,
            contentType = preset.contentType,
            primaryShot = preset.primaryShot,
            hook = preset.hook,
            duration = preset.duration,
            secondaryShots = preset.secondaryShots,
            pacingAudio = preset.pacingAudio,
            callToAction = preset.callToAction,
            targetAudience = preset.targetAudience
        )
    }

    fun loadShortsPreset(
        topic: String,
        contentType: ShortsContentType,
        primaryShot: ShortsShotType,
        hook: ShortsHookStrategy,
        duration: ShortsDuration,
        secondaryShots: Set<ShortsShotType> = setOf(ShortsShotType.FAST_BROLL, ShortsShotType.JUMP_CUT_ZOOMS),
        pacingAudio: ShortsPacingAudio = ShortsPacingAudio.HIGH_ENERGY_PHONK,
        callToAction: ShortsCallToAction = ShortsCallToAction.COMMENT_DEBATE,
        targetAudience: String = "Shorts viewers looking for quick actionable value"
    ) {
        _shortsState.update { current ->
            current.copy(
                form = current.form.copy(
                    topicInput = topic,
                    contentType = contentType,
                    primaryShotType = primaryShot,
                    secondaryShotTypes = secondaryShots,
                    hookStrategy = hook,
                    duration = duration,
                    pacingAudio = pacingAudio,
                    callToAction = callToAction,
                    targetAudience = targetAudience
                )
            )
        }
        generateShortsContent()
    }

    fun sendShortsScriptToStudio(script: String) {
        val scriptInfo = RtlDetector.getScriptDetails(script)
        _uiState.update { current ->
            val newUndo = (listOf(current.inputText) + current.undoStack).take(10)
            current.copy(
                inputText = script,
                selection = TextRange(0, script.length),
                undoStack = newUndo,
                redoStack = emptyList(),
                selectedStyle = EnhanceStyle.WRITING,
                isRtlDetected = scriptInfo.isRtl,
                scriptLabel = scriptInfo.label,
                activeTab = 0,
                toast = ToastData("🚀 Loaded YouTube Shorts script into Studio!", isError = false)
            )
        }
    }

    fun sendShortsPromptToVideoStudio(aiVideoPrompt: String) {
        _videoState.update { current ->
            current.copy(
                promptText = aiVideoPrompt,
                aspectRatio = VideoAspectRatio.RATIO_9_16,
                selectedCameraMotion = _shortsState.value.form.primaryShotType.displayName
            )
        }
        _uiState.update { it.copy(activeTab = 3) }
        showToast("🎥 Sent 9:16 vertical prompt to Video AI Studio!", isError = false)
    }

    fun copyShortsText(context: Context, text: String, label: String = "YouTube Shorts Script") {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        showToast("📋 Copied $label to clipboard!", isError = false)
    }

    // --- Shorts Script File Upload & Analysis ---

    fun loadScriptFromFile(context: Context, uri: Uri) {
        viewModelScope.launch {
            _shortsState.update { it.copy(isAnalyzingScript = true) }
            try {
                var fileName = "script.txt"
                var fileSize = 0L

                context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                    val nameIndex = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                    val sizeIndex = cursor.getColumnIndex(android.provider.OpenableColumns.SIZE)
                    if (cursor.moveToFirst()) {
                        if (nameIndex != -1) fileName = cursor.getString(nameIndex) ?: "script.txt"
                        if (sizeIndex != -1) fileSize = cursor.getLong(sizeIndex)
                    }
                }

                val text = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                if (text.isBlank()) {
                    showToast("Uploaded script file is empty.", isError = true)
                    _shortsState.update { it.copy(isAnalyzingScript = false) }
                    return@launch
                }

                val analysis = YouTubeShortsGenerator.analyzeUploadedScript(
                    fileName = fileName,
                    fileSizeBytes = if (fileSize > 0) fileSize else text.toByteArray().size.toLong(),
                    text = text
                )

                _shortsState.update {
                    it.copy(
                        isAnalyzingScript = false,
                        uploadedScriptAnalysis = analysis,
                        form = it.form.copy(
                            topicInput = text.take(120),
                            contentType = analysis.detectedNiche
                        )
                    )
                }
                showToast("📄 Script analyzed: ${analysis.wordCount} words, ${analysis.viralHookScore}% hook score!", isError = false)
            } catch (e: Exception) {
                _shortsState.update { it.copy(isAnalyzingScript = false) }
                showToast("Failed to read script: ${e.localizedMessage}", isError = true)
            }
        }
    }

    fun clearUploadedScript() {
        _shortsState.update { it.copy(uploadedScriptAnalysis = null) }
    }

    fun applyUploadedScriptToShorts() {
        val analysis = _shortsState.value.uploadedScriptAnalysis ?: return
        _shortsState.update {
            it.copy(
                form = it.form.copy(
                    topicInput = analysis.rawText.take(150),
                    contentType = analysis.detectedNiche,
                    customNotes = "Based on script file: ${analysis.fileName}. ${analysis.hookFeedback}"
                )
            )
        }
        generateShortsContent()
        showToast("⚡ Built full Shorts Storyboard from uploaded script!", isError = false)
    }

    // --- Split-Screen Simultaneous Model & Style Comparison ---

    fun openSplitScreen(initialPrompt: String? = null) {
        val prompt = initialPrompt ?: _uiState.value.inputText.ifBlank {
            "Explain quantum computing principles with high clarity and compelling examples."
        }
        _splitScreenState.update {
            it.copy(
                isOpen = true,
                basePrompt = prompt
            )
        }
    }

    fun closeSplitScreen() {
        _splitScreenState.update { it.copy(isOpen = false) }
    }

    fun updateSplitScreenPrompt(prompt: String) {
        _splitScreenState.update { it.copy(basePrompt = prompt) }
    }

    fun updateSplitConfigA(transform: (SplitModelConfig) -> SplitModelConfig) {
        _splitScreenState.update { it.copy(configA = transform(it.configA)) }
    }

    fun updateSplitConfigB(transform: (SplitModelConfig) -> SplitModelConfig) {
        _splitScreenState.update { it.copy(configB = transform(it.configB)) }
    }

    fun runSplitScreenComparison() {
        val prompt = _splitScreenState.value.basePrompt.trim()
        if (prompt.isBlank()) {
            showToast("Please enter a base prompt to compare.", isError = true)
            return
        }

        viewModelScope.launch {
            _splitScreenState.update { it.copy(isRunningComparison = true, errorMessage = null) }
            val configA = _splitScreenState.value.configA
            val configB = _splitScreenState.value.configB

            val deferredA = async(Dispatchers.IO) {
                val startTime = System.currentTimeMillis()
                val providerConf = repository.getConfig(configA.provider.id)
                val apiKey = repository.getEffectiveApiKey(configA.provider, providerConf.apiKey)
                val result = repository.enhancePrompt(
                    rawText = prompt,
                    style = configA.style,
                    provider = configA.provider,
                    modelId = configA.modelId,
                    customInstructions = configA.customInstructions,
                    customTemperature = configA.temperature
                )
                val elapsed = System.currentTimeMillis() - startTime
                when (result) {
                    is EnhanceResult.Success -> {
                        val text = result.enhancedText
                        val words = text.split(Regex("\\s+")).filter { it.isNotBlank() }.size
                        SplitComparisonOutcome(
                            config = configA,
                            enhancedText = text,
                            wordCount = words,
                            characterCount = text.length,
                            estimatedTokens = (words * 1.35).toInt(),
                            toneScore = configA.style.displayName,
                            readingTimeSeconds = (words * 60 / 200).coerceAtLeast(1),
                            executionDurationMs = elapsed,
                            isFallback = result.isOfflineFallback
                        )
                    }
                    is EnhanceResult.Error -> {
                        SplitComparisonOutcome(
                            config = configA,
                            enhancedText = "Error: ${result.message}",
                            wordCount = 0,
                            characterCount = 0,
                            estimatedTokens = 0,
                            toneScore = "Failed",
                            readingTimeSeconds = 0,
                            executionDurationMs = elapsed,
                            isFallback = true
                        )
                    }
                }
            }

            val deferredB = async(Dispatchers.IO) {
                val startTime = System.currentTimeMillis()
                val providerConf = repository.getConfig(configB.provider.id)
                val apiKey = repository.getEffectiveApiKey(configB.provider, providerConf.apiKey)
                val result = repository.enhancePrompt(
                    rawText = prompt,
                    style = configB.style,
                    provider = configB.provider,
                    modelId = configB.modelId,
                    customInstructions = configB.customInstructions,
                    customTemperature = configB.temperature
                )
                val elapsed = System.currentTimeMillis() - startTime
                when (result) {
                    is EnhanceResult.Success -> {
                        val text = result.enhancedText
                        val words = text.split(Regex("\\s+")).filter { it.isNotBlank() }.size
                        SplitComparisonOutcome(
                            config = configB,
                            enhancedText = text,
                            wordCount = words,
                            characterCount = text.length,
                            estimatedTokens = (words * 1.35).toInt(),
                            toneScore = configB.style.displayName,
                            readingTimeSeconds = (words * 60 / 200).coerceAtLeast(1),
                            executionDurationMs = elapsed,
                            isFallback = result.isOfflineFallback
                        )
                    }
                    is EnhanceResult.Error -> {
                        SplitComparisonOutcome(
                            config = configB,
                            enhancedText = "Error: ${result.message}",
                            wordCount = 0,
                            characterCount = 0,
                            estimatedTokens = 0,
                            toneScore = "Failed",
                            readingTimeSeconds = 0,
                            executionDurationMs = elapsed,
                            isFallback = true
                        )
                    }
                }
            }

            val outcomeA = deferredA.await()
            val outcomeB = deferredB.await()

            _splitScreenState.update {
                it.copy(
                    outcomeA = outcomeA,
                    outcomeB = outcomeB,
                    isRunningComparison = false
                )
            }
            showToast("⚡ Dual comparison complete: ${outcomeA.executionDurationMs}ms vs ${outcomeB.executionDurationMs}ms!", isError = false)
        }
    }

    fun applySplitOutcomeToStudio(text: String) {
        onInputTextChanged(text, TextRange(0, text.length))
        closeSplitScreen()
        setActiveTab(0)
        showToast("✨ Applied selected comparison output to Studio!", isError = false)
    }

    // --- Music Maker (Beats to Lyrics, Lyria 3 & Synthesizer) ---

    fun updateMusicForm(transform: (MusicMakerForm) -> MusicMakerForm) {
        _musicState.update { it.copy(form = transform(it.form)) }
    }

    fun toggleFillInBlanks(visible: Boolean? = null) {
        _musicState.update { state ->
            val newVis = visible ?: !state.form.isFillInBlanksVisible
            state.copy(form = state.form.copy(isFillInBlanksVisible = newVis))
        }
    }

    fun updateFillInBlanks(transform: (SongFillInBlanks) -> SongFillInBlanks) {
        _musicState.update { state ->
            state.copy(form = state.form.copy(fillInBlanks = transform(state.form.fillInBlanks)))
        }
    }

    fun randomizeFillInBlanks() {
        val randomTopics = listOf(
            "escaping the suffocating 9-to-5 grind to chase my creative music dream",
            "a late night highway drive across the bridge under dense fog and headlights",
            "rebuilding self-worth and inner power after a difficult heartbreak",
            "winning against all odds after being counted out and underestimated",
            "a nostalgic memory of childhood summers at grandmother's porch",
            "dancing under the warm summer rain outside an underground venue",
            "a rogue hacker fighting for freedom in a neon-drenched metropolis",
            "the bittersweet beauty of saying goodbye to start a fresh chapter",
            "an unexpected romance blossoming on a delayed late-night train",
            "overcoming mental burnout and feeling the spark of life return"
        )
        val randomPerspectives = listOf(
            "a restless dreamer with a notebook full of unwritten anthems",
            "a weary highway wanderer driving straight towards the rising sun",
            "an underdog fighter who refused to stay down on the mat",
            "a resilient soul learning to find peace within themselves first",
            "an indie busker singing heart-out under buzzing subway streetlights",
            "a passionate rebel refusing to follow tired societal rules",
            "an astronaut gazing back at Earth thinking of the ones left behind"
        )
        val randomSettings = listOf(
            "an empty rain-slicked highway at 3 AM with distant neon signs",
            "a crowded rooftop party overlooking a glittering skyline",
            "a golden sun-drenched coastal highway with ocean breeze",
            "a cozy vintage record store surrounded by dusty vinyl crates",
            "a dark underground basement club with bass shaking the floor",
            "a quiet campfire in the desert under millions of starry constellations"
        )
        val randomTurningPoints = listOf(
            "I realized I never needed anyone's permission to shine brightly",
            "the phone rang and I let it ring, finally choosing my own peace",
            "the bassline dropped and washed away all the doubt in my chest",
            "the first ray of sunlight hit the road and everything became crystal clear",
            "I tore up the old roadmap and decided to write my own destiny",
            "I forgave the past because holding onto it was only holding me back"
        )
        val randomChorusHooks = listOf(
            "We were born to break through every ceiling into light",
            "Windows rolled down, chasing sparks in the cold midnight",
            "You took the spark, but you can't extinguish the fire",
            "No more quiet apologies — hear our voices rising higher",
            "Step into the groove and let the heavy rhythm make you whole",
            "Turn the pain to gold, we are finally in full control"
        )
        val randomStyles = listOf(
            "Poetic & Emotional Storytelling",
            "Catchy Pop Earworm Chorus",
            "Punchy Rhythmic Trap Cadence",
            "Soulful R&B & Smooth Falsetto",
            "Anthemic Stadium Gang Chant",
            "Nostalgic Indie Dream Pop"
        )

        _musicState.update { state ->
            val randomBlanks = SongFillInBlanks(
                topic = randomTopics.random(),
                perspective = randomPerspectives.random(),
                setting = randomSettings.random(),
                turningPoint = randomTurningPoints.random(),
                chorusHookLine = randomChorusHooks.random(),
                lyricStyle = randomStyles.random()
            )
            state.copy(form = state.form.copy(fillInBlanks = randomBlanks, isFillInBlanksVisible = true))
        }
        showToast("🎲 Filled blanks with fresh inspiration!", isError = false)
    }

    fun clearFillInBlanks() {
        _musicState.update { state ->
            state.copy(form = state.form.copy(fillInBlanks = SongFillInBlanks()))
        }
        showToast("Cleared blanks", isError = false)
    }

    fun applyFillInBlanksToSong(autoGenerate: Boolean = false) {
        val form = _musicState.value.form
        val blanks = form.fillInBlanks
        val compiledPrompt = blanks.compileToSongPrompt().ifBlank {
            "A powerful melodic song about ${blanks.topic.ifBlank { "freedom and personal breakthrough" }}"
        }
        val starterLyrics = blanks.generateStarterLyrics(form.trackType)

        _musicState.update { state ->
            state.copy(
                form = state.form.copy(
                    promptIdea = compiledPrompt,
                    customLyricsInput = starterLyrics,
                    bpm = blanks.bpm,
                    keySignature = blanks.scale,
                    generateLyricsAutomatically = false // Uses the generated lyrics from the blanks
                )
            )
        }
        showToast("✨ Applied blanks to Song Concept & Lyrics! ($blanks.bpm BPM, ${blanks.scale})", isError = false)

        if (autoGenerate) {
            generateMusicTrack()
        }
    }

    fun applyHelpMeCreatePreset(
        mood: String,
        topic: String,
        bpm: Int,
        scale: String
    ) {
        _musicState.update { state ->
            val updatedBlanks = state.form.fillInBlanks.copy(
                moodPreset = mood,
                topicPreset = topic,
                bpm = bpm,
                scale = scale,
                topic = if (state.form.fillInBlanks.topic.isBlank()) topic else state.form.fillInBlanks.topic
            )
            val compiled = updatedBlanks.compileToSongPrompt()
            state.copy(
                form = state.form.copy(
                    fillInBlanks = updatedBlanks,
                    promptIdea = compiled,
                    bpm = bpm,
                    keySignature = scale,
                    isFillInBlanksVisible = true
                )
            )
        }
        showToast("🎵 Set preset: CREATE A $mood SONG ABOUT $topic ($bpm BPM, $scale)", isError = false)
    }

    fun addSongStructureSection(sectionType: String = "Bridge", content: String = "", energy: Int = 3) {
        _musicState.update { state ->
            val newSection = SongStructureSection(
                sectionType = sectionType,
                content = content.ifBlank { "Dynamic $sectionType section with evolving rhythm and harmonic progression..." },
                energyLevel = energy
            )
            val updatedSections = state.form.songSections + newSection
            state.copy(form = state.form.copy(songSections = updatedSections))
        }
        showToast("➕ Added '$sectionType' section to song!", isError = false)
    }

    fun removeSongStructureSection(sectionId: String) {
        _musicState.update { state ->
            val updatedSections = state.form.songSections.filterNot { it.id == sectionId }
            state.copy(form = state.form.copy(songSections = updatedSections))
        }
        showToast("Removed song section", isError = false)
    }

    fun updateSongStructureSection(
        sectionId: String,
        sectionType: String? = null,
        content: String? = null,
        energyLevel: Int? = null
    ) {
        _musicState.update { state ->
            val updatedSections = state.form.songSections.map { sec ->
                if (sec.id == sectionId) {
                    sec.copy(
                        sectionType = sectionType ?: sec.sectionType,
                        content = content ?: sec.content,
                        energyLevel = energyLevel ?: sec.energyLevel
                    )
                } else {
                    sec
                }
            }
            state.copy(form = state.form.copy(songSections = updatedSections))
        }
    }

    fun compileSectionsToCustomLyrics() {
        val form = _musicState.value.form
        val sections = form.songSections
        if (sections.isEmpty()) return

        val compiled = sections.joinToString("\n\n") { sec ->
            "[${sec.sectionType} - Energy ${sec.energyLevel}/5]\n${sec.content}"
        }
        _musicState.update { state ->
            state.copy(
                form = state.form.copy(
                    customLyricsInput = compiled,
                    generateLyricsAutomatically = false
                )
            )
        }
        showToast("🎼 Compiled ${sections.size} song sections into lyrics input!", isError = false)
    }

    fun generateMusicTrack() {
        viewModelScope.launch {
            _musicState.update { it.copy(isGenerating = true) }
            val form = _musicState.value.form
            val providerConf = repository.getConfig("gemini")
            val apiKey = repository.getEffectiveApiKey(ProviderType.GEMINI, providerConf.apiKey)

            when (val result = musicRepository.generateMusicTrack(form, apiKey)) {
                is MusicGenerationState.Success -> {
                    _musicState.update {
                        it.copy(
                            isGenerating = false,
                            generatedTrack = result.track
                        )
                    }
                    showToast("🎶 Generated track with ${result.track.modelUsed}!", isError = false)
                }
                is MusicGenerationState.Error -> {
                    _musicState.update { it.copy(isGenerating = false) }
                    showToast(result.message, isError = true)
                }
            }
        }
    }

    fun playSynthesizerBeat() {
        val track = _musicState.value.generatedTrack
        val bpm = track?.bpm ?: _musicState.value.form.bpm
        viewModelScope.launch {
            _musicState.update { it.copy(isSynthesizerPlaying = true) }
            beatSynthesizer.playPreviewBeat(
                bpm = bpm,
                durationSeconds = if (_musicState.value.form.trackType == MusicGenerationType.SHORT_CLIP) 12 else 20,
                onProgress = { progress ->
                    _musicState.update { it.copy(synthesizerProgress = progress) }
                },
                onComplete = {
                    _musicState.update { it.copy(isSynthesizerPlaying = false, synthesizerProgress = 0f) }
                }
            )
        }
    }

    fun stopSynthesizerBeat() {
        beatSynthesizer.stop()
        _musicState.update { it.copy(isSynthesizerPlaying = false, synthesizerProgress = 0f) }
    }

    // =========================================================================
    // BATCH PROCESSING ENGINE
    // =========================================================================

    private var batchJob: kotlinx.coroutines.Job? = null

    fun openBatchProcessing() {
        _batchProcessState.update { it.copy(isOpen = true) }
    }

    fun closeBatchProcessing() {
        cancelBatchProcessing()
        _batchProcessState.update { it.copy(isOpen = false) }
    }

    fun updateBatchRawInput(text: String) {
        _batchProcessState.update { it.copy(rawInputText = text) }
    }

    fun setBatchDelimiter(delimiter: String) {
        _batchProcessState.update { it.copy(delimiterType = delimiter) }
    }

    fun setBatchModeType(mode: BatchProcessingModeType) {
        _batchProcessState.update { it.copy(modeType = mode) }
    }

    fun setBatchEnhanceStyle(style: EnhanceStyle) {
        _batchProcessState.update { it.copy(selectedEnhanceStyle = style) }
    }

    fun setBatchTemplateId(templateId: String?) {
        _batchProcessState.update { it.copy(selectedTemplateId = templateId) }
    }

    fun parseRawInputIntoBatchItems() {
        val state = _batchProcessState.value
        val text = state.rawInputText.trim()
        if (text.isBlank()) return

        val parsedPrompts = when (state.delimiterType) {
            "numbered" -> {
                text.split(Regex("(?m)^\\s*\\d+[.)]\\s*")).map { it.trim() }.filter { it.isNotBlank() }
            }
            "double_newlines" -> {
                text.split(Regex("\\n\\s*\\n")).map { it.trim() }.filter { it.isNotBlank() }
            }
            else -> {
                text.lines().map { it.trim() }.filter { it.isNotBlank() }
            }
        }

        val newItems = parsedPrompts.map {
            BatchPromptItem(rawPrompt = it)
        }

        _batchProcessState.update {
            it.copy(
                items = it.items + newItems,
                rawInputText = "",
                totalCount = it.items.size + newItems.size
            )
        }
    }

    fun importBatchRawPrompts(prompts: List<String>) {
        val newItems = prompts.filter { it.isNotBlank() }.map {
            BatchPromptItem(rawPrompt = it.trim())
        }
        _batchProcessState.update {
            it.copy(
                items = it.items + newItems,
                totalCount = it.items.size + newItems.size
            )
        }
    }

    fun addSingleBatchItem(rawPrompt: String) {
        if (rawPrompt.isBlank()) return
        val item = BatchPromptItem(rawPrompt = rawPrompt.trim())
        _batchProcessState.update {
            it.copy(
                items = it.items + item,
                totalCount = it.items.size + 1
            )
        }
    }

    fun removeBatchItem(id: String) {
        _batchProcessState.update { state ->
            val updated = state.items.filterNot { it.id == id }
            state.copy(
                items = updated,
                totalCount = updated.size,
                completedCount = updated.count { it.status == BatchItemStatus.COMPLETED }
            )
        }
    }

    fun clearBatchItems() {
        cancelBatchProcessing()
        _batchProcessState.update {
            it.copy(
                items = emptyList(),
                totalCount = 0,
                completedCount = 0,
                currentProcessingIndex = -1,
                isProcessing = false
            )
        }
    }

    fun startBatchProcessing() {
        val state = _batchProcessState.value
        if (state.items.isEmpty() || state.isProcessing) return

        batchJob?.cancel()
        _batchProcessState.update {
            it.copy(
                isProcessing = true,
                completedCount = 0,
                currentProcessingIndex = 0,
                items = it.items.map { item ->
                    if (item.status != BatchItemStatus.COMPLETED) item.copy(status = BatchItemStatus.PENDING, errorMessage = null)
                    else item
                }
            )
        }

        batchJob = viewModelScope.launch {
            val provider = _uiState.value.selectedProvider
            val modelId = _uiState.value.selectedModelId
            val count = _batchProcessState.value.items.size

            for (index in 0 until count) {
                if (!isActive) break

                val item = _batchProcessState.value.items.getOrNull(index) ?: continue
                if (item.status == BatchItemStatus.COMPLETED) continue

                _batchProcessState.update {
                    it.copy(
                        currentProcessingIndex = index,
                        items = it.items.mapIndexed { i, itm ->
                            if (i == index) itm.copy(status = BatchItemStatus.PROCESSING) else itm
                        }
                    )
                }

                val startTime = System.currentTimeMillis()
                val batchState = _batchProcessState.value

                var styleName = batchState.selectedEnhanceStyle.displayName
                var rawTextToEnhance = item.rawPrompt

                // If template mode is chosen, apply the template
                if (batchState.modeType == BatchProcessingModeType.TEMPLATE && batchState.selectedTemplateId != null) {
                    val template = TemplateCatalog.allTemplates.find { it.id == batchState.selectedTemplateId }
                    if (template != null) {
                        styleName = template.title
                        val varMap = mutableMapOf<String, String>()
                        if (template.variables.isNotEmpty()) {
                            varMap[template.variables.first().key] = rawTextToEnhance
                        }
                        rawTextToEnhance = template.render(varMap)
                    }
                }

                try {
                    val result = repository.enhancePrompt(
                        rawText = rawTextToEnhance,
                        style = batchState.selectedEnhanceStyle,
                        provider = provider,
                        modelId = modelId,
                        customInstructions = "Batch processing mode. Polish and elevate the input into a masterwork prompt.",
                        customPromptTuning = null,
                        customTemperature = null,
                        customStyleName = styleName
                    )

                    val elapsed = System.currentTimeMillis() - startTime

                    when (result) {
                        is EnhanceResult.Success -> {
                            val enhanced = result.enhancedText
                            _batchProcessState.update { s ->
                                val updatedItems = s.items.mapIndexed { i, itm ->
                                    if (i == index) {
                                        itm.copy(
                                            enhancedPrompt = enhanced,
                                            status = BatchItemStatus.COMPLETED,
                                            durationMs = elapsed,
                                            styleUsed = styleName
                                        )
                                    } else itm
                                }
                                s.copy(
                                    items = updatedItems,
                                    completedCount = updatedItems.count { it.status == BatchItemStatus.COMPLETED }
                                )
                            }

                            // Save to Room history
                            repository.saveHistoryEntry(
                                original = item.rawPrompt,
                                enhanced = enhanced,
                                styleId = styleName,
                                providerId = provider.id,
                                modelId = modelId,
                                tags = "batch-mode"
                            )
                        }
                        is EnhanceResult.Error -> {
                            _batchProcessState.update { s ->
                                s.copy(
                                    items = s.items.mapIndexed { i, itm ->
                                        if (i == index) {
                                            itm.copy(
                                                status = BatchItemStatus.FAILED,
                                                errorMessage = result.message,
                                                durationMs = elapsed,
                                                styleUsed = styleName
                                            )
                                        } else itm
                                    }
                                )
                            }
                        }
                    }
                } catch (e: Exception) {
                    val elapsed = System.currentTimeMillis() - startTime
                    _batchProcessState.update { s ->
                        s.copy(
                            items = s.items.mapIndexed { i, itm ->
                                if (i == index) {
                                    itm.copy(
                                        status = BatchItemStatus.FAILED,
                                        errorMessage = e.localizedMessage ?: "Unknown error",
                                        durationMs = elapsed,
                                        styleUsed = styleName
                                    )
                                } else itm
                            }
                        )
                    }
                }
            }

            _batchProcessState.update {
                it.copy(
                    isProcessing = false,
                    currentProcessingIndex = -1
                )
            }
        }
    }

    fun cancelBatchProcessing() {
        batchJob?.cancel()
        batchJob = null
        _batchProcessState.update {
            it.copy(
                isProcessing = false,
                currentProcessingIndex = -1,
                items = it.items.map { item ->
                    if (item.status == BatchItemStatus.PROCESSING) item.copy(status = BatchItemStatus.PENDING)
                    else item
                }
            )
        }
    }

    fun copyAllBatchEnhanced(context: Context) {
        val completed = _batchProcessState.value.items.filter { it.status == BatchItemStatus.COMPLETED && it.enhancedPrompt.isNotBlank() }
        if (completed.isEmpty()) return

        val text = completed.mapIndexed { index, item ->
            "--- Prompt #${index + 1} (${item.styleUsed}) ---\n${item.enhancedPrompt}\n"
        }.joinToString("\n")

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Batch Enhanced Prompts", text))

        _uiState.update {
            it.copy(toast = ToastData("Copied ${completed.size} enhanced prompts to clipboard!"))
        }
    }

    fun exportBatchResults(context: Context, format: ExportFormat) {
        val items = _batchProcessState.value.items
        if (items.isEmpty()) return
        PromptExportHelper.shareBatchExport(context, items, format)
    }

    fun saveAllBatchToHistory() {
        val completed = _batchProcessState.value.items.filter { it.status == BatchItemStatus.COMPLETED && it.enhancedPrompt.isNotBlank() }
        if (completed.isEmpty()) return

        viewModelScope.launch {
            val provider = _uiState.value.selectedProvider
            val modelId = _uiState.value.selectedModelId
            completed.forEach { item ->
                repository.saveHistoryEntry(
                    original = item.rawPrompt,
                    enhanced = item.enhancedPrompt,
                    styleId = item.styleUsed.ifBlank { "Batch" },
                    providerId = provider.id,
                    modelId = modelId,
                    tags = "batch-export"
                )
            }
            _uiState.update {
                it.copy(toast = ToastData("Saved ${completed.size} prompts to history!"))
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        beatSynthesizer.stop()
    }

    private fun saveCurrentPreferences() {
        val state = _uiState.value
        viewModelScope.launch {
            val current = repository.getConfig(state.selectedProvider.id)
            val updated = current.copy(
                selectedModelId = state.selectedModelId,
                customInstructions = state.customInstructions,
                selectedStyleId = state.selectedStyle.id
            )
            repository.saveConfig(updated)
        }
    }
}

class PromptEnhancerViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(application)
        val repository = PromptEnhancerRepository(db)
        return PromptEnhancerViewModel(application, repository) as T
    }
}
