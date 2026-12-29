package com.example

import com.example.data.model.EnhanceStyle
import com.example.data.model.ProviderType
import com.example.ui.ComparisonLayoutMode
import com.example.ui.EnhancerUiState
import com.example.ui.PromptComparisonData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PromptComparisonTest {

    @Test
    fun testPromptComparisonDataCalculatesWordCountsAndDelta() {
        val original = "Write a simple function to sort a list"
        val enhanced = "Create a robust, production-grade Kotlin utility function that sorts a generic List<T: Comparable<T>> with error handling and unit test benchmarks."

        val comparison = PromptComparisonData(
            originalPrompt = original,
            enhancedPrompt = enhanced,
            style = EnhanceStyle.CODING,
            provider = ProviderType.GEMINI,
            modelId = "gemini-2.5-flash"
        )

        assertEquals(8, comparison.originalWordCount)
        assertEquals(20, comparison.enhancedWordCount)
        assertTrue("Enhanced prompt should have positive delta length percent", comparison.lengthDeltaPercent > 100)
    }

    @Test
    fun testEnhancerUiStateDefaultsWithComparison() {
        val state = EnhancerUiState()
        assertEquals(null, state.lastComparison)
        assertEquals(false, state.showComparisonView)
        assertEquals(ComparisonLayoutMode.SIDE_BY_SIDE, state.comparisonLayoutMode)
    }

    @Test
    fun testComparisonLayoutModeToggling() {
        val original = "Draft a cold email to venture investors"
        val enhanced = "Act as an experienced tech founder. Draft a high-converting 120-word cold email to Tier-1 VC partners highlighting traction, problem, and vision."

        val comparison = PromptComparisonData(
            originalPrompt = original,
            enhancedPrompt = enhanced,
            style = EnhanceStyle.STANDARD,
            provider = ProviderType.GROQ,
            modelId = "llama-3.3-70b-versatile"
        )

        var state = EnhancerUiState(
            inputText = enhanced,
            lastComparison = comparison,
            showComparisonView = true,
            comparisonLayoutMode = ComparisonLayoutMode.SIDE_BY_SIDE
        )

        assertEquals(ComparisonLayoutMode.SIDE_BY_SIDE, state.comparisonLayoutMode)
        assertTrue(state.showComparisonView)
        assertNotNull(state.lastComparison)

        // Switch to STACKED
        state = state.copy(comparisonLayoutMode = ComparisonLayoutMode.STACKED)
        assertEquals(ComparisonLayoutMode.STACKED, state.comparisonLayoutMode)

        // Dismiss comparison
        state = state.copy(showComparisonView = false)
        assertEquals(false, state.showComparisonView)
        // Last comparison remains retained for reopening via banner
        assertNotNull(state.lastComparison)
    }
}
