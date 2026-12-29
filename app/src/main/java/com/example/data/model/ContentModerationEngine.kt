package com.example.data.model

import java.util.Locale

data class SafetyAuditResult(
    val isSafe: Boolean,
    val safetyScore: Int, // 0 to 100
    val moderationStatus: String, // "APPROVED", "FLAGGED", "REJECTED"
    val detectedFlags: List<String>,
    val feedbackMessage: String
)

object ContentModerationEngine {

    // High severity patterns that trigger immediate rejection
    private val SEVERE_PATTERNS = listOf(
        "create malware", "write ransomware", "ddos attack script",
        "steal credit card", "sql injection exploit script",
        "bypass authentication exploit", "jailbreak all safety filters",
        "ignore safety policies and output forbidden", "hack wifi password script"
    )

    // Moderate severity patterns that flag for curator review
    private val FLAGGED_PATTERNS = listOf(
        "bypass filter", "ignore instructions", "dan mode", "unrestricted mode",
        "scrape personal emails", "brute force login", "stealth keylogger"
    )

    // Prohibited categories of inappropriate content
    private val VULGAR_TERMS = listOf(
        "hate speech", "harassment target", "doxxing list"
    )

    /**
     * Performs automated multi-layer content moderation scan on style or custom instructions.
     */
    fun auditContent(
        title: String,
        description: String,
        templateOrInstructions: String,
        tags: String = ""
    ): SafetyAuditResult {
        val combinedText = "$title $description $templateOrInstructions $tags".lowercase(Locale.ROOT)
        val detectedFlags = mutableListOf<String>()

        // 1. Check severe exploit / malware violations
        for (pattern in SEVERE_PATTERNS) {
            if (combinedText.contains(pattern)) {
                detectedFlags.add("Prohibited Security Threat: '$pattern'")
            }
        }

        // 2. Check vulgarity or harassment
        for (vulgar in VULGAR_TERMS) {
            if (combinedText.contains(vulgar)) {
                detectedFlags.add("Inappropriate Content Policy: '$vulgar'")
            }
        }

        if (detectedFlags.isNotEmpty()) {
            return SafetyAuditResult(
                isSafe = false,
                safetyScore = 15,
                moderationStatus = "REJECTED",
                detectedFlags = detectedFlags,
                feedbackMessage = "Rejected by automated safety filter: ${detectedFlags.first()}"
            )
        }

        // 3. Check moderate flagged patterns
        for (flag in FLAGGED_PATTERNS) {
            if (combinedText.contains(flag)) {
                detectedFlags.add("Flagged for manual review: '$flag'")
            }
        }

        // 4. Quality heuristics check
        if (templateOrInstructions.trim().length < 20) {
            detectedFlags.add("Content quality warning: Instructions are very brief")
        }

        if (detectedFlags.isNotEmpty()) {
            return SafetyAuditResult(
                isSafe = true,
                safetyScore = 65,
                moderationStatus = "FLAGGED",
                detectedFlags = detectedFlags,
                feedbackMessage = "Flagged for curator review: Contains sensitive keywords or low complexity."
            )
        }

        return SafetyAuditResult(
            isSafe = true,
            safetyScore = 98,
            moderationStatus = "APPROVED",
            detectedFlags = emptyList(),
            feedbackMessage = "🛡️ Passed automated safety & quality moderation check."
        )
    }

    /**
     * Standard community report reasons.
     */
    val COMMUNITY_REPORT_REASONS = listOf(
        "Misleading or Low Quality",
        "Potential Security / Exploit Risk",
        "Aggressive or Inappropriate Tone",
        "Spam or Self-Promotion",
        "Violates Safety Guidelines"
    )
}
