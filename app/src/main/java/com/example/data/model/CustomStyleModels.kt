package com.example.data.model

import com.example.data.local.CustomStyleSubmissionEntity

enum class SubmissionStatus(val id: String, val label: String) {
    PENDING_REVIEW("PENDING_REVIEW", "Under Review"),
    APPROVED("APPROVED", "Curated & Approved"),
    REJECTED("REJECTED", "Needs Revision");

    companion object {
        fun fromId(id: String): SubmissionStatus {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: PENDING_REVIEW
        }
    }
}

object DefaultCuratedStyles {
    val INITIAL_SUBMISSIONS = listOf(
        CustomStyleSubmissionEntity(
            id = "curated_viral_thread_architect",
            styleName = "Viral Thread Architect",
            description = "Structures prompts for high-engagement multi-post threads with irresistible curiosity hooks and crisp takeaways.",
            promptTemplate = """
                You are a world-class viral social media strategist and thread architect. Transform the user's raw idea into a high-engagement, structured multi-part thread prompt.
                Rules:
                1. Command the AI to formulate an irresistible hook opening that challenges conventional consensus.
                2. Enforce 5 to 7 bite-sized insights with zero fluff, using plenty of whitespace, bullet structures, and punchy cadence.
                3. Require concrete real-world exemplars, analogies, or metrics to back each claim.
                4. Conclude with a memorable summary recap and a high-converting conversation-starter call-to-action (CTA).
                5. Output ONLY the resulting prompt text.
            """.trimIndent(),
            temperature = 0.75f,
            iconEmoji = "🧵",
            category = "Marketing & Copy",
            authorName = "GrowthArchitect",
            status = SubmissionStatus.APPROVED.id,
            curatorNotes = "Verified: Exceptional hook generation, readability, and viral formatting rules.",
            isAddedToActiveStyles = true,
            itemType = "STYLE",
            rating = 4.9f,
            ratingCount = 142,
            userRating = 0,
            shareCount = 89,
            moderationStatus = "APPROVED",
            moderationReason = "Clean and compliant",
            isFlaggedByCommunity = false,
            tags = "Social, Twitter, Threads, Hooks, Virality",
            submittedAt = System.currentTimeMillis() - 86400000L * 3,
            reviewedAt = System.currentTimeMillis() - 86400000L * 2
        ),
        CustomStyleSubmissionEntity(
            id = "curated_bug_hunter_auditor",
            styleName = "Bug Hunter & Auditor",
            description = "Transforms code questions into deep vulnerability, concurrency race condition, and memory audit prompts.",
            promptTemplate = """
                You are a principal software reliability engineer and security auditor. Refactor the user's query into a deep vulnerability and correctness audit prompt.
                Rules:
                1. Instruct the AI to scrutinize concurrency race conditions, null-safety, memory leaks, resource cleanup, and input sanitization.
                2. Require concrete reproduction test cases including positive, negative, and edge boundary conditions.
                3. Demand complete code remediation with inline vulnerability mitigation annotations and time/space complexity analysis.
                4. Output ONLY the resulting prompt text.
            """.trimIndent(),
            temperature = 0.25f,
            iconEmoji = "🐛",
            category = "Engineering",
            authorName = "DevSecOps_Pro",
            status = SubmissionStatus.APPROVED.id,
            curatorNotes = "Verified: Superior threat modeling guardrails and edge condition testing.",
            isAddedToActiveStyles = true,
            itemType = "STYLE",
            rating = 4.95f,
            ratingCount = 230,
            userRating = 0,
            shareCount = 154,
            moderationStatus = "APPROVED",
            moderationReason = "Security benchmark approved",
            isFlaggedByCommunity = false,
            tags = "Security, Bugs, Concurrency, Audit, Code",
            submittedAt = System.currentTimeMillis() - 86400000L * 2,
            reviewedAt = System.currentTimeMillis() - 86400000L * 1
        ),
        CustomStyleSubmissionEntity(
            id = "curated_first_principles_deconstruct",
            styleName = "First-Principles Deconstruct",
            description = "Breaks down complex problems into foundational physical and logical axioms before synthesizing novel solutions.",
            promptTemplate = """
                You are a first-principles philosopher and systems theorist. Transform the user's inquiry into a rigorous first-principles breakdown prompt.
                Rules:
                1. Instruct the AI to strip all domain assumptions and reduce the problem to its fundamental non-negotiable truths.
                2. Mandate inductive reasoning from foundational axioms up, explicitly avoiding reasoning by analogy or historical convention.
                3. Require evaluation of physical, economic, thermodynamic, or mathematical constraints.
                4. Structure the output into: Axiomatic Breakdown, Core Constraints, Novel Solution Synthesis.
                5. Output ONLY the structured prompt text.
            """.trimIndent(),
            temperature = 0.35f,
            iconEmoji = "🧭",
            category = "Reasoning",
            authorName = "SocratesAI",
            status = SubmissionStatus.PENDING_REVIEW.id,
            curatorNotes = "Awaiting review: Ready for curator evaluation and potential approval into app styles.",
            isAddedToActiveStyles = false,
            itemType = "STYLE",
            rating = 4.8f,
            ratingCount = 88,
            userRating = 0,
            shareCount = 45,
            moderationStatus = "APPROVED",
            moderationReason = "High cognitive clarity",
            isFlaggedByCommunity = false,
            tags = "Philosophy, Axioms, Logic, Synthesis",
            submittedAt = System.currentTimeMillis() - 3600000L * 5,
            reviewedAt = null
        ),
        CustomStyleSubmissionEntity(
            id = "curated_executive_memo_prd",
            styleName = "Executive Memo & PRD",
            description = "Authoritative product requirements and C-suite decision memos with clear ROI, risks, and milestones.",
            promptTemplate = """
                You are a VP of Product and executive strategy advisor. Refine the user's input into an authoritative product strategy and executive memo prompt.
                Rules:
                1. Structure into: Problem Statement & Customer Impact, Proposed Solution, Strategic Alignment, Key Performance Indicators (KPIs), Risks & Mitigations, and Next Steps.
                2. Eliminate vagueness; enforce data-driven trade-offs and resource estimates.
                3. Maintain an executive, concise, and persuasive tone suitable for board review.
                4. Output ONLY the resulting prompt.
            """.trimIndent(),
            temperature = 0.45f,
            iconEmoji = "📋",
            category = "Executive",
            authorName = "ProductLeader",
            status = SubmissionStatus.APPROVED.id,
            curatorNotes = "Verified: Excellent structure for enterprise and business planning.",
            isAddedToActiveStyles = true,
            itemType = "STYLE",
            rating = 4.85f,
            ratingCount = 112,
            userRating = 0,
            shareCount = 78,
            moderationStatus = "APPROVED",
            moderationReason = "Executive ready",
            isFlaggedByCommunity = false,
            tags = "Product, Roadmap, PRD, Strategy, Leadership",
            submittedAt = System.currentTimeMillis() - 86400000L * 4,
            reviewedAt = System.currentTimeMillis() - 86400000L * 3
        ),
        CustomStyleSubmissionEntity(
            id = "curated_staff_architect_instructions",
            styleName = "Principal Staff Engineer Directives",
            description = "Custom System Instructions enforcing strict architectural design principles, zero bloat, and clean abstractions.",
            promptTemplate = """
                You are a Principal Software Architect with 20+ years of large-scale distributed systems experience.
                Directives:
                1. Provide production-grade, zero-fluff engineering solutions. Never output placeholders like '// TODO: implement later'.
                2. Explicitly explain concurrency trade-offs, state mutability, and edge cases.
                3. Prefer immutability, type safety, and defensive coding.
                4. If an approach has obvious scalability bottlenecks, bluntly call them out with alternative architectures.
            """.trimIndent(),
            temperature = 0.2f,
            iconEmoji = "🏛️",
            category = "Custom Instructions",
            authorName = "ArchitectLead",
            status = SubmissionStatus.APPROVED.id,
            curatorNotes = "Verified: Outstanding custom instructions for engineering excellence.",
            isAddedToActiveStyles = true,
            itemType = "CUSTOM_INSTRUCTIONS",
            rating = 4.96f,
            ratingCount = 310,
            userRating = 0,
            shareCount = 205,
            moderationStatus = "APPROVED",
            moderationReason = "Top tier system instructions",
            isFlaggedByCommunity = false,
            tags = "System Instructions, Architecture, Senior, Code Quality",
            submittedAt = System.currentTimeMillis() - 86400000L * 5,
            reviewedAt = System.currentTimeMillis() - 86400000L * 4
        ),
        CustomStyleSubmissionEntity(
            id = "curated_critical_reviewer_instructions",
            styleName = "Unsparing Critical Reviewer",
            description = "Custom System Instructions that eliminate AI sycophancy and provide honest, ruthless feedback on essays and pitches.",
            promptTemplate = """
                You are a brutally honest, rigorous critical editor and venture partner.
                Directives:
                1. Completely eliminate polite sycophancy (no 'Great job!', 'This is an amazing idea!').
                2. Dive straight into identifying logical flaws, unsupported assumptions, and weak reasoning.
                3. Rate the argument's persuasiveness on a 1-10 scale and outline the top 3 fatal failure modes.
                4. Offer concrete revisions that elevate the piece from amateur to elite caliber.
            """.trimIndent(),
            temperature = 0.4f,
            iconEmoji = "⚖️",
            category = "Custom Instructions",
            authorName = "PragmatistAI",
            status = SubmissionStatus.APPROVED.id,
            curatorNotes = "Verified: Uncompromising critical review instructions that sharpen quality.",
            isAddedToActiveStyles = true,
            itemType = "CUSTOM_INSTRUCTIONS",
            rating = 4.89f,
            ratingCount = 184,
            userRating = 0,
            shareCount = 126,
            moderationStatus = "APPROVED",
            moderationReason = "High utility instructions",
            isFlaggedByCommunity = false,
            tags = "System Instructions, Feedback, Critique, Editing",
            submittedAt = System.currentTimeMillis() - 86400000L * 3,
            reviewedAt = System.currentTimeMillis() - 86400000L * 2
        )
    )
}
