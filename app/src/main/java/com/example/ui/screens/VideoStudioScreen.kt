package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CropLandscape
import androidx.compose.material.icons.filled.CropPortrait
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.data.model.DirectorScenePresets
import com.example.data.model.VideoAspectRatio
import com.example.data.model.VideoGenerationState
import com.example.data.model.VideoMode
import com.example.data.model.VideoPromptPresets
import com.example.repository.VideoEnhancerRepository
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.themeBorder
import com.example.ui.theme.themeSurface
import com.example.ui.theme.themeSurfaceElevated
import com.example.ui.theme.themeSurfaceHighlight
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.EnhanceGradient
import com.example.ui.theme.FuchsiaAccent
import com.example.ui.theme.themeTextMuted
import com.example.ui.theme.themeTextPrimary
import com.example.ui.theme.themeTextSecondary
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VideoStudioScreen(
    videoState: VideoGenerationState,
    viewModel: PromptEnhancerViewModel,
    hasGeminiKey: Boolean,
    onNavigateToProviders: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val gapForm by viewModel.cinematicGapForm.collectAsStateWithLifecycle()
    var showDirectorGaps by remember { mutableStateOf(false) }
    var directorPresetDropdownExpanded by remember { mutableStateOf(false) }

    // Zero-permission Android Photo Picker for image-to-video
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.onVideoImageSelected(uri, context)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // --- Header Model Badge ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(themeSurface)
                .border(1.dp, themeBorder, RoundedCornerShape(16.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(if (hasGeminiKey) CyanAccent else VioletLight)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Veo 3 Video Generator",
                        color = themeTextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = VideoEnhancerRepository.VEO_MODEL_ID,
                        color = CyanAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(themeSurfaceElevated)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Fast Preview",
                    color = VioletLight,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Feature Mode Selector: Text-to-Video vs Animate Photo ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(themeSurface)
                .border(1.dp, themeBorder, RoundedCornerShape(14.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            VideoMode.entries.forEach { mode ->
                val isSelected = videoState.selectedMode == mode
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (isSelected) EnhanceGradient
                            else Brush.linearGradient(listOf(Color.Transparent, Color.Transparent))
                        )
                        .clickable { viewModel.onVideoModeChanged(mode) }
                        .padding(vertical = 10.dp)
                        .testTag("video_mode_${mode.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (mode == VideoMode.TEXT_TO_VIDEO) Icons.Default.Videocam else Icons.Default.AddPhotoAlternate,
                            contentDescription = null,
                            tint = if (isSelected) Color.White else themeTextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = mode.title,
                            color = if (isSelected) Color.White else themeTextPrimary,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Aspect Ratio Selector (Mandatory 16:9 Landscape or 9:16 Portrait) ---
        Text(
            text = "Aspect Ratio",
            color = themeTextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            VideoAspectRatio.entries.forEach { ratio ->
                val isSelected = videoState.aspectRatio == ratio
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) themeSurfaceHighlight else themeSurface
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.2.dp,
                        if (isSelected) VioletLight else themeBorder
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { viewModel.onVideoAspectRatioChanged(ratio) }
                        .testTag("aspect_ratio_${ratio.apiValue.replace(':', '_')}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (ratio == VideoAspectRatio.RATIO_16_9) Icons.Default.CropLandscape else Icons.Default.CropPortrait,
                            contentDescription = ratio.iconDesc,
                            tint = if (isSelected) CyanAccent else themeTextMuted,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = ratio.label,
                                color = if (isSelected) Color.White else themeTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Image Upload Card (When in Animate Photo Mode) ---
        AnimatedVisibility(
            visible = videoState.selectedMode == VideoMode.IMAGE_TO_VIDEO,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Column(modifier = Modifier.padding(bottom = 14.dp)) {
                Text(
                    text = "Source Image to Animate",
                    color = themeTextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
                )

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = themeSurface),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (videoState.selectedImageUri != null) CyanAccent else themeBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (videoState.selectedImageUri != null) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(themeSurfaceElevated),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncImage(
                                    model = videoState.selectedImageUri,
                                    contentDescription = "Selected Photo",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )

                                IconButton(
                                    onClick = { viewModel.clearVideoImage() },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(8.dp)
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color.Black.copy(alpha = 0.6f))
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Clear,
                                        contentDescription = "Remove photo",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Photo loaded & optimized for Veo 3",
                                    color = CyanAccent,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )

                                Button(
                                    onClick = {
                                        photoPickerLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = themeSurfaceElevated),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Change Photo", color = VioletLight, fontSize = 11.sp)
                                }
                            }
                        }
                    } else {
                        // Empty photo state
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .background(themeSurfaceElevated),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddPhotoAlternate,
                                    contentDescription = "Pick Image",
                                    tint = VioletLight,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Select photo to animate into video",
                                color = themeTextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Uses zero-permission Android Photo Picker",
                                color = themeTextMuted,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }

        // --- Director's Studio: Fill in the Gaps ---
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = themeSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, if (showDirectorGaps) CyanAccent.copy(alpha = 0.6f) else themeBorder),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("director_gap_studio_card")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDirectorGaps = !showDirectorGaps },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(themeSurfaceElevated),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Movie,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Director's Studio: Fill in Gaps",
                                    color = themeTextPrimary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(VioletPrimary.copy(alpha = 0.35f))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "Hollywood Mode",
                                        color = VioletLight,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = if (showDirectorGaps) "Answer guided questions to craft a cinematic prompt" else "Tap to build prompts with guided Hollywood questions & presets",
                                color = themeTextSecondary,
                                fontSize = 11.sp
                            )
                        }
                    }

                    Icon(
                        imageVector = if (showDirectorGaps) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (showDirectorGaps) "Collapse" else "Expand",
                        tint = themeTextSecondary
                    )
                }

                AnimatedVisibility(
                    visible = showDirectorGaps,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(modifier = Modifier.padding(top = 14.dp)) {
                        // Quick Presets Row with Hollywood Templates
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Hollywood Scene Templates & Inspiration:",
                                color = themeTextMuted,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Box {
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(themeSurfaceElevated)
                                        .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                        .clickable { directorPresetDropdownExpanded = true }
                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Presets Menu ▼",
                                        color = VioletLight,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                DropdownMenu(
                                    expanded = directorPresetDropdownExpanded,
                                    onDismissRequest = { directorPresetDropdownExpanded = false },
                                    modifier = Modifier
                                        .background(themeSurfaceElevated)
                                        .heightIn(max = 350.dp)
                                ) {
                                    DirectorScenePresets.list.forEach { preset ->
                                        DropdownMenuItem(
                                            text = {
                                                Column {
                                                    Text(
                                                        text = "${preset.emoji} ${preset.title}",
                                                        color = themeTextPrimary,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.SemiBold
                                                    )
                                                    Text(
                                                        text = preset.form.lighting,
                                                        color = themeTextMuted,
                                                        fontSize = 10.sp
                                                    )
                                                }
                                            },
                                            onClick = {
                                                viewModel.applyDirectorPreset(preset)
                                                directorPresetDropdownExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Surprise Me Button
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(themeSurfaceElevated)
                                    .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                    .clickable { viewModel.applyRandomDirectorPreset() }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Casino,
                                        contentDescription = null,
                                        tint = AmberAccent,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "Surprise Me",
                                        color = themeTextPrimary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Curated Hollywood Presets
                            DirectorScenePresets.list.forEach { preset ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(themeSurfaceElevated)
                                        .border(1.dp, themeBorder, RoundedCornerShape(12.dp))
                                        .clickable { viewModel.applyDirectorPreset(preset) }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = preset.title,
                                        color = themeTextSecondary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Guided Gap 1: Focal Subject
                        GapQuestionField(
                            question = "1. Focal Subject (Who or what is in the shot?)",
                            hint = "e.g. Cybernetic cheetah, Lone Ronin samurai, Deep-sea submersible",
                            value = gapForm.subject,
                            onValueChange = { viewModel.updateCinematicGapField(subject = it) },
                            suggestions = listOf(
                                "Cybernetic Netrunner",
                                "Lone Astronaut",
                                "Ronin Samurai",
                                "Bioluminescent Leviathan",
                                "Mechanical Phoenix",
                                "Gothic Detective"
                            ),
                            onSelectSuggestion = { viewModel.updateCinematicGapField(subject = it) }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Guided Gap 2: Kinetic Action
                        GapQuestionField(
                            question = "2. Kinetic Action (What is the subject doing?)",
                            hint = "e.g. Sprinting over rain-slicked neon roofs, Unsheathing plasma blade",
                            value = gapForm.action,
                            onValueChange = { viewModel.updateCinematicGapField(action = it) },
                            suggestions = listOf(
                                "Vaulting over neon signage",
                                "Unsheathing curved katana",
                                "Reaching for glowing alien relic",
                                "Emitting bioluminescent shockwaves",
                                "Speeding down winding desert highway"
                            ),
                            onSelectSuggestion = { viewModel.updateCinematicGapField(action = it) }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Guided Gap 3: Environment & Setting
                        GapQuestionField(
                            question = "3. Environment & Setting (Where is the scene situated?)",
                            hint = "e.g. Rainy Neo-Tokyo alley, Mist-covered bamboo grove, Saturn's rings",
                            value = gapForm.environment,
                            onValueChange = { viewModel.updateCinematicGapField(environment = it) },
                            suggestions = listOf(
                                "Rain-slicked Neo-Tokyo alley",
                                "Mist-shrouded bamboo forest",
                                "Saturn's planetary rings",
                                "Sunken gothic cathedral",
                                "Golden sunset savanna"
                            ),
                            onSelectSuggestion = { viewModel.updateCinematicGapField(environment = it) }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Guided Gap 4: Atmosphere & Soundscape
                        GapQuestionField(
                            question = "4. Atmosphere & Soundscape (Audio & mood cues)",
                            hint = "e.g. Torrential rain + synth drone, Wind whistling through bamboo",
                            value = gapForm.atmosphereAudio,
                            onValueChange = { viewModel.updateCinematicGapField(atmosphereAudio = it) },
                            suggestions = listOf(
                                "Heavy rain + sub-bass synth",
                                "Wind in bamboo + distant solitary bell",
                                "Muffled breathing + cosmic radio static",
                                "Hydrothermal vent rumble + sonar pings"
                            ),
                            onSelectSuggestion = { viewModel.updateCinematicGapField(atmosphereAudio = it) }
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Action Buttons: Synthesize & Reset
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { viewModel.resetCinematicGapForm() },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = themeTextSecondary),
                                border = androidx.compose.foundation.BorderStroke(1.dp, themeBorder)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.RestartAlt,
                                    contentDescription = null,
                                    tint = themeTextSecondary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Reset", fontSize = 12.sp)
                            }

                            Button(
                                onClick = { viewModel.synthesizeGapPromptToVideo() },
                                modifier = Modifier
                                    .weight(2f)
                                    .testTag("synthesize_gap_prompt_button"),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoFixHigh,
                                    contentDescription = null,
                                    tint = CyanAccent,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "✨ Synthesize Video Prompt",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Video Prompt Input Box ---
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = themeSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, themeBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (videoState.selectedMode == VideoMode.TEXT_TO_VIDEO) "Video Prompt" else "Animation & Motion Prompt",
                        color = themeTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    if (videoState.promptText.isNotBlank()) {
                        Text(
                            text = "${videoState.promptText.length} chars",
                            color = themeTextMuted,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = videoState.promptText,
                    onValueChange = { viewModel.onVideoPromptChanged(it) },
                    placeholder = {
                        Text(
                            text = if (videoState.selectedMode == VideoMode.TEXT_TO_VIDEO)
                                "Describe your video concept (e.g. 'A neon cybernetic cheetah sprinting through a rain-drenched futuristic Tokyo street')..."
                            else
                                "Describe how to animate this image (e.g. 'Make the water flow with realistic ripples, gentle camera push-in, and subtle clouds drifting')...",
                            color = themeTextMuted,
                            fontSize = 14.sp
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 100.dp, max = 200.dp)
                        .testTag("video_prompt_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = themeTextPrimary,
                        unfocusedTextColor = themeTextPrimary,
                        cursorColor = VioletLight
                    )
                )

                // --- Cinematic Aesthetics Dropdown Menus for Option Choices ---
                Spacer(modifier = Modifier.height(12.dp))

                var showCinematicOptionsDropdowns by remember { mutableStateOf(false) }
                val activeCount = listOfNotNull(
                    videoState.selectedCameraMotion?.takeIf { it.isNotBlank() },
                    videoState.selectedLighting?.takeIf { it.isNotBlank() },
                    videoState.selectedStyle?.takeIf { it.isNotBlank() },
                    videoState.selectedLensOptics?.takeIf { it.isNotBlank() },
                    videoState.selectedColorPalette?.takeIf { it.isNotBlank() },
                    videoState.selectedPacing?.takeIf { it.isNotBlank() }
                ).size

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(themeSurfaceElevated)
                        .clickable { showCinematicOptionsDropdowns = !showCinematicOptionsDropdowns }
                        .padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🎬 Cinematic Options Dropdowns",
                            color = themeTextPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (activeCount > 0) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(CyanAccent)
                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = "$activeCount active",
                                    color = Color.Black,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (activeCount > 0) {
                            Text(
                                text = "Clear",
                                color = themeTextMuted,
                                fontSize = 11.sp,
                                modifier = Modifier
                                    .clickable {
                                        viewModel.onVideoPresetSelected(
                                            camera = "",
                                            lighting = "",
                                            style = "",
                                            lens = "",
                                            colorPalette = "",
                                            pacing = ""
                                        )
                                    }
                                    .padding(end = 8.dp)
                            )
                        }
                        Icon(
                            imageVector = if (showCinematicOptionsDropdowns) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Toggle Options",
                            tint = CyanAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                AnimatedVisibility(
                    visible = showCinematicOptionsDropdowns,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    // Clean 2-column grid of dropdown menus for option choices
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Row 1: Camera Motion & Lighting Style
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CinematicOptionDropdown(
                                title = "Camera Motion",
                                icon = "🎥",
                                selectedValue = videoState.selectedCameraMotion,
                                options = VideoPromptPresets.CAMERA_MOTIONS,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(camera = it) },
                                modifier = Modifier.weight(1f)
                            )
                            CinematicOptionDropdown(
                                title = "Lighting Style",
                                icon = "💡",
                                selectedValue = videoState.selectedLighting,
                                options = VideoPromptPresets.LIGHTING_STYLES,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(lighting = it) },
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // Row 2: Visual Style & Lens / Optics
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CinematicOptionDropdown(
                                title = "Visual Style",
                                icon = "🎨",
                                selectedValue = videoState.selectedStyle,
                                options = VideoPromptPresets.VISUAL_STYLES,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(style = it) },
                                modifier = Modifier.weight(1f)
                            )
                            CinematicOptionDropdown(
                                title = "Lens & Optics",
                                icon = "🔍",
                                selectedValue = videoState.selectedLensOptics,
                                options = VideoPromptPresets.LENS_OPTICS,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(lens = it) },
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // Row 3: Color Palette & Motion Pacing
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CinematicOptionDropdown(
                                title = "Color Palette",
                                icon = "🌈",
                                selectedValue = videoState.selectedColorPalette,
                                options = VideoPromptPresets.COLOR_PALETTES,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(colorPalette = it) },
                                modifier = Modifier.weight(1f)
                            )
                            CinematicOptionDropdown(
                                title = "Motion Pacing",
                                icon = "⏱️",
                                selectedValue = videoState.selectedPacing,
                                options = VideoPromptPresets.MOTION_PACING,
                                themeSurfaceElevated = themeSurfaceElevated,
                                themeBorder = themeBorder,
                                themeTextPrimary = themeTextPrimary,
                                themeTextSecondary = themeTextSecondary,
                                themeTextMuted = themeTextMuted,
                                onSelect = { viewModel.onVideoPresetSelected(pacing = it) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Active selections summary chips
                val activeSpecs = listOfNotNull(
                    videoState.selectedCameraMotion?.takeIf { it.isNotBlank() }?.let { "🎥 $it" },
                    videoState.selectedLighting?.takeIf { it.isNotBlank() }?.let { "💡 $it" },
                    videoState.selectedStyle?.takeIf { it.isNotBlank() }?.let { "🎨 $it" },
                    videoState.selectedLensOptics?.takeIf { it.isNotBlank() }?.let { "🔍 $it" },
                    videoState.selectedColorPalette?.takeIf { it.isNotBlank() }?.let { "🌈 $it" },
                    videoState.selectedPacing?.takeIf { it.isNotBlank() }?.let { "⏱️ $it" }
                )

                if (activeSpecs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Active Specifications (${activeSpecs.size}):",
                        color = themeTextMuted,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        activeSpecs.forEach { spec ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(themeSurfaceHighlight)
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = spec,
                                    color = CyanAccent,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- "Enhance Prompt for Video" Action Button ---
        Button(
            onClick = { viewModel.enhanceVideoPrompt() },
            enabled = videoState.promptText.isNotBlank() && !videoState.isEnhancing,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .testTag("enhance_video_prompt_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = themeSurfaceElevated,
                disabledContainerColor = themeSurface
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, VioletLight.copy(alpha = 0.5f))
        ) {
            if (videoState.isEnhancing) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = VioletLight,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Enhancing Cinematics...", color = VioletLight, fontSize = 13.sp)
            } else {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = CyanAccent,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "✨ Enhance Prompt for Veo Video",
                    color = VioletLight,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // --- Enhanced Prompt Display Card (If available) ---
        if (videoState.enhancedPromptText.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = themeSurfaceElevated),
                border = androidx.compose.foundation.BorderStroke(1.dp, VioletPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Hollywood-Grade Video Prompt",
                                color = CyanAccent,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        IconButton(
                            onClick = {
                                viewModel.copyToClipboard(context, videoState.enhancedPromptText)
                            },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy Prompt",
                                tint = themeTextSecondary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = videoState.enhancedPromptText,
                        color = themeTextPrimary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Main "Generate Video with Veo 3" Button ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    if (!videoState.isGenerating && videoState.promptText.isNotBlank())
                        EnhanceGradient
                    else
                        Brush.linearGradient(listOf(themeSurfaceElevated, themeSurfaceElevated))
                )
                .clickable(enabled = !videoState.isGenerating && videoState.promptText.isNotBlank()) {
                    viewModel.generateVeoVideo(context)
                }
                .testTag("generate_veo_video_button"),
            contentAlignment = Alignment.Center
        ) {
            if (videoState.isGenerating) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Rendering with Veo 3...",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Movie,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (videoState.selectedMode == VideoMode.TEXT_TO_VIDEO)
                            "Generate Video (${videoState.aspectRatio.apiValue})"
                        else
                            "Animate Photo to Video (${videoState.aspectRatio.apiValue})",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Real-time generation progress banner
        if (videoState.isGenerating && videoState.progressStep.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = themeSurfaceElevated),
                border = androidx.compose.foundation.BorderStroke(1.dp, themeBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = videoState.progressStep,
                        color = CyanAccent,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = VioletPrimary,
                        trackColor = themeSurface
                    )
                }
            }
        }

        // --- Generated Video Player & Output Card ---
        if (!videoState.generatedVideoUrl.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = themeSurface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, CyanAccent),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("video_result_card")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.VideoLibrary,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Veo 3 Video Generated",
                                color = themeTextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(VioletPrimary)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = videoState.aspectRatio.apiValue,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Embedded Video Player with exact selected aspect ratio (16:9 or 9:16)
                    val ratioFloat = if (videoState.aspectRatio == VideoAspectRatio.RATIO_16_9) 16f / 9f else 9f / 16f
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(ratioFloat)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.Black),
                        contentAlignment = Alignment.Center
                    ) {
                        AndroidView(
                            factory = { ctx ->
                                VideoView(ctx).apply {
                                    setVideoURI(Uri.parse(videoState.generatedVideoUrl))
                                    val mediaController = MediaController(ctx)
                                    mediaController.setAnchorView(this)
                                    setMediaController(mediaController)
                                    setOnPreparedListener { mp ->
                                        mp.isLooping = true
                                        start()
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Video Actions: Share, Open in Browser, Copy Link
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Open in external player / browser
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoState.generatedVideoUrl))
                                context.startActivity(intent)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = themeSurfaceElevated),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Open Fullscreen", color = themeTextPrimary, fontSize = 12.sp)
                        }

                        Row {
                            IconButton(
                                onClick = {
                                    val shareIntent = Intent().apply {
                                        action = Intent.ACTION_SEND
                                        putExtra(Intent.EXTRA_TEXT, "Check out this video generated with Veo 3:\n${videoState.generatedVideoUrl}")
                                        type = "text/plain"
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "Share Veo Video"))
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share Video",
                                    tint = themeTextSecondary
                                )
                            }

                            IconButton(
                                onClick = {
                                    viewModel.copyToClipboard(context, videoState.generatedVideoUrl ?: "")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copy Link",
                                    tint = CyanAccent
                                )
                            }
                        }
                    }
                }
            }
        }

        // Gemini API key hint
        if (!hasGeminiKey) {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(themeSurfaceElevated)
                    .clickable { onNavigateToProviders() }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Key,
                    contentDescription = null,
                    tint = CyanAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Veo 3 Simulation & Prototyping Mode",
                        color = themeTextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Configure your Google Gemini API key to access live cloud Veo generation",
                        color = themeTextSecondary,
                        fontSize = 11.sp
                    )
                }
                Text(
                    text = "Key →",
                    color = CyanAccent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
private fun CinematicOptionDropdown(
    title: String,
    icon: String,
    selectedValue: String?,
    options: List<String>,
    themeSurfaceElevated: Color,
    themeBorder: Color,
    themeTextPrimary: Color,
    themeTextSecondary: Color,
    themeTextMuted: Color,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val isSelected = !selectedValue.isNullOrBlank()

    Box(modifier = modifier) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (isSelected) VioletPrimary.copy(alpha = 0.2f) else themeSurfaceElevated,
            border = androidx.compose.foundation.BorderStroke(
                if (isSelected) 1.2.dp else 0.8.dp,
                if (isSelected) CyanAccent else themeBorder
            ),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .clickable { expanded = true }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = icon, fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(
                            text = title,
                            fontSize = 9.sp,
                            color = themeTextMuted,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = if (isSelected) selectedValue!! else "Default",
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) CyanAccent else themeTextSecondary,
                            maxLines = 1
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Expand $title",
                    tint = if (isSelected) CyanAccent else themeTextMuted,
                    modifier = Modifier.size(15.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(themeSurfaceElevated)
                .heightIn(max = 320.dp)
        ) {
            DropdownMenuItem(
                text = {
                    Text(
                        text = "— Default / None —",
                        color = themeTextMuted,
                        fontSize = 12.sp
                    )
                },
                onClick = {
                    onSelect("")
                    expanded = false
                }
            )
            options.forEach { opt ->
                val isItemActive = selectedValue == opt
                DropdownMenuItem(
                    text = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = opt,
                                color = if (isItemActive) CyanAccent else themeTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = if (isItemActive) FontWeight.Bold else FontWeight.Normal
                            )
                            if (isItemActive) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = CyanAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    },
                    onClick = {
                        onSelect(if (isItemActive) "" else opt)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun GapQuestionField(
    question: String,
    hint: String,
    value: String,
    onValueChange: (String) -> Unit,
    suggestions: List<String>,
    onSelectSuggestion: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = question,
            color = themeTextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = hint,
                    color = themeTextMuted,
                    fontSize = 12.sp
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = themeSurfaceElevated,
                unfocusedContainerColor = themeSurfaceElevated,
                focusedBorderColor = CyanAccent.copy(alpha = 0.8f),
                unfocusedBorderColor = themeBorder,
                focusedTextColor = themeTextPrimary,
                unfocusedTextColor = themeTextPrimary,
                cursorColor = CyanAccent
            ),
            shape = RoundedCornerShape(10.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            suggestions.forEach { suggestion ->
                val isChosen = value.equals(suggestion, ignoreCase = true)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isChosen) VioletPrimary.copy(alpha = 0.5f) else themeSurfaceElevated)
                        .border(1.dp, if (isChosen) CyanAccent else themeBorder, RoundedCornerShape(8.dp))
                        .clickable { onSelectSuggestion(suggestion) }
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "+ $suggestion",
                        color = if (isChosen) Color.White else themeTextSecondary,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}
