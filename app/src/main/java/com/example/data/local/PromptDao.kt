package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PromptDao {

    @Query("SELECT * FROM provider_configs")
    fun getAllConfigs(): Flow<List<ProviderConfigEntity>>

    @Query("SELECT * FROM provider_configs WHERE providerId = :providerId LIMIT 1")
    suspend fun getConfig(providerId: String): ProviderConfigEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertConfig(config: ProviderConfigEntity)

    @Query("SELECT * FROM prompt_history ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentHistory(limit: Int = 100): Flow<List<PromptHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(item: PromptHistoryEntity): Long

    @Query("DELETE FROM prompt_history WHERE id = :id")
    suspend fun deleteHistory(id: Long)

    @Query("DELETE FROM prompt_history")
    suspend fun clearHistory()

    @Query("UPDATE prompt_history SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    // --- Prompt Templates (User-defined & Default) ---

    @Query("SELECT * FROM prompt_templates ORDER BY isUserDefined DESC, createdAt DESC")
    fun getAllTemplates(): Flow<List<PromptTemplateEntity>>

    @Query("SELECT * FROM prompt_templates WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getTemplatesByCategory(categoryId: String): Flow<List<PromptTemplateEntity>>

    @Query("SELECT * FROM prompt_templates WHERE isUserDefined = 1 ORDER BY createdAt DESC")
    fun getUserDefinedTemplates(): Flow<List<PromptTemplateEntity>>

    @Query("SELECT COUNT(*) FROM prompt_templates")
    suspend fun getTemplateCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTemplate(item: PromptTemplateEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTemplates(items: List<PromptTemplateEntity>)

    @Query("DELETE FROM prompt_templates WHERE id = :id")
    suspend fun deleteTemplate(id: String)

    @Query("DELETE FROM prompt_templates WHERE isUserDefined = 1")
    suspend fun clearUserTemplates()

    // --- Custom Style Submissions & Curation ---

    @Query("SELECT * FROM custom_style_submissions ORDER BY submittedAt DESC")
    fun getAllSubmissions(): Flow<List<CustomStyleSubmissionEntity>>

    @Query("SELECT * FROM custom_style_submissions WHERE isAddedToActiveStyles = 1 ORDER BY styleName ASC")
    fun getActiveCuratedStyles(): Flow<List<CustomStyleSubmissionEntity>>

    @Query("SELECT * FROM custom_style_submissions WHERE status = :status ORDER BY submittedAt DESC")
    fun getSubmissionsByStatus(status: String): Flow<List<CustomStyleSubmissionEntity>>

    @Query("SELECT COUNT(*) FROM custom_style_submissions")
    suspend fun getSubmissionCount(): Int

    @Query("SELECT * FROM custom_style_submissions WHERE id = :id LIMIT 1")
    suspend fun getSubmissionById(id: String): CustomStyleSubmissionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmission(submission: CustomStyleSubmissionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmissions(submissions: List<CustomStyleSubmissionEntity>)

    @Query("UPDATE custom_style_submissions SET status = :status, isAddedToActiveStyles = :isAdded, reviewedAt = :reviewedAt, curatorNotes = :notes WHERE id = :id")
    suspend fun updateCurationStatus(
        id: String,
        status: String,
        isAdded: Boolean,
        reviewedAt: Long = System.currentTimeMillis(),
        notes: String = ""
    )

    @Query("UPDATE custom_style_submissions SET isAddedToActiveStyles = :isAdded WHERE id = :id")
    suspend fun setStyleActiveInApp(id: String, isAdded: Boolean)

    @Query("UPDATE custom_style_submissions SET rating = :newRating, ratingCount = :newRatingCount, userRating = :userRating WHERE id = :id")
    suspend fun updateRating(id: String, newRating: Float, newRatingCount: Int, userRating: Int)

    @Query("UPDATE custom_style_submissions SET shareCount = shareCount + 1 WHERE id = :id")
    suspend fun incrementShareCount(id: String)

    @Query("UPDATE custom_style_submissions SET isFlaggedByCommunity = 1, moderationStatus = 'FLAGGED', moderationReason = :reason WHERE id = :id")
    suspend fun flagSubmissionByCommunity(id: String, reason: String)

    @Query("UPDATE custom_style_submissions SET moderationStatus = :status, moderationReason = :reason, isFlaggedByCommunity = :isFlagged WHERE id = :id")
    suspend fun updateModerationStatus(id: String, status: String, reason: String, isFlagged: Boolean)

    @Query("DELETE FROM custom_style_submissions WHERE id = :id")
    suspend fun deleteSubmission(id: String)

    @Query("UPDATE prompt_history SET tags = :tags, category = :category, customName = :customName WHERE id = :id")
    suspend fun updateHistoryMetadata(id: Long, tags: String, category: String, customName: String)

    @Query("DELETE FROM prompt_history WHERE id IN (:ids)")
    suspend fun deleteHistoryBatch(ids: List<Long>)

    // --- Prompt Versions ---

    @Query("SELECT * FROM prompt_versions WHERE groupKey = :groupKey ORDER BY versionNumber DESC")
    fun getVersionsForGroup(groupKey: String): Flow<List<PromptVersionEntity>>

    @Query("SELECT * FROM prompt_versions ORDER BY timestamp DESC")
    fun getAllVersions(): Flow<List<PromptVersionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVersion(version: PromptVersionEntity): Long

    @Query("DELETE FROM prompt_versions WHERE id = :id")
    suspend fun deleteVersion(id: Long)

    @Query("DELETE FROM prompt_versions WHERE groupKey = :groupKey")
    suspend fun deleteVersionsForGroup(groupKey: String)

    // --- Community Prompts Library ---

    @Query("SELECT * FROM community_prompts ORDER BY timestamp DESC")
    fun getAllCommunityPrompts(): Flow<List<CommunityPromptEntity>>

    @Query("SELECT * FROM community_prompts WHERE category = :category ORDER BY timestamp DESC")
    fun getCommunityPromptsByCategory(category: String): Flow<List<CommunityPromptEntity>>

    @Query("SELECT * FROM community_prompts WHERE id = :id LIMIT 1")
    suspend fun getCommunityPromptById(id: String): CommunityPromptEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCommunityPrompt(prompt: CommunityPromptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCommunityPrompts(prompts: List<CommunityPromptEntity>)

    @Query("UPDATE community_prompts SET rating = :newRating, ratingCount = :newRatingCount, userRating = :userRating WHERE id = :id")
    suspend fun updateCommunityRating(id: String, newRating: Float, newRatingCount: Int, userRating: Int)

    @Query("UPDATE community_prompts SET upvotes = :newUpvotes, isUpvoted = :isUpvoted WHERE id = :id")
    suspend fun updateCommunityUpvotes(id: String, newUpvotes: Int, isUpvoted: Boolean)

    @Query("UPDATE community_prompts SET commentsJson = :commentsJson WHERE id = :id")
    suspend fun updateCommunityComments(id: String, commentsJson: String)

    @Query("UPDATE community_prompts SET shareCount = shareCount + 1 WHERE id = :id")
    suspend fun incrementCommunityShareCount(id: String)

    @Query("DELETE FROM community_prompts WHERE id = :id")
    suspend fun deleteCommunityPrompt(id: String)

    @Query("SELECT COUNT(*) FROM community_prompts")
    suspend fun getCommunityPromptCount(): Int
}
