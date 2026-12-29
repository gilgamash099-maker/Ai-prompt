package com.example.data.model

enum class ModelBadge(val label: String) {
    DEFAULT("Default"),
    FREE("Free"),
    FAST("Fast"),
    VERSATILE("Versatile"),
    REASONING("Reasoning"),
    CODING("Coding")
}

data class AiModelInfo(
    val id: String,
    val displayName: String,
    val badges: List<ModelBadge>,
    val description: String
)

enum class ProviderType(
    val id: String,
    val displayName: String,
    val signupUrl: String,
    val baseUrl: String,
    val defaultModelId: String,
    val models: List<AiModelInfo>,
    val headerAuthPrefix: String = "Bearer "
) {
    GROQ(
        id = "groq",
        displayName = "Groq",
        signupUrl = "https://console.groq.com/keys",
        baseUrl = "https://api.groq.com/openai/v1/",
        defaultModelId = "llama-3.3-70b-versatile",
        models = listOf(
            AiModelInfo(
                id = "llama-3.3-70b-versatile",
                displayName = "Llama 3.3 70B Versatile",
                badges = listOf(ModelBadge.DEFAULT, ModelBadge.VERSATILE, ModelBadge.FAST),
                description = "Ultra-fast flagship open model for complex prompt restructuring"
            ),
            AiModelInfo(
                id = "llama-3.1-8b-instant",
                displayName = "Llama 3.1 8B Instant",
                badges = listOf(ModelBadge.FREE, ModelBadge.FAST),
                description = "Sub-100ms ultra-rapid prompt enhancement"
            ),
            AiModelInfo(
                id = "deepseek-r1-distill-llama-70b",
                displayName = "DeepSeek R1 Distill 70B",
                badges = listOf(ModelBadge.REASONING),
                description = "Chain-of-thought guided reasoning optimization"
            ),
            AiModelInfo(
                id = "gemma2-9b-it",
                displayName = "Gemma 2 9B IT",
                badges = listOf(ModelBadge.FREE, ModelBadge.FAST),
                description = "Google's lightweight efficient instruction model"
            )
        )
    ),
    OPENROUTER(
        id = "openrouter",
        displayName = "OpenRouter",
        signupUrl = "https://openrouter.ai/keys",
        baseUrl = "https://openrouter.ai/api/v1/",
        defaultModelId = "meta-llama/llama-3.3-70b-instruct:free",
        models = listOf(
            AiModelInfo(
                id = "meta-llama/llama-3.3-70b-instruct:free",
                displayName = "Llama 3.3 70B Instruct (Free)",
                badges = listOf(ModelBadge.DEFAULT, ModelBadge.FREE, ModelBadge.VERSATILE),
                description = "Top tier instruction-tuned prompt engine"
            ),
            AiModelInfo(
                id = "deepseek/deepseek-r1:free",
                displayName = "DeepSeek R1 (Free)",
                badges = listOf(ModelBadge.FREE, ModelBadge.REASONING),
                description = "Deep reasoning model for structured multi-stage prompts"
            ),
            AiModelInfo(
                id = "google/gemini-2.0-flash-exp:free",
                displayName = "Gemini 2.0 Flash Exp (Free)",
                badges = listOf(ModelBadge.FREE, ModelBadge.FAST),
                description = "Extremely fast generation with wide context"
            ),
            AiModelInfo(
                id = "qwen/qwen-2.5-coder-32b-instruct:free",
                displayName = "Qwen 2.5 Coder 32B (Free)",
                badges = listOf(ModelBadge.FREE, ModelBadge.CODING),
                description = "Specialized for technical, code and system prompts"
            ),
            AiModelInfo(
                id = "mistralai/mistral-small-24b-instruct-2501:free",
                displayName = "Mistral Small 24B (Free)",
                badges = listOf(ModelBadge.FREE, ModelBadge.VERSATILE),
                description = "Clean European multilingual instruction tuning"
            )
        )
    ),
    GEMINI(
        id = "gemini",
        displayName = "Google Gemini",
        signupUrl = "https://aistudio.google.com/app/apikey",
        baseUrl = "https://generativelanguage.googleapis.com/",
        defaultModelId = "gemini-3.5-flash",
        models = listOf(
            AiModelInfo(
                id = "gemini-3.5-flash",
                displayName = "Gemini 3.5 Flash",
                badges = listOf(ModelBadge.DEFAULT, ModelBadge.FAST, ModelBadge.VERSATILE),
                description = "Fast, versatile Google AI multimodal model"
            ),
            AiModelInfo(
                id = "gemini-3.1-pro-preview",
                displayName = "Gemini 3.1 Pro Preview",
                badges = listOf(ModelBadge.REASONING, ModelBadge.VERSATILE),
                description = "Deep thinking model for intricate multi-turn prompts"
            ),
            AiModelInfo(
                id = "gemini-3.1-flash-lite-preview",
                displayName = "Gemini 3.1 Flash Lite Preview",
                badges = listOf(ModelBadge.FREE, ModelBadge.FAST),
                description = "Ultralight latency optimized model"
            )
        )
    ),
    CEREBRAS(
        id = "cerebras",
        displayName = "Cerebras",
        signupUrl = "https://cloud.cerebras.ai",
        baseUrl = "https://api.cerebras.ai/v1/",
        defaultModelId = "llama3.1-8b",
        models = listOf(
            AiModelInfo(
                id = "llama3.1-8b",
                displayName = "Llama 3.1 8B (Wafer-Scale)",
                badges = listOf(ModelBadge.DEFAULT, ModelBadge.FREE, ModelBadge.FAST),
                description = "Near instantaneous 2000+ tok/s wafer engine"
            ),
            AiModelInfo(
                id = "llama-3.3-70b",
                displayName = "Llama 3.3 70B",
                badges = listOf(ModelBadge.VERSATILE, ModelBadge.FAST),
                description = "High-precision large parameter prompt enhancement"
            ),
            AiModelInfo(
                id = "deepseek-r1-distill-llama-70b",
                displayName = "DeepSeek R1 Distill 70B",
                badges = listOf(ModelBadge.REASONING),
                description = "Reasoning powerhouse at breakthrough speed"
            )
        )
    ),
    MISTRAL(
        id = "mistral",
        displayName = "Mistral",
        signupUrl = "https://console.mistral.ai/api-keys",
        baseUrl = "https://api.mistral.ai/v1/",
        defaultModelId = "mistral-small-latest",
        models = listOf(
            AiModelInfo(
                id = "mistral-small-latest",
                displayName = "Mistral Small Latest",
                badges = listOf(ModelBadge.DEFAULT, ModelBadge.FREE, ModelBadge.FAST),
                description = "Cost-effective, highly capable balanced model"
            ),
            AiModelInfo(
                id = "codestral-latest",
                displayName = "Codestral Latest",
                badges = listOf(ModelBadge.CODING),
                description = "Dedicated code synthesis and technical reasoning"
            ),
            AiModelInfo(
                id = "mistral-large-latest",
                displayName = "Mistral Large Latest",
                badges = listOf(ModelBadge.REASONING, ModelBadge.VERSATILE),
                description = "Top-tier flagship reasoning capability"
            ),
            AiModelInfo(
                id = "open-mistral-nemo",
                displayName = "Mistral NeMo",
                badges = listOf(ModelBadge.FREE, ModelBadge.VERSATILE),
                description = "Open-weights model built with NVIDIA"
            )
        )
    );

    companion object {
        fun fromId(id: String): ProviderType {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: GROQ
        }
    }
}
