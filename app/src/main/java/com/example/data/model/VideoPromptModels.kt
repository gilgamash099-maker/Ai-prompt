package com.example.data.model

import android.net.Uri

enum class VideoAspectRatio(
    val apiValue: String,
    val label: String,
    val iconDesc: String
) {
    RATIO_16_9(apiValue = "16:9", label = "16:9 Landscape", iconDesc = "Horizontal 16:9"),
    RATIO_9_16(apiValue = "9:16", label = "9:16 Portrait", iconDesc = "Vertical 9:16")
}

enum class VideoMode(
    val title: String,
    val description: String
) {
    TEXT_TO_VIDEO(
        title = "Text to Video",
        description = "Generate cinematic video from descriptive text prompts with Veo 3"
    ),
    IMAGE_TO_VIDEO(
        title = "Animate Photo",
        description = "Upload a photo and animate it into motion using Veo 3"
    )
}

object VideoPromptPresets {
    val CAMERA_MOTIONS = listOf(
        "Dolly Push-In",
        "Aerial Drone Top-Down",
        "Orbital 360° Arc",
        "Dynamic Steadicam Tracking",
        "Extreme Macro Close-Up",
        "Low-Angle Hero Tilt",
        "High-Speed FPV Flythrough",
        "Smooth Crane / Jib Rise",
        "Vertigo Dolly Zoom (Zolly)",
        "Whip Pan Kinetic Blur",
        "Dutch Angle Cant",
        "Handheld Shaky-Cam",
        "Bird's-Eye God View",
        "SnorriCam Body Mount",
        "Crash Zoom Kinetic Whip",
        "Hyperlapse Linear Track",
        "Bullet-Time Frozen Orbit"
    )

    val LIGHTING_STYLES = listOf(
        "Golden Hour Rim Glow",
        "Cyberpunk Neon Rain",
        "Volumetric God Rays",
        "Chiaroscuro Rembrandt",
        "Moonlit Twilight Blue",
        "Softbox Diffused Studio",
        "Tungsten Candlelight Flicker",
        "Harsh Overcast Diffusion",
        "Bioluminescent Deep Sea",
        "Interrogation Hard Shadow",
        "Strobe Lightning Flash",
        "Warm Sunset Flare",
        "Sodium Vapor Streetlamp Amber",
        "Eclipse Corona Silhouette",
        "Venetian Blinds Film Noir Slits",
        "Dappled Forest Canopy Sunlight",
        "Holographic Neon Backlight"
    )

    val VISUAL_STYLES = listOf(
        "35mm Panavision Anamorphic",
        "IMAX 70mm Photorealistic",
        "Vintage 1970s Technicolor",
        "Unreal Engine 5 Hyper-Render",
        "90s Grainy VHS Camcorder",
        "1000fps Phantom Slow-Mo",
        "Stop-Motion Claymation",
        "Studio Ghibli Painterly Anime",
        "Film Noir High-Contrast B&W",
        "Minimalist Sci-Fi Monolith",
        "Retro 16mm Bolex Film",
        "Cybernetic Hologram Glitch",
        "Christopher Nolan 70mm Practical",
        "Denis Villeneuve Desert Epic",
        "Blade Runner 2049 Brutalist",
        "Wong Kar-wai Step-Printed Motion",
        "Kodak Vision3 500T Grain",
        "David Fincher Clinical Precision"
    )

    val LENS_OPTICS = listOf(
        "50mm Prime f/1.2 Shallow Bokeh",
        "16mm Ultra-Wide Architectural",
        "85mm Portrait Compression",
        "Anamorphic Blue Horizontal Streak",
        "Vintage 8mm Fisheye Distortion",
        "Tilt-Shift Diorama Miniature",
        "Laowa 24mm Macro Probe Lens",
        "200mm Telephoto Kinetic Compression",
        "Cooke S4/i Prime Cinema Glass",
        "Arri Signature Prime 35mm",
        "Petzval Swirly Bokeh Vintage",
        "Canon Dream Lens 50mm f/0.95"
    )

    val COLOR_PALETTES = listOf(
        "Blockbuster Teal & Orange",
        "Bleach Bypass Gritty Silver",
        "Wes Anderson Pastel Symmetry",
        "Cyberpunk Magenta & Cyan",
        "Film Noir Silver Gelatin",
        "Warm Kodachrome 64 Vintage",
        "Moody Nordic Desaturated",
        "Technicolor Dye-Transfer Saturation",
        "Neon Noir Acid Green & Pink",
        "Monochromatic Sepia Dust",
        "Blade Runner Amber & Smog",
        "Fuji Superia 400 Cool Greens"
    )

    val MOTION_PACING = listOf(
        "Cinematic 24fps Standard",
        "Hyper-Lapse Cloud Drift Time-Lapse",
        "Ultra Slow-Mo 120fps Graceful Arc",
        "Bullet-Time 360° Matrix Freeze",
        "Dynamic Speed Ramping (Fast-to-Slow)",
        "Real-Time Documentary 60fps",
        "Fluid Liquid Slow-Mo 240fps",
        "Rhythmic Step-Printed Stutter",
        "Kinetic Action 48fps HFR",
        "Meditative Ambient Real-Time"
    )
}

data class CinematicGapForm(
    val subject: String = "",
    val action: String = "",
    val environment: String = "",
    val cameraMotion: String = "Dolly Push-In",
    val lighting: String = "Golden Hour Rim Glow",
    val visualStyle: String = "35mm Panavision Anamorphic",
    val lensOptics: String = "50mm Prime f/1.2 Shallow Bokeh",
    val colorGrade: String = "Blockbuster Teal & Orange",
    val atmosphereAudio: String = "",
    val pacing: String = "Cinematic 24fps Standard"
) {
    fun synthesizePrompt(): String {
        val parts = mutableListOf<String>()

        if (visualStyle.isNotBlank()) parts.add(visualStyle)
        if (lensOptics.isNotBlank()) parts.add("shot on $lensOptics")
        if (cameraMotion.isNotBlank()) parts.add("with $cameraMotion movement")

        val subjectActionEnv = buildString {
            if (subject.isNotBlank()) append(subject)
            if (action.isNotBlank()) append(" $action")
            if (environment.isNotBlank()) append(" in $environment")
        }.trim()

        if (subjectActionEnv.isNotBlank()) {
            parts.add("capturing $subjectActionEnv")
        }

        if (lighting.isNotBlank()) parts.add("illuminated by $lighting")
        if (colorGrade.isNotBlank()) parts.add("color graded in $colorGrade")
        if (atmosphereAudio.isNotBlank()) parts.add("Atmosphere & soundscape: $atmosphereAudio")
        if (pacing.isNotBlank()) parts.add("Pacing: $pacing")

        parts.add("Volumetric fog, ray-traced reflections, highly detailed photorealistic textures, zero digital artifacts, masterwork cinema framing.")

        return parts.joinToString(", ")
    }
}

object DirectorScenePresets {
    data class PresetScene(
        val title: String,
        val emoji: String,
        val form: CinematicGapForm
    )

    val list = listOf(
        PresetScene(
            title = "Cyberpunk Rooftop Chase",
            emoji = "🌆",
            form = CinematicGapForm(
                subject = "Cyberpunk courier with glowing cybernetic visor",
                action = "sprinting across wet rooftops and vaulting over neon signage",
                environment = "a towering Neo-Tokyo metropolis under torrential rain at midnight",
                cameraMotion = "High-Speed FPV Flythrough",
                lighting = "Cyberpunk Neon Rain",
                visualStyle = "35mm Panavision Anamorphic",
                lensOptics = "Anamorphic Blue Horizontal Streak",
                colorGrade = "Cyberpunk Magenta & Cyan",
                atmosphereAudio = "Heavy rain pattering, distant police air-sirens, pulsing synth bass",
                pacing = "Dynamic Speed Ramping (Fast-to-Slow)"
            )
        ),
        PresetScene(
            title = "Ancient Samurai Standoff",
            emoji = "⚔️",
            form = CinematicGapForm(
                subject = "Lone ronin samurai in weathered silk armor",
                action = "unsheathing a curved katana as cherry blossom petals drift past",
                environment = "a mist-covered bamboo forest glade at dusk",
                cameraMotion = "Dolly Push-In",
                lighting = "Chiaroscuro Rembrandt",
                visualStyle = "IMAX 70mm Photorealistic",
                lensOptics = "85mm Portrait Compression",
                colorGrade = "Bleach Bypass Gritty Silver",
                atmosphereAudio = "Wind whistling through hollow bamboo, solitary bell chime",
                pacing = "Cinematic 24fps Standard"
            )
        ),
        PresetScene(
            title = "Deep Cosmic Spacewalk",
            emoji = "🚀",
            form = CinematicGapForm(
                subject = "Astronaut in advanced reflective gold-tinted EVA suit",
                action = "tethered and reaching toward an ancient alien monolith floating in zero gravity",
                environment = "the violet dust rings of Saturn illuminated by a distant sun",
                cameraMotion = "Orbital 360° Arc",
                lighting = "Volumetric God Rays",
                visualStyle = "Minimalist Sci-Fi Monolith",
                lensOptics = "16mm Ultra-Wide Architectural",
                colorGrade = "Blockbuster Teal & Orange",
                atmosphereAudio = "Muffled suit breathing, deep sub-bass cosmic drone",
                pacing = "Ultra Slow-Mo 120fps Graceful Arc"
            )
        ),
        PresetScene(
            title = "Abyssal Bioluminescence",
            emoji = "🪼",
            form = CinematicGapForm(
                subject = "Colossal translucent leviathan jellyfish with undulating tendrils",
                action = "emitting cascading waves of electric blue and violet light pulses",
                environment = "the pitch-black oceanic midnight zone 4000 meters below sea level",
                cameraMotion = "Extreme Macro Close-Up",
                lighting = "Bioluminescent Deep Sea",
                visualStyle = "1000fps Phantom Slow-Mo",
                lensOptics = "Laowa 24mm Macro Probe Lens",
                colorGrade = "Moody Nordic Desaturated",
                atmosphereAudio = "Hydrothermal vent hum, deep subterranean sonar echo",
                pacing = "Ultra Slow-Mo 120fps Graceful Arc"
            )
        ),
        PresetScene(
            title = "Golden Hour Savannah",
            emoji = "🦁",
            form = CinematicGapForm(
                subject = "Majestic male lion with dark windblown mane",
                action = "standing motionless atop a granite kopje surveying sweeping grasslands",
                environment = "the vast Serengeti plains with acacia silhouettes under glowing sunset",
                cameraMotion = "Low-Angle Hero Tilt",
                lighting = "Golden Hour Rim Glow",
                visualStyle = "Vintage 1970s Technicolor",
                lensOptics = "200mm Telephoto Kinetic Compression",
                colorGrade = "Warm Kodachrome 64 Vintage",
                atmosphereAudio = "Distant thunder, dry savannah wind rustling tall grass",
                pacing = "Cinematic 24fps Standard"
            )
        )
    )
}

data class VideoGenerationState(
    val selectedMode: VideoMode = VideoMode.TEXT_TO_VIDEO,
    val aspectRatio: VideoAspectRatio = VideoAspectRatio.RATIO_16_9,
    val promptText: String = "",
    val enhancedPromptText: String = "",
    val selectedImageUri: Uri? = null,
    val selectedImageBase64: String? = null,
    val selectedCameraMotion: String = "Dolly Push-In",
    val selectedLighting: String = "Golden Hour Rim Glow",
    val selectedStyle: String = "35mm Panavision Anamorphic",
    val selectedLensOptics: String = "50mm Prime f/1.2 Shallow Bokeh",
    val selectedColorPalette: String = "Blockbuster Teal & Orange",
    val selectedPacing: String = "Cinematic 24fps Standard",
    val isEnhancing: Boolean = false,
    val isGenerating: Boolean = false,
    val progressStep: String = "",
    val generatedVideoUrl: String? = null,
    val operationName: String? = null,
    val isSimulated: Boolean = false,
    val errorMessage: String? = null
)
