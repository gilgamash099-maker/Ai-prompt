package com.example.data.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.POST
import retrofit2.http.Url
import java.util.concurrent.TimeUnit

interface AiApiService {

    @POST
    suspend fun createChatCompletion(
        @Url url: String,
        @HeaderMap headers: Map<String, String>,
        @Body request: ChatCompletionRequest
    ): ChatCompletionResponse

    @POST
    suspend fun generateGeminiContent(
        @Url url: String,
        @Body request: GeminiGenerateRequest
    ): GeminiGenerateResponse

    @POST
    suspend fun generateVeoVideos(
        @Url url: String,
        @Body request: VeoGenerateRequest
    ): VeoOperationResponse

    @GET
    suspend fun getOperationStatus(
        @Url url: String
    ): VeoOperationResponse
}

object AiApiClient {

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        })
        .build()

    val service: AiApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.openai.com/") // Default base; overridden dynamically with @Url
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(AiApiService::class.java)
    }
}
