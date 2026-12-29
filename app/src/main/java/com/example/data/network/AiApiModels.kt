package com.example.data.network

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ChatCompletionRequest(
    val model: String,
    val messages: List<ChatMessage>,
    val temperature: Float? = null,
    val max_tokens: Int? = null
)

@JsonClass(generateAdapter = true)
data class ChatMessage(
    val role: String,
    val content: String
)

@JsonClass(generateAdapter = true)
data class ChatCompletionResponse(
    val choices: List<ChatChoice>? = null,
    val error: ApiErrorResponse? = null
)

@JsonClass(generateAdapter = true)
data class ChatChoice(
    val message: ChatMessage? = null,
    val finish_reason: String? = null
)

@JsonClass(generateAdapter = true)
data class ApiErrorResponse(
    val message: String? = null,
    val type: String? = null,
    val code: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiGenerateRequest(
    val contents: List<GeminiContent>,
    val systemInstruction: GeminiContent? = null,
    val generationConfig: GeminiGenerationConfig? = null
)

@JsonClass(generateAdapter = true)
data class GeminiContent(
    val parts: List<GeminiPart>
)

@JsonClass(generateAdapter = true)
data class GeminiPart(
    val text: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiGenerationConfig(
    val temperature: Float? = null,
    val topP: Float? = null
)

@JsonClass(generateAdapter = true)
data class GeminiGenerateResponse(
    val candidates: List<GeminiCandidate>? = null
)

@JsonClass(generateAdapter = true)
data class GeminiCandidate(
    val content: GeminiContent? = null
)

@JsonClass(generateAdapter = true)
data class VeoGenerateRequest(
    val prompt: String,
    val image: VeoImageInput? = null,
    val config: VeoConfig? = null
)

@JsonClass(generateAdapter = true)
data class VeoImageInput(
    val imageBytes: String,
    val mimeType: String = "image/jpeg"
)

@JsonClass(generateAdapter = true)
data class VeoConfig(
    val numberOfVideos: Int = 1,
    val resolution: String = "720p",
    val aspectRatio: String = "16:9"
)

@JsonClass(generateAdapter = true)
data class VeoOperationResponse(
    val name: String? = null,
    val done: Boolean? = false,
    val error: VeoError? = null,
    val response: VeoResponsePayload? = null
)

@JsonClass(generateAdapter = true)
data class VeoError(
    val code: Int? = null,
    val message: String? = null
)

@JsonClass(generateAdapter = true)
data class VeoResponsePayload(
    val generatedVideos: List<VeoGeneratedVideo>? = null
)

@JsonClass(generateAdapter = true)
data class VeoGeneratedVideo(
    val video: VeoVideoRef? = null
)

@JsonClass(generateAdapter = true)
data class VeoVideoRef(
    val uri: String? = null
)
