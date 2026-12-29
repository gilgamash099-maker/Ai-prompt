package com.example.data.model

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID
import kotlin.math.sin

/**
 * Supported Lyria music generation model types.
 * lyria-3-clip-preview for short clips (up to 30s)
 * lyria-3-pro-preview for full-length tracks
 */
enum class MusicGenerationType(
    val id: String,
    val modelName: String,
    val displayName: String,
    val maxDurationSeconds: Int,
    val description: String,
    val badge: String
) {
    SHORT_CLIP(
        id = "clip_30s",
        modelName = "lyria-3-clip-preview",
        displayName = "Short Clip (up to 30s)",
        maxDurationSeconds = 30,
        description = "Optimized for YouTube Shorts, Reels hooks, sound effects, and viral audio loops.",
        badge = "⚡ 30s Lyria Clip"
    ),
    FULL_TRACK(
        id = "pro_track",
        modelName = "lyria-3-pro-preview",
        displayName = "Full-Length Track",
        maxDurationSeconds = 180,
        description = "Complete musical arrangement with intro, multi-verse lyrics, chorus, bridge, and outro.",
        badge = "🎵 Lyria Pro Master"
    )
}

enum class MusicGenre(
    val id: String,
    val displayName: String,
    val emoji: String,
    val defaultBpm: Int,
    val defaultKey: String,
    val description: String
) {
    HIP_HOP_TRAP("hip_hop", "Hip-Hop / Trap", "🔥", 140, "C Minor", "Hard-hitting 808s, rapid rolling hi-hats, and rhythmic bounce."),
    SYNTHWAVE("synthwave", "Synthwave / Cyberpunk", "🌆", 110, "A Minor", "Retro 80s analog synthesizers, gated reverbs, and driving arpeggios."),
    LOFI_CHILL("lofi", "Lo-Fi Chillhop", "☕", 84, "Eb Major", "Dusty vinyl crackle, warm Rhodes piano, and relaxed swung boom-bap drums."),
    POP_DANCE("pop", "Modern Pop / Dance", "✨", 124, "G Major", "Bright hook-driven melodies, four-on-the-floor kick, and polished vocal leads."),
    CINEMATIC("cinematic", "Cinematic Orchestral", "🎻", 90, "D Minor", "Epic brass swells, lush dynamic strings, and thunderous percussion."),
    RNB_SOUL("rnb", "R&B / Neo-Soul", "🌙", 92, "F Minor", "Smooth basslines, velvet electric piano chords, and expressive melodic runs."),
    ROCK_INDIE("rock", "Rock / Indie Alternative", "🎸", 130, "E Minor", "Gritty overdriven electric guitars, punchy acoustic drums, and raw energy."),
    EDM_HOUSE("edm", "EDM / Deep House", "🎧", 126, "F# Minor", "Deep pulsing sub-bass, sidechained pads, and euphoric festival drops."),
    AFROBEATS("afrobeats", "Afrobeat / Amapiano", "🌴", 108, "Bb Major", "Syncopated log-drum bass, infectious percussion polyrhythms, and breezy brass."),
    AMBIENT("ambient", "Ambient / Meditation", "🧘", 65, "C Major", "Floating ethereal soundscapes, harmonic drones, and peaceful acoustic resonance."),
    CYBERPUNK_INDUSTRIAL("industrial", "Cyberpunk / Industrial", "⚙️", 135, "D Minor", "Distorted analog synth growls, mechanical percussions, and aggressive dark pulse."),
    FOLK_ACOUSTIC("folk", "Folk / Indie Acoustic", "🪕", 102, "G Major", "Intimate fingerpicked acoustic guitar, warm upright bass, and organic stomps."),
    JAZZ_NOIR("jazz", "Jazz Noir / Late Lounge", "🎷", 80, "Eb Minor", "Smoky muted trumpet, walking upright bass, brushed snare, and velvet piano chords."),
    TECHNO_ACID("techno", "Techno / Acid Rave", "⚡", 138, "F Minor", "Hypnotic rolling 303 acid bassline, relentless four-on-the-floor kick, and industrial warehouse reverb."),
    REGGAE_DUB("reggae", "Reggae / Dub Roots", "🌿", 76, "A Major", "Swung offbeat guitar skanks, deep sub-bass drop, spring reverb, and tape delay echoes."),
    INDIE_DREAMPOP("dreampop", "Dream Pop / Shoegaze", "☁️", 115, "C# Minor", "Shimmering chorus guitars, washed-out ethereal pads, and hazy nostalgic textures."),
    LATIN_REGGAETON("reggaeton", "Latin / Reggaeton Urbano", "💃", 96, "F# Minor", "Signature bouncy dembow riddim, punchy 808s, and infectious syncopated groove."),
    HYPERPOP("hyperpop", "Hyperpop / Glitchcore", "🍬", 155, "E Major", "Pitch-shifted melodies, distorted metallic 808s, and maximalist bubblegum energy."),
    DARK_WAVE("darkwave", "Darkwave / Post-Punk", "🕯️", 128, "B Minor", "Cold flanged chorus basslines, stark electronic drum machines, and gothic moody synths."),
    GOSPEL_SOUL("gospel", "Gospel / Soul Revival", "🕊️", 88, "Ab Major", "Uplifting Hammond B3 organ, clapping choir backbeats, and triumphant brass chords.")
}

enum class MusicMood(
    val id: String,
    val displayName: String,
    val emoji: String,
    val sonicCue: String
) {
    EUPHORIC("euphoric", "Euphoric & Uplifting", "🚀", "Major key harmonies, rising filter sweeps, bright harmonics"),
    DARK_GRITTY("dark", "Dark & Gritty", "💀", "Distorted low-end, dissonant minor chords, ominous sub-growls"),
    MELANCHOLIC("melancholic", "Melancholic & Emotional", "🌧️", "Intimate piano arpeggios, warm vinyl nostalgia, tender chords"),
    CHILL_RELAXED("chill", "Chill & Atmospheric", "🌴", "Soft attacks, filtered drums, laid-back groove with spacious reverb"),
    HIGH_ENERGY("high_energy", "High-Energy Workout", "⚡", "Fast tempo transients, aggressive bassline, relentless percussive drive"),
    MYSTERIOUS("mysterious", "Mysterious & Suspenseful", "🔮", "Plucked strings, sudden silence pauses, eerie resonant filters"),
    NOSTALGIC("nostalgic", "Nostalgic & Wistful", "📻", "Tape flutter, warm mid-range saturation, bittersweet memories"),
    ROMANTIC("romantic", "Sensual & Romantic", "🌹", "Silky pads, soft plucked harp, warm intimate low-end"),
    TRIUMPHANT("triumphant", "Triumphant & Heroic", "🏆", "Ascending brass fanfare, thunderous timpani, victorious chord lifts"),
    DREAMY_ETHEREAL("dreamy", "Dreamy & Ethereal", "✨", "Lush infinite reverbs, shimmering top-end bells, floating atmosphere"),
    AGGRESSIVE_MENACING("aggressive", "Aggressive & Menacing", "💥", "Overdriven distortion, clipping transients, relentless heavy impact"),
    MOTIVATIONAL("motivational", "Inspiring & Motivational", "🌅", "Building crescendos, driving kick pulse, optimistic major progressions"),
    HAUNTING_EERIE("haunting", "Haunting & Cinematic", "👻", "Dissonant vocal pads, subtle white noise risers, sparse ominous chimes"),
    PLAYFUL_BOUNCY("playful", "Playful & Bouncy", "🍭", "Staccato marimbas, syncopated pizzicato strings, cheerful melodies"),
    HOPEFUL_REASSURING("hopeful", "Hopeful & Reassuring", "☀️", "Gentle acoustic strums, soaring string swells, comforting warm resonance"),
    HYPNOTIC_TRANCE("hypnotic", "Hypnotic & Psychedelic", "🌀", "Phased sweeping filters, repeating polyrhythms, mind-bending stereo delays"),
    SOMBER_REFLECTIVE("somber", "Somber & Reflective", "🕯️", "Sparse solitary grand piano, deep resonant cello, lingering sustain"),
    CHAOTIC_GLITCHY("chaotic", "Chaotic & Glitchy", "⚡", "Granular stutters, sudden silence drops, intense sonic explosions"),
    SERENE_MEDITATIVE("serene", "Serene & Meditative", "🍃", "Binaural ocean waves, gentle bamboo flutes, tranquil harmonic drones"),
    CELEBRATORY_FESTIVE("celebratory", "Party & Celebratory", "🎉", "Bouncy brass hooks, crowd shouts, driving infectious party bounce")
}

enum class MusicVocalStyle(
    val id: String,
    val displayName: String,
    val emoji: String,
    val description: String
) {
    MELODIC_CLEAN("melodic_clean", "Melodic Clean Vocals", "🎤", "Polished modern lead vocals with wide stereo backing harmonies."),
    RAP_RHYTHMIC("rap", "Rap & Rhythmic Flow", "🎙️", "Fast-paced syncopated cadence with confident punchy delivery."),
    AUTOTUNE_TRAP("autotune", "Modern Trap Auto-Tune", "🤖", "Pitch-corrected melodic phrasing with subtle stereo delay."),
    SOULFUL_RAW("soulful", "Soulful & Raw R&B", "❤️", "Warm expressive dynamic range with authentic vibrato."),
    WHISPER_LOFI("whisper", "Whispered Lo-Fi / ASMR", "🤫", "Close-mic intimate vocals with warm proximity effect."),
    CHORAL_EPIC("choral", "Choral Harmonies", "🏛️", "Layered cinematic choir voices singing evocative chants."),
    INSTRUMENTAL_ONLY("instrumental", "Instrumental (No Vocals)", "🎹", "Purely musical production highlighting beat architecture."),
    AGGRESSIVE_SCREAM_PUNK("punk_shout", "Punk / Metal Screaming", "🗣️", "Distorted high-octane gritty rock vocals with relentless raw power."),
    ETHEREAL_BREATHY("ethereal", "Ethereal & Breathy", "🪽", "Airy dreamlike vocals layered with dense shimmer and stereo reverb."),
    R_AND_B_FALSETTO("falsetto", "R&B Smooth Falsetto", "✨", "Silky high-register melodic runs with effortless dynamic agility."),
    SPOKEN_WORD_POETRY("spoken_word", "Poetic Spoken Word", "📜", "Intimate, rhythmic conversational poetry delivered like storytelling."),
    AUTOTUNE_GLITCH("glitch_vocal", "Hyperpop Chipmunk Glitch", "⚡", "Formant-shifted, pitched up, micro-chopped stutter vocals."),
    REGGAE_TOASTING("ragga_toast", "Reggae / Dancehall Toasting", "🇯🇲", "Fast-paced patois cadence with heavy percussive accentuation."),
    OPERATIC_DRAMATIC("operatic", "Operatic Dramatic Projection", "🎭", "Theatrical classical vocal projection with grand sweeping vibrato."),
    COUNTRY_TWANG("country_twang", "Country Folk Twang", "🤠", "Soulful acoustic storytelling with authentic southern vocal inflection."),
    INDIE_MUTED_BEDROOM("indie_mumble", "Bedroom Pop / Muted Indie", "🧸", "Laid-back, conversational low-fidelity vocals with honest vulnerability."),
    GOSPEL_POWER_BELT("gospel_belt", "Gospel Power Belter", "🙌", "Triumphant, wide-open diaphragm belt soaring with emotional spiritual grit."),
    SOUL_HARMONY_TRIO("vocal_harmonies", "Layered Motown / R&B Trio", "👥", "Tight three-part vocal arrangements with call-and-response dynamics."),
    DUB_ROBOTIC_VOCODER("vocoder", "Daft Punk Retro Vocoder", "🤖", "Vintage synth-talkbox robotic vocal modulation and chord synthesis."),
    STADIUM_GANG_CHANT("gang_vocals", "Stadium Gang Chant", "🏟️", "Massive group chorus shouting anthemic one-liners with festival energy.")
}

enum class MusicInstrument(
    val id: String,
    val displayName: String,
    val emoji: String
) {
    BASS_808("808_bass", "808 Sub-Bass", "🔊"),
    SYNTH_LEAD("synth_lead", "Analog Synth Lead", "🎹"),
    GRAND_PIANO("piano", "Acoustic Piano", "🎼"),
    ELECTRIC_GUITAR("electric_guitar", "Overdriven Guitar", "🎸"),
    ACOUSTIC_GUITAR("acoustic_guitar", "Acoustic Guitar", "🪕"),
    TRAP_HIHATS("trap_hihats", "Rolling Hi-Hats", "🥁"),
    STRINGS("strings", "String Orchestra", "🎻"),
    SAXOPHONE("sax", "Warm Saxophone", "🎷"),
    VINYL_CRACKLE("vinyl", "Vinyl Crackle & Foley", "📻"),
    BRASS_SECTION("brass", "Epic Brass Swells", "🎺"),
    LIVE_ACOUSTIC_DRUMS("live_drums", "Live Drum Kit", "🥁"),
    REESE_SUB_BASS("reese_bass", "Reese & Deep Sub-Bass", "🎛️"),
    MARIMBA_STEEL_PAN("marimba", "Marimba & Steel Drums", "🪵"),
    ELECTRIC_BASS("electric_bass", "Electric Bass Guitar", "🎸"),
    RHODES_ELECTRIC_PIANO("rhodes", "Rhodes Electric Piano", "🎹"),
    LUSH_SYNTH_PADS("synth_pads", "Lush Synth Pads", "🌌"),
    HARP_AND_BELLS("harp", "Celestial Harp & Bells", "✨"),
    BAMBOO_FLUTE("flute", "Bamboo Flute & Woodwinds", "🪈"),
    GLITCH_FX_FOLEY("glitch_foley", "Glitch Stutters & Laser FX", "⚡"),
    CONGAS_PERCUSSION("congas", "Afro-Latin Congas & Shakers", "🪘")
}

data class SongStructureSection(
    val id: String = java.util.UUID.randomUUID().toString().take(6),
    val sectionType: String = "Verse 1",
    val content: String = "",
    val energyLevel: Int = 3
)

fun defaultSongSections(): List<SongStructureSection> = listOf(
    SongStructureSection(id = "sec_intro", sectionType = "Intro", content = "Atmospheric synth pad swells and distant echoes as the rhythm counts in...", energyLevel = 2),
    SongStructureSection(id = "sec_v1", sectionType = "Verse 1", content = "Walking through the rain under flashing streetlights,\nChasing down a frequency in the middle of the night.", energyLevel = 3),
    SongStructureSection(id = "sec_pre", sectionType = "Pre-Chorus", content = "Feel the pressure rising, no looking back now,\nEvery heartbeat syncs to the heavy sound.", energyLevel = 4),
    SongStructureSection(id = "sec_chorus", sectionType = "Chorus / Hook", content = "We were born to shatter every ceiling in sight!\nTurn the pain into a fire, let it burn so bright!", energyLevel = 5),
    SongStructureSection(id = "sec_v2", sectionType = "Verse 2", content = "Neon reflections dancing on the asphalt street,\nEvery single obstacle surrendered to the beat.", energyLevel = 3),
    SongStructureSection(id = "sec_outro", sectionType = "Outro", content = "Fading out into the morning mist,\nA memory that will forever exist.", energyLevel = 2)
)

data class SongFillInBlanks(
    val moodPreset: String = "DARK",
    val topicPreset: String = "ROBOT",
    val topic: String = "",
    val perspective: String = "",
    val setting: String = "",
    val turningPoint: String = "",
    val chorusHookLine: String = "",
    val lyricStyle: String = "Poetic & Emotional",
    val bpm: Int = 130,
    val scale: String = "C Minor"
) {
    companion object {
        val MOOD_PRESETS = listOf("DARK", "DREAMY", "ENERGETIC", "NOSTALGIC", "CINEMATIC", "CHILL", "EUPHORIC", "MELANCHOLIC", "HAUNTING", "TRIUMPHANT")
        val TOPIC_PRESETS = listOf("ROBOT", "DISCO", "LO-FI", "ROCK", "CYBERPUNK", "SPACE ODYSSEY", "HEARTBREAK", "HIGHWAY CRUISE", "STREET RACING", "UNDERDOG")
        val BPM_PRESETS = listOf(75, 84, 95, 110, 124, 130, 140, 150, 165)
        val SCALE_PRESETS = listOf("C Minor", "A Minor", "D Minor", "F# Minor", "G Major", "C Major", "E Minor", "Bb Major", "E Dorian")
        val SECTION_TYPES = listOf("Intro", "Verse 1", "Pre-Chorus", "Chorus / Hook", "Verse 2", "Guitar Solo", "Synth Breakdown", "Bridge", "Beat Drop", "Outro", "Custom")
    }

    fun isNotEmpty(): Boolean =
        moodPreset.isNotBlank() || topicPreset.isNotBlank() || topic.isNotBlank() ||
        perspective.isNotBlank() || setting.isNotBlank() || turningPoint.isNotBlank() ||
        chorusHookLine.isNotBlank()

    fun compileToSongPrompt(): String {
        val moodDesc = if (moodPreset.isNotBlank()) moodPreset else "CINEMATIC"
        val topicDesc = if (topicPreset.isNotBlank()) topicPreset else (topic.ifBlank { "an epic breakthrough" })
        val parts = mutableListOf<String>()
        parts.add("CREATE A $moodDesc SONG ABOUT $topicDesc")
        if (topic.isNotBlank() && !topic.equals(topicPreset, ignoreCase = true)) {
            parts.add("Specific theme: $topic")
        }
        if (perspective.isNotBlank()) parts.add("written from the perspective of $perspective")
        if (setting.isNotBlank()) parts.add("set in $setting")
        if (turningPoint.isNotBlank()) parts.add("with a turning point where $turningPoint")
        if (chorusHookLine.isNotBlank()) parts.add("featuring the hook line: \"$chorusHookLine\"")
        parts.add("BPM: $bpm, Scale: $scale")
        if (lyricStyle.isNotBlank()) parts.add("Lyric style: $lyricStyle")
        return parts.joinToString(". ")
    }

    fun generateStarterLyrics(trackType: MusicGenerationType): String {
        val cleanTopic = topic.ifBlank { "freedom and chasing dreams" }
        val cleanWho = perspective.ifBlank { "a soul ready to break through" }
        val cleanPlace = setting.ifBlank { "under glowing city lights" }
        val cleanTurn = turningPoint.ifBlank { "we realized the light was always inside" }
        val cleanHook = chorusHookLine.ifBlank { "We won't look back into the dark" }

        return if (trackType == MusicGenerationType.SHORT_CLIP) {
            """
            [Hook / Chorus]
            $cleanPlace, the rhythm starts to spark,
            $cleanWho, leaving our indelible mark.
            $cleanTurn,
            $cleanHook!
            Can't hold us down, hear the frequency rise!
            """.trimIndent()
        } else {
            """
            [Verse 1]
            Standing in $cleanPlace as the shadows start to fade,
            Thinking 'bout the promises that yesterday had made.
            $cleanWho, walking through the pouring rain,
            Looking for a rhythm that can wash away the pain.

            [Pre-Chorus]
            Count the heartbeats in the silence of the night,
            Every step is pulling us closer to the light.

            [Chorus]
            $cleanHook!
            Hear the melody breaking through the quiet skies,
            $cleanTurn,
            No more waiting for another sunrise.
            $cleanHook!

            [Verse 2]
            Now the city's waking up and colors fill the street,
            Every single frequency is locked into the beat.
            No more running backwards from the stories we were told,
            We turned the bitter cold into a river made of gold.

            [Bridge]
            Let the bass drop down, strip the noise away,
            This is where the past gives into brighter day.
            3, 2, 1 — breathe it in!

            [Chorus]
            $cleanHook!
            Hear the melody breaking through the quiet skies,
            $cleanTurn,
            No more waiting for another sunrise.
            $cleanHook!

            [Outro]
            Echoing into the dawn...
            $cleanHook.
            """.trimIndent()
        }
    }
}

data class MusicInspiration(
    val title: String,
    val promptIdea: String,
    val genre: MusicGenre,
    val mood: MusicMood,
    val vocalStyle: MusicVocalStyle,
    val bpm: Int,
    val keySignature: String
)

object MusicInspirationCatalog {
    val inspirations: List<MusicInspiration> = listOf(
        MusicInspiration(
            title = "Late Night Tokyo Drift",
            promptIdea = "Late night Tokyo drift under neon rain with retro synthesizers and wet asphalt reflection",
            genre = MusicGenre.SYNTHWAVE,
            mood = MusicMood.EUPHORIC,
            vocalStyle = MusicVocalStyle.MELODIC_CLEAN,
            bpm = 110,
            keySignature = "A Minor"
        ),
        MusicInspiration(
            title = "Heavy Workout Trap Beast",
            promptIdea = "Heavy workout gym anthem with aggressive 808s, rapid rolling hi-hats, and relentless energy",
            genre = MusicGenre.HIP_HOP_TRAP,
            mood = MusicMood.HIGH_ENERGY,
            vocalStyle = MusicVocalStyle.RAP_RHYTHMIC,
            bpm = 140,
            keySignature = "C Minor"
        ),
        MusicInspiration(
            title = "Sunday Morning Coffee Lofi",
            promptIdea = "Sunday morning coffee with warm vinyl crackle, mellow Rhodes chords, and rainy window ambiance",
            genre = MusicGenre.LOFI_CHILL,
            mood = MusicMood.CHILL_RELAXED,
            vocalStyle = MusicVocalStyle.WHISPER_LOFI,
            bpm = 84,
            keySignature = "Eb Major"
        ),
        MusicInspiration(
            title = "Summer Beach Festival Drop",
            promptIdea = "Summer beach sunset festival mainstage drop with massive chords and soaring euphoric melody",
            genre = MusicGenre.EDM_HOUSE,
            mood = MusicMood.EUPHORIC,
            vocalStyle = MusicVocalStyle.MELODIC_CLEAN,
            bpm = 126,
            keySignature = "F# Minor"
        ),
        MusicInspiration(
            title = "Heartbreak Diner at 3 AM",
            promptIdea = "Heartbreak in an empty diner at 3 AM nursing lukewarm coffee under flickering fluorescent lights",
            genre = MusicGenre.RNB_SOUL,
            mood = MusicMood.MELANCHOLIC,
            vocalStyle = MusicVocalStyle.SOULFUL_RAW,
            bpm = 92,
            keySignature = "F Minor"
        ),
        MusicInspiration(
            title = "Highway Road Trip Sunrise",
            promptIdea = "Open highway road trip driving straight towards the golden sunrise with windows rolled down",
            genre = MusicGenre.ROCK_INDIE,
            mood = MusicMood.MOTIVATIONAL,
            vocalStyle = MusicVocalStyle.MELODIC_CLEAN,
            bpm = 130,
            keySignature = "E Minor"
        ),
        MusicInspiration(
            title = "Final Kingdom Siege March",
            promptIdea = "Warrior marching into the final kingdom siege with thunderous brass and epic choral battle chants",
            genre = MusicGenre.CINEMATIC,
            mood = MusicMood.TRIUMPHANT,
            vocalStyle = MusicVocalStyle.CHORAL_EPIC,
            bpm = 90,
            keySignature = "D Minor"
        ),
        MusicInspiration(
            title = "Rooftop Romance Skyline",
            promptIdea = "Late night rooftop romance overlooking the glittering skyline with sensual syncopated percussion",
            genre = MusicGenre.AFROBEATS,
            mood = MusicMood.ROMANTIC,
            vocalStyle = MusicVocalStyle.R_AND_B_FALSETTO,
            bpm = 108,
            keySignature = "Bb Major"
        ),
        MusicInspiration(
            title = "Deep Space Nebula Drift",
            promptIdea = "Deep space nebula floating weightless through cosmic zero gravity and shimmering star clusters",
            genre = MusicGenre.AMBIENT,
            mood = MusicMood.DREAMY_ETHEREAL,
            vocalStyle = MusicVocalStyle.INSTRUMENTAL_ONLY,
            bpm = 65,
            keySignature = "C Major"
        ),
        MusicInspiration(
            title = "Rising From The Ashes",
            promptIdea = "Overcoming years of self-doubt, breaking chains, and celebrating an unstoppable breakthrough",
            genre = MusicGenre.POP_DANCE,
            mood = MusicMood.MOTIVATIONAL,
            vocalStyle = MusicVocalStyle.MELODIC_CLEAN,
            bpm = 124,
            keySignature = "G Major"
        ),
        MusicInspiration(
            title = "Cyberpunk Underground Hacker",
            promptIdea = "Rogue hacker infiltrating neon corporate tower in rainy alleyway with distorted analog bass",
            genre = MusicGenre.CYBERPUNK_INDUSTRIAL,
            mood = MusicMood.DARK_GRITTY,
            vocalStyle = MusicVocalStyle.DUB_ROBOTIC_VOCODER,
            bpm = 135,
            keySignature = "D Minor"
        ),
        MusicInspiration(
            title = "Acoustic Campfire Storyteller",
            promptIdea = "Acoustic campfire storytelling under desert stars with crackling wood and warm upright bass",
            genre = MusicGenre.FOLK_ACOUSTIC,
            mood = MusicMood.NOSTALGIC,
            vocalStyle = MusicVocalStyle.COUNTRY_TWANG,
            bpm = 102,
            keySignature = "G Major"
        ),
        MusicInspiration(
            title = "Jazz Noir Detective Alley",
            promptIdea = "Rain-slicked trenchcoat detective in a smoky midnight jazz bar with muted trumpet and walking bass",
            genre = MusicGenre.JAZZ_NOIR,
            mood = MusicMood.MYSTERIOUS,
            vocalStyle = MusicVocalStyle.SPOKEN_WORD_POETRY,
            bpm = 80,
            keySignature = "Eb Minor"
        ),
        MusicInspiration(
            title = "Hypnotic 303 Warehouse Acid",
            promptIdea = "Hypnotic rolling 303 acid bassline in a dark underground warehouse rave with industrial strobes",
            genre = MusicGenre.TECHNO_ACID,
            mood = MusicMood.HYPNOTIC_TRANCE,
            vocalStyle = MusicVocalStyle.INSTRUMENTAL_ONLY,
            bpm = 138,
            keySignature = "F Minor"
        ),
        MusicInspiration(
            title = "Island Roots Dub Breeze",
            promptIdea = "Tropical island roots reggae with heavy spring reverb dub delays, warm sunshine, and positive vibes",
            genre = MusicGenre.REGGAE_DUB,
            mood = MusicMood.CHILL_RELAXED,
            vocalStyle = MusicVocalStyle.REGGAE_TOASTING,
            bpm = 76,
            keySignature = "A Major"
        ),
        MusicInspiration(
            title = "Nostalgic 90s Shoegaze Tape",
            promptIdea = "Dusty 90s mixtape cassette playing hazy memories of youth with wall-of-sound shimmering guitars",
            genre = MusicGenre.INDIE_DREAMPOP,
            mood = MusicMood.NOSTALGIC,
            vocalStyle = MusicVocalStyle.INDIE_MUTED_BEDROOM,
            bpm = 115,
            keySignature = "C# Minor"
        ),
        MusicInspiration(
            title = "Sensual Latin Dancefloor",
            promptIdea = "Sensual Latin dancefloor dembow rhythm with infectious percussions and candlelit romance",
            genre = MusicGenre.LATIN_REGGAETON,
            mood = MusicMood.ROMANTIC,
            vocalStyle = MusicVocalStyle.AUTOTUNE_TRAP,
            bpm = 96,
            keySignature = "F# Minor"
        ),
        MusicInspiration(
            title = "Chaotic Hyperpop Candy Rush",
            promptIdea = "Glitchy bubblegum hyperpop maximalist rush with distorted metallic 808s and pitch-shifted hooks",
            genre = MusicGenre.HYPERPOP,
            mood = MusicMood.CHAOTIC_GLITCHY,
            vocalStyle = MusicVocalStyle.AUTOTUNE_GLITCH,
            bpm = 155,
            keySignature = "E Major"
        ),
        MusicInspiration(
            title = "Gothic Cathedral Darkwave",
            promptIdea = "Cold darkwave post-punk bassline echoing in a candlelit cathedral with haunting flanged synths",
            genre = MusicGenre.DARK_WAVE,
            mood = MusicMood.HAUNTING_EERIE,
            vocalStyle = MusicVocalStyle.ETHEREAL_BREATHY,
            bpm = 128,
            keySignature = "B Minor"
        ),
        MusicInspiration(
            title = "Soulful Gospel Breakthrough",
            promptIdea = "Triumphant Sunday gospel revival with soaring Hammond B3 organ, clapping backbeats, and full choir",
            genre = MusicGenre.GOSPEL_SOUL,
            mood = MusicMood.CELEBRATORY_FESTIVE,
            vocalStyle = MusicVocalStyle.GOSPEL_POWER_BELT,
            bpm = 88,
            keySignature = "Ab Major"
        )
    )
}

data class MusicMakerForm(
    val promptIdea: String = "",
    val trackType: MusicGenerationType = MusicGenerationType.SHORT_CLIP,
    val genre: MusicGenre = MusicGenre.HIP_HOP_TRAP,
    val mood: MusicMood = MusicMood.EUPHORIC,
    val bpm: Int = 140,
    val keySignature: String = "C Minor",
    val vocalStyle: MusicVocalStyle = MusicVocalStyle.MELODIC_CLEAN,
    val selectedInstruments: Set<MusicInstrument> = setOf(
        MusicInstrument.BASS_808,
        MusicInstrument.TRAP_HIHATS,
        MusicInstrument.SYNTH_LEAD
    ),
    val customLyricsInput: String = "",
    val generateLyricsAutomatically: Boolean = true,
    val fillInBlanks: SongFillInBlanks = SongFillInBlanks(),
    val isFillInBlanksVisible: Boolean = false,
    val songSections: List<SongStructureSection> = defaultSongSections()
)

data class LyricSection(
    val sectionName: String, // "Hook / Chorus", "Verse 1", "Bridge", "Outro"
    val lines: List<String>,
    val timestampTag: String = ""
)

data class BeatSection(
    val name: String,       // "Intro (0:00 - 0:08)", "Main Drop (0:08 - 0:22)"
    val arrangement: String, // "Heavy 808s + Synth Lead + Rapid Hi-Hats"
    val energyLevel: Int    // 1 to 5
)

data class GeneratedMusicTrack(
    val id: String = UUID.randomUUID().toString().take(8),
    val title: String,
    val trackType: MusicGenerationType,
    val genre: MusicGenre,
    val mood: MusicMood,
    val bpm: Int,
    val keySignature: String,
    val vocalStyle: MusicVocalStyle,
    val lyrics: List<LyricSection>,
    val beatSections: List<BeatSection>,
    val lyriaPrompt: String,
    val modelUsed: String,
    val durationSeconds: Int,
    val waveformPoints: List<Float>,
    val audioFrequencies: List<Int> = listOf(220, 330, 440, 550, 660),
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Lightweight real-time tone and beat audio synthesizer using Android AudioTrack.
 * Allows users to hear the synthesized tempo, bassline, and melody right inside the app!
 */
class RealtimeBeatAudioSynthesizer {
    private var audioTrack: AudioTrack? = null
    private var isPlaying = false

    suspend fun playPreviewBeat(
        bpm: Int,
        durationSeconds: Int = 10,
        baseFreqHz: Double = 130.81, // C3
        onProgress: (Float) -> Unit,
        onComplete: () -> Unit
    ) = withContext(Dispatchers.IO) {
        stop()
        isPlaying = true

        val sampleRate = 22050
        val beatIntervalMs = (60000.0 / bpm).toLong()
        val totalSamples = sampleRate * durationSeconds
        val buffer = ShortArray(sampleRate / 4)

        try {
            val minBufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )

            audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(maxOf(minBufferSize, buffer.size * 2))
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            audioTrack?.play()

            val startTime = System.currentTimeMillis()
            val totalDurationMs = durationSeconds * 1000L
            var currentBeat = 0
            var sampleIndex = 0

            while (isPlaying && sampleIndex < totalSamples) {
                val elapsed = System.currentTimeMillis() - startTime
                if (elapsed >= totalDurationMs) break

                val progress = (elapsed.toFloat() / totalDurationMs).coerceIn(0f, 1f)
                withContext(Dispatchers.Main) { onProgress(progress) }

                // Determine frequency based on beat: kick/bass on beat 1 & 3, melody chord on 2 & 4
                val isKick = (currentBeat % 2 == 0)
                val freq = if (isKick) baseFreqHz else baseFreqHz * 1.5 // 5th interval

                // Generate audio chunk with exponential decay per beat
                val chunkSize = buffer.size
                for (i in 0 until chunkSize) {
                    val t = i.toDouble() / sampleRate
                    val decay = Math.exp(-t * (if (isKick) 8.0 else 5.0))
                    val wave = sin(2.0 * Math.PI * freq * t) + (0.4 * sin(2.0 * Math.PI * (freq * 2.0) * t))
                    buffer[i] = (wave * decay * 14000).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }

                audioTrack?.write(buffer, 0, chunkSize)
                sampleIndex += chunkSize
                currentBeat++

                kotlinx.coroutines.delay((beatIntervalMs / 4).coerceAtLeast(10))
            }
        } catch (_: Exception) {
            // AudioTrack playback handled gracefully
        } finally {
            stop()
            withContext(Dispatchers.Main) {
                onProgress(0f)
                onComplete()
            }
        }
    }

    fun stop() {
        isPlaying = false
        try {
            audioTrack?.pause()
            audioTrack?.flush()
            audioTrack?.stop()
            audioTrack?.release()
        } catch (_: Exception) {
        } finally {
            audioTrack = null
        }
    }
}
