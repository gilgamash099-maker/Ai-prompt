package com.example.data.generator

import com.example.data.model.ShortsCallToAction
import com.example.data.model.ShortsContentType
import com.example.data.model.ShortsDuration
import com.example.data.model.ShortsGeneratedResult
import com.example.data.model.ShortsHookStrategy
import com.example.data.model.ShortsPacingAudio
import com.example.data.model.ShortsSceneItem
import com.example.data.model.ShortsShotType
import com.example.data.model.UploadedScriptAnalysis
import com.example.data.model.YouTubeShortsForm

/**
 * Intelligent generator engine tailored for YouTube Shorts content creators.
 * Produces complete scene-by-scene storyboards, shot compositions, viral title hooks,
 * 9:16 vertical AI video generator prompts (Veo/Runway), and master prompts.
 */
object YouTubeShortsGenerator {

    fun generateResult(form: YouTubeShortsForm): ShortsGeneratedResult {
        val topic = if (form.topicInput.isNotBlank()) form.topicInput.trim() else getDefaultTopicFor(form.contentType)
        val viralTitles = generateViralTitles(topic, form.contentType, form.hookStrategy)
        val hook = generateHookSentence(topic, form.contentType, form.hookStrategy)
        val scenes = generateScenes(topic, form)
        val loopEnding = generateLoopEnding(hook, form.hookStrategy, form.callToAction)
        val hashtags = generateHashtags(form.contentType, topic)
        val description = generateDescription(topic, form, hashtags)
        val aiVideoPrompt = generateAiVideoPrompt(topic, form)
        val masterPrompt = generateMasterLlmPrompt(topic, form, hook, viralTitles)

        return ShortsGeneratedResult(
            topicTitle = topic,
            contentType = form.contentType,
            hookStrategy = form.hookStrategy,
            primaryShotType = form.primaryShotType,
            duration = form.duration,
            viralTitles = viralTitles,
            hookSentence = hook,
            scenes = scenes,
            loopEndingLine = loopEnding,
            recommendedHashtags = hashtags,
            videoDescription = description,
            aiVideoPrompt = aiVideoPrompt,
            masterLlmPrompt = masterPrompt
        )
    }

    private fun getDefaultTopicFor(contentType: ShortsContentType): String {
        return contentType.defaultTopic.ifEmpty { "Secret tips and viral hacks for ${contentType.displayName}" }
    }

    private fun generateViralTitles(
        topic: String,
        contentType: ShortsContentType,
        hook: ShortsHookStrategy
    ): List<String> {
        val cleanTopic = topic.take(35).replace(Regex("[^a-zA-Z0-9 ]"), "").trim()
        return listOf(
            "DO NOT Do This With $cleanTopic! ⚠️",
            "The Secret $cleanTopic Nobody Tells You 🤯",
            "I Tested $cleanTopic So You Don't Have To...",
            "Why $cleanTopic Changes EVERYTHING (Watch till end)",
            "99% Of People Get $cleanTopic WRONG ❌"
        )
    }

    private fun generateHookSentence(
        topic: String,
        contentType: ShortsContentType,
        hookStrategy: ShortsHookStrategy
    ): String {
        return when (hookStrategy) {
            ShortsHookStrategy.VISUAL_SHOCK ->
                "Wait—did that actually just happen?! Look at what happens to this $topic in 3 seconds flat."
            ShortsHookStrategy.CONTRARIAN_MYTH ->
                "Everything you've ever been told about $topic is 100% backward. Here is why."
            ShortsHookStrategy.CURIOSITY_GAP ->
                "Almost nobody knows about this hidden $topic secret, and once you see it, you can never unsee it."
            ShortsHookStrategy.SCROLL_STOPPER_WARNING ->
                "Stop scrolling right now if you care about $topic, because this will literally save you hours."
            ShortsHookStrategy.SEAMLESS_LOOP ->
                "...and that is the exact reason why everyone is obsessing over $topic right now!"
            ShortsHookStrategy.HIGH_STAKES_CHALLENGE ->
                "I gave myself exactly ${if (topic.length > 20) "30 seconds" else "60 seconds"} to prove whether $topic is actually real or pure hype."
            ShortsHookStrategy.IDENTITY_CALLOUT ->
                "If you are someone who works with $topic, you need to hear this before you make another move."
            ShortsHookStrategy.NEGATIVE_FRAMING ->
                "Whatever you do today, do NOT touch $topic until you know these 3 critical rules."
            ShortsHookStrategy.BEFORE_AFTER_CONTRAST ->
                "This was $topic before I discovered this trick... and look at what happens right after."
            ShortsHookStrategy.SECRET_HACK_LEAK ->
                "I probably shouldn't be sharing this, but here is the exact $topic hack the pros keep to themselves."
            ShortsHookStrategy.DATA_STAT_SHOCK ->
                "Over 87% of people fail with $topic simply because they skip this single 5-second step."
        }
    }

    private fun generateScenes(
        topic: String,
        form: YouTubeShortsForm
    ): List<ShortsSceneItem> {
        val secondary = form.secondaryShotTypes.toList()
        val shotA = form.primaryShotType
        val shotB = secondary.getOrNull(0) ?: ShortsShotType.FAST_BROLL
        val shotC = secondary.getOrNull(1) ?: ShortsShotType.EXTREME_MACRO
        val shotD = secondary.getOrNull(2) ?: ShortsShotType.JUMP_CUT_ZOOMS

        return when (form.duration) {
            ShortsDuration.SEC_10 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:03",
                    shotType = shotA,
                    visualAction = "Instant high-velocity micro-punch zoom. Unfiltered eye contact or dramatic prop action.",
                    onScreenCaptions = "WATCH CLOSELY 🚨",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Sub-bass boom + instant riser drop"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:03 - 0:10",
                    shotType = shotB,
                    visualAction = "Rapid reveal and micro-payoff. High-speed screen recording or tactile demo, cutting precisely to loop.",
                    onScreenCaptions = "DONE IN SECONDS ⚡",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Mechanical snap + infinite loop audio anchor"
                )
            )
            ShortsDuration.SEC_15 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:03",
                    shotType = shotA,
                    visualAction = "Immediate high-energy delivery straight to camera. 110% micro-punch zoom on opening verb.",
                    onScreenCaptions = "STOP SCROLLING ⚠️",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Heavy whoosh + bass impact on first visual beat"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:03 - 0:09",
                    shotType = shotB,
                    visualAction = "Fast visual demonstration. Hands-on rapid proof showing the core mechanism of $topic.",
                    onScreenCaptions = "LOOK AT THIS ⚡",
                    voiceoverLine = "Instead of doing it the hard way, you literally just trigger this one setting and watch what happens.",
                    audioSfx = "Mechanical click SFX + fast rising riser sweep"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:09 - 0:15",
                    shotType = shotC,
                    visualAction = "Culmination punch. Dynamic camera movement highlighting final result, then sudden cut for loop.",
                    onScreenCaptions = "SAVED YOU HOURS 🔥",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Cash register ding + seamless track loop anchor"
                )
            )
            ShortsDuration.SEC_30 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:03",
                    shotType = shotA,
                    visualAction = "The Retention Hook. Centered intense eye contact or high-energy physical prop intro.",
                    onScreenCaptions = "WAIT FOR IT... 🤯",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Sharp bass drop + vinyl stop SFX"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:03 - 0:09",
                    shotType = shotB,
                    visualAction = "The Problem & Agitation. Quick cutaway illustrating why standard methods fail horribly.",
                    onScreenCaptions = "99% DO THIS WRONG ❌",
                    voiceoverLine = "Most people waste weeks struggling with this because traditional advice completely ignores this key factor.",
                    audioSfx = "Fast whoosh + low tension riser synth"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:09 - 0:17",
                    shotType = shotC,
                    visualAction = "The Secret Breakdown. Extreme close-up or step-by-step UI reveal showing exact technique.",
                    onScreenCaptions = "THE SECRET FIX 💡",
                    voiceoverLine = "Here is the exact step: focus directly on this core technique and eliminate the other 90% of noise.",
                    audioSfx = "Double pop SFX + crisp keyboard clack"
                ),
                ShortsSceneItem(
                    sceneNumber = 4,
                    timestamp = "0:17 - 0:24",
                    shotType = shotD,
                    visualAction = "The Dramatic Proof. Side-by-side or live test proving instantaneous 10x improvement.",
                    onScreenCaptions = "UNBELIEVABLE RESULT 📈",
                    voiceoverLine = "Notice how the output instantly transforms the second you apply this simple tweak.",
                    audioSfx = "Upbeat synth riser + bass hit"
                ),
                ShortsSceneItem(
                    sceneNumber = 5,
                    timestamp = "0:24 - 0:30",
                    shotType = shotA,
                    visualAction = "The Closing Loop / Call to Action. Seamless transition back to the opening hook phrase.",
                    onScreenCaptions = "WHICH ONE ARE YOU? 💬",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Snappy reverb tail fading out right at second 29.8"
                )
            )
            ShortsDuration.SEC_60 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:04",
                    shotType = shotA,
                    visualAction = "The Irresistible Hook. Fast digital zoom punch-in with high-contrast text overlay.",
                    onScreenCaptions = "DON'T SKIP THIS 🚨",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Sub-bass boom + cinema whoosh"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:04 - 0:15",
                    shotType = shotB,
                    visualAction = "Context & Stakes. Rapid B-roll montage proving why this matters to the viewer right now.",
                    onScreenCaptions = "THE BIG MISTAKE 💥",
                    voiceoverLine = "For years, experts have been overcomplicating $topic. But if you look behind the scenes, the real pattern emerges.",
                    audioSfx = "Rhythmic clock ticking + ambient pad"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:15 - 0:28",
                    shotType = shotC,
                    visualAction = "Step 1 in Action. Tactile, hands-on demonstration with colored animated callout arrows.",
                    onScreenCaptions = "STEP 1: THE FOUNDATION 🛠️",
                    voiceoverLine = "First, strip away all the unnecessary steps and set up this exact framework right here.",
                    audioSfx = "Crisp mechanical clicks + whooshes on arrows"
                ),
                ShortsSceneItem(
                    sceneNumber = 4,
                    timestamp = "0:28 - 0:42",
                    shotType = shotD,
                    visualAction = "Step 2: The Core Multiplier. High-speed execution showing rapid progress in real time.",
                    onScreenCaptions = "STEP 2: THE MULTIPLIER 🚀",
                    voiceoverLine = "Next, connect this element directly to your workflow. This creates an automated feedback loop that does the heavy lifting.",
                    audioSfx = "Glitch transition sound + rising melody"
                ),
                ShortsSceneItem(
                    sceneNumber = 5,
                    timestamp = "0:42 - 0:52",
                    shotType = shotB,
                    visualAction = "The Proof & Reveal. Showcasing final outcome with high satisfaction aesthetics.",
                    onScreenCaptions = "FINAL RESULT 🤯",
                    voiceoverLine = "And just like that, you get the exact result in 60 seconds that used to take three hours.",
                    audioSfx = "Celebration chime / Level up SFX"
                ),
                ShortsSceneItem(
                    sceneNumber = 6,
                    timestamp = "0:52 - 1:00",
                    shotType = shotA,
                    visualAction = "The Viral Outro & Loop Hook. Creator points to screen while delivering seamless loop statement.",
                    onScreenCaptions = "DROP A COMMENT 💬",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Final beat drop resolving into loop rhythm"
                )
            )
            ShortsDuration.SEC_20 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:04",
                    shotType = shotA,
                    visualAction = "Immediate pattern interrupt. Micro-zoom on first word to break feed scroll rhythm.",
                    onScreenCaptions = "LOOK CLOSELY ⚠️",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Sharp bass drop + fast whoosh"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:04 - 0:14",
                    shotType = shotB,
                    visualAction = "Rapid-fire direct execution of $topic. Zero filler, displaying immediate visible transformation.",
                    onScreenCaptions = "THE 10X SHORTCUT ⚡",
                    voiceoverLine = "This one technique cuts all redundant steps and gives you 100% of the result in seconds.",
                    audioSfx = "Fast clock riser + UI clack SFX"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:14 - 0:20",
                    shotType = shotC,
                    visualAction = "Instant result reveal and punchy closing loop seamlessly transitioning back to the opening statement.",
                    onScreenCaptions = "SAVE FOR LATER 📌",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Pitched chime + seamless loop echo"
                )
            )
            ShortsDuration.SEC_45 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:03",
                    shotType = shotA,
                    visualAction = "High-energy hook addressing viewer pain point directly to camera.",
                    onScreenCaptions = "STOP WASTING TIME 🛑",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Heavy whoosh + bass impact"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:03 - 0:18",
                    shotType = shotB,
                    visualAction = "The Agitation & Trap. Fast B-roll montage demonstrating why common approaches to $topic backfire.",
                    onScreenCaptions = "THE COMMON TRAP ❌",
                    voiceoverLine = "Most people get stuck because they focus on the wrong step entirely.",
                    audioSfx = "Low tension ambient pad + vinyl scratch"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:18 - 0:34",
                    shotType = shotC,
                    visualAction = "The Breakthrough Solution. Live step-by-step breakdown demonstrating the exact solution.",
                    onScreenCaptions = "DO THIS INSTEAD 💡",
                    voiceoverLine = "Here is the blueprint: isolate this single core factor and watch everything click into place.",
                    audioSfx = "Double pop sound + ascending melody"
                ),
                ShortsSceneItem(
                    sceneNumber = 4,
                    timestamp = "0:34 - 0:45",
                    shotType = shotD,
                    visualAction = "Satisfying result payoff and high-converting CTA with loop hook.",
                    onScreenCaptions = "TRY THIS TODAY 🚀",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Victory chime + loop anchor SFX"
                )
            )
            ShortsDuration.SEC_90 -> listOf(
                ShortsSceneItem(
                    sceneNumber = 1,
                    timestamp = "0:00 - 0:05",
                    shotType = shotA,
                    visualAction = "Cinematic curiosity hook with dramatic text overlay and punch punch-in.",
                    onScreenCaptions = "PAY CLOSE ATTENTION 🚨",
                    voiceoverLine = generateHookSentence(topic, form.contentType, form.hookStrategy),
                    audioSfx = "Cinematic boom + rising riser"
                ),
                ShortsSceneItem(
                    sceneNumber = 2,
                    timestamp = "0:05 - 0:22",
                    shotType = shotB,
                    visualAction = "The Deep Context. Explaining the high stakes and why $topic is fundamentally misunderstood.",
                    onScreenCaptions = "WHY THIS MATTERS 🔍",
                    voiceoverLine = "To master $topic, you first have to unlearn the outdated advice circulating online.",
                    audioSfx = "Atmospheric synth + subtle pulse"
                ),
                ShortsSceneItem(
                    sceneNumber = 3,
                    timestamp = "0:22 - 0:45",
                    shotType = shotC,
                    visualAction = "Methodology Step 1 & 2. Deep-dive breakdown with macro close-ups and graphic overlays.",
                    onScreenCaptions = "THE EXACT PROTOCOL 🛠️",
                    voiceoverLine = "Step one: lock down the foundational setup. Step two: execute without overthinking the details.",
                    audioSfx = "Precision clicks + kinetic whooshes"
                ),
                ShortsSceneItem(
                    sceneNumber = 4,
                    timestamp = "0:45 - 1:12",
                    shotType = shotD,
                    visualAction = "Advanced Pro-Tips & Edge Cases. Pointing out the subtle nuances that separate amateurs from pros.",
                    onScreenCaptions = "PRO SECRETS 👑",
                    voiceoverLine = "The difference between good and world-class here comes down to this specific adjustment.",
                    audioSfx = "Deep bass swells + crisp transitions"
                ),
                ShortsSceneItem(
                    sceneNumber = 5,
                    timestamp = "1:12 - 1:30",
                    shotType = shotA,
                    visualAction = "Grand conclusion, proof of transformation, and audience retention loop back to start.",
                    onScreenCaptions = "WHICH STEP WILL YOU TRY? 💬",
                    voiceoverLine = generateOutroLine(form.callToAction),
                    audioSfx = "Grand finale chord + clean loop transition"
                )
            )
        }
    }

    private fun generateOutroLine(cta: ShortsCallToAction): String {
        return cta.calloutText
    }

    private fun generateLoopEnding(hook: String, hookStrategy: ShortsHookStrategy, cta: ShortsCallToAction): String {
        return if (hookStrategy == ShortsHookStrategy.SEAMLESS_LOOP || cta == ShortsCallToAction.SEAMLESS_LOOP_NO_CTA) {
            "And that is the exact reason why..."
        } else {
            cta.calloutText
        }
    }

    private fun generateHashtags(contentType: ShortsContentType, topic: String): List<String> {
        val base = listOf("#Shorts", "#YouTubeShorts", "#viral", "#fyp")
        val nicheTags = if (contentType.defaultHashtags.isNotEmpty()) {
            contentType.defaultHashtags
        } else {
            listOf("#${contentType.id}", "#${contentType.displayName.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()}")
        }
        return (base + nicheTags).take(8)
    }

    private fun generateDescription(topic: String, form: YouTubeShortsForm, hashtags: List<String>): String {
        return """
            In this Short: How to master $topic in under ${form.duration.seconds} seconds! 
            
            🎬 Visual Style: ${form.primaryShotType.displayName} + ${form.secondaryShotTypes.joinToString { it.displayName }}
            ⚡ Hook Strategy: ${form.hookStrategy.displayName}
            🎵 Audio Vibe: ${form.pacingAudio.displayName} (${form.pacingAudio.bpmRange})
            
            ${hashtags.joinToString(" ")}
        """.trimIndent()
    }

    private fun generateAiVideoPrompt(topic: String, form: YouTubeShortsForm): String {
        val shotName = form.primaryShotType.cameraDirection
        val secondaryDirections = form.secondaryShotTypes.joinToString("; ") { "${it.displayName}: ${it.cameraDirection}" }

        return """
            Cinematic 9:16 vertical video prompt for $topic.
            [Framing & Aspect Ratio]: 9:16 portrait vertical framing, mobile viewport composition, centered action zone.
            [Primary Camera Direction]: $shotName
            [Secondary Shot Progression]: $secondaryDirections
            [Lighting & Grading]: High-contrast studio rim lighting, 5600K balanced daylight, crisp subject-background separation, deep blacks, no muddy shadows.
            [Pacing & Motion]: ${form.pacingAudio.description}, dynamic motion blur on fast pans, zero jitter, pristine 60fps clarity.
            [Visual Content]: Subject vividly demonstrating $topic with crisp, tactile clarity. Dynamic foreground interaction, clean modern backdrop.
            [Negative Prompt]: Low resolution, horizontal black bars, blurry textures, distorted hands, washed out color, watermark, compression artifacts.
        """.trimIndent()
    }

    private fun generateMasterLlmPrompt(
        topic: String,
        form: YouTubeShortsForm,
        hook: String,
        titles: List<String>
    ): String {
        return """
            Act as an elite, multi-million view YouTube Shorts producer and algorithmic retention expert.
            
            [OBJECTIVE]:
            Create 5 viral variations of a YouTube Short script about: "$topic"
            
            [CREATOR SPECIFICATIONS]:
            - Niche / Genre: ${form.contentType.displayName} (${form.contentType.emoji})
            - Target Duration: ${form.duration.seconds} seconds (~${form.duration.targetWords})
            - Primary Camera Shot: ${form.primaryShotType.displayName} (${form.primaryShotType.cameraDirection})
            - Secondary Shot Types: ${form.secondaryShotTypes.joinToString { it.displayName }}
            - Retention Hook Strategy: ${form.hookStrategy.displayName} (Must capture attention within the first 2.5 seconds)
            - Pacing & Audio Design: ${form.pacingAudio.displayName} - ${form.pacingAudio.description}
            - End Call-to-Action: ${form.callToAction.displayName} (${form.callToAction.calloutText})
            - Target Audience: ${form.targetAudience}
            ${if (form.customNotes.isNotBlank()) "- Creator Special Notes: ${form.customNotes}" else ""}
            
            [STRUCTURE REQUIREMENTS FOR EACH VARIATION]:
            1. Viral Title Suggestion (under 45 characters with high CTR emotional trigger)
            2. The 0-3s Hook Script with precise physical action & visual cue
            3. Beat-by-Beat Scene Table:
               | Timestamp | Shot Type & Angle | Visual Action & Text Overlay | SFX / Audio Cue | Voiceover Line |
            4. Outro & Loop Connection (Ensure the final sentence links back to the hook for seamless loop watch time)
            5. Optimal 9:16 Visual Prompt for generative B-roll (Veo / Runway Gen-3)
            
            Strictly avoid conversational pleasantries, channel intros ("Hey guys, welcome back!"), or slow fade-ins. The first word spoken must be the hook.
        """.trimIndent()
    }

    /**
     * Performs an algorithmic retention & structure overview analysis of a user-uploaded script file.
     */
    fun analyzeUploadedScript(
        fileName: String,
        fileSizeBytes: Long,
        text: String
    ): UploadedScriptAnalysis {
        val cleanText = text.trim()
        val words = cleanText.split(Regex("\\s+")).filter { it.isNotBlank() }
        val wordCount = words.size
        val charCount = cleanText.length
        val estimatedSec = ((wordCount.toFloat() / 145f) * 60f).toInt().coerceAtLeast(5)

        val fileSizeFormatted = when {
            fileSizeBytes < 1024 -> "$fileSizeBytes B"
            fileSizeBytes < 1024 * 1024 -> "${fileSizeBytes / 1024} KB"
            else -> String.format("%.1f MB", fileSizeBytes / (1024f * 1024f))
        }

        // Pacing Purity Grade
        val pacingGrade = when {
            wordCount <= 45 -> "⚡ Ultra-Fast 15-20s Pacing (90%+ Predicted Replay Rate)"
            wordCount <= 110 -> "🎯 30-40s Optimal Retention Sweet Spot"
            wordCount <= 155 -> "⏱️ 50-60s Full-Length Shorts (Requires Dense B-Roll Cuts)"
            else -> "⚠️ Over 60s Duration (~${estimatedSec}s) — Trimming Recommended for Shorts"
        }

        // Hook Evaluation
        val firstSentence = cleanText.split(Regex("[.!?\n]")).firstOrNull { it.isNotBlank() } ?: ""
        val lowerFirst = firstSentence.lowercase()
        var hookScore = 65
        val hookTips = mutableListOf<String>()

        val fillerStarters = listOf("hey guys", "hello guys", "today i'm", "today we are", "welcome back", "in this video", "so basically", "i wanted to share")
        if (fillerStarters.any { lowerFirst.startsWith(it) }) {
            hookScore -= 25
            hookTips.add("Delete greeting opener ('$firstSentence'). Start directly with the inciting controversy or mystery.")
        } else {
            hookScore += 10
        }

        val powerKeywords = listOf("secret", "stop", "never", "mistake", "everyone thinks", "cheat code", "why", "truth", "crazy", "warning", "hack", "nobody tells", "hidden", "ai", "actually")
        if (powerKeywords.any { lowerFirst.contains(it) }) {
            hookScore += 15
        } else {
            hookTips.add("Inject an curiosity trigger word into line 1 (e.g., 'The biggest mistake...', 'Nobody is talking about...').")
        }

        if (firstSentence.split(" ").size in 4..12) {
            hookScore += 10
        } else if (firstSentence.split(" ").size > 16) {
            hookScore -= 10
            hookTips.add("Shorten first sentence to under 12 words so viewer reads it in the first 2 seconds.")
        }

        hookScore = hookScore.coerceIn(20, 98)

        val hookFeedback = when {
            hookScore >= 85 -> "🔥 High-Octane Hook ($hookScore/100): Excellent urgency and immediate premise delivery."
            hookScore >= 65 -> "⚡ Strong Hook ($hookScore/100): Good clarity, can be sharpened with a stronger pattern-interrupt."
            else -> "⚠️ Weak Hook ($hookScore/100): High scroll-away risk. Opening requires instant sensory intrigue."
        }

        // Detect Niche from text content
        val lowerAll = cleanText.lowercase()
        val detectedNiche = ShortsContentType.values().firstOrNull { niche ->
            val keywords = when (niche) {
                ShortsContentType.TECH_GADGETS -> listOf("phone", "tech", "gadget", "apple", "samsung", "specs", "device")
                ShortsContentType.CODING_DEV -> listOf("code", "programming", "developer", "python", "javascript", "bug", "software")
                ShortsContentType.FITNESS_NUTRITION, ShortsContentType.CALISTHENICS -> listOf("workout", "muscle", "gym", "exercise", "training", "reps", "fitness")
                ShortsContentType.SIDE_HUSTLES, ShortsContentType.FINANCE_WEALTH -> listOf("money", "dollar", "income", "passive", "business", "crypto", "rich", "sales")
                ShortsContentType.AI_TOOLS -> listOf("ai", "chatgpt", "midjourney", "prompt", "generator", "automation", "llm")
                ShortsContentType.MOTIVATION_MINDSET -> listOf("habit", "focus", "routine", "time", "discipline", "productivity")
                ShortsContentType.STORYTELLING_CRIME -> listOf("mystery", "murder", "unsolved", "police", "case", "disappeared", "investigation")
                ShortsContentType.COOKING_FOOD -> listOf("recipe", "cook", "food", "kitchen", "taste", "delicious", "pan")
                ShortsContentType.GAMING_MOMENTS -> listOf("game", "player", "clutch", "fps", "skin", "level", "boss", "gta")
                ShortsContentType.PSYCHOLOGY_FACTS -> listOf("psychology", "manipulation", "mind", "trick", "behavior", "influence")
                ShortsContentType.ANIME_MANGA -> listOf("anime", "manga", "character", "power", "naruto", "shonen", "episode")
                ShortsContentType.BIOHACKING_LONGEVITY -> listOf("breath", "peace", "meditation", "calm", "anxiety", "mindful")
                else -> listOf(niche.id.replace("_", " "))
            }
            keywords.any { lowerAll.contains(it) }
        } ?: ShortsContentType.TECH_GADGETS

        val recommendedScenes = when {
            estimatedSec <= 20 -> 3
            estimatedSec <= 40 -> 5
            else -> 6
        }

        val retentionTips = mutableListOf<String>()
        retentionTips.addAll(hookTips)
        retentionTips.add("Cut visual shot angle every ${if (estimatedSec <= 30) "1.8" else "2.5"} seconds to prevent subconscious swipe-away.")
        retentionTips.add("Apply high-contrast kinetic bold subtitles with highlighted keywords.")
        retentionTips.add("Loop ending strategy: connect the closing sentence back into the very first hook line.")

        return UploadedScriptAnalysis(
            fileName = fileName,
            fileSizeFormatted = fileSizeFormatted,
            rawText = cleanText,
            wordCount = wordCount,
            characterCount = charCount,
            estimatedDurationSeconds = estimatedSec,
            pacingPurityGrade = pacingGrade,
            viralHookScore = hookScore,
            hookFeedback = hookFeedback,
            detectedNiche = detectedNiche,
            recommendedSceneCount = recommendedScenes,
            retentionTips = retentionTips
        )
    }
}
