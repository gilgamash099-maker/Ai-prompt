package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BeatSection
import com.example.data.model.GeneratedMusicTrack
import com.example.data.model.LyricSection
import com.example.data.model.MusicGenerationType
import com.example.data.model.MusicGenre
import com.example.data.model.MusicInspirationCatalog
import com.example.data.model.MusicInstrument
import com.example.data.model.MusicMood
import com.example.data.model.MusicVocalStyle
import com.example.data.model.SongFillInBlanks
import com.example.data.model.SongStructureSection
import com.example.ui.MusicMakerUiState
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MusicMakerScreen(
    state: MusicMakerUiState,
    viewModel: PromptEnhancerViewModel,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val form = state.form
    var activeOutputTab by remember { mutableStateOf(0) } // 0: Lyrics, 1: Beat Stems, 2: Lyria Prompt
    var showCustomLyricsEditor by remember { mutableStateOf(false) }

    val inspirations = remember { MusicInspirationCatalog.inspirations }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("music_maker_screen")
    ) {
        // Hero Header
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
            border = BorderStroke(1.dp, Brush.linearGradient(listOf(CyanAccent, VioletPrimary))),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.radialGradient(listOf(VioletPrimary.copy(alpha = 0.25f), Color.Transparent)))
                    .padding(16.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(CyanAccent, VioletPrimary))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MusicNote,
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Music Maker: Beats to Lyrics",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                                Text(
                                    text = "AI Beats, Song Lyrics & Lyria 3 Generation",
                                    fontSize = 11.sp,
                                    color = colors.textSecondary
                                )
                            }
                        }

                        // Badge
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(VioletPrimary.copy(alpha = 0.3f))
                                .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = form.trackType.badge,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyanAccent
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Track Type Toggle: Short Clip (lyria-3-clip-preview) vs Full-Length (lyria-3-pro-preview)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MusicGenerationType.values().forEach { type ->
                val isSelected = form.trackType == type
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) VioletPrimary.copy(alpha = 0.2f) else colors.surfaceElevated)
                        .border(
                            1.dp,
                            if (isSelected) CyanAccent else colors.border,
                            RoundedCornerShape(12.dp)
                        )
                        .clickable { viewModel.updateMusicForm { it.copy(trackType = type) } }
                        .padding(12.dp)
                        .testTag("track_type_${type.id}")
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = type.displayName,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) CyanAccent else colors.textPrimary
                            )
                            Text(
                                text = "${type.maxDurationSeconds}s",
                                fontSize = 10.sp,
                                color = colors.textMuted
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = type.modelName,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = VioletLight
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = type.description,
                            fontSize = 9.sp,
                            lineHeight = 13.sp,
                            color = colors.textSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Topic / Music Prompt Input & 20 Inspirations
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Song Concept & Narrative Vibe",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                    Text(
                        text = "Lyria 3 Studio",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CyanAccent
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = form.promptIdea,
                    onValueChange = { prompt -> viewModel.updateMusicForm { it.copy(promptIdea = prompt) } },
                    placeholder = {
                        Text(
                            "Describe the beat, story, melody or emotion (e.g. Late night drive in Tokyo under neon lights)...",
                            color = colors.textMuted,
                            fontSize = 12.sp
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 65.dp, max = 110.dp)
                        .testTag("music_prompt_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = colors.border,
                        focusedTextColor = colors.textPrimary,
                        unfocusedTextColor = colors.textPrimary
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 20 Curated Inspirations Carousel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Inspirations (${inspirations.size} Options):",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textSecondary
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(VioletPrimary.copy(alpha = 0.15f))
                            .clickable {
                                val randomInspiration = inspirations.random()
                                viewModel.updateMusicForm {
                                    it.copy(
                                        promptIdea = randomInspiration.promptIdea,
                                        genre = randomInspiration.genre,
                                        mood = randomInspiration.mood,
                                        bpm = randomInspiration.bpm,
                                        keySignature = randomInspiration.keySignature,
                                        vocalStyle = randomInspiration.vocalStyle
                                    )
                                }
                            }
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text("🎲 Random Pick", fontSize = 10.sp, color = CyanAccent, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    inspirations.forEach { inspiration ->
                        val isCurrentGenre = form.genre == inspiration.genre
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isCurrentGenre) VioletPrimary.copy(alpha = 0.2f) else colors.surface)
                                .border(1.dp, if (isCurrentGenre) CyanAccent else colors.border, RoundedCornerShape(12.dp))
                                .clickable {
                                    viewModel.updateMusicForm {
                                        it.copy(
                                            promptIdea = inspiration.promptIdea,
                                            genre = inspiration.genre,
                                            mood = inspiration.mood,
                                            bpm = inspiration.bpm,
                                            keySignature = inspiration.keySignature,
                                            vocalStyle = inspiration.vocalStyle
                                        )
                                    }
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "${inspiration.genre.emoji} ${inspiration.title}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isCurrentGenre) CyanAccent else VioletLight
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "• ${inspiration.bpm} BPM",
                                        fontSize = 9.sp,
                                        color = colors.textMuted
                                    )
                                }
                                Text(
                                    text = inspiration.promptIdea.take(38) + "...",
                                    fontSize = 9.sp,
                                    color = colors.textMuted
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- FILL IN THE BLANKS SONGWRITING ASSISTANT ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
            border = BorderStroke(1.5.dp, if (form.isFillInBlanksVisible) CyanAccent else VioletPrimary.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth().testTag("music_fill_in_blanks_card")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Clickable Header Bar with HELP ME CREATE button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.toggleFillInBlanks() },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(VioletPrimary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "✍️ Need Help Writing a Song & Lyrics?",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(CyanAccent.copy(alpha = 0.2f))
                                        .padding(horizontal = 5.dp, vertical = 1.dp)
                                ) {
                                    Text("Fill-in-the-Blanks", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = CyanAccent)
                                }
                            }
                            Text(
                                text = "Mad-Libs style songwriting generator for lyrics, hook mantras & beats",
                                fontSize = 11.sp,
                                color = colors.textSecondary
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Prominent "HELP ME CREATE" Button
                        Button(
                            onClick = {
                                if (!form.isFillInBlanksVisible) viewModel.toggleFillInBlanks()
                                viewModel.randomizeFillInBlanks()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyanAccent,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("help_me_create_header_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(13.dp), tint = Color.Black)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("HELP ME CREATE", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }

                        IconButton(
                            onClick = { viewModel.toggleFillInBlanks() },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = if (form.isFillInBlanksVisible) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = "Toggle Fill in the Blanks",
                                tint = colors.textSecondary
                            )
                        }
                    }
                }

                // Expanded Guided Form
                AnimatedVisibility(visible = form.isFillInBlanksVisible) {
                    Column(modifier = Modifier.padding(top = 12.dp)) {
                        HorizontalDivider(color = colors.border, thickness = 1.dp)
                        Spacer(modifier = Modifier.height(12.dp))

                        // --- HELP ME CREATE: PRESET MAD-LIBS BUILDER ---
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = VioletPrimary.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth().testTag("help_me_create_preset_box")
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("✨", fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "HELP ME CREATE (PRESET GENERATOR)",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CyanAccent,
                                            letterSpacing = 0.5.sp
                                        )
                                    }
                                    Text(
                                        text = "${form.fillInBlanks.bpm} BPM • ${form.fillInBlanks.scale}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VioletLight
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Sentence format: CREATE A [BLANK] SONG ABOUT [BLANK]
                                Text(
                                    text = "CREATE A \"${form.fillInBlanks.moodPreset}\" SONG ABOUT \"${form.fillInBlanks.topicPreset}\"",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                // Mood Presets
                                Text(
                                    text = "1. Choose Mood [blank]:",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textSecondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    SongFillInBlanks.MOOD_PRESETS.forEach { mood ->
                                        val isSelected = form.fillInBlanks.moodPreset == mood
                                        FilterChip(
                                            selected = isSelected,
                                            onClick = {
                                                viewModel.updateFillInBlanks { it.copy(moodPreset = mood) }
                                            },
                                            label = { Text(mood, fontSize = 10.sp) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = CyanAccent,
                                                selectedLabelColor = Color.Black
                                            ),
                                            modifier = Modifier.testTag("preset_mood_$mood")
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Topic Presets
                                Text(
                                    text = "2. Choose Topic [blank]:",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textSecondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    SongFillInBlanks.TOPIC_PRESETS.forEach { topicPreset ->
                                        val isSelected = form.fillInBlanks.topicPreset == topicPreset
                                        FilterChip(
                                            selected = isSelected,
                                            onClick = {
                                                viewModel.updateFillInBlanks { it.copy(topicPreset = topicPreset, topic = topicPreset) }
                                            },
                                            label = { Text(topicPreset, fontSize = 10.sp) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = VioletLight,
                                                selectedLabelColor = Color.White
                                            ),
                                            modifier = Modifier.testTag("preset_topic_$topicPreset")
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // ADD BPM Control
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "3. ADD BPM (${form.fillInBlanks.bpm} BPM):",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    SongFillInBlanks.BPM_PRESETS.forEach { bpmVal ->
                                        val isSelected = form.fillInBlanks.bpm == bpmVal
                                        FilterChip(
                                            selected = isSelected,
                                            onClick = {
                                                viewModel.updateFillInBlanks { it.copy(bpm = bpmVal) }
                                                viewModel.updateMusicForm { it.copy(bpm = bpmVal) }
                                            },
                                            label = { Text("$bpmVal BPM", fontSize = 10.sp) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = VioletPrimary,
                                                selectedLabelColor = Color.White
                                            ),
                                            modifier = Modifier.testTag("preset_bpm_$bpmVal")
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // ADD SCALE Control
                                Text(
                                    text = "4. ADD SCALE (${form.fillInBlanks.scale}):",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textSecondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    SongFillInBlanks.SCALE_PRESETS.forEach { scaleVal ->
                                        val isSelected = form.fillInBlanks.scale == scaleVal
                                        FilterChip(
                                            selected = isSelected,
                                            onClick = {
                                                viewModel.updateFillInBlanks { it.copy(scale = scaleVal) }
                                                viewModel.updateMusicForm { it.copy(keySignature = scaleVal) }
                                            },
                                            label = { Text(scaleVal, fontSize = 10.sp) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = VioletPrimary,
                                                selectedLabelColor = Color.White
                                            ),
                                            modifier = Modifier.testTag("preset_scale_$scaleVal")
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Quick One-Tap Apply Preset Button
                                Button(
                                    onClick = {
                                        viewModel.applyHelpMeCreatePreset(
                                            mood = form.fillInBlanks.moodPreset,
                                            topic = form.fillInBlanks.topicPreset,
                                            bpm = form.fillInBlanks.bpm,
                                            scale = form.fillInBlanks.scale
                                        )
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = VioletPrimary,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth().height(38.dp).testTag("apply_help_me_create_button")
                                ) {
                                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "⚡ Apply Preset to Concept & Track (${form.fillInBlanks.bpm} BPM, ${form.fillInBlanks.scale})",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Quick Story Preset Pills
                        Text(
                            text = "Or Pick Deep Narrative Story Arc Presets:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textMuted
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val presets = listOf(
                                "Midnight Highway" to (
                                    SongFillInBlanks(
                                        topic = "escaping burnout on an open road at 3 AM",
                                        perspective = "a weary midnight traveler driving towards sunrise",
                                        setting = "an empty rain-slicked highway under cold streetlights",
                                        turningPoint = "I watched the fog lift and realized I am completely free",
                                        chorusHookLine = "Windows rolled down, chasing sparks into the dawn",
                                        lyricStyle = "Poetic & Emotional Storytelling"
                                    )
                                ),
                                "Underdog Victory" to (
                                    SongFillInBlanks(
                                        topic = "winning after being counted out and doubted by everyone",
                                        perspective = "a relentless fighter who refused to stay on the mat",
                                        setting = "a roaring arena under blazing floodlights",
                                        turningPoint = "the bell rang and I stood alone at the center of the ring",
                                        chorusHookLine = "You took the hit, but you couldn't steal the fire",
                                        lyricStyle = "Anthemic Stadium Gang Chant"
                                    )
                                ),
                                "Heartbreak Healing" to (
                                    SongFillInBlanks(
                                        topic = "learning to love my own presence after a painful breakup",
                                        perspective = "a tender soul rediscovering self-worth and peace",
                                        setting = "a sunlit apartment filled with fresh flowers and quiet records",
                                        turningPoint = "I deleted the drafts and let silence feel like sanctuary",
                                        chorusHookLine = "I don't need your approval to feel whole again",
                                        lyricStyle = "Soulful R&B & Smooth Falsetto"
                                    )
                                ),
                                "Cyberpunk Rebel" to (
                                    SongFillInBlanks(
                                        topic = "a rogue hacker tearing down corporate surveillance algorithms",
                                        perspective = "a hooded cyber-rebel operating from underground server rooms",
                                        setting = "a rain-drenched neon metropolis with flying sirens",
                                        turningPoint = "the master override unlocked and the power grid shut down",
                                        chorusHookLine = "Turn off the signal — we are taking back the night",
                                        lyricStyle = "Punchy Rhythmic Trap Cadence"
                                    )
                                ),
                                "Campfire Acoustic" to (
                                    SongFillInBlanks(
                                        topic = "reconnecting with childhood friends under millions of stars",
                                        perspective = "an old friend returning home after years far away",
                                        setting = "a crackling wooden campfire on a calm lakeside shore",
                                        turningPoint = "we picked up the guitars and sang the old chords without skipping a beat",
                                        chorusHookLine = "Time moves on, but some songs never fade away",
                                        lyricStyle = "Nostalgic Indie Dream Pop"
                                    )
                                )
                            )

                            presets.forEach { (name, blankData) ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(colors.surface)
                                        .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                        .clickable {
                                            viewModel.updateFillInBlanks { blankData }
                                        }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(name, fontSize = 10.sp, color = VioletLight, fontWeight = FontWeight.Medium)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Blank 1: Topic
                        Text(
                            text = "1. \"I want to write a song about:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = form.fillInBlanks.topic,
                            onValueChange = { value -> viewModel.updateFillInBlanks { it.copy(topic = value) } },
                            placeholder = { Text("e.g. escaping burnout to chase my music dream...", fontSize = 11.sp, color = colors.textMuted) },
                            modifier = Modifier.fillMaxWidth().testTag("blank_topic_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Escaping 9-5 Burnout", "Overcoming Underestimation", "Healing Broken Heart", "Midnight Highway Escape", "Finding Inner Peace").forEach { chip ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(colors.surface)
                                        .clickable { viewModel.updateFillInBlanks { it.copy(topic = chip) } }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(chip, fontSize = 9.sp, color = colors.textSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Blank 2: Perspective
                        Text(
                            text = "2. \"Told from the perspective of:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = form.fillInBlanks.perspective,
                            onValueChange = { value -> viewModel.updateFillInBlanks { it.copy(perspective = value) } },
                            placeholder = { Text("e.g. a restless midnight highway wanderer...", fontSize = 11.sp, color = colors.textMuted) },
                            modifier = Modifier.fillMaxWidth().testTag("blank_perspective_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Weary Midnight Wanderer", "Ambitious Dreamer", "Resilient Fighter", "Old Soul Reminiscing", "Indie Busker").forEach { chip ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(colors.surface)
                                        .clickable { viewModel.updateFillInBlanks { it.copy(perspective = chip) } }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(chip, fontSize = 9.sp, color = colors.textSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Blank 3: Setting
                        Text(
                            text = "3. \"Set in the atmosphere of:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = form.fillInBlanks.setting,
                            onValueChange = { value -> viewModel.updateFillInBlanks { it.copy(setting = value) } },
                            placeholder = { Text("e.g. an empty rain-slicked highway at 3 AM...", fontSize = 11.sp, color = colors.textMuted) },
                            modifier = Modifier.fillMaxWidth().testTag("blank_setting_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Rainy Neon City", "Sunset Coastal Road", "3 AM Empty Diner", "Buzzing Underground Club", "Lakeside Campfire").forEach { chip ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(colors.surface)
                                        .clickable { viewModel.updateFillInBlanks { it.copy(setting = chip) } }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(chip, fontSize = 9.sp, color = colors.textSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Blank 4: Turning Point
                        Text(
                            text = "4. \"The emotional turning point is when:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = form.fillInBlanks.turningPoint,
                            onValueChange = { value -> viewModel.updateFillInBlanks { it.copy(turningPoint = value) } },
                            placeholder = { Text("e.g. I realized I never needed anyone's permission to be great...", fontSize = 11.sp, color = colors.textMuted) },
                            modifier = Modifier.fillMaxWidth().testTag("blank_turning_point_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Realized My Own Worth", "Let Go Of The Past", "Morning Sun Hit The Road", "Bassline Washed The Fear Away").forEach { chip ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(colors.surface)
                                        .clickable { viewModel.updateFillInBlanks { it.copy(turningPoint = chip) } }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(chip, fontSize = 9.sp, color = colors.textSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Blank 5: Chorus Hook Line
                        Text(
                            text = "5. \"Featuring the killer chorus hook / mantra line:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = form.fillInBlanks.chorusHookLine,
                            onValueChange = { value -> viewModel.updateFillInBlanks { it.copy(chorusHookLine = value) } },
                            placeholder = { Text("e.g. 'We won't look back into the dark'...", fontSize = 11.sp, color = colors.textMuted) },
                            modifier = Modifier.fillMaxWidth().testTag("blank_hook_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("You can't steal my fire", "Chasing sparks in the cold", "Peace in the quiet silence", "Turn the pain to gold").forEach { chip ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(colors.surface)
                                        .clickable { viewModel.updateFillInBlanks { it.copy(chorusHookLine = chip) } }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text("\"$chip\"", fontSize = 9.sp, color = colors.textSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Blank 6: Lyric Delivery Style
                        Text(
                            text = "6. \"Lyric delivery & cadence style:\"",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                "Poetic & Emotional Storytelling",
                                "Catchy Pop Earworm Chorus",
                                "Punchy Rhythmic Trap Cadence",
                                "Soulful R&B & Smooth Falsetto",
                                "Anthemic Stadium Gang Chant",
                                "Nostalgic Indie Dream Pop"
                            ).forEach { style ->
                                val isSelected = form.fillInBlanks.lyricStyle == style
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.updateFillInBlanks { it.copy(lyricStyle = style) } },
                                    label = { Text(style, fontSize = 10.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = VioletPrimary,
                                        selectedLabelColor = Color.White,
                                        containerColor = colors.surface,
                                        labelColor = colors.textSecondary
                                    ),
                                    border = BorderStroke(1.dp, if (isSelected) CyanAccent else colors.border)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Assistant Action Buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { viewModel.randomizeFillInBlanks() },
                                modifier = Modifier.weight(1f).height(42.dp),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, VioletLight)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp), tint = CyanAccent)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Surprise Me", fontSize = 11.sp, color = CyanAccent)
                            }

                            OutlinedButton(
                                onClick = { viewModel.clearFillInBlanks() },
                                modifier = Modifier.height(42.dp),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, colors.border)
                            ) {
                                Text("Clear", fontSize = 11.sp, color = colors.textSecondary)
                            }

                            Button(
                                onClick = { viewModel.applyFillInBlanksToSong(autoGenerate = false) },
                                modifier = Modifier.weight(1.5f).height(42.dp).testTag("apply_blanks_button"),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary)
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("✨ Apply & Create Lyrics", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- SONG STRUCTURE & SECTIONS CARD (ADD ANOTHER SECTION TO THE SONG) ---
        var isSectionListExpanded by remember { mutableStateOf(true) }
        var showAddSectionPicker by remember { mutableStateOf(false) }

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
            border = BorderStroke(1.dp, VioletPrimary.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth().testTag("song_structure_card")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Structure Header Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { isSectionListExpanded = !isSectionListExpanded }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(VioletPrimary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MusicNote,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "🎼 Song Structure & Sections",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(VioletPrimary.copy(alpha = 0.25f))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "${form.songSections.size} sections",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VioletLight
                                    )
                                }
                            }
                            Text(
                                text = "Build verses, choruses, drops & solos in custom order",
                                fontSize = 11.sp,
                                color = colors.textSecondary
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(colors.surface)
                                .border(1.dp, colors.border, RoundedCornerShape(8.dp))
                                .clickable {
                                    viewModel.compileSectionsToCustomLyrics()
                                    showCustomLyricsEditor = true
                                }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .testTag("compile_sections_button")
                        ) {
                            Text("⚡ Compile", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CyanAccent)
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        IconButton(
                            onClick = { isSectionListExpanded = !isSectionListExpanded },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = if (isSectionListExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = "Toggle Section List",
                                tint = colors.textSecondary
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = isSectionListExpanded) {
                    Column(modifier = Modifier.padding(top = 10.dp)) {
                        HorizontalDivider(color = colors.border, thickness = 1.dp)
                        Spacer(modifier = Modifier.height(10.dp))

                        // Individual Sections List
                        form.songSections.forEachIndexed { _, section ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = colors.surface,
                                border = BorderStroke(1.dp, colors.border),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .testTag("song_section_${section.id}")
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(
                                                        when {
                                                            section.sectionType.contains("Chorus", ignoreCase = true) -> CyanAccent.copy(alpha = 0.25f)
                                                            section.sectionType.contains("Drop", ignoreCase = true) -> VioletPrimary.copy(alpha = 0.35f)
                                                            section.sectionType.contains("Solo", ignoreCase = true) -> Color(0xFFFF9800).copy(alpha = 0.25f)
                                                            else -> colors.surfaceElevated
                                                        }
                                                    )
                                                    .padding(horizontal = 7.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = "[${section.sectionType}]",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = when {
                                                        section.sectionType.contains("Chorus", ignoreCase = true) -> CyanAccent
                                                        section.sectionType.contains("Drop", ignoreCase = true) -> VioletLight
                                                        section.sectionType.contains("Solo", ignoreCase = true) -> Color(0xFFFFB74D)
                                                        else -> colors.textPrimary
                                                    }
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = "Energy: ${"⚡".repeat(section.energyLevel.coerceIn(1, 5))}",
                                                fontSize = 10.sp,
                                                color = colors.textMuted
                                            )
                                        }

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            // Energy level selector dots (1-5)
                                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                                (1..5).forEach { star ->
                                                    Box(
                                                        modifier = Modifier
                                                            .size(14.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                if (star <= section.energyLevel) CyanAccent else colors.border
                                                            )
                                                            .clickable {
                                                                viewModel.updateSongStructureSection(
                                                                    sectionId = section.id,
                                                                    energyLevel = star
                                                                )
                                                            }
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            IconButton(
                                                onClick = { viewModel.removeSongStructureSection(section.id) },
                                                modifier = Modifier.size(24.dp).testTag("delete_section_${section.id}")
                                            ) {
                                                Icon(
                                                    Icons.Default.DeleteOutline,
                                                    contentDescription = "Remove Section",
                                                    tint = colors.textMuted,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    OutlinedTextField(
                                        value = section.content,
                                        onValueChange = { newContent ->
                                            viewModel.updateSongStructureSection(
                                                sectionId = section.id,
                                                content = newContent
                                            )
                                        },
                                        placeholder = {
                                            Text(
                                                text = "Lyrics lines, vocal cadence, or instrumental cues...",
                                                fontSize = 10.sp,
                                                color = colors.textMuted
                                            )
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("section_input_${section.id}"),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = CyanAccent,
                                            unfocusedBorderColor = colors.border,
                                            focusedContainerColor = colors.surfaceElevated,
                                            unfocusedContainerColor = colors.surfaceElevated
                                        ),
                                        textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp, color = colors.textPrimary)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // --- "+ ADD ANOTHER SECTION TO THE SONG" BUTTON & PRESET SELECTOR ---
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = colors.surface,
                            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Button(
                                    onClick = { showAddSectionPicker = !showAddSectionPicker },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CyanAccent,
                                        contentColor = Color.Black
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth().height(40.dp).testTag("add_another_section_button")
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Black)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "+ ADD ANOTHER SECTION TO THE SONG",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                AnimatedVisibility(visible = showAddSectionPicker) {
                                    Column(modifier = Modifier.padding(top = 8.dp)) {
                                        Text(
                                            text = "Pick Section Type to Add:",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = colors.textSecondary
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .horizontalScroll(rememberScrollState()),
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            val sectionPresets = listOf(
                                                "Verse 1",
                                                "Pre-Chorus",
                                                "Chorus / Hook",
                                                "Verse 2",
                                                "Guitar Solo",
                                                "Synth Breakdown",
                                                "Bridge",
                                                "Beat Drop",
                                                "Outro",
                                                "Custom"
                                            )
                                            sectionPresets.forEach { presetName ->
                                                Box(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .background(VioletPrimary.copy(alpha = 0.2f))
                                                        .border(1.dp, VioletLight.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                                        .clickable {
                                                            viewModel.addSongStructureSection(
                                                                sectionType = presetName,
                                                                content = "",
                                                                energy = when (presetName) {
                                                                    "Intro", "Outro" -> 2
                                                                    "Verse 1", "Verse 2" -> 3
                                                                    "Pre-Chorus", "Bridge" -> 4
                                                                    "Chorus / Hook", "Beat Drop", "Guitar Solo" -> 5
                                                                    else -> 3
                                                                }
                                                            )
                                                            showAddSectionPicker = false
                                                        }
                                                        .padding(horizontal = 8.dp, vertical = 5.dp)
                                                        .testTag("add_section_preset_$presetName")
                                                ) {
                                                    Text(
                                                        text = "+ $presetName",
                                                        fontSize = 10.sp,
                                                        color = VioletLight,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- CUSTOM / GENERATED SONG LYRICS VIEW & EDITOR ---
        if (form.customLyricsInput.isNotBlank() || showCustomLyricsEditor) {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
                border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth().testTag("custom_lyrics_card")
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Edit, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Song Lyrics (Generated from Blanks / Editable)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(colors.surface)
                                    .clickable {
                                        clipboardManager.setText(AnnotatedString(form.customLyricsInput))
                                    }
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text("📋 Copy", fontSize = 10.sp, color = CyanAccent)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(colors.surface)
                                    .clickable {
                                        viewModel.updateMusicForm { it.copy(customLyricsInput = "") }
                                        showCustomLyricsEditor = false
                                    }
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text("Clear", fontSize = 10.sp, color = colors.textMuted)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = form.customLyricsInput,
                        onValueChange = { lyrics -> viewModel.updateMusicForm { it.copy(customLyricsInput = lyrics) } },
                        placeholder = { Text("Write or paste lyrics with [Verse], [Chorus] labels...", fontSize = 11.sp, color = colors.textMuted) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 100.dp, max = 220.dp)
                            .testTag("custom_lyrics_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = colors.border,
                            focusedTextColor = colors.textPrimary,
                            unfocusedTextColor = colors.textPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Use these custom lyrics in track output:",
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                        Switch(
                            checked = !form.generateLyricsAutomatically,
                            onCheckedChange = { useFilled ->
                                viewModel.updateMusicForm { it.copy(generateLyricsAutomatically = !useFilled) }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CyanAccent,
                                checkedTrackColor = VioletPrimary
                            ),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // --- MUSIC GENRE (20 OPTIONS) ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Music Genre (${MusicGenre.values().size} Options)",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = "Selected: ${form.genre.displayName}",
                fontSize = 11.sp,
                color = CyanAccent,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MusicGenre.values().forEach { genre ->
                val isSelected = form.genre == genre
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        viewModel.updateMusicForm {
                            it.copy(genre = genre, bpm = genre.defaultBpm, keySignature = genre.defaultKey)
                        }
                    },
                    label = { Text("${genre.emoji} ${genre.displayName}", fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VioletPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = colors.surfaceElevated,
                        labelColor = colors.textSecondary
                    ),
                    border = BorderStroke(1.dp, if (isSelected) CyanAccent else colors.border)
                )
            }
        }

        // Selected Genre Context Pill
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${form.genre.emoji} ${form.genre.displayName} (${form.genre.defaultBpm} BPM, ${form.genre.defaultKey}) — ${form.genre.description}",
            fontSize = 10.sp,
            color = colors.textMuted
        )

        Spacer(modifier = Modifier.height(14.dp))

        // --- MOOD & SONIC ATMOSPHERE (20 OPTIONS) ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Mood & Sonic Atmosphere (${MusicMood.values().size} Options)",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = "Selected: ${form.mood.displayName}",
                fontSize = 11.sp,
                color = CyanAccent,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MusicMood.values().forEach { mood ->
                val isSelected = form.mood == mood
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.updateMusicForm { it.copy(mood = mood) } },
                    label = { Text("${mood.emoji} ${mood.displayName}", fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VioletPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = colors.surfaceElevated,
                        labelColor = colors.textSecondary
                    ),
                    border = BorderStroke(1.dp, if (isSelected) CyanAccent else colors.border)
                )
            }
        }

        // Selected Mood Sonic Cue Pill
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Sonic Cue: ${form.mood.sonicCue}",
            fontSize = 10.sp,
            color = colors.textMuted
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Tempo / BPM & Key Controls
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Speed, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Tempo: ${form.bpm} BPM",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                    }

                    Text(
                        text = "Key: ${form.keySignature}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = VioletLight
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Slider(
                    value = form.bpm.toFloat(),
                    onValueChange = { viewModel.updateMusicForm { f -> f.copy(bpm = it.toInt()) } },
                    valueRange = 60f..180f,
                    colors = SliderDefaults.colors(
                        thumbColor = CyanAccent,
                        activeTrackColor = VioletPrimary,
                        inactiveTrackColor = colors.border
                    ),
                    modifier = Modifier.height(26.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // --- VOCAL STYLE (20 OPTIONS) ---
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Vocal Style (${MusicVocalStyle.values().size} Options)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textSecondary
                    )
                    Text(
                        text = "${form.vocalStyle.emoji} ${form.vocalStyle.displayName}",
                        fontSize = 10.sp,
                        color = VioletLight
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MusicVocalStyle.values().forEach { style ->
                        val isSelected = form.vocalStyle == style
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.updateMusicForm { it.copy(vocalStyle = style) } },
                            label = { Text("${style.emoji} ${style.displayName}", fontSize = 10.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = VioletPrimary,
                                selectedLabelColor = Color.White,
                                containerColor = colors.surface,
                                labelColor = colors.textSecondary
                            ),
                            border = BorderStroke(1.dp, if (isSelected) CyanAccent else colors.border)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "${form.vocalStyle.displayName}: ${form.vocalStyle.description}",
                    fontSize = 9.sp,
                    color = colors.textMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- INSTRUMENTATION ELEMENTS (20 OPTIONS) ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Instrumentation Elements (${form.selectedInstruments.size}/${MusicInstrument.values().size} Selected)",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surface)
                        .clickable {
                            viewModel.updateMusicForm {
                                it.copy(
                                    selectedInstruments = setOf(
                                        MusicInstrument.BASS_808,
                                        MusicInstrument.ELECTRIC_BASS,
                                        MusicInstrument.SYNTH_LEAD,
                                        MusicInstrument.GRAND_PIANO,
                                        MusicInstrument.LUSH_SYNTH_PADS
                                    )
                                )
                            }
                        }
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("Core 5", fontSize = 9.sp, color = CyanAccent)
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surface)
                        .clickable {
                            viewModel.updateMusicForm { it.copy(selectedInstruments = MusicInstrument.values().toSet()) }
                        }
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("All 20", fontSize = 9.sp, color = VioletLight)
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surface)
                        .clickable {
                            viewModel.updateMusicForm { it.copy(selectedInstruments = emptySet()) }
                        }
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("Clear", fontSize = 9.sp, color = colors.textMuted)
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            MusicInstrument.values().forEach { instrument ->
                val isSelected = form.selectedInstruments.contains(instrument)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        val updated = if (isSelected) {
                            form.selectedInstruments - instrument
                        } else {
                            form.selectedInstruments + instrument
                        }
                        viewModel.updateMusicForm { it.copy(selectedInstruments = updated) }
                    },
                    label = { Text("${instrument.emoji} ${instrument.displayName}", fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VioletPrimary.copy(alpha = 0.8f),
                        selectedLabelColor = Color.White,
                        containerColor = colors.surfaceElevated,
                        labelColor = colors.textSecondary
                    ),
                    border = BorderStroke(1.dp, if (isSelected) CyanAccent else colors.border)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Main Music Generation Button
        Button(
            onClick = { viewModel.generateMusicTrack() },
            enabled = !state.isGenerating,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("generate_music_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VioletPrimary,
                disabledContainerColor = colors.surfaceHighlight
            )
        ) {
            if (state.isGenerating) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Generating Beats & Lyrics...",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            } else {
                Icon(
                    imageVector = Icons.Default.MusicNote,
                    contentDescription = null,
                    tint = CyanAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "⚡ Generate Music Track with ${form.trackType.modelName}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Generated Track Studio Showcase
        if (state.generatedTrack != null) {
            val track = state.generatedTrack
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = colors.border)
            Spacer(modifier = Modifier.height(16.dp))

            // Studio Track Showcase Player Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
                border = BorderStroke(1.dp, Brush.linearGradient(listOf(CyanAccent, VioletPrimary))),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Track Title & Badges
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = track.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary
                            )
                            Text(
                                text = "${track.genre.displayName} • ${track.bpm} BPM • Key of ${track.keySignature}",
                                fontSize = 11.sp,
                                color = VioletLight
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(VioletPrimary.copy(alpha = 0.3f))
                                .border(1.dp, CyanAccent.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = track.modelUsed,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyanAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Audio Waveform Visualizer
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(colors.surface)
                            .border(1.dp, colors.border, RoundedCornerShape(10.dp))
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            track.waveformPoints.take(36).forEachIndexed { index, heightFactor ->
                                val active = (index.toFloat() / 36f) <= state.synthesizerProgress
                                Box(
                                    modifier = Modifier
                                        .width(3.dp)
                                        .height((40 * heightFactor).dp.coerceAtLeast(6.dp))
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(
                                            if (active) CyanAccent
                                            else VioletPrimary.copy(alpha = 0.5f)
                                        )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Synthesizer Audio Playback Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    if (state.isSynthesizerPlaying) {
                                        viewModel.stopSynthesizerBeat()
                                    } else {
                                        viewModel.playSynthesizerBeat()
                                    }
                                },
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(CyanAccent)
                                    .testTag("play_beat_synthesizer_button")
                            ) {
                                Icon(
                                    imageVector = if (state.isSynthesizerPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = "Play/Pause",
                                    tint = Color.Black
                                )
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Column {
                                Text(
                                    text = if (state.isSynthesizerPlaying) "Synthesizing Preview Audio..." else "Realtime Beat Synth Preview",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                                Text(
                                    text = "${track.bpm} BPM Rhythm • AudioTrack Stream",
                                    fontSize = 10.sp,
                                    color = colors.textMuted
                                )
                            }
                        }

                        Text(
                            text = if (track.trackType == MusicGenerationType.SHORT_CLIP) "0:30" else "2:45",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Tab Navigation (Lyrics vs Beat Stems vs Lyria Prompt)
            TabRow(
                selectedTabIndex = activeOutputTab,
                containerColor = colors.surfaceElevated,
                contentColor = CyanAccent,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[activeOutputTab]),
                        color = CyanAccent
                    )
                }
            ) {
                Tab(
                    selected = activeOutputTab == 0,
                    onClick = { activeOutputTab = 0 },
                    text = { Text("Song Lyrics", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) }
                )
                Tab(
                    selected = activeOutputTab == 1,
                    onClick = { activeOutputTab = 1 },
                    text = { Text("Beat Stems", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) }
                )
                Tab(
                    selected = activeOutputTab == 2,
                    onClick = { activeOutputTab = 2 },
                    text = { Text("Lyria 3 Prompt", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (activeOutputTab) {
                0 -> {
                    // Song Lyrics View
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        track.lyrics.forEach { section ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = colors.surface),
                                border = BorderStroke(1.dp, colors.border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = section.sectionName,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CyanAccent
                                        )
                                        if (section.timestampTag.isNotBlank()) {
                                            Text(
                                                text = section.timestampTag,
                                                fontSize = 10.sp,
                                                color = colors.textMuted
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    section.lines.forEach { line ->
                                        Text(
                                            text = line,
                                            fontSize = 12.sp,
                                            lineHeight = 18.sp,
                                            color = colors.textPrimary
                                        )
                                    }
                                }
                            }
                        }

                        // Copy Lyrics Action
                        Button(
                            onClick = {
                                val allLyrics = track.lyrics.joinToString("\n\n") { sec ->
                                    "[${sec.sectionName}]\n" + sec.lines.joinToString("\n")
                                }
                                clipboardManager.setText(AnnotatedString(allLyrics))
                                viewModel.showToast("📋 Copied full song lyrics!", isError = false)
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = colors.surfaceElevated),
                            border = BorderStroke(1.dp, colors.border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Copy Full Song Lyrics", fontSize = 12.sp, color = colors.textPrimary)
                        }
                    }
                }
                1 -> {
                    // Beat Arrangement & Stems
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        track.beatSections.forEach { beat ->
                            Card(
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = colors.surface),
                                border = BorderStroke(1.dp, colors.border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = beat.name,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = colors.textPrimary
                                        )
                                        Text(
                                            text = beat.arrangement,
                                            fontSize = 11.sp,
                                            color = colors.textSecondary
                                        )
                                    }

                                    // Energy Meter
                                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                        (1..5).forEach { level ->
                                            Box(
                                                modifier = Modifier
                                                    .width(4.dp)
                                                    .height(16.dp)
                                                    .clip(RoundedCornerShape(2.dp))
                                                    .background(
                                                        if (level <= beat.energyLevel) CyanAccent
                                                        else colors.border
                                                    )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                2 -> {
                    // Lyria 3 Master Prompt Card
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = colors.surface),
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Engineered Google Lyria 3 Audio Generation Prompt",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = VioletLight
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(colors.surfaceElevated)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = track.lyriaPrompt,
                                    fontSize = 11.sp,
                                    lineHeight = 16.sp,
                                    color = colors.textPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(track.lyriaPrompt))
                                    viewModel.showToast("📋 Copied Lyria 3 Master Prompt!", isError = false)
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Copy Lyria Prompt", fontSize = 12.sp, color = Color.White)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Cross-Feature Synergy: Send Music Beat to Shorts Creator!
            Button(
                onClick = {
                    viewModel.setActiveTab(1) // Switch to Shorts tab
                    viewModel.showToast("🚀 Sent audio beat settings to YouTube Shorts!", isError = false)
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF0033)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .testTag("send_audio_to_shorts_button")
            ) {
                Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Sync Audio to YouTube Shorts Creator",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
