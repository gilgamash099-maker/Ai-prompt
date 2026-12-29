package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.CinematicGapForm
import com.example.data.model.DirectorScenePresets
import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptCleaner
import com.example.data.model.PromptTemplate
import com.example.data.model.ProviderType
import com.example.data.model.RtlDetector
import com.example.data.model.TemplateCatalog
import com.example.data.model.TemplateCategory
import com.example.data.model.VideoAspectRatio
import com.example.data.model.VideoPromptPresets
import com.example.repository.VideoEnhancerRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Prompt Enhancer", appName)
    }

    @Test
    fun `test rtl detection for Persian and Arabic`() {
        val persianText = "یک پرامپت برای تولید محتوا بنویس"
        assertTrue(RtlDetector.isRtl(persianText))

        val scriptInfo = RtlDetector.getScriptDetails(persianText)
        assertTrue(scriptInfo.isRtl)
        assertTrue(scriptInfo.label.contains("فارسی"))
    }

    @Test
    fun `test prompt cleaner strips markdown fences and conversational preambles`() {
        val rawLlmOutput = "```markdown\nHere is your enhanced prompt:\nAct as a senior software architect. Provide a clean implementation.\n```"
        val cleaned = PromptCleaner.clean(rawLlmOutput)
        assertEquals("Act as a senior software architect. Provide a clean implementation.", cleaned)
    }

    @Test
    fun `test enhance styles count and default values`() {
        assertEquals(7, EnhanceStyle.PREDEFINED_7.size)
        assertTrue(EnhanceStyle.entries.size >= 14)
        assertEquals("concise", EnhanceStyle.CONCISE.id)
        assertEquals(0.3f, EnhanceStyle.CONCISE.temperature)
        assertEquals("thought_provoking", EnhanceStyle.THOUGHT_PROVOKING.id)
        assertEquals("business", EnhanceStyle.BUSINESS.id)
        assertEquals(5, ProviderType.entries.size)
    }

    @Test
    fun `test template catalog contains 500 templates categorized across 10 categories`() {
        assertEquals(500, com.example.data.model.TemplateCatalog.allTemplates.size)
        assertEquals(10, com.example.data.model.TemplateCategory.entries.size)
        assertTrue(com.example.data.model.TemplateCatalog.getTemplatesForCategory(com.example.data.model.TemplateCategory.CODING).isNotEmpty())
        assertTrue(com.example.data.model.TemplateCatalog.getTemplatesForCategory(com.example.data.model.TemplateCategory.CREATIVE_WRITING).isNotEmpty())
        assertTrue(com.example.data.model.TemplateCatalog.getTemplatesForCategory(com.example.data.model.TemplateCategory.ACADEMIC_RESEARCH).isNotEmpty())
    }

    @Test
    fun `test veo video aspect ratios supported`() {
        assertEquals("16:9", VideoAspectRatio.RATIO_16_9.apiValue)
        assertEquals("9:16", VideoAspectRatio.RATIO_9_16.apiValue)
        assertEquals("veo-3.1-fast-generate-preview", VideoEnhancerRepository.VEO_MODEL_ID)
    }

    @Test
    fun `test video prompt enhancement with cinematic tags`() = runBlocking {
        val repo = VideoEnhancerRepository()
        val raw = "A neon sports car driving through a cyberpunk city in the rain"
        val enhanced = repo.enhanceVideoPrompt(
            rawPrompt = raw,
            isImageAnimation = false,
            cameraMotion = "Slow cinematic tracking shot",
            lighting = "Neon noir & moody reflections",
            visualStyle = "Photorealistic 4K cinematic",
            apiKey = ""
        )
        assertTrue(enhanced.contains("cinematic", ignoreCase = true) || enhanced.contains("camera", ignoreCase = true))
        assertTrue(enhanced.contains("neon", ignoreCase = true))
    }

    @Test
    fun `test template catalog categories cover coding, creative writing, and academic research`() {
        val codingTemplates = TemplateCatalog.getTemplatesForCategory(TemplateCategory.CODING)
        val creativeTemplates = TemplateCatalog.getTemplatesForCategory(TemplateCategory.CREATIVE_WRITING)
        val academicTemplates = TemplateCatalog.getTemplatesForCategory(TemplateCategory.ACADEMIC_RESEARCH)

        assertTrue("Coding templates must not be empty", codingTemplates.isNotEmpty())
        assertTrue("Creative writing templates must not be empty", creativeTemplates.isNotEmpty())
        assertTrue("Academic research templates must not be empty", academicTemplates.isNotEmpty())

        assertTrue(codingTemplates.any { it.title.contains("Code Review", ignoreCase = true) })
        assertTrue(creativeTemplates.any { it.title.contains("Fiction", ignoreCase = true) })
        assertTrue(academicTemplates.any { it.title.contains("Literature Review", ignoreCase = true) })
    }

    @Test
    fun `test template variable rendering and substitution`() {
        val template = TemplateCatalog.allTemplates.first { it.id == "code_review_security" }
        val renderedDefault = template.render(emptyMap())
        assertTrue(renderedDefault.contains("Kotlin / Android & Coroutines"))

        val customized = template.render(mapOf("language" to "Rust / Tokio"))
        assertTrue(customized.contains("Rust / Tokio"))
    }

    @Test
    fun `test template search filtering by keyword and category`() {
        val searchSecurity = TemplateCatalog.searchTemplates("security")
        assertTrue(searchSecurity.isNotEmpty())
        assertTrue(searchSecurity.all {
            it.title.contains("security", ignoreCase = true) ||
                it.shortDescription.contains("security", ignoreCase = true) ||
                it.rolePersona.contains("security", ignoreCase = true) ||
                it.tags.any { t -> t.contains("security", ignoreCase = true) }
        })

        val academicOnly = TemplateCatalog.searchTemplates("", TemplateCategory.ACADEMIC_RESEARCH)
        assertTrue(academicOnly.all { it.category == TemplateCategory.ACADEMIC_RESEARCH })
    }

    @Test
    fun `test template catalog contains 500 templates across 10 categories`() {
        assertEquals(500, TemplateCatalog.allTemplates.size)
        assertEquals(10, TemplateCategory.entries.size)
        TemplateCategory.entries.forEach { cat ->
            val templatesInCat = TemplateCatalog.getTemplatesForCategory(cat)
            assertEquals("Category $cat should have 50 templates", 50, templatesInCat.size)
        }
    }

    @Test
    fun `test prompting options generation and directives`() {
        val defaultOptions = com.example.data.model.PromptingOptions()
        val defaultDirectives = defaultOptions.toDirectives()
        assertTrue(defaultDirectives.contains("Negative Directive"))
        assertTrue(defaultDirectives.contains("Grounding Directive"))

        val customOptions = com.example.data.model.PromptingOptions(
            persona = "Senior Software Architect",
            framework = "Chain-of-Thought (CoT)",
            format = "Strict JSON Schema",
            detailLevel = "Exhaustive",
            noConversationalFiller = true,
            banHallucinations = true,
            stepByStepVerification = true
        )
        val customDirectives = customOptions.toDirectives()
        assertTrue(customDirectives.contains("Senior Software Architect"))
        assertTrue(customDirectives.contains("Chain-of-Thought"))
        assertTrue(customDirectives.contains("Strict JSON Schema"))
        assertTrue(customDirectives.contains("exhaustive"))
        assertTrue(customDirectives.contains("Cognitive Verification"))
    }

    @Test
    fun `test cinematic gap form synthesizes complete prompt`() {
        val form = CinematicGapForm(
            subject = "Cybernetic Panther",
            action = "sprinting along neon highway",
            environment = "Neo-Seoul under monsoon downpour",
            cameraMotion = "High-speed tracking shot",
            lighting = "Neon Noir & Moody Reflections",
            visualStyle = "Blade Runner Neo-Noir",
            lensOptics = "35mm Anamorphic Prime (f/1.4)",
            colorGrade = "Cyberpunk Neon Violet & Teal",
            atmosphereAudio = "Heavy rain + sub-bass synth rumble",
            pacing = "Kinetic 60fps Action Pacing"
        )
        val prompt = form.synthesizePrompt()
        assertTrue(prompt.contains("Cybernetic Panther"))
        assertTrue(prompt.contains("sprinting along neon highway"))
        assertTrue(prompt.contains("Neo-Seoul under monsoon downpour"))
        assertTrue(prompt.contains("High-speed tracking shot"))
        assertTrue(prompt.contains("Blade Runner Neo-Noir"))
    }

    @Test
    fun `test video cinematic aesthetics options deck covers 58 presets`() {
        val totalOptions = VideoPromptPresets.CAMERA_MOTIONS.size +
                VideoPromptPresets.LIGHTING_STYLES.size +
                VideoPromptPresets.VISUAL_STYLES.size +
                VideoPromptPresets.LENS_OPTICS.size +
                VideoPromptPresets.COLOR_PALETTES.size +
                VideoPromptPresets.MOTION_PACING.size
        assertEquals(58, totalOptions)
        assertEquals(12, VideoPromptPresets.CAMERA_MOTIONS.size)
        assertEquals(12, VideoPromptPresets.LIGHTING_STYLES.size)
        assertEquals(12, VideoPromptPresets.VISUAL_STYLES.size)
        assertEquals(8, VideoPromptPresets.LENS_OPTICS.size)
        assertEquals(8, VideoPromptPresets.COLOR_PALETTES.size)
        assertEquals(6, VideoPromptPresets.MOTION_PACING.size)
        assertTrue(DirectorScenePresets.list.size >= 5)
    }
}
