package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnhanceStyle
import com.example.data.model.ProviderType
import com.example.data.model.SplitComparisonOutcome
import com.example.data.model.SplitModelConfig
import com.example.data.model.SplitScreenComparisonState
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplitScreenComparisonDialog(
    state: SplitScreenComparisonState,
    onDismiss: () -> Unit,
    onPromptChanged: (String) -> Unit,
    onUpdateConfigA: ((SplitModelConfig) -> SplitModelConfig) -> Unit,
    onUpdateConfigB: ((SplitModelConfig) -> SplitModelConfig) -> Unit,
    onRunComparison: () -> Unit,
    onApplyToStudio: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val colors = AppTheme.colors
    val clipboardManager = LocalClipboardManager.current
    var activeTab by remember { mutableStateOf(0) } // 0: Side-by-Side Result, 1: Configuration

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.surface,
        dragHandle = null,
        modifier = Modifier.testTag("split_screen_comparison_modal")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 750.dp)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(CyanAccent, VioletPrimary))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CompareArrows,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Split-Screen Model Benchmarking",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "Run identical prompts across two configs simultaneously",
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = colors.textMuted)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Base Prompt Input Card
            Card(
                shape = RoundedCornerShape(12.dp),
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
                            text = "Base Prompt to Compare",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                        Text(
                            text = "${state.basePrompt.length} chars",
                            fontSize = 10.sp,
                            color = colors.textMuted
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = state.basePrompt,
                        onValueChange = onPromptChanged,
                        placeholder = {
                            Text(
                                "Enter prompt to test against two configurations...",
                                color = colors.textMuted,
                                fontSize = 13.sp
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 65.dp, max = 110.dp)
                            .testTag("split_screen_prompt_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = colors.border,
                            focusedTextColor = colors.textPrimary,
                            unfocusedTextColor = colors.textPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Parallel Model Configurations Row
            Text(
                text = "Dual Configurations",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Config A Panel
                Box(modifier = Modifier.weight(1f)) {
                    SplitConfigCard(
                        title = "Config A",
                        badgeColor = CyanAccent,
                        config = state.configA,
                        onConfigChanged = { newConf -> onUpdateConfigA { newConf } }
                    )
                }

                // Config B Panel
                Box(modifier = Modifier.weight(1f)) {
                    SplitConfigCard(
                        title = "Config B",
                        badgeColor = VioletLight,
                        config = state.configB,
                        onConfigChanged = { newConf -> onUpdateConfigB { newConf } }
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Action: Run Simultaneous Comparison Button
            Button(
                onClick = onRunComparison,
                enabled = !state.isRunningComparison && state.basePrompt.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("run_split_comparison_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VioletPrimary,
                    disabledContainerColor = colors.surfaceHighlight
                )
            ) {
                if (state.isRunningComparison) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Running Dual Generation...",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = CyanAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "⚡ Compare Both Configurations Simultaneously",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Results Section
            if (state.outcomeA != null || state.outcomeB != null) {
                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = colors.border)
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Simultaneous Output Comparison",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Side by Side or Stacked Outcomes
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (state.outcomeA != null) {
                        OutcomeCard(
                            title = "Outcome A (${state.outcomeA.config.modelId})",
                            badgeColor = CyanAccent,
                            outcome = state.outcomeA,
                            onCopy = { clipboardManager.setText(AnnotatedString(state.outcomeA.enhancedText)) },
                            onApply = { onApplyToStudio(state.outcomeA.enhancedText) }
                        )
                    }

                    if (state.outcomeB != null) {
                        OutcomeCard(
                            title = "Outcome B (${state.outcomeB.config.modelId})",
                            badgeColor = VioletLight,
                            outcome = state.outcomeB,
                            onCopy = { clipboardManager.setText(AnnotatedString(state.outcomeB.enhancedText)) },
                            onApply = { onApplyToStudio(state.outcomeB.enhancedText) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SplitConfigCard(
    title: String,
    badgeColor: Color,
    config: SplitModelConfig,
    onConfigChanged: (SplitModelConfig) -> Unit
) {
    val colors = AppTheme.colors
    var showStyleDropdown by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor
                )
                Text(
                    text = "${config.temperature}",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textMuted
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Style Preset Selector
            Box {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(colors.surface)
                        .border(1.dp, colors.border, RoundedCornerShape(8.dp))
                        .clickable { showStyleDropdown = true }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${config.style.iconEmoji} ${config.style.displayName}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textPrimary,
                        maxLines = 1
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = colors.textMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }

                DropdownMenu(
                    expanded = showStyleDropdown,
                    onDismissRequest = { showStyleDropdown = false },
                    modifier = Modifier.background(colors.surface)
                ) {
                    EnhanceStyle.values().take(8).forEach { style ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${style.iconEmoji} ${style.displayName}",
                                    fontSize = 12.sp,
                                    color = colors.textPrimary
                                )
                            },
                            onClick = {
                                onConfigChanged(config.copy(style = style, temperature = style.temperature))
                                showStyleDropdown = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Temperature Slider
            Text(
                text = "Temp: ${String.format("%.2f", config.temperature)}",
                fontSize = 10.sp,
                color = colors.textSecondary
            )
            Slider(
                value = config.temperature,
                onValueChange = { onConfigChanged(config.copy(temperature = it)) },
                valueRange = 0.0f..1.0f,
                steps = 9,
                colors = SliderDefaults.colors(
                    thumbColor = badgeColor,
                    activeTrackColor = badgeColor,
                    inactiveTrackColor = colors.border
                ),
                modifier = Modifier.height(28.dp)
            )
        }
    }
}

@Composable
fun OutcomeCard(
    title: String,
    badgeColor: Color,
    outcome: SplitComparisonOutcome,
    onCopy: () -> Unit,
    onApply: () -> Unit
) {
    val colors = AppTheme.colors

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header with badge and metrics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(badgeColor)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = title,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "${outcome.executionDurationMs}ms",
                        fontSize = 10.sp,
                        color = colors.textMuted
                    )
                    Text(
                        text = "•",
                        fontSize = 10.sp,
                        color = colors.textMuted
                    )
                    Text(
                        text = "${outcome.wordCount} words",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = badgeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Output Text Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.surface)
                    .border(1.dp, colors.border, RoundedCornerShape(8.dp))
                    .padding(10.dp)
            ) {
                Text(
                    text = outcome.enhancedText,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = colors.textPrimary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Card Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onCopy,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, colors.border),
                    modifier = Modifier.height(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = null,
                        tint = colors.textSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy", fontSize = 11.sp, color = colors.textSecondary)
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = onApply,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = badgeColor),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Use in Studio", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                }
            }
        }
    }
}
