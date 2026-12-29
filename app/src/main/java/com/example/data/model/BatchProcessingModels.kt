package com.example.data.model

import java.util.UUID

enum class BatchItemStatus {
    PENDING,
    PROCESSING,
    COMPLETED,
    FAILED
}

data class BatchPromptItem(
    val id: String = UUID.randomUUID().toString(),
    val rawPrompt: String,
    val enhancedPrompt: String = "",
    val status: BatchItemStatus = BatchItemStatus.PENDING,
    val errorMessage: String? = null,
    val durationMs: Long = 0L,
    val styleUsed: String = ""
)

enum class BatchProcessingModeType {
    ENHANCE_STYLE,
    TEMPLATE
}

data class BatchProcessState(
    val isOpen: Boolean = false,
    val rawInputText: String = "",
    val items: List<BatchPromptItem> = emptyList(),
    val isProcessing: Boolean = false,
    val currentProcessingIndex: Int = -1,
    val modeType: BatchProcessingModeType = BatchProcessingModeType.ENHANCE_STYLE,
    val selectedEnhanceStyle: EnhanceStyle = EnhanceStyle.CONCISE,
    val selectedTemplateId: String? = null,
    val delimiterType: String = "newlines", // "newlines", "numbered", "double_newlines"
    val completedCount: Int = 0,
    val totalCount: Int = 0
)
