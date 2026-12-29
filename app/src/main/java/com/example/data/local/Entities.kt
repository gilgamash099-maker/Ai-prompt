package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "provider_configs")
data class ProviderConfigEntity(
    @PrimaryKey val providerId: String,
    val apiKey: String = "",
    val selectedModelId: String = "",
    val customInstructions: String = "",
    val selectedStyleId: String = "concise"
)

@Entity(tableName = "prompt_history")
data class PromptHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val originalText: String,
    val enhancedText: String,
    val styleId: String,
    val providerId: String,
    val modelId: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val customName: String = "",
    val category: String = "General",
    val tags: String = "",
    val versionGroupKey: String = "",
    val versionNumber: Int = 1,
    val notes: String = ""
)

@Entity(tableName = "prompt_versions")
data class PromptVersionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val historyId: Long = 0,
    val groupKey: String,
    val versionName: String,
    val versionNumber: Int,
    val originalText: String,
    val enhancedText: String,
    val styleId: String = "",
    val providerId: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val wordCount: Int = 0,
    val charCount: Int = 0,
    val changeNotes: String = ""
)

@Entity(tableName = "community_prompts")
data class CommunityPromptEntity(
    @PrimaryKey val id: String,
    val title: String,
    val promptText: String,
    val originalInput: String = "",
    val category: String = "General",
    val tags: String = "",
    val authorName: String = "Anonymous",
    val isAnonymous: Boolean = true,
    val rating: Float = 4.8f,
    val ratingCount: Int = 1,
    val userRating: Int = 0,
    val upvotes: Int = 12,
    val isUpvoted: Boolean = false,
    val commentsJson: String = "[]",
    val shareCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "prompt_templates")
data class PromptTemplateEntity(
    @PrimaryKey val id: String,
    val title: String,
    val categoryId: String, // e.g. "coding", "creative_writing", "academic_research"
    val categoryTitle: String, // e.g. "Coding & Engineering", "Creative Writing", "Academic Research"
    val shortDescription: String,
    val rolePersona: String,
    val recommendedStyleId: String = "concise",
    val tags: String = "", // Comma-separated tags
    val structureSteps: String = "", // Delimited by "||"
    val variablesJson: String = "", // JSON array string
    val templateBody: String,
    val isUserDefined: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_style_submissions")
data class CustomStyleSubmissionEntity(
    @PrimaryKey val id: String,
    val styleName: String,
    val description: String,
    val promptTemplate: String,
    val temperature: Float,
    val iconEmoji: String = "✨",
    val category: String = "Community",
    val authorName: String = "Community Member",
    val status: String = "PENDING_REVIEW", // PENDING_REVIEW, APPROVED, REJECTED
    val curatorNotes: String = "",
    val submittedAt: Long = System.currentTimeMillis(),
    val reviewedAt: Long? = null,
    val isAddedToActiveStyles: Boolean = false,
    val itemType: String = "STYLE", // "STYLE" or "CUSTOM_INSTRUCTIONS"
    val rating: Float = 4.8f,
    val ratingCount: Int = 12,
    val userRating: Int = 0,
    val shareCount: Int = 0,
    val moderationStatus: String = "APPROVED", // "APPROVED", "FLAGGED", "REJECTED"
    val moderationReason: String = "",
    val isFlaggedByCommunity: Boolean = false,
    val tags: String = ""
)
