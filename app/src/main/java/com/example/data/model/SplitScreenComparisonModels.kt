package com.example.data.model

data class SplitModelConfig(
    val label: String = "Config A",
    val provider: ProviderType = ProviderType.GEMINI,
    val modelId: String = "gemini-3.8-flash",
    val style: EnhanceStyle = EnhanceStyle.WRITING,
    val temperature: Float = 0.8f,
    val customInstructions: String = ""
)

data class SplitComparisonOutcome(
    val config: SplitModelConfig,
    val enhancedText: String,
    val wordCount: Int,
    val characterCount: Int,
    val estimatedTokens: Int,
    val toneScore: String,
    val readingTimeSeconds: Int,
    val executionDurationMs: Long,
    val isFallback: Boolean = false
)

data class SplitScreenComparisonState(
    val isOpen: Boolean = false,
    val basePrompt: String = "",
    val configA: SplitModelConfig = SplitModelConfig(
        label = "Configuration A",
        provider = ProviderType.GEMINI,
        modelId = "gemini-3.8-flash",
        style = EnhanceStyle.CONCISE,
        temperature = 0.3f
    ),
    val configB: SplitModelConfig = SplitModelConfig(
        label = "Configuration B",
        provider = ProviderType.GEMINI,
        modelId = "gemini-3.1-pro-preview",
        style = EnhanceStyle.WRITING,
        temperature = 0.9f
    ),
    val outcomeA: SplitComparisonOutcome? = null,
    val outcomeB: SplitComparisonOutcome? = null,
    val isRunningComparison: Boolean = false,
    val splitRatio: Float = 0.5f,
    val highlightDifferences: Boolean = true,
    val errorMessage: String? = null
)
