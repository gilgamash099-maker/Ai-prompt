package com.example.data.model

data class PromptingOptions(
    val persona: String = "Expert Assistant",
    val framework: String = "Direct",
    val format: String = "Markdown",
    val detailLevel: String = "Balanced",
    val noConversationalFiller: Boolean = true,
    val banHallucinations: Boolean = true,
    val stepByStepVerification: Boolean = false
) {
    fun toDirectives(): String {
        val sb = StringBuilder()
        if (persona != "Expert Assistant") {
            sb.append("• Target Persona/Role: Assume the role, mindset, and vocabulary of a $persona.\n")
        }
        if (framework != "Direct") {
            sb.append("• Prompt Framework: Structure the prompt using the $framework methodology.\n")
        }
        if (format != "Markdown") {
            sb.append("• Required Output Format: Specify that the response must be delivered in $format format.\n")
        }
        if (detailLevel != "Balanced") {
            sb.append("• Depth & Detail: Target a ${detailLevel.lowercase()} level of detail and granularity.\n")
        }
        if (noConversationalFiller) {
            sb.append("• Negative Directive: Strictly forbid introductory pleasantries, conversational filler, or self-referential concluding remarks in the response.\n")
        }
        if (banHallucinations) {
            sb.append("• Grounding Directive: Strictly ban hallucinated APIs, non-existent libraries, or unverified claims. Prioritize verifiable accuracy.\n")
        }
        if (stepByStepVerification) {
            sb.append("• Cognitive Verification: Mandate explicit step-by-step verification of constraints and edge cases before outputting the final result.\n")
        }
        return sb.toString().trim()
    }

    companion object {
        val PERSONA_OPTIONS = listOf(
            "Expert Assistant",
            "Senior Software Architect",
            "Creative Author & Storyteller",
            "Academic Research Scholar",
            "Executive Business Strategist",
            "Socratic Mentor & Tutor",
            "Security & Vulnerability Auditor"
        )

        val FRAMEWORK_OPTIONS = listOf(
            "Direct",
            "CO-STAR Framework",
            "Few-Shot Exemplars",
            "Chain-of-Thought (CoT)",
            "Role-Task-Constraint",
            "Step-by-Step Breakdown"
        )

        val FORMAT_OPTIONS = listOf(
            "Markdown",
            "Structured Bulleted Points",
            "Strict JSON Schema",
            "Clean Code Block Only",
            "Executive Summary Memo"
        )

        val DETAIL_LEVELS = listOf(
            "Compact",
            "Balanced",
            "Exhaustive"
        )
    }
}
