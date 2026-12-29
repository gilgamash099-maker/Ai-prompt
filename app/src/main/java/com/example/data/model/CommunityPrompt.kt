package com.example.data.model

import com.example.data.local.CommunityPromptEntity
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class PromptComment(
    val id: String = UUID.randomUUID().toString(),
    val author: String = "Anonymous",
    val comment: String,
    val timestamp: Long = System.currentTimeMillis()
)

object CommunityPromptCategories {
    val ALL = "All"
    val CODING = "Coding & Engineering"
    val CREATIVE = "Creative Writing"
    val MARKETING = "Marketing & SEO"
    val PRODUCTIVITY = "Productivity & Workflows"
    val ACADEMIC = "Academic & Research"
    val SYSTEM_DESIGN = "System Directives & Roleplay"
    val VIDEO_VISUAL = "Video & Visual AI"

    val LIST = listOf(
        ALL,
        CODING,
        CREATIVE,
        MARKETING,
        PRODUCTIVITY,
        ACADEMIC,
        SYSTEM_DESIGN,
        VIDEO_VISUAL
    )
}

object CommunityPromptJsonConverter {
    fun parseComments(json: String): List<PromptComment> {
        if (json.isBlank()) return emptyList()
        return try {
            val array = JSONArray(json)
            val list = mutableListOf<PromptComment>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    PromptComment(
                        id = obj.optString("id", UUID.randomUUID().toString()),
                        author = obj.optString("author", "Anonymous"),
                        comment = obj.optString("comment", ""),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis())
                    )
                )
            }
            list
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun serializeComments(comments: List<PromptComment>): String {
        val array = JSONArray()
        for (c in comments) {
            val obj = JSONObject().apply {
                put("id", c.id)
                put("author", c.author)
                put("comment", c.comment)
                put("timestamp", c.timestamp)
            }
            array.put(obj)
        }
        return array.toString()
    }
}

object DefaultCommunityPrompts {
    val INITIAL_COMMUNITY_PROMPTS: List<CommunityPromptEntity> = listOf(
        CommunityPromptEntity(
            id = "comm_1",
            title = "Zero-Shot Production Bug Triager & Root Cause Analyzer",
            promptText = """Act as a Principal Systems Reliability Engineer. Given a crash log or exception trace, execute a 4-step diagnostic protocol:
1. Isolate the failure point to exact function stack and failing invariant.
2. Formulate 3 distinct hypotheses ranked by likelihood with testable proofs.
3. Provide an immediate defensive hotfix with minimal blast radius.
4. Draft a long-term architectural safeguard (e.g. idempotency key, circuit breaker, or type boundary).
Output format: Markdown with strict section headers and unified diffs.""".trimIndent(),
            originalInput = "Analyze this bug crash log and fix it",
            category = CommunityPromptCategories.CODING,
            tags = "coding, debugging, architecture, backend",
            authorName = "DevOpsWhiz",
            isAnonymous = false,
            rating = 4.9f,
            ratingCount = 38,
            userRating = 0,
            upvotes = 94,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "SRE_Lead",
                        comment = "Used this during an outage and saved at least 45 minutes of root cause triage!",
                        timestamp = System.currentTimeMillis() - 86400000L * 2
                    ),
                    PromptComment(
                        author = "Anonymous",
                        comment = "The unified diff output format is super clean and works great with Gemini 1.5 Pro.",
                        timestamp = System.currentTimeMillis() - 86400000L
                    )
                )
            ),
            shareCount = 42,
            timestamp = System.currentTimeMillis() - 86400000L * 3
        ),
        CommunityPromptEntity(
            id = "comm_2",
            title = "Cinematic Storyteller & Sensory Worldbuilding Engine",
            promptText = """Adopt the persona of a Nebula Award-winning speculative fiction author. Transform the provided premise into an immersive opening scene utilizing evocative micro-sensory details (tactile textures, ambient audio acoustics, olfactory cues, and shifting volumetric light).
Maintain a tight third-person limited POV. Avoid expository info-dumping; ground world lore entirely within immediate tactile actions and character stakes. End with an unresolved tension anchor.""".trimIndent(),
            originalInput = "Write a sci-fi scene about a lonely watchman on an abandoned moon",
            category = CommunityPromptCategories.CREATIVE,
            tags = "creative, sci-fi, storytelling, worldbuilding",
            authorName = "Anonymous",
            isAnonymous = true,
            rating = 4.8f,
            ratingCount = 29,
            userRating = 0,
            upvotes = 76,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "NovelDraft",
                        comment = "The sensory light and sound cues turn basic drafts into pure poetry.",
                        timestamp = System.currentTimeMillis() - 86400000L * 2
                    )
                )
            ),
            shareCount = 31,
            timestamp = System.currentTimeMillis() - 86400000L * 4
        ),
        CommunityPromptEntity(
            id = "comm_3",
            title = "High-Converting SaaS Landing Page Value Proposition Matrix",
            promptText = """Act as a Fortune 500 Product Marketing Director and Direct-Response Copywriter. Deconstruct the product description into:
1. Above-the-fold Hero H1 headline (under 8 words, bold benefit driven) + H2 subhead that removes friction.
2. 3 High-Impact Value Pillars with quantified Before-and-After contrasts.
3. Objection-killing FAQ addressing pricing, migration friction, and time-to-value.
4. Two contrasting CTA button copy options: low commitment (curiosity) vs high intent (transformation).""".trimIndent(),
            originalInput = "Write a landing page for my new productivity tool",
            category = CommunityPromptCategories.MARKETING,
            tags = "marketing, copywriting, saas, conversion",
            authorName = "GrowthHacker99",
            isAnonymous = false,
            rating = 5.0f,
            ratingCount = 52,
            userRating = 0,
            upvotes = 143,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "ProductGuy",
                        comment = "Our conversion rate jumped 28% after rewriting our hero section with this exact prompt.",
                        timestamp = System.currentTimeMillis() - 86400000L * 3
                    )
                )
            ),
            shareCount = 89,
            timestamp = System.currentTimeMillis() - 86400000L * 5
        ),
        CommunityPromptEntity(
            id = "comm_4",
            title = "First-Principles Executive Meeting Synthesis & Action Grid",
            promptText = """You are a McKinsey-trained Chief of Staff. Distill the following raw meeting transcript or discussion notes into an actionable executive brief:
- Strategic Context & Decision Log: Key decisions made with explicit rationale.
- Action Item Matrix: Owner, Deliverable, Exact Deadline, and Blockers/Dependencies.
- Dissenting Views & Unresolved Risks: Nuances or counter-arguments raised.
- Next Milestone: Single operational metric that defines success for this sprint.
Format with clean tables and high-signal bullet points.""".trimIndent(),
            originalInput = "Summarize our weekly team sync notes",
            category = CommunityPromptCategories.PRODUCTIVITY,
            tags = "productivity, executive, meetings, action-items",
            authorName = "Anonymous",
            isAnonymous = true,
            rating = 4.7f,
            ratingCount = 24,
            userRating = 0,
            upvotes = 62,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "ChiefOfStaff",
                        comment = "Turns 45-minute meandering calls into crisp 1-page action plans.",
                        timestamp = System.currentTimeMillis() - 86400000L
                    )
                )
            ),
            shareCount = 27,
            timestamp = System.currentTimeMillis() - 86400000L * 6
        ),
        CommunityPromptEntity(
            id = "comm_5",
            title = "Chain-of-Thought Meta-Prompt Optimizer (Self-Reflective)",
            promptText = """Analyze the input prompt through the lens of prompt engineering principles (Role, Context, Task, Constraints, Few-Shot Demonstrations, and Evaluation Metric).
Diagnose ambiguities, missing boundaries, and potential hallucinations.
Then, generate the ultimate optimized prompt including:
- Clarified Persona & Domain Scope
- Step-by-step Chain-of-Thought execution guidance
- Strict Output Schema & Negative Directives (what NOT to do)
- 1 Exemplar demonstration illustrating ideal formatting.""".trimIndent(),
            originalInput = "Make a prompt to write cold emails",
            category = CommunityPromptCategories.SYSTEM_DESIGN,
            tags = "system, meta-prompting, chain-of-thought, reasoning",
            authorName = "PromptScientist",
            isAnonymous = false,
            rating = 4.9f,
            ratingCount = 67,
            userRating = 0,
            upvotes = 188,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "AI_Builder",
                        comment = "The meta-prompting framework here produces prompts that perform 10x better in Claude and Gemini.",
                        timestamp = System.currentTimeMillis() - 86400000L * 4
                    )
                )
            ),
            shareCount = 115,
            timestamp = System.currentTimeMillis() - 86400000L * 7
        ),
        CommunityPromptEntity(
            id = "comm_6",
            title = "Photorealistic Video Prompt Architect for Sora & Gen-3",
            promptText = """Act as an award-winning Director of Photography. Generate a production-ready AI video prompt adhering to kinematic parameters:
- Camera Movement: Exact mechanical movement (e.g. Steadicam tracking push-in, low-angle Dutch roll).
- Lighting & Optics: Lens focal length (e.g. 35mm anamorphic), aperture (f/1.8), golden hour volumetric bounce, shallow depth of field.
- Subject & Action: Micro-choreography, dynamic textile physics, and particle dynamics.
- Atmosphere & Color Grade: Kodachrome 64 color temperature, moody contrast, organic film grain.
Avoid CGI buzzwords; describe tangible physical phenomena.""".trimIndent(),
            originalInput = "Make a video of a girl in neon rain in Tokyo",
            category = CommunityPromptCategories.VIDEO_VISUAL,
            tags = "video, visual, cinematography, optics, runway",
            authorName = "Anonymous",
            isAnonymous = true,
            rating = 4.8f,
            ratingCount = 41,
            userRating = 0,
            upvotes = 109,
            commentsJson = CommunityPromptJsonConverter.serializeComments(
                listOf(
                    PromptComment(
                        author = "FilmBuff",
                        comment = "Gen-3 and Kling video models love this exact camera motion syntax.",
                        timestamp = System.currentTimeMillis() - 86400000L * 2
                    )
                )
            ),
            shareCount = 64,
            timestamp = System.currentTimeMillis() - 86400000L * 8
        )
    )
}
