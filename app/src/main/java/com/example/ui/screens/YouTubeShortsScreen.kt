package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ALL_SHORTS_PRESETS
import com.example.data.model.ShortsCallToAction
import com.example.data.model.ShortsContentType
import com.example.data.model.ShortsDuration
import com.example.data.model.ShortsHookStrategy
import com.example.data.model.ShortsOutputMode
import com.example.data.model.ShortsPacingAudio
import com.example.data.model.ShortsSceneItem
import com.example.data.model.ShortsShotType
import com.example.data.model.YouTubeShortsState
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

private val ShortsRed = Color(0xFFFF0033)
private val ShortsDarkRed = Color(0xFFCC0029)
private val ShortsGradient = Brush.horizontalGradient(
    colors = listOf(ShortsRed, Color(0xFFFF416C))
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun YouTubeShortsScreen(
    state: YouTubeShortsState,
    viewModel: PromptEnhancerViewModel,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val scrollState = rememberScrollState()

    var showResetDialog by remember { mutableStateOf(false) }
    var selectedTopTab by remember { mutableIntStateOf(0) } // 0: Creator, 1: Reset Tab

    // Preset selector dropdown state
    var presetDropdownExpanded by remember { mutableStateOf(false) }
    var presetFilterQuery by remember { mutableStateOf("") }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.loadScriptFromFile(context, uri)
        }
    }

    // Reset Confirmation Dialog
    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        tint = ShortsRed,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reset Shorts Creator?", fontWeight = FontWeight.Bold, color = colors.textPrimary)
                }
            },
            text = {
                Text(
                    "This will clear the script, reset all shot types, retention architecture, hooks, and audio vibes back to fresh default settings.",
                    color = colors.textSecondary,
                    fontSize = 13.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.resetShortsForm()
                        showResetDialog = false
                        selectedTopTab = 0
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ShortsRed),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Reset Everything", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showResetDialog = false
                    selectedTopTab = 0
                }) {
                    Text("Cancel", color = colors.textSecondary)
                }
            },
            containerColor = colors.surfaceElevated
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // --- HEADER BAR ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(ShortsGradient),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Shorts Logo",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "YouTube Shorts Creator",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                    Text(
                        text = "9:16 Viral Retention Engine",
                        fontSize = 11.sp,
                        color = colors.textSecondary
                    )
                }
            }

            // Quick Preset Picker
            Box {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = colors.surfaceElevated,
                    border = BorderStroke(1.dp, ShortsRed.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { presetDropdownExpanded = true }
                        .testTag("shorts_presets_dropdown_btn")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "⚡", fontSize = 12.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Presets",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ShortsRed
                        )
                        Icon(
                            imageVector = Icons.Default.ExpandMore,
                            contentDescription = "Open Presets",
                            tint = ShortsRed,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                DropdownMenu(
                    expanded = presetDropdownExpanded,
                    onDismissRequest = { presetDropdownExpanded = false },
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .background(colors.surfaceElevated)
                        .heightIn(max = 400.dp)
                ) {
                    Text(
                        text = "CHOOSE A PRESET (${ALL_SHORTS_PRESETS.size} Available)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = ShortsRed,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                    ALL_SHORTS_PRESETS.take(15).forEach { preset ->
                        DropdownMenuItem(
                            text = {
                                Column {
                                    Text(
                                        text = "${preset.emoji} ${preset.title}",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = colors.textPrimary
                                    )
                                    Text(
                                        text = preset.topic,
                                        fontSize = 11.sp,
                                        color = colors.textSecondary,
                                        maxLines = 1
                                    )
                                }
                            },
                            onClick = {
                                viewModel.loadShortsPreset(preset)
                                presetDropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // --- NAVIGATION & RESET TAB ROW ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(colors.surface)
                .border(1.dp, colors.border, RoundedCornerShape(10.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (selectedTopTab == 0) ShortsRed.copy(alpha = 0.2f) else Color.Transparent,
                border = if (selectedTopTab == 0) BorderStroke(1.dp, ShortsRed) else null,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { selectedTopTab = 0 }
                    .testTag("tab_shorts_creator")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Movie,
                        contentDescription = null,
                        tint = if (selectedTopTab == 0) ShortsRed else colors.textSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Shorts Creator",
                        fontSize = 12.sp,
                        fontWeight = if (selectedTopTab == 0) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTopTab == 0) colors.textPrimary else colors.textSecondary
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (selectedTopTab == 1) colors.surfaceElevated else Color.Transparent,
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable {
                        selectedTopTab = 1
                        showResetDialog = true
                    }
                    .testTag("tab_shorts_reset")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Reset",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Reset Form",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // =========================================================================
        // STEP 1: PASTE A SCRIPT
        // =========================================================================
        StepHeader(
            stepNumber = "1",
            title = "Paste Your Script or Topic",
            subtitle = "Input your script draft, transcript, hook, or core idea"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                OutlinedTextField(
                    value = state.form.topicInput,
                    onValueChange = { viewModel.updateShortsTopic(it) },
                    placeholder = {
                        Text(
                            "Paste your raw script, video transcript, story, or video topic here...\n\nExample: 'The secret coffee technique top baristas don't want you to know. 90% of people burn their beans...'",
                            color = colors.textMuted,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 120.dp, max = 220.dp)
                        .testTag("shorts_script_paste_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ShortsRed,
                        unfocusedBorderColor = colors.border,
                        focusedContainerColor = colors.surfaceElevated,
                        unfocusedContainerColor = colors.surfaceElevated
                    ),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Stats and Quick Actions
                val wordCount = remember(state.form.topicInput) {
                    state.form.topicInput.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size
                }
                val estDurationSeconds = remember(wordCount) { (wordCount / 2.5f).toInt() }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = colors.surfaceElevated,
                            border = BorderStroke(0.8.dp, colors.border)
                        ) {
                            Text(
                                text = "$wordCount words • ~${estDurationSeconds}s voiceover",
                                fontSize = 11.sp,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        // Paste from Clipboard
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.surfaceElevated,
                            border = BorderStroke(0.8.dp, colors.border),
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable {
                                    val clip = clipboardManager.getText()?.text
                                    if (!clip.isNullOrBlank()) {
                                        viewModel.updateShortsTopic(clip)
                                    }
                                }
                                .testTag("paste_script_clipboard_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentPaste,
                                    contentDescription = "Paste",
                                    tint = CyanAccent,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Paste", fontSize = 11.sp, color = CyanAccent, fontWeight = FontWeight.SemiBold)
                            }
                        }

                        // Upload file
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.surfaceElevated,
                            border = BorderStroke(0.8.dp, colors.border),
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { filePickerLauncher.launch("text/*") }
                                .testTag("upload_script_file_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.UploadFile,
                                    contentDescription = "Upload",
                                    tint = VioletLight,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Upload .txt", fontSize = 11.sp, color = VioletLight, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }

                // Uploaded Script Pill
                if (state.uploadedScriptAnalysis != null) {
                    val analysis = state.uploadedScriptAnalysis
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = EmeraldSuccess.copy(alpha = 0.15f),
                        border = BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Text("📄", fontSize = 14.sp)
                                Spacer(modifier = Modifier.width(6.dp))
                                Column {
                                    Text(
                                        text = "${analysis.fileName} (${analysis.wordCount} words, Hook: ${analysis.viralHookScore}%)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = EmeraldSuccess
                                    )
                                }
                            }
                            IconButton(
                                onClick = { viewModel.clearUploadedScript() },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear uploaded script",
                                    tint = colors.textSecondary,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // STEP 2: TYPE OF SHOTS & CINEMATOGRAPHY AND SECONDARY CUTAWAY SHOTS
        // =========================================================================
        StepHeader(
            stepNumber = "2",
            title = "Shots, Cinematography & Cutaways",
            subtitle = "Select your primary framing and secondary cutaway angles"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Primary Shot & Cinematography
                Text(
                    text = "PRIMARY SHOT & CINEMATOGRAPHY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))

                var primaryShotDropdownExpanded by remember { mutableStateOf(false) }
                Box(modifier = Modifier.fillMaxWidth()) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = colors.surfaceElevated,
                        border = BorderStroke(1.2.dp, ShortsRed.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { primaryShotDropdownExpanded = true }
                            .testTag("primary_shot_dropdown_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Text(text = state.form.primaryShotType.emoji, fontSize = 20.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = state.form.primaryShotType.displayName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary
                                    )
                                    Text(
                                        text = state.form.primaryShotType.retentionPurpose,
                                        fontSize = 10.sp,
                                        color = colors.textSecondary,
                                        maxLines = 1
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Expand Shot Types",
                                tint = ShortsRed,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = primaryShotDropdownExpanded,
                        onDismissRequest = { primaryShotDropdownExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .background(colors.surfaceElevated)
                            .heightIn(max = 380.dp)
                    ) {
                        ShortsShotType.entries.forEach { shot ->
                            val isSelected = shot == state.form.primaryShotType
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(shot.emoji, fontSize = 18.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = shot.displayName,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSelected) ShortsRed else colors.textPrimary,
                                                fontSize = 13.sp
                                            )
                                            Text(
                                                text = shot.cameraDirection,
                                                fontSize = 10.sp,
                                                color = colors.textSecondary,
                                                maxLines = 1
                                            )
                                        }
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = ShortsRed,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                },
                                onClick = {
                                    viewModel.updateShortsPrimaryShotType(shot)
                                    primaryShotDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = colors.border.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(12.dp))

                // Secondary Cutaway Shots
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SECONDARY CUTAWAY SHOTS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textSecondary,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "${state.form.secondaryShotTypes.size} selected (1-3 ideal)",
                        fontSize = 10.sp,
                        color = VioletLight
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ShortsShotType.entries
                        .filter { it != state.form.primaryShotType }
                        .forEach { cutawayShot ->
                            val isSelected = state.form.secondaryShotTypes.contains(cutawayShot)
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) ShortsRed.copy(alpha = 0.18f) else colors.surfaceElevated,
                                border = BorderStroke(
                                    if (isSelected) 1.2.dp else 1.dp,
                                    if (isSelected) ShortsRed else colors.border
                                ),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { viewModel.toggleShortsSecondaryShotType(cutawayShot) }
                                    .testTag("cutaway_chip_${cutawayShot.id}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = cutawayShot.emoji, fontSize = 12.sp)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = cutawayShot.displayName,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) Color.White else colors.textPrimary
                                    )
                                    if (isSelected) {
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Active",
                                            tint = ShortsRed,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // STEP 3: TARGET VIDEO DURATION
        // =========================================================================
        StepHeader(
            stepNumber = "3",
            title = "Target Video Duration",
            subtitle = "Select your target video length and estimated word count"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "TARGET DURATION WINDOW",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(8.dp))

                val durationChunks = remember {
                    listOf(
                        listOf(ShortsDuration.SEC_10, ShortsDuration.SEC_15, ShortsDuration.SEC_20, ShortsDuration.SEC_30),
                        listOf(ShortsDuration.SEC_45, ShortsDuration.SEC_60, ShortsDuration.SEC_90)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    durationChunks.forEach { rowDurs ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowDurs.forEach { dur ->
                                val isSelected = dur == state.form.duration
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isSelected) ShortsRed.copy(alpha = 0.2f) else colors.surfaceElevated,
                                    border = BorderStroke(
                                        if (isSelected) 1.5.dp else 1.dp,
                                        if (isSelected) ShortsRed else colors.border
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { viewModel.updateShortsDuration(dur) }
                                        .testTag("duration_chip_${dur.id}")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = dur.displayName,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) ShortsRed else colors.textPrimary
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = dur.targetWords,
                                            fontSize = 10.sp,
                                            color = colors.textSecondary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // STEP 4: HOOK STRATEGY (FIRST 3 SECONDS)
        // =========================================================================
        StepHeader(
            stepNumber = "4",
            title = "Hook Strategy (First 3 Seconds)",
            subtitle = "Stop the scroll and create immediate psychological tension"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                ShortsHookStrategy.entries.forEach { hook ->
                    val isSelected = hook == state.form.hookStrategy
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) ShortsRed.copy(alpha = 0.15f) else colors.surfaceElevated,
                        border = BorderStroke(
                            if (isSelected) 1.2.dp else 0.8.dp,
                            if (isSelected) ShortsRed else colors.border
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { viewModel.updateShortsHookStrategy(hook) }
                            .testTag("hook_strategy_${hook.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = hook.emoji, fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = hook.displayName,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                    color = if (isSelected) ShortsRed else colors.textPrimary
                                )
                                Text(
                                    text = hook.description,
                                    fontSize = 10.sp,
                                    color = colors.textSecondary,
                                    maxLines = 1
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = ShortsRed,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Live Hook Preview Formula
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = colors.surfaceElevated,
                    border = BorderStroke(0.8.dp, colors.border),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🎯", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = state.form.hookStrategy.exampleTemplate,
                            fontSize = 11.sp,
                            color = VioletLight,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // STEP 5: AUDIO VIBE
        // =========================================================================
        StepHeader(
            stepNumber = "5",
            title = "Audio Vibe & Sound Design",
            subtitle = "Pacing music, rhythm tempo and kinetic sound design"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "PACING AUDIO & SOUND DESIGN (${ShortsPacingAudio.entries.size} Options)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))

                var pacingDropdownExpanded by remember { mutableStateOf(false) }
                Box(modifier = Modifier.fillMaxWidth()) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = colors.surfaceElevated,
                        border = BorderStroke(1.2.dp, VioletLight.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { pacingDropdownExpanded = true }
                            .testTag("audio_pacing_dropdown_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Text(text = state.form.pacingAudio.emoji, fontSize = 20.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = state.form.pacingAudio.displayName,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = colors.textPrimary
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Surface(
                                            shape = RoundedCornerShape(3.dp),
                                            color = VioletPrimary.copy(alpha = 0.3f)
                                        ) {
                                            Text(
                                                text = state.form.pacingAudio.bpmRange,
                                                fontSize = 9.sp,
                                                color = VioletLight,
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = state.form.pacingAudio.description,
                                        fontSize = 10.sp,
                                        color = colors.textSecondary,
                                        maxLines = 1
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Expand Audio Pacing",
                                tint = VioletLight,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = pacingDropdownExpanded,
                        onDismissRequest = { pacingDropdownExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .background(colors.surfaceElevated)
                            .heightIn(max = 380.dp)
                    ) {
                        ShortsPacingAudio.entries.forEach { pacing ->
                            val isSelected = pacing == state.form.pacingAudio
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(pacing.emoji, fontSize = 18.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = pacing.displayName,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (isSelected) VioletLight else colors.textPrimary,
                                                    fontSize = 13.sp
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Surface(
                                                    shape = RoundedCornerShape(3.dp),
                                                    color = VioletPrimary.copy(alpha = 0.3f)
                                                ) {
                                                    Text(
                                                        text = pacing.bpmRange,
                                                        fontSize = 9.sp,
                                                        color = VioletLight,
                                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                            Text(
                                                text = pacing.description,
                                                fontSize = 10.sp,
                                                color = colors.textSecondary,
                                                maxLines = 1
                                            )
                                        }
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = VioletLight,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                },
                                onClick = {
                                    viewModel.updateShortsPacing(pacing)
                                    pacingDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // STEP 6: END CTA & AUDIENCE
        // =========================================================================
        StepHeader(
            stepNumber = "6",
            title = "End Call to Action & Target Audience",
            subtitle = "Drive comments, subscriptions, bookmark saves or loop seamless"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // CTA selector
                Text(
                    text = "END CALL TO ACTION (CTA)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))

                var ctaDropdownExpanded by remember { mutableStateOf(false) }
                Box(modifier = Modifier.fillMaxWidth()) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = colors.surfaceElevated,
                        border = BorderStroke(1.2.dp, CyanAccent.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { ctaDropdownExpanded = true }
                            .testTag("cta_dropdown_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Text(text = state.form.callToAction.emoji, fontSize = 18.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = state.form.callToAction.displayName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary
                                    )
                                    Text(
                                        text = state.form.callToAction.calloutText,
                                        fontSize = 10.sp,
                                        color = colors.textSecondary,
                                        maxLines = 1
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Expand CTA",
                                tint = CyanAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = ctaDropdownExpanded,
                        onDismissRequest = { ctaDropdownExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .background(colors.surfaceElevated)
                            .heightIn(max = 350.dp)
                    ) {
                        ShortsCallToAction.entries.forEach { cta ->
                            val isSelected = cta == state.form.callToAction
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(cta.emoji, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = cta.displayName,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSelected) CyanAccent else colors.textPrimary,
                                                fontSize = 13.sp
                                            )
                                            Text(
                                                text = cta.calloutText,
                                                fontSize = 10.sp,
                                                color = colors.textSecondary,
                                                maxLines = 1
                                            )
                                        }
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = CyanAccent,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                },
                                onClick = {
                                    viewModel.updateShortsCta(cta)
                                    ctaDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = colors.border.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(12.dp))

                // Target Audience
                Text(
                    text = "TARGET AUDIENCE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = state.form.targetAudience,
                    onValueChange = { viewModel.updateShortsTargetAudience(it) },
                    placeholder = { Text("Describe who this Short is tailored for...", color = colors.textMuted) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("target_audience_input"),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ShortsRed,
                        unfocusedBorderColor = colors.border,
                        focusedContainerColor = colors.surfaceElevated,
                        unfocusedContainerColor = colors.surfaceElevated
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Quick Audience Suggestion Chips
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "Gen-Z & Tech enthusiasts",
                        "Busy entrepreneurs",
                        "Gymtok & Fitness buffs",
                        "Curious learners",
                        "Creatives & Video editors"
                    ).forEach { suggestion ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.surfaceElevated,
                            border = BorderStroke(0.8.dp, colors.border),
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { viewModel.updateShortsTargetAudience(suggestion) }
                        ) {
                            Text(
                                text = suggestion,
                                fontSize = 10.sp,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // =========================================================================
        // PRIMARY ACTION BUTTONS: RESET & GENERATE
        // =========================================================================
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Reset Button
            OutlinedButton(
                onClick = { showResetDialog = true },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("shorts_reset_form_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reset Form",
                    tint = colors.textSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reset", color = colors.textSecondary, fontWeight = FontWeight.SemiBold)
            }

            // Generate Button
            Button(
                onClick = { viewModel.generateShortsContent() },
                enabled = !state.isGenerating,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(ShortsGradient)
                    .testTag("generate_shorts_button")
            ) {
                if (state.isGenerating) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Synthesizing Storyboard...", color = Color.White, fontWeight = FontWeight.Bold)
                } else {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Generate 9:16 Shorts Script",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // =========================================================================
        // GENERATED RESULT SECTION
        // =========================================================================
        if (state.generatedResult != null) {
            val result = state.generatedResult
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.5.dp, ShortsRed.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("shorts_generated_result_card")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Header with title
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "🎬 ${result.topicTitle}",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                            }
                            Text(
                                text = "${result.duration.displayName} • ${result.primaryShotType.displayName} • ${result.contentType.displayName}",
                                fontSize = 11.sp,
                                color = ShortsRed
                            )
                        }

                        // Copy entire script
                        IconButton(
                            onClick = {
                                val fullText = buildString {
                                    appendLine("=== YOUTUBE SHORTS SCRIPT ===")
                                    appendLine("Title: ${result.viralTitles.firstOrNull() ?: result.topicTitle}")
                                    appendLine("Duration: ${result.duration.displayName}")
                                    appendLine("Hook: ${result.hookSentence}")
                                    appendLine("\n--- SCENES ---")
                                    result.scenes.forEach { scene ->
                                        appendLine("[${scene.timestamp}] Scene ${scene.sceneNumber} (${scene.shotType.displayName})")
                                        appendLine("Visual: ${scene.visualAction}")
                                        appendLine("Captions: ${scene.onScreenCaptions}")
                                        appendLine("Voiceover: \"${scene.voiceoverLine}\"")
                                        appendLine("SFX: ${scene.audioSfx}\n")
                                    }
                                    appendLine("Loop Ending: ${result.loopEndingLine}")
                                    appendLine("\nHashtags: ${result.recommendedHashtags.joinToString(" ")}")
                                }
                                viewModel.copyShortsText(context, fullText, "YouTube Shorts Full Script")
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy Full Script",
                                tint = CyanAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Output Mode Tabs
                    val tabs = listOf("🎬 Storyboard", "🎥 9:16 Veo Prompt", "🏷️ Viral Titles", "🧠 Master LLM Prompt")
                    ScrollableTabRow(
                        selectedTabIndex = state.activeResultTab,
                        containerColor = Color.Transparent,
                        contentColor = ShortsRed,
                        edgePadding = 0.dp,
                        indicator = { tabPositions ->
                            if (state.activeResultTab < tabPositions.size) {
                                TabRowDefaults.SecondaryIndicator(
                                    modifier = Modifier.tabIndicatorOffset(tabPositions[state.activeResultTab]),
                                    color = ShortsRed
                                )
                            }
                        }
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = state.activeResultTab == index,
                                onClick = { viewModel.setShortsResultTab(index) },
                                text = {
                                    Text(
                                        text = title,
                                        fontSize = 12.sp,
                                        fontWeight = if (state.activeResultTab == index) FontWeight.Bold else FontWeight.Normal,
                                        color = if (state.activeResultTab == index) ShortsRed else colors.textSecondary
                                    )
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    when (state.activeResultTab) {
                        0 -> {
                            // Storyboard Scene List
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                // Hook banner
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = ShortsRed.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, ShortsRed.copy(alpha = 0.4f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(
                                            text = "⚡ OPENING 3-SECOND HOOK",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = ShortsRed
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "\"${result.hookSentence}\"",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = colors.textPrimary
                                        )
                                    }
                                }

                                result.scenes.forEach { scene ->
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = colors.surfaceElevated,
                                        border = BorderStroke(0.8.dp, colors.border),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Surface(
                                                        shape = RoundedCornerShape(4.dp),
                                                        color = ShortsRed.copy(alpha = 0.2f)
                                                    ) {
                                                        Text(
                                                            text = scene.timestamp,
                                                            fontSize = 10.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = ShortsRed,
                                                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                                        )
                                                    }
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Text(
                                                        text = "Scene ${scene.sceneNumber}: ${scene.shotType.displayName}",
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = colors.textPrimary
                                                    )
                                                }
                                                Text(text = scene.shotType.emoji, fontSize = 14.sp)
                                            }

                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = "Visual: ${scene.visualAction}",
                                                fontSize = 11.sp,
                                                color = colors.textSecondary
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "Voiceover: \"${scene.voiceoverLine}\"",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = VioletLight
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = "Captions: [${scene.onScreenCaptions}]",
                                                    fontSize = 10.sp,
                                                    color = CyanAccent
                                                )
                                                Text(
                                                    text = "SFX: ${scene.audioSfx}",
                                                    fontSize = 10.sp,
                                                    color = colors.textMuted
                                                )
                                            }
                                        }
                                    }
                                }

                                // Seamless loop ending
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = colors.surfaceElevated,
                                    border = BorderStroke(1.dp, VioletLight.copy(alpha = 0.4f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(
                                            text = "🔄 SEAMLESS LOOP OUTRO",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = VioletLight
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "\"${result.loopEndingLine}\"",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = colors.textPrimary
                                        )
                                    }
                                }

                                // Actions
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            val scriptText = result.scenes.joinToString("\n\n") {
                                                "[${it.timestamp}] ${it.voiceoverLine}"
                                            }
                                            viewModel.sendShortsScriptToStudio(scriptText)
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Send to Studio", fontSize = 11.sp, color = VioletLight)
                                    }
                                }
                            }
                        }

                        1 -> {
                            // 9:16 AI Video Prompt
                            Column {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = colors.surfaceElevated,
                                    border = BorderStroke(1.dp, colors.border),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = result.aiVideoPrompt,
                                        fontSize = 12.sp,
                                        color = colors.textPrimary,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            viewModel.copyShortsText(context, result.aiVideoPrompt, "9:16 Video Prompt")
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Copy Prompt", fontSize = 11.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.onInputTextChanged(result.aiVideoPrompt)
                                            viewModel.setActiveTab(0)
                                            viewModel.showToast("✨ Sent prompt to Studio!", isError = false)
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = ShortsRed),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Open in Studio", fontSize = 11.sp, color = Color.White)
                                    }
                                }
                            }
                        }

                        2 -> {
                            // Viral Titles & Metadata
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("HIGH-CTR VIRAL TITLES", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = colors.textSecondary)
                                result.viralTitles.forEachIndexed { i, title ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = colors.surfaceElevated,
                                        border = BorderStroke(0.8.dp, colors.border),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "${i + 1}. $title",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = colors.textPrimary,
                                                modifier = Modifier.weight(1f)
                                            )
                                            IconButton(
                                                onClick = { viewModel.copyShortsText(context, title, "Title") },
                                                modifier = Modifier.size(24.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.ContentCopy,
                                                    contentDescription = "Copy Title",
                                                    tint = CyanAccent,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Text("RECOMMENDED HASHTAGS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = colors.textSecondary)
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    result.recommendedHashtags.forEach { tag ->
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = colors.surfaceElevated,
                                            border = BorderStroke(0.8.dp, CyanAccent.copy(alpha = 0.4f))
                                        ) {
                                            Text(
                                                text = tag,
                                                fontSize = 11.sp,
                                                color = CyanAccent,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        3 -> {
                            // Master LLM Prompt
                            Column {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = colors.surfaceElevated,
                                    border = BorderStroke(1.dp, colors.border),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = result.masterLlmPrompt,
                                        fontSize = 12.sp,
                                        color = colors.textPrimary,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { viewModel.copyShortsText(context, result.masterLlmPrompt, "Master LLM Prompt") },
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Copy Master LLM Prompt", fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
private fun StepHeader(
    stepNumber: String,
    title: String,
    subtitle: String
) {
    val colors = AppTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(ShortsRed),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stepNumber,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = subtitle,
                fontSize = 10.sp,
                color = colors.textSecondary
            )
        }
    }
}
