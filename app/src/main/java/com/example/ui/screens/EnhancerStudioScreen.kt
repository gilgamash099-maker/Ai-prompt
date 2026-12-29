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
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.BatchProcessingDialog
import com.example.ui.components.SaveVersionDialog
import com.example.ui.components.SharePromptToCommunityDialog
import com.example.ui.components.VersionHistoryComparisonDialog
import com.example.ui.theme.AmberAccent
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnhanceStyle
import com.example.data.model.ProviderType
import com.example.ui.EnhancerUiState
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.components.EnhanceStyleChipSelector
import com.example.ui.components.GradientEnhanceButton
import com.example.ui.components.ModelBadgeChip
import com.example.ui.components.PromptComparisonBanner
import com.example.ui.components.PromptComparisonView
import com.example.ui.components.PromptingOptionsCard
import com.example.ui.components.RtlIndicatorBadge
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@Composable
fun EnhancerStudioScreen(
    state: EnhancerUiState,
    viewModel: PromptEnhancerViewModel,
    onNavigateToProviders: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val colors = AppTheme.colors

    var providerDropdownExpanded by remember { mutableStateOf(false) }
    var modelDropdownExpanded by remember { mutableStateOf(false) }

    var textFieldValue by remember(state.inputText) {
        mutableStateOf(
            TextFieldValue(
                text = state.inputText,
                selection = if (state.selection.max <= state.inputText.length) state.selection else TextRange(state.inputText.length)
            )
        )
    }

    val currentModel = state.selectedProvider.models.find { it.id == state.selectedModelId }
        ?: state.selectedProvider.models.first()

    val layoutDirection = if (state.isRtlDetected) LayoutDirection.Rtl else LayoutDirection.Ltr

    val allVersions by viewModel.allPromptVersions.collectAsStateWithLifecycle()
    val currentGroupKey by viewModel.currentPromptGroupKey.collectAsStateWithLifecycle()
    val currentVerNum by viewModel.currentPromptVersionNumber.collectAsStateWithLifecycle()
    val batchState by viewModel.batchProcessState.collectAsStateWithLifecycle()
    val roomTemplates by viewModel.roomTemplates.collectAsStateWithLifecycle()

    var showSaveVersionDialog by remember { mutableStateOf(false) }
    var showVersionsComparisonDialog by remember { mutableStateOf(false) }
    var showCommunityShareDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // --- Sleek Uncluttered Top Bar: Provider, Templates Drawer Pill, Batch Mode, Active Switch ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(colors.surface)
                .border(1.dp, colors.border, RoundedCornerShape(16.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left: Provider & Model Quick Dropdown
            Box {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(colors.surfaceElevated)
                        .clickable { providerDropdownExpanded = true }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("provider_quick_picker")
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (state.currentProviderApiKey.isNotBlank()) CyanAccent else VioletLight)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = state.selectedProvider.displayName,
                        color = colors.textPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Switch Provider",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(15.dp)
                    )
                }

                DropdownMenu(
                    expanded = providerDropdownExpanded,
                    onDismissRequest = { providerDropdownExpanded = false },
                    modifier = Modifier.background(colors.surfaceElevated)
                ) {
                    ProviderType.entries.forEach { provider ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = provider.displayName,
                                    color = if (provider == state.selectedProvider) VioletLight else colors.textPrimary,
                                    fontWeight = if (provider == state.selectedProvider) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 13.sp
                                )
                            },
                            onClick = {
                                viewModel.onProviderSelected(provider)
                                providerDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            // Center Actions: Templates & Batch Mode
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = VioletPrimary.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, VioletLight.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.openTemplatesDrawer() }
                        .testTag("open_templates_drawer_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = "Templates",
                            tint = VioletLight,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Templates",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = VioletLight
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = CyanAccent.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.openBatchProcessing() }
                        .testTag("open_batch_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlashOn,
                            contentDescription = "Batch Mode",
                            tint = CyanAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Batch",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                    }
                }
            }

            // Right: Active / Pause Switch
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (state.isPaused) "Paused" else "Active",
                    color = if (state.isPaused) colors.textMuted else CyanAccent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Switch(
                    checked = !state.isPaused,
                    onCheckedChange = { viewModel.togglePause() },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = VioletPrimary,
                        uncheckedThumbColor = colors.textMuted,
                        uncheckedTrackColor = colors.surfaceHighlight
                    ),
                    modifier = Modifier.testTag("enable_pause_switch")
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Horizontal Chip Selector for Prompt Refinement Styles (Predefined + Curated Custom) ---
        EnhanceStyleChipSelector(
            selectedStyle = state.selectedStyle,
            onStyleSelected = { viewModel.onStyleSelected(it) },
            activeCuratedStyles = state.activeCuratedStyles,
            selectedCustomStyle = state.selectedCustomStyle,
            onCustomStyleSelected = { viewModel.onSelectCustomStyle(it) },
            onOpenCustomStyleModal = { initialTab -> viewModel.openStyleSubmissionDialog(initialTab) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        // --- Side-by-Side Refinement Comparison View ---
        if (state.lastComparison != null) {
            if (state.showComparisonView) {
                PromptComparisonView(
                    comparison = state.lastComparison,
                    layoutMode = state.comparisonLayoutMode,
                    onChangeLayoutMode = { viewModel.setComparisonLayoutMode(it) },
                    onRevertToOriginal = {
                        viewModel.revertToOriginalPrompt()
                        val orig = state.lastComparison.originalPrompt
                        textFieldValue = TextFieldValue(orig, TextRange(orig.length))
                    },
                    onApplyEnhanced = {
                        viewModel.applyEnhancedPrompt()
                        val enh = state.lastComparison.enhancedPrompt
                        textFieldValue = TextFieldValue(enh, TextRange(enh.length))
                    },
                    onDismiss = { viewModel.dismissComparison() },
                    onViewVersionHistory = { showVersionsComparisonDialog = true }
                )
                Spacer(modifier = Modifier.height(14.dp))
            } else {
                PromptComparisonBanner(
                    comparison = state.lastComparison,
                    onClick = { viewModel.toggleComparisonView() }
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        // --- Prompt Input Card ---
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(
                1.dp,
                if (state.isProcessing) VioletPrimary else colors.border
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Input header bar: RTL badge, char count, and selection feedback
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RtlIndicatorBadge(
                        isRtl = state.isRtlDetected,
                        label = state.scriptLabel
                    )

                    val hasSelection = !state.selection.collapsed && state.selection.length > 0
                    if (hasSelection) {
                        Text(
                            text = "Selection: ${state.selection.length} chars",
                            color = CyanAccent,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    } else {
                        Text(
                            text = "${state.inputText.length} characters",
                            color = colors.textMuted,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Text Input Area
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    OutlinedTextField(
                        value = textFieldValue,
                        onValueChange = { newVal ->
                            textFieldValue = newVal
                            viewModel.onInputTextChanged(newVal.text, newVal.selection)
                        },
                        placeholder = {
                            Text(
                                text = "Enter your rough prompt, query, idea, or draft...\n(Or choose a template from the Templates drawer above)",
                                color = colors.textMuted,
                                fontSize = 14.sp
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 140.dp, max = 280.dp)
                            .testTag("prompt_input_field"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedTextColor = colors.textPrimary,
                            unfocusedTextColor = colors.textPrimary,
                            cursorColor = VioletLight
                        ),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 15.sp,
                            lineHeight = 22.sp,
                            textAlign = if (state.isRtlDetected) TextAlign.Right else TextAlign.Left
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Clean Action Toolbar: Undo, Redo, Clear, Copy, Share
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { viewModel.undo() },
                            enabled = state.undoStack.isNotEmpty(),
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("undo_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Undo,
                                contentDescription = "Undo",
                                tint = if (state.undoStack.isNotEmpty()) VioletLight else colors.textMuted,
                                modifier = Modifier.size(19.dp)
                            )
                        }

                        if (state.undoStack.isNotEmpty()) {
                            Text(
                                text = "${state.undoStack.size}",
                                color = colors.textMuted,
                                fontSize = 11.sp
                            )
                        }

                        IconButton(
                            onClick = { viewModel.redo() },
                            enabled = state.redoStack.isNotEmpty(),
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("redo_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Redo,
                                contentDescription = "Redo",
                                tint = if (state.redoStack.isNotEmpty()) VioletLight else colors.textMuted,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (state.inputText.isNotBlank()) {
                            IconButton(
                                onClick = {
                                    viewModel.clearInput()
                                    textFieldValue = TextFieldValue("")
                                },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear",
                                    tint = colors.textMuted,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        IconButton(
                            onClick = { viewModel.copyToClipboard(context) },
                            enabled = state.inputText.isNotBlank(),
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("copy_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy Prompt",
                                tint = if (state.inputText.isNotBlank()) CyanAccent else colors.textMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Save Version Button
                        IconButton(
                            onClick = { showSaveVersionDialog = true },
                            enabled = state.inputText.isNotBlank(),
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("studio_save_version_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.BookmarkBorder,
                                contentDescription = "Save Version",
                                tint = if (state.inputText.isNotBlank()) AmberAccent else colors.textMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Version History & Diff Comparison Button
                        val promptVersions = allVersions.filter { it.groupKey == currentGroupKey }
                        val hasVersions = promptVersions.isNotEmpty() || allVersions.isNotEmpty()
                        IconButton(
                            onClick = { showVersionsComparisonDialog = true },
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("studio_view_versions_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "Version History (${if (promptVersions.isNotEmpty()) promptVersions.size else allVersions.size})",
                                tint = if (hasVersions) VioletLight else colors.textMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Share to Community Gallery Button
                        IconButton(
                            onClick = { showCommunityShareDialog = true },
                            enabled = state.inputText.isNotBlank(),
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("studio_share_community_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = "Share to Community",
                                tint = if (state.inputText.isNotBlank()) CyanAccent else colors.textMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        IconButton(
                            onClick = {
                                if (state.inputText.isNotBlank()) {
                                    val sendIntent = Intent().apply {
                                        action = Intent.ACTION_SEND
                                        putExtra(Intent.EXTRA_TEXT, state.inputText)
                                        type = "text/plain"
                                    }
                                    context.startActivity(Intent.createChooser(sendIntent, "Share Prompt via..."))
                                }
                            },
                            enabled = state.inputText.isNotBlank(),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share Prompt",
                                tint = if (state.inputText.isNotBlank()) colors.textSecondary else colors.textMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Quick Inspiration Prompt Pills ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Ideas:",
                color = colors.textMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            val samplePrompts = listOf(
                "Optimize SQLite queries for 1M rows" to EnhanceStyle.CODING,
                "A thriller mystery intro scene set in rain" to EnhanceStyle.WRITING,
                "Literature review on multi-agent consensus" to EnhanceStyle.ACADEMIC,
                "Is artificial general intelligence safe?" to EnhanceStyle.THOUGHT_PROVOKING
            )

            samplePrompts.forEach { (sample, style) ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(colors.surfaceElevated)
                        .border(1.dp, colors.border, RoundedCornerShape(16.dp))
                        .clickable {
                            textFieldValue = TextFieldValue(sample, TextRange(sample.length))
                            viewModel.onInputTextChanged(sample, TextRange(sample.length))
                            viewModel.onStyleSelected(style)
                        }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = sample,
                        color = VioletLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Main Gradient Enhance Button (Directly Accessible) ---
        val hasSelection = !state.selection.collapsed && state.selection.length > 0
        GradientEnhanceButton(
            onClick = { viewModel.enhancePrompt() },
            isProcessing = state.isProcessing,
            isPaused = state.isPaused,
            hasSelection = hasSelection
        )

        Spacer(modifier = Modifier.height(12.dp))

        // --- Optional Collapsible Advanced Options & Instructions ---
        var showAdvancedSettings by remember { mutableStateOf(false) }
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { showAdvancedSettings = !showAdvancedSettings }
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = null,
                            tint = if (showAdvancedSettings) VioletLight else colors.textSecondary,
                            modifier = Modifier.size(17.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Advanced Options & Directives",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary
                        )
                        val hasActiveDirectives = state.customInstructions.isNotBlank() ||
                            state.promptingOptions.persona.isNotBlank() ||
                            state.promptingOptions.framework.isNotBlank()
                        if (hasActiveDirectives) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(CyanAccent)
                            )
                        }
                    }

                    Icon(
                        imageVector = if (showAdvancedSettings) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = "Toggle Advanced Options",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                AnimatedVisibility(visible = showAdvancedSettings) {
                    Column(modifier = Modifier.padding(top = 10.dp)) {
                        PromptingOptionsCard(
                            options = state.promptingOptions,
                            onOptionsChanged = { viewModel.onPromptingOptionsChanged(it) }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = state.customInstructions,
                            onValueChange = { viewModel.onCustomInstructionsChanged(it) },
                            placeholder = {
                                Text(
                                    text = "Custom instructions (e.g. Always format with markdown headers, emphasize edge cases...)",
                                    color = colors.textMuted,
                                    fontSize = 12.sp
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 70.dp, max = 120.dp)
                                .testTag("custom_instructions_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = VioletPrimary,
                                unfocusedBorderColor = colors.border,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            ),
                            supportingText = {
                                Text(
                                    text = "${state.customInstructions.length} / 1000 chars",
                                    color = colors.textMuted,
                                    fontSize = 10.sp,
                                    modifier = Modifier.fillMaxWidth(),
                                    textAlign = TextAlign.End
                                )
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Split-Screen Dual Config Benchmarking Action ---
        OutlinedButton(
            onClick = { viewModel.openSplitScreen(state.inputText) },
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.6f)),
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp)
                .testTag("open_split_screen_button")
        ) {
            Icon(
                imageVector = Icons.Default.CompareArrows,
                contentDescription = null,
                tint = CyanAccent,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "⚡ Split-Screen Dual Config Comparison",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
        }

        // Provider configuration helper hint if key is not yet set
        if (state.currentProviderApiKey.isBlank() && state.selectedProvider != ProviderType.GEMINI) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(colors.surfaceElevated)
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
                        text = "Running in Smart Heuristics mode",
                        color = colors.textPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Add free API key in Providers to unlock live cloud LLMs",
                        color = colors.textSecondary,
                        fontSize = 11.sp
                    )
                }
                Text(
                    text = "Setup →",
                    color = CyanAccent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }

    // Save Version Dialog
    if (showSaveVersionDialog) {
        SaveVersionDialog(
            currentText = state.inputText,
            suggestedVersionNumber = currentVerNum,
            onDismiss = { showSaveVersionDialog = false },
            onSave = { name, notes ->
                viewModel.saveCurrentVersion(name, notes)
                showSaveVersionDialog = false
            }
        )
    }

    // Version History Comparison & Revert Dialog
    if (showVersionsComparisonDialog) {
        val promptVersions = allVersions.filter { it.groupKey == currentGroupKey }
        val effectiveVersions = if (promptVersions.isNotEmpty()) promptVersions else allVersions
        VersionHistoryComparisonDialog(
            versions = effectiveVersions,
            currentEditorText = state.inputText,
            onRevertToVersion = { version ->
                viewModel.revertToVersion(version)
                val newText = version.enhancedText
                textFieldValue = TextFieldValue(newText, TextRange(newText.length))
                showVersionsComparisonDialog = false
            },
            onDismiss = { showVersionsComparisonDialog = false }
        )
    }

    // Share to Community Gallery Dialog
    if (showCommunityShareDialog) {
        SharePromptToCommunityDialog(
            promptText = state.inputText,
            originalInput = "",
            initialTitle = "Optimized ${state.selectedStyle.displayName} Prompt",
            initialCategory = "General",
            initialTags = "${state.selectedStyle.id}, prompt-enhancer",
            onDismiss = { showCommunityShareDialog = false },
            onShare = { title, category, tags, author, isAnon ->
                viewModel.shareToCommunity(
                    title = title,
                    promptText = state.inputText,
                    originalInput = "",
                    category = category,
                    tags = tags,
                    authorName = author,
                    isAnonymous = isAnon
                )
                showCommunityShareDialog = false
            }
        )
    }

    // Batch Processing Studio Dialog
    if (batchState.isOpen) {
        BatchProcessingDialog(
            state = batchState,
            availableTemplates = roomTemplates,
            onDismiss = { viewModel.closeBatchProcessing() },
            onRawInputChanged = { viewModel.updateBatchRawInput(it) },
            onDelimiterChanged = { viewModel.setBatchDelimiter(it) },
            onModeTypeChanged = { viewModel.setBatchModeType(it) },
            onEnhanceStyleChanged = { viewModel.setBatchEnhanceStyle(it) },
            onTemplateChanged = { viewModel.setBatchTemplateId(it) },
            onParseRawInput = { viewModel.parseRawInputIntoBatchItems() },
            onRemoveItem = { viewModel.removeBatchItem(it) },
            onClearAll = { viewModel.clearBatchItems() },
            onStartProcessing = { viewModel.startBatchProcessing() },
            onCancelProcessing = { viewModel.cancelBatchProcessing() },
            onCopyAll = { viewModel.copyAllBatchEnhanced(context) },
            onExport = { format -> viewModel.exportBatchResults(context, format) },
            onSaveAllToHistory = { viewModel.saveAllBatchToHistory() }
        )
    }
}
