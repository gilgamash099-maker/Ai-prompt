package com.example.repository

import com.example.BuildConfig
import com.example.data.model.BeatSection
import com.example.data.model.GeneratedMusicTrack
import com.example.data.model.LyricSection
import com.example.data.model.MusicGenerationType
import com.example.data.model.MusicGenre
import com.example.data.model.MusicMakerForm
import com.example.data.model.MusicMood
import com.example.data.model.MusicVocalStyle
import com.example.data.network.AiApiClient
import com.example.data.network.GeminiContent
import com.example.data.network.GeminiGenerateRequest
import com.example.data.network.GeminiGenerationConfig
import com.example.data.network.GeminiPart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID
import kotlin.random.Random

sealed class MusicGenerationState {
    data class Success(val track: GeneratedMusicTrack) : MusicGenerationState()
    data class Error(val message: String) : MusicGenerationState()
}

class MusicMakerRepository {

    companion object {
        const val LYRICS_MODEL = "gemini-3.8-flash"
    }

    suspend fun generateMusicTrack(
        form: MusicMakerForm,
        apiKey: String
    ): MusicGenerationState = withContext(Dispatchers.IO) {
        val prompt = form.promptIdea.trim().ifBlank {
            "High energy beat with infectious rhythm and uplifting vocal melody"
        }

        val effectiveKey = if (apiKey.isNotBlank()) apiKey
        else if (BuildConfig.GEMINI_API_KEY.isNotBlank() && BuildConfig.GEMINI_API_KEY != "MY_GEMINI_API_KEY") BuildConfig.GEMINI_API_KEY
        else ""

        var generatedLyrics: List<LyricSection>? = null

        // If custom lyrics provided, format them
        if (!form.generateLyricsAutomatically && form.customLyricsInput.isNotBlank()) {
            generatedLyrics = listOf(
                LyricSection(
                    sectionName = if (form.trackType == MusicGenerationType.SHORT_CLIP) "Viral Hook" else "Custom Lyrics",
                    lines = form.customLyricsInput.lines().filter { it.isNotBlank() },
                    timestampTag = "0:00"
                )
            )
        } else if (effectiveKey.isNotBlank()) {
            try {
                generatedLyrics = generateLyricsViaGemini(form, prompt, effectiveKey)
            } catch (_: Exception) {
                // Fallback to heuristic
            }
        }

        if (generatedLyrics.isNullOrEmpty()) {
            generatedLyrics = generateHeuristicLyrics(form, prompt)
        }

        val beatSections = generateBeatArrangement(form)
        val lyriaPrompt = constructLyriaPrompt(form, prompt, generatedLyrics)
        val durationSeconds = if (form.trackType == MusicGenerationType.SHORT_CLIP) 30 else 165
        val waveformPoints = generateSimulatedWaveform(64)

        val track = GeneratedMusicTrack(
            id = "track_" + UUID.randomUUID().toString().take(6),
            title = generateTrackTitle(form, prompt),
            trackType = form.trackType,
            genre = form.genre,
            mood = form.mood,
            bpm = form.bpm,
            keySignature = form.keySignature,
            vocalStyle = form.vocalStyle,
            lyrics = generatedLyrics,
            beatSections = beatSections,
            lyriaPrompt = lyriaPrompt,
            modelUsed = form.trackType.modelName,
            durationSeconds = durationSeconds,
            waveformPoints = waveformPoints
        )

        MusicGenerationState.Success(track)
    }

    private suspend fun generateLyricsViaGemini(
        form: MusicMakerForm,
        prompt: String,
        apiKey: String
    ): List<LyricSection>? = withContext(Dispatchers.IO) {
        val systemPrompt = """
            You are an elite hit music producer and songwriter.
            Write catchy, rhythmic lyrics formatted with section tags for a ${form.genre.displayName} track.
            Mood: ${form.mood.displayName}
            Vocal style: ${form.vocalStyle.displayName}
            Tempo: ${form.bpm} BPM
            Format style:
            [Section Name]
            Line 1
            Line 2
            Line 3
            Line 4

            ${if (form.trackType == MusicGenerationType.SHORT_CLIP) "For a 30s Short Clip, generate ONLY 1 high-impact Hook / Chorus (4-6 lines)." else "For a Full Track, generate [Verse 1], [Chorus], [Verse 2], [Bridge], [Outro]."}
            Output ONLY the lyric sections. No commentary.
        """.trimIndent()

        val endpointUrl = "https://generativelanguage.googleapis.com/v1beta/models/$LYRICS_MODEL:generateContent?key=$apiKey"
        val request = GeminiGenerateRequest(
            contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = "Theme / Song Idea: $prompt")))),
            systemInstruction = GeminiContent(parts = listOf(GeminiPart(text = systemPrompt))),
            generationConfig = GeminiGenerationConfig(temperature = 0.85f, topP = 0.95f)
        )

        val response = AiApiClient.service.generateGeminiContent(endpointUrl, request)
        val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
        if (!text.isNullOrBlank()) {
            parseLyricsFromText(text)
        } else {
            null
        }
    }

    private fun parseLyricsFromText(text: String): List<LyricSection> {
        val sections = mutableListOf<LyricSection>()
        var currentSection = "Chorus / Hook"
        val currentLines = mutableListOf<String>()

        text.lines().forEach { line ->
            val trimmed = line.trim()
            if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
                if (currentLines.isNotEmpty()) {
                    sections.add(LyricSection(currentSection, currentLines.toList()))
                    currentLines.clear()
                }
                currentSection = trimmed.removeSurrounding("[", "]").trim()
            } else if (trimmed.isNotBlank()) {
                currentLines.add(trimmed)
            }
        }

        if (currentLines.isNotEmpty()) {
            sections.add(LyricSection(currentSection, currentLines.toList()))
        }

        return if (sections.isEmpty()) {
            listOf(LyricSection("Hook", text.lines().filter { it.isNotBlank() }))
        } else {
            sections
        }
    }

    private fun generateHeuristicLyrics(form: MusicMakerForm, prompt: String): List<LyricSection> {
        val cleanTopic = prompt.take(40)
        return if (form.trackType == MusicGenerationType.SHORT_CLIP) {
            listOf(
                LyricSection(
                    sectionName = "🔥 Viral 30s Hook",
                    lines = listOf(
                        "Can you feel the pulse rising in the dark?",
                        "Chasing down the rhythm till we leave a mark.",
                        "$cleanTopic — we don't look back now,",
                        "Turn the volume up and let the world know how!"
                    ),
                    timestampTag = "0:00 - 0:30"
                )
            )
        } else {
            listOf(
                LyricSection(
                    sectionName = "Verse 1",
                    lines = listOf(
                        "Stepping through the static under city neon lights,",
                        "Counting every heartbeat through the endless summer nights.",
                        "Looking for an answer buried deep inside the sound,",
                        "Everything is lifting as my feet come off the ground."
                    ),
                    timestampTag = "0:08 - 0:35"
                ),
                LyricSection(
                    sectionName = "Chorus",
                    lines = listOf(
                        "We are electric, breaking every boundary in sight!",
                        "Catch the frequency and ride it all through the night.",
                        "$cleanTopic, echoes all around,",
                        "Nothing's gonna stop us when we elevate the sound!"
                    ),
                    timestampTag = "0:35 - 1:05"
                ),
                LyricSection(
                    sectionName = "Verse 2",
                    lines = listOf(
                        "Running through the shadows with the tempo pushing fast,",
                        "Built this from the bottom and we made the energy last.",
                        "Every single frequency is locked into the groove,",
                        "Give me just one moment to make the whole room move."
                    ),
                    timestampTag = "1:05 - 1:30"
                ),
                LyricSection(
                    sectionName = "Bridge & Climax",
                    lines = listOf(
                        "Hold the beat, let the bass drop low,",
                        "This is the wave that you already know.",
                        "3, 2, 1 — take off!"
                    ),
                    timestampTag = "1:30 - 1:55"
                ),
                LyricSection(
                    sectionName = "Outro",
                    lines = listOf(
                        "Fading into echoes as the morning lights appear,",
                        "The beat never dies as long as you can hear."
                    ),
                    timestampTag = "1:55 - 2:45"
                )
            )
        }
    }

    private fun generateBeatArrangement(form: MusicMakerForm): List<BeatSection> {
        val instrumentsStr = form.selectedInstruments.joinToString(", ") { it.displayName }

        return if (form.trackType == MusicGenerationType.SHORT_CLIP) {
            listOf(
                BeatSection("Intro Impact (0:00 - 0:04)", "Filtered synth swell + sudden snare riser", energyLevel = 3),
                BeatSection("Main Drop (0:04 - 0:22)", "Full $instrumentsStr + driving ${form.bpm} BPM groove", energyLevel = 5),
                BeatSection("Loop Ending (0:22 - 0:30)", "Sub-bass roll seamlessly transitioning into the first bar", energyLevel = 4)
            )
        } else {
            listOf(
                BeatSection("Intro (0:00 - 0:15)", "Atmospheric vinyl crackle + filtered melodic piano chords", energyLevel = 2),
                BeatSection("Build Up (0:15 - 0:35)", "Rising snare roll, high-pass sweep, accelerating percussions", energyLevel = 3),
                BeatSection("Drop 1 (0:35 - 1:05)", "Heavy 808 bass, full kick punch, lead synth hook, $instrumentsStr", energyLevel = 5),
                BeatSection("Breakdown (1:05 - 1:30)", "Intimate melodic breakdown, stripped-back bass, vocal focus", energyLevel = 2),
                BeatSection("Climax Drop (1:30 - 2:05)", "Maximum dynamic range, layered harmonic leads, counter-melodies", energyLevel = 5),
                BeatSection("Outro (2:05 - 2:45)", "Smooth tape stop decay, reverb tail, residual rhythm decay", energyLevel = 1)
            )
        }
    }

    private fun constructLyriaPrompt(
        form: MusicMakerForm,
        prompt: String,
        lyrics: List<LyricSection>
    ): String {
        val instrumentsStr = form.selectedInstruments.joinToString(", ") { it.displayName }
        val sampleLyric = lyrics.firstOrNull()?.lines?.take(2)?.joinToString(" / ") ?: ""

        return """
            [Music Prompt for Google ${form.trackType.modelName}]
            Genre: ${form.genre.displayName}
            Mood: ${form.mood.displayName} (${form.mood.sonicCue})
            Tempo: ${form.bpm} BPM | Key: ${form.keySignature}
            Vocal Style: ${form.vocalStyle.displayName}
            Featured Instrumentation: $instrumentsStr
            Theme & Narrative: $prompt
            Lyric Reference: "$sampleLyric"
            Mastering: High fidelity studio mix, punchy low-end transients, pristine stereo width, broadcast loudness compliant.
        """.trimIndent()
    }

    private fun generateTrackTitle(form: MusicMakerForm, prompt: String): String {
        val word = prompt.split(" ").firstOrNull { it.length > 3 }?.capitalize() ?: "Echoes"
        val adjectives = listOf("Midnight", "Electric", "Velvet", "Golden", "Neon", "Cyber", "Eternal", "Solar")
        val nouns = listOf("Frequency", "Horizon", "Drift", "Pulse", "Vibe", "Motion", "Flight", "Echo")
        return "${adjectives.random()} $word (${form.genre.displayName.split(" / ").first()})"
    }

    private fun generateSimulatedWaveform(pointsCount: Int): List<Float> {
        val random = Random(42)
        return (0 until pointsCount).map { i ->
            val wave = (Math.sin(i * 0.3) * 0.4 + 0.5).toFloat()
            (wave * (0.3f + random.nextFloat() * 0.7f)).coerceIn(0.1f, 1.0f)
        }
    }
}
