package com.example

import com.example.data.generator.YouTubeShortsGenerator
import com.example.data.model.ShortsCallToAction
import com.example.data.model.ShortsContentType
import com.example.data.model.ShortsDuration
import com.example.data.model.ShortsHookStrategy
import com.example.data.model.ShortsOutputMode
import com.example.data.model.ShortsPacingAudio
import com.example.data.model.ShortsShotType
import com.example.data.model.YouTubeShortsForm
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class YouTubeShortsGeneratorTest {

    @Test
    fun testShortsGeneratorProducesValidStoryboard() {
        val form = YouTubeShortsForm(
            topicInput = "3 Hidden Android features that feel illegal to know",
            contentType = ShortsContentType.TECH_GADGETS,
            primaryShotType = ShortsShotType.TALKING_HEAD,
            secondaryShotTypes = setOf(ShortsShotType.SCREEN_RECORD_PIP, ShortsShotType.EXTREME_MACRO),
            hookStrategy = ShortsHookStrategy.SCROLL_STOPPER_WARNING,
            duration = ShortsDuration.SEC_30,
            pacingAudio = ShortsPacingAudio.HIGH_ENERGY_PHONK,
            callToAction = ShortsCallToAction.SUBSCRIBE_PART2,
            targetAudience = "Android power users and tech enthusiasts",
            customNotes = "Emphasize speed and battery saving",
            outputMode = ShortsOutputMode.FULL_SCRIPT_STORYBOARD
        )

        val result = YouTubeShortsGenerator.generateResult(form)

        assertNotNull(result)
        assertEquals(form.contentType, result.contentType)
        assertEquals(form.primaryShotType, result.primaryShotType)
        assertEquals(form.duration, result.duration)

        // Verify hook
        assertTrue("Hook should be non-empty", result.hookSentence.isNotBlank())
        assertTrue("Loop ending line should be non-empty", result.loopEndingLine.isNotBlank())

        // Verify scene breakdown
        assertFalse("Scenes list should not be empty", result.scenes.isEmpty())
        assertEquals("30s duration should have 5 scenes", 5, result.scenes.size)

        // Verify scene sequence has timestamps and valid shots
        result.scenes.forEach { scene ->
            assertTrue("Timestamp should contain :", scene.timestamp.contains(":"))
            assertTrue("Voiceover line should not be blank", scene.voiceoverLine.isNotBlank())
            assertTrue("Visual action should not be blank", scene.visualAction.isNotBlank())
            assertTrue("On screen captions should not be blank", scene.onScreenCaptions.isNotBlank())
        }

        // Verify AI Video prompt is generated in 9:16 vertical format
        assertTrue("AI video prompt must mention 9:16 vertical", result.aiVideoPrompt.contains("9:16 vertical"))
        assertTrue("AI video prompt must include camera motion", result.aiVideoPrompt.contains("Camera"))

        // Verify Viral Titles
        assertTrue("Should produce at least 3 viral titles", result.viralTitles.size >= 3)

        // Verify SEO & Hashtags
        assertTrue("Should include #Shorts hashtag", result.recommendedHashtags.contains("#Shorts"))
        assertTrue("Description should not be blank", result.videoDescription.isNotBlank())
        assertTrue("Master LLM prompt should include topic", result.masterLlmPrompt.contains("3 Hidden Android features"))
    }

    @Test
    fun testShortsGenerator15SecondsDurationProducesCompactScenes() {
        val form = YouTubeShortsForm(
            topicInput = "The 1 CSS property that replaces 50 lines of JavaScript",
            contentType = ShortsContentType.CODING_DEV,
            primaryShotType = ShortsShotType.SCREEN_RECORD_PIP,
            duration = ShortsDuration.SEC_15
        )

        val result = YouTubeShortsGenerator.generateResult(form)
        assertEquals(3, result.scenes.size)
        assertTrue(result.scenes.last().timestamp.contains("0:15"))
    }

    @Test
    fun testShortsGenerator60SecondsDurationProducesFullNarrativeScenes() {
        val form = YouTubeShortsForm(
            topicInput = "The 1971 mystery of D.B. Cooper",
            contentType = ShortsContentType.STORYTELLING_CRIME,
            primaryShotType = ShortsShotType.CINEMATIC_SLOWMO,
            duration = ShortsDuration.SEC_60
        )

        val result = YouTubeShortsGenerator.generateResult(form)
        assertEquals(6, result.scenes.size)
        assertTrue(result.scenes.last().timestamp.contains("1:00"))
    }

    @Test
    fun testShortsContentTypesCoverageAtLeast50Niches() {
        val niches = ShortsContentType.entries
        assertTrue("Must have at least 50 niches", niches.size >= 50)
        assertEquals(56, niches.size)

        // Verify each niche has well-formed metadata
        niches.forEach { niche ->
            assertTrue("ID must not be empty", niche.id.isNotBlank())
            assertTrue("Display name must not be empty", niche.displayName.isNotBlank())
            assertTrue("Emoji must not be empty", niche.emoji.isNotBlank())
            assertTrue("Description must not be empty", niche.description.isNotBlank())
            assertTrue("Default pacing must not be empty", niche.defaultPacing.isNotBlank())
            assertTrue("Suggested hook must not be empty", niche.suggestedHook.isNotBlank())
            assertTrue("Category must not be empty", niche.category.isNotBlank())
            assertTrue("Default topic must not be empty", niche.defaultTopic.isNotBlank())
            assertFalse("Default hashtags must not be empty", niche.defaultHashtags.isEmpty())
        }
    }

    @Test
    fun testQuickCreatorPresetsCoverageOver50Presets() {
        val presets = com.example.data.model.ALL_SHORTS_PRESETS
        assertTrue("Must have over 50 presets", presets.size > 50)
        assertEquals(55, presets.size)

        val ids = mutableSetOf<String>()
        presets.forEach { preset ->
            assertTrue("ID should be unique: ${preset.id}", ids.add(preset.id))
            assertTrue("Preset title must not be blank", preset.title.isNotBlank())
            assertTrue("Preset subtitle must not be blank", preset.subtitle.isNotBlank())
            assertTrue("Preset topic must not be blank", preset.topic.isNotBlank())
            assertTrue("Preset category must not be blank", preset.category.isNotBlank())

            // Test that generating from preset works smoothly
            val form = YouTubeShortsForm(
                topicInput = preset.topic,
                contentType = preset.contentType,
                primaryShotType = preset.primaryShot,
                secondaryShotTypes = preset.secondaryShots,
                hookStrategy = preset.hook,
                duration = preset.duration,
                pacingAudio = preset.pacingAudio,
                callToAction = preset.callToAction
            )
            val result = YouTubeShortsGenerator.generateResult(form)
            assertNotNull(result)
            assertFalse(result.scenes.isEmpty())
        }
    }
}
