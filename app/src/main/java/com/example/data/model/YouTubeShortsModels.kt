package com.example.data.model

// ShortsContentType is defined in ShortsContentType.kt (56 niches)


/**
 * Cinematography & Shot Types specifically optimized for 9:16 vertical shorts retention
 */
enum class ShortsShotType(
    val id: String,
    val displayName: String,
    val emoji: String,
    val cameraDirection: String,
    val retentionPurpose: String
) {
    TALKING_HEAD(
        id = "talking_head",
        displayName = "Talking Head (Direct-to-Camera)",
        emoji = "👤",
        cameraDirection = "Eye-level 50mm lens, centered vertical framing, intense eye contact with alternating 110% micro-punch zooms on key words.",
        retentionPurpose = "Builds creator intimacy and direct parasocial engagement"
    ),
    FAST_BROLL(
        id = "fast_broll",
        displayName = "Fast B-Roll Montage",
        emoji = "⚡",
        cameraDirection = "Rapid-fire 1.2 to 2.0 second cutaways showcasing dynamic actions, object interactions, and environment context.",
        retentionPurpose = "Eliminates visual fatigue by resetting the viewer's dopamine every 2 seconds"
    ),
    POV_HANDS_ON(
        id = "pov_hands_on",
        displayName = "POV / First-Person Cam",
        emoji = "👁️",
        cameraDirection = "Chest-mount or over-the-shoulder 16mm wide-angle looking directly down at the creator's hands operating tools or devices.",
        retentionPurpose = "Places the viewer directly in the creator's shoes"
    ),
    EXTREME_MACRO(
        id = "extreme_macro",
        displayName = "Extreme Macro Close-Up",
        emoji = "🔍",
        cameraDirection = "Probe lens or macro optics focused on minute textures: switch actuation, screen pixels, bubbling liquid, or pupil dilation.",
        retentionPurpose = "Produces visceral sensory ASMR curiosity"
    ),
    DYNAMIC_TRACKING(
        id = "dynamic_tracking",
        displayName = "Dynamic Push-In Tracking",
        emoji = "🏃",
        cameraDirection = "Gimbal or dolly pushing forcefully into the subject while subject walks forward, creating relentless forward velocity.",
        retentionPurpose = "Maintains kinetic pacing and prevents viewer swipe-away"
    ),
    OVERHEAD_FLATLAY(
        id = "overhead_flatlay",
        displayName = "Overhead 90° Flatlay",
        emoji = "🚁",
        cameraDirection = "Bird's-eye 90-degree straight down angle of an impeccably organized desk, workbench, cutting board, or floor canvas.",
        retentionPurpose = "Clean geometric visual satisfaction and step-by-step clarity"
    ),
    SCREEN_RECORD_PIP(
        id = "screen_record_pip",
        displayName = "Screen Record + Face PiP",
        emoji = "📱",
        cameraDirection = "Crystal-clear high-DPI 9:16 mobile/desktop screen recording with animated cursor spotlight and floating circular facecam.",
        retentionPurpose = "Essential for tech, dev, finance, and software tutorials"
    ),
    SPLIT_SCREEN_DUET(
        id = "split_screen_duet",
        displayName = "Split Screen / Duet Style",
        emoji = "👥",
        cameraDirection = "Horizontal 50/50 split (Top: Viral reference video, Bottom: Creator reaction/commentary) or side-by-side comparison.",
        retentionPurpose = "Leverages trending viral hooks and side-by-side contrast"
    ),
    CINEMATIC_SLOWMO(
        id = "cinematic_slowmo",
        displayName = "120fps Cinematic Slow-Mo",
        emoji = "🎬",
        cameraDirection = "High-speed 120fps recording capturing water splashes, spark showers, fabric flutter, or dramatic turnarounds in dreamy motion.",
        retentionPurpose = "Cinematic prestige and aesthetic eye candy"
    ),
    KINETIC_TEXT_FOCUS(
        id = "kinetic_text_focus",
        displayName = "Kinetic Text / Hormozi Subtitles",
        emoji = "🔤",
        cameraDirection = "Centered frame with oversized, high-contrast dynamic captions popping on screen 1-2 words at a time with colored highlights.",
        retentionPurpose = "Allows 100% video comprehension on mute and locks viewer gaze"
    ),
    JUMP_CUT_ZOOMS(
        id = "jump_cut_zooms",
        displayName = "Jump-Cut Micro-Zooms",
        emoji = "📐",
        cameraDirection = "Stationary camera with abrupt 5% to 15% digital punch zooms synchronized to every phrase boundary or comedic beat.",
        retentionPurpose = "Artificial motion simulator that mimics high-budget multi-cam setups"
    ),
    BROLL_DRONE_ORBIT(
        id = "broll_drone_orbit",
        displayName = "Cinematic Drone / Overhead Orbit",
        emoji = "🛰️",
        cameraDirection = "Sweeping 360-degree aerial orbit with birds-eye perspective diving into ground level subject.",
        retentionPurpose = "Epic scale and high production value perception"
    ),
    SPLIT_TRIPLE_GRID(
        id = "split_triple_grid",
        displayName = "Dynamic Split 3-Way Grid",
        emoji = "🔲",
        cameraDirection = "Three stacked vertical tiers showing simultaneous reaction, detail angle, and live screen capture.",
        retentionPurpose = "Multi-stimulus layout that prevents eye fatigue"
    ),
    STOP_MOTION_SNAP(
        id = "stop_motion_snap",
        displayName = "Snappy Stop-Motion Assembly",
        emoji = "⏱️",
        cameraDirection = "Frame-by-frame object snapping into position with tactile physical motion and click SFX.",
        retentionPurpose = "Deeply satisfying visual rhythm that sparks curiosity"
    ),
    POV_BODYCAM(
        id = "pov_bodycam",
        displayName = "POV Ultra-Wide Chestcam",
        emoji = "🎦",
        cameraDirection = "Chest-mounted wide angle placing the viewer directly in the creator's shoes looking down at their hands.",
        retentionPurpose = "Immersive first-person perspective that hooks raw attention"
    ),
    MACRO_MICROSCOPE(
        id = "macro_microscope",
        displayName = "Extreme Macro / Microscope Detail",
        emoji = "🔬",
        cameraDirection = "Ultra macro probe lens sliding across tiny textures, electronic circuits, or microscopic droplets.",
        retentionPurpose = "Hypnotic visual novelty that viewers have never seen up close"
    )
}

/**
 * Retention Hook Strategies for the critical first 3 seconds
 */
enum class ShortsHookStrategy(
    val id: String,
    val displayName: String,
    val emoji: String,
    val description: String,
    val exampleTemplate: String
) {
    VISUAL_SHOCK(
        id = "visual_shock",
        displayName = "Visual Shock / In Medias Res",
        emoji = "💥",
        description = "Starts directly in the middle of chaotic action or bizarre visual before any greeting.",
        exampleTemplate = "[Visual: Sparks fly / Phone dropped in ice water / Object smashed] 'Wait—did that actually just happen?!'"
    ),
    CONTRARIAN_MYTH(
        id = "contrarian_myth",
        displayName = "Contrarian Myth Buster",
        emoji = "❌",
        description = "Directly contradicts popular wisdom to trigger instant cognitive dissonance.",
        exampleTemplate = "'Everything you were taught about {TOPIC} is completely backward. Here is why...'"
    ),
    CURIOSITY_GAP(
        id = "curiosity_gap",
        displayName = "The Forbidden Curiosity Gap",
        emoji = "🤯",
        description = "Teases a hidden secret that viewers feel FOMO if they scroll past.",
        exampleTemplate = "'Almost nobody knows about this hidden {TOPIC} trick, and once you see it, you can't unsee it...'"
    ),
    SCROLL_STOPPER_WARNING(
        id = "scroll_stopper",
        displayName = "Urgent Scroll-Stopper Warning",
        emoji = "⚠️",
        description = "Commands the viewer directly to halt their scrolling feed immediately.",
        exampleTemplate = "'Stop scrolling if you {DO_HABIT}. Because in the next 30 seconds, this will save you hours...'"
    ),
    SEAMLESS_LOOP(
        id = "seamless_loop",
        displayName = "The Infinite Seamless Loop",
        emoji = "🔄",
        description = "Crafts the final sentence of the script to flow seamlessly into the opening line for 130%+ retention.",
        exampleTemplate = "[Outro]: 'And that is the exact reason why...' -> [Hook]: '...nobody can ever stop talking about this!'"
    ),
    HIGH_STAKES_CHALLENGE(
        id = "challenge",
        displayName = "High-Stakes 24h Challenge",
        emoji = "🎯",
        description = "Establishes an extreme constraint or ticking time bomb.",
        exampleTemplate = "'I gave myself exactly 60 seconds to prove that {TOPIC} can actually be solved...'"
    ),
    IDENTITY_CALLOUT(
        id = "identity_callout",
        displayName = "Niche Identity Callout",
        emoji = "🎯",
        description = "Directly singles out an audience demographic for instant emotional identification.",
        exampleTemplate = "'If you are an engineer, developer, or creator, you need to hear this before tomorrow...'"
    ),
    NEGATIVE_FRAMING(
        id = "negative_framing",
        displayName = "The #1 Deadly Mistake",
        emoji = "🛑",
        description = "Warns about a catastrophic error people make without realizing it.",
        exampleTemplate = "'The single biggest mistake 99% of people make when {TOPIC} that ruins everything...'"
    ),
    BEFORE_AFTER_CONTRAST(
        id = "before_after_contrast",
        displayName = "Extreme Before vs After",
        emoji = "⚡",
        description = "Instant visual split-screen demonstrating rapid transformation.",
        exampleTemplate = "'Here is what happens when you do {TOPIC} for 30 days straight with zero shortcuts...'"
    ),
    SECRET_HACK_LEAK(
        id = "secret_hack_leak",
        displayName = "The Leaked Industry Secret",
        emoji = "🤫",
        description = "Insider secret that feels confidential and urgent.",
        exampleTemplate = "'Insiders will hate me for showing you this {TOPIC} hack, but here is how the pros actually do it...'"
    ),
    DATA_STAT_SHOCK(
        id = "data_stat_shock",
        displayName = "Shocking Statistical Proof",
        emoji = "📊",
        description = "Cites surprising data that shatters assumptions.",
        exampleTemplate = "'94% of people fail this exact step in {TOPIC}—here is the 6% formula that works...'"
    )
}

/**
 * YouTube Shorts Duration
 */
enum class ShortsDuration(
    val id: String,
    val displayName: String,
    val seconds: Int,
    val targetWords: String,
    val description: String
) {
    SEC_10(
        id = "10s",
        displayName = "10 Seconds",
        seconds = 10,
        targetWords = "20-28 words",
        description = "Hyper-fast ultra-viral micro hook with instant punchline and infinite loopability"
    ),
    SEC_15(
        id = "15s",
        displayName = "15 Seconds",
        seconds = 15,
        targetWords = "35-45 words",
        description = "Maximum velocity, instant loopability, highest completion rate algorithmically"
    ),
    SEC_20(
        id = "20s",
        displayName = "20 Seconds",
        seconds = 20,
        targetWords = "50-60 words",
        description = "Punchy viral format with instant punchline and high re-watch rate"
    ),
    SEC_30(
        id = "30s",
        displayName = "30 Seconds",
        seconds = 30,
        targetWords = "75-90 words",
        description = "The gold standard sweet spot for viral balance of value and retention"
    ),
    SEC_45(
        id = "45s",
        displayName = "45 Seconds",
        seconds = 45,
        targetWords = "110-125 words",
        description = "Balanced deep-dive with demonstration, proof, and narrative payoff"
    ),
    SEC_60(
        id = "60s",
        displayName = "60 Seconds",
        seconds = 60,
        targetWords = "140-160 words",
        description = "In-depth step-by-step breakdown or complete narrative payoff"
    ),
    SEC_90(
        id = "90s",
        displayName = "90 Seconds",
        seconds = 90,
        targetWords = "210-240 words",
        description = "Full mini-documentary vertical reel format for high-retention storytelling"
    )
}

/**
 * Audio, Pacing & Sound Design
 */
enum class ShortsPacingAudio(
    val id: String,
    val displayName: String,
    val emoji: String,
    val bpmRange: String,
    val description: String
) {
    HIGH_ENERGY_PHONK(
        id = "phonk",
        displayName = "High-Energy Phonk / Trap",
        emoji = "🔥",
        bpmRange = "135-145 BPM",
        description = "Heavy distorted 808 bass, drift phonk bells, aggressive momentum for tech & fitness"
    ),
    LOFI_CHILL(
        id = "lofi",
        displayName = "Lo-Fi Aesthetic Chill",
        emoji = "☕",
        bpmRange = "75-85 BPM",
        description = "Warm vinyl crackle, gentle Rhodes chords, intimate storytelling and coding focus"
    ),
    CINEMATIC_ORCHESTRAL(
        id = "orchestral",
        displayName = "Cinematic Orchestral Swell",
        emoji = "🎻",
        bpmRange = "110-130 BPM",
        description = "Building brass and epic strings for dramatic discoveries and cinematic payoff"
    ),
    CYBERPUNK_SYNTH(
        id = "cyberpunk",
        displayName = "Cyberpunk Darksynth Pulse",
        emoji = "⚡",
        bpmRange = "128-140 BPM",
        description = "Analog bass arp, neon grit, driving tempo for futuristic and gaming topics"
    ),
    KINETIC_SFX_ONLY(
        id = "kinetic_sfx",
        displayName = "Kinetic Sound Design (Foley + SFX)",
        emoji = "💥",
        bpmRange = "Dynamic SFX",
        description = "Subtle background pad + snappy whooshes, mechanical clicks, cash chimes, and bass booms"
    ),
    MINIMAL_ASMR_CLICKS(
        id = "asmr_clicks",
        displayName = "ASMR Foley & Crisp Clicks",
        emoji = "🎧",
        bpmRange = "Pure Foley",
        description = "Ultra-crisp satisfying clicks, paper tearing, typing, and zero distracting music"
    ),
    DRAMATIC_SUSPENSE(
        id = "suspense",
        displayName = "Cinematic Dark Suspense",
        emoji = "⏳",
        bpmRange = "Ticking Riser",
        description = "Clock ticking riser, atmospheric horror drone, sudden dead silence right before the twist"
    ),
    TRENDING_UPBEAT(
        id = "upbeat_pop",
        displayName = "Trending Synthwave / Pop",
        emoji = "✨",
        bpmRange = "115-125 BPM",
        description = "Bouncy synth bass, cheerful punchy rhythm, great for hacks and lifestyle"
    ),
    TRAP_DRILL_HIHATS(
        id = "trap_drill",
        displayName = "Rapid Drill & Glitch Hop",
        emoji = "🥁",
        bpmRange = "140 BPM",
        description = "Stuttering hi-hats, sub drops, high dopamine beat transitions"
    ),
    ACOUSTIC_WARM_VIBE(
        id = "acoustic_warm",
        displayName = "Warm Acoustic Fingerpicking",
        emoji = "🎸",
        bpmRange = "88-96 BPM",
        description = "Intimate wooden guitar melodies, wholesome lifestyle, cozy aesthetic"
    )
}

/**
 * Call To Action (CTA) at video end
 */
enum class ShortsCallToAction(
    val id: String,
    val displayName: String,
    val emoji: String,
    val calloutText: String
) {
    COMMENT_DEBATE(
        id = "comment_debate",
        displayName = "Ignite Comment Debate",
        emoji = "💬",
        calloutText = "'Which side are you on? Drop your take in the comments below!'"
    ),
    SUBSCRIBE_PART2(
        id = "subscribe_part2",
        displayName = "Subscribe for Part 2",
        emoji = "🔔",
        calloutText = "'Part 2 reveals the final secret—hit subscribe so you don't miss it!'"
    ),
    SAVE_FOR_LATER(
        id = "save_for_later",
        displayName = "Save & Share Bookmark",
        emoji = "📌",
        calloutText = "'Save this Short right now before the algorithm buries it!'"
    ),
    SHARE_WITH_FRIEND(
        id = "share_friend",
        displayName = "Send to a Friend",
        emoji = "👥",
        calloutText = "'Send this to someone who does this every single day!'"
    ),
    POLL_VOTE_CHOICE(
        id = "poll_vote",
        displayName = "Interactive Vote (A vs B)",
        emoji = "🗳️",
        calloutText = "'Comment A if you agree or B if this is crazy!'"
    ),
    LINK_IN_BIO(
        id = "link_bio",
        displayName = "Get Complete Free Template",
        emoji = "🔗",
        calloutText = "'Grab the full workflow link pinned at top of bio!'"
    ),
    FREE_RESOURCE_KEYWORD(
        id = "free_resource",
        displayName = "Comment Keyword for Link",
        emoji = "📩",
        calloutText = "'Comment the word \"CHEATSHEET\" and I will reply with the direct link!'"
    ),
    SEAMLESS_LOOP_NO_CTA(
        id = "no_cta_loop",
        displayName = "None (Infinite Seamless Loop)",
        emoji = "♾️",
        calloutText = "[No outro filler—the closing sentence flows seamlessly back into the hook!]"
    )
}

/**
 * Output format selected by creator
 */
enum class ShortsOutputMode(
    val id: String,
    val displayName: String,
    val emoji: String,
    val description: String
) {
    FULL_SCRIPT_STORYBOARD(
        id = "full_script",
        displayName = "Full Storyboard & Script",
        emoji = "🎬",
        description = "Scene-by-scene script with timestamps, shot framing, SFX cues, and on-screen caption text"
    ),
    AI_VIDEO_GENERATOR_PROMPT(
        id = "ai_video_prompt",
        displayName = "AI Video Prompt (9:16 Veo/Runway)",
        emoji = "🎥",
        description = "Highly optimized 9:16 vertical prompt ready to paste into Veo 3, Runway Gen-3, or Luma Dream Machine"
    ),
    MASTER_LLM_PROMPT(
        id = "master_llm_prompt",
        displayName = "Master LLM Prompt Generator",
        emoji = "🧠",
        description = "Meta-prompt to paste into Gemini/ChatGPT to generate 10 viral variations of this Short"
    )
}

/**
 * Storyboard scene item
 */
data class ShortsSceneItem(
    val sceneNumber: Int,
    val timestamp: String,
    val shotType: ShortsShotType,
    val visualAction: String,
    val onScreenCaptions: String,
    val voiceoverLine: String,
    val audioSfx: String
)

/**
 * Complete synthesized result for YouTube Shorts Creators
 */
data class ShortsGeneratedResult(
    val topicTitle: String,
    val contentType: ShortsContentType,
    val hookStrategy: ShortsHookStrategy,
    val primaryShotType: ShortsShotType,
    val duration: ShortsDuration,
    val viralTitles: List<String>,
    val hookSentence: String,
    val scenes: List<ShortsSceneItem>,
    val loopEndingLine: String,
    val recommendedHashtags: List<String>,
    val videoDescription: String,
    val aiVideoPrompt: String,
    val masterLlmPrompt: String
)

/**
 * User Form State for YouTube Shorts Creator
 */
data class YouTubeShortsForm(
    val topicInput: String = "",
    val contentType: ShortsContentType = ShortsContentType.TECH_GADGETS,
    val primaryShotType: ShortsShotType = ShortsShotType.TALKING_HEAD,
    val secondaryShotTypes: Set<ShortsShotType> = setOf(ShortsShotType.FAST_BROLL, ShortsShotType.JUMP_CUT_ZOOMS),
    val hookStrategy: ShortsHookStrategy = ShortsHookStrategy.CURIOSITY_GAP,
    val duration: ShortsDuration = ShortsDuration.SEC_30,
    val pacingAudio: ShortsPacingAudio = ShortsPacingAudio.HIGH_ENERGY_PHONK,
    val callToAction: ShortsCallToAction = ShortsCallToAction.COMMENT_DEBATE,
    val targetAudience: String = "Gen-Z & Tech enthusiasts looking for quick hacks",
    val customNotes: String = "",
    val outputMode: ShortsOutputMode = ShortsOutputMode.FULL_SCRIPT_STORYBOARD
)

/**
 * Analysis overview of a user-uploaded script file
 */
data class UploadedScriptAnalysis(
    val fileName: String,
    val fileSizeFormatted: String,
    val rawText: String,
    val wordCount: Int,
    val characterCount: Int,
    val estimatedDurationSeconds: Int,
    val pacingPurityGrade: String,
    val viralHookScore: Int,
    val hookFeedback: String,
    val detectedNiche: ShortsContentType,
    val recommendedSceneCount: Int,
    val retentionTips: List<String>
)

/**
 * State for YouTube Shorts Creator Screen
 */
data class YouTubeShortsState(
    val form: YouTubeShortsForm = YouTubeShortsForm(),
    val isGenerating: Boolean = false,
    val isAnalyzingScript: Boolean = false,
    val uploadedScriptAnalysis: UploadedScriptAnalysis? = null,
    val generatedResult: ShortsGeneratedResult? = null,
    val activeResultTab: Int = 0 // 0: Storyboard Script, 1: AI Video Prompt, 2: Viral Titles & Meta, 3: Master LLM Prompt
)
