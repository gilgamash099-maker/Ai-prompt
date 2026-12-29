package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.TableRows
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.ComparisonLayoutMode
import com.example.ui.PromptComparisonData
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.EnhanceGradient
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@Composable
fun PromptComparisonView(
    comparison: PromptComparisonData,
    layoutMode: ComparisonLayoutMode,
    onChangeLayoutMode: (ComparisonLayoutMode) -> Unit,
    onRevertToOriginal: () -> Unit,
    onApplyEnhanced: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onViewVersionHistory: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val colors = AppTheme.colors
    var copiedOriginal by remember { mutableStateOf(false) }
    var copiedEnhanced by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.5.dp, Brush.horizontalGradient(listOf(VioletPrimary.copy(alpha = 0.7f), CyanAccent.copy(alpha = 0.7f)))),
        modifier = modifier
            .fillMaxWidth()
            .testTag("prompt_comparison_card")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Bar: Comparison Title, Mode Switcher, and Close
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left: Title and Refinement tag
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(VioletPrimary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.CompareArrows,
                            contentDescription = null,
                            tint = CyanAccent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Refinement Comparison",
                                color = colors.textPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            // Metric delta badge
                            val deltaSign = if (comparison.lengthDeltaPercent >= 0) "+" else ""
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = EmeraldSuccess.copy(alpha = 0.15f),
                                border = BorderStroke(0.5.dp, EmeraldSuccess.copy(alpha = 0.4f))
                            ) {
                                Text(
                                    text = "$deltaSign${comparison.lengthDeltaPercent}% length",
                                    color = EmeraldSuccess,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                )
                            }
                        }
                        Text(
                            text = "${comparison.provider.displayName} • ${comparison.effectiveStyleDisplayName} Style",
                            color = colors.textMuted,
                            fontSize = 11.sp
                        )
                    }
                }

                // Right: Mode selector (Side-by-Side vs Stacked) + Close
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Layout Mode toggle pills
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.surfaceElevated)
                            .padding(2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (layoutMode == ComparisonLayoutMode.SIDE_BY_SIDE) VioletPrimary else Color.Transparent)
                                .clickable { onChangeLayoutMode(ComparisonLayoutMode.SIDE_BY_SIDE) }
                                .padding(horizontal = 7.dp, vertical = 4.dp)
                                .testTag("btn_mode_side_by_side"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.ViewColumn,
                                contentDescription = "Side-by-Side View",
                                tint = if (layoutMode == ComparisonLayoutMode.SIDE_BY_SIDE) Color.White else colors.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (layoutMode == ComparisonLayoutMode.STACKED) VioletPrimary else Color.Transparent)
                                .clickable { onChangeLayoutMode(ComparisonLayoutMode.STACKED) }
                                .padding(horizontal = 7.dp, vertical = 4.dp)
                                .testTag("btn_mode_stacked"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.TableRows,
                                contentDescription = "Stacked View",
                                tint = if (layoutMode == ComparisonLayoutMode.STACKED) Color.White else colors.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Quick copy enhanced prompt icon button
                    IconButton(
                        onClick = {
                            copyText(context, comparison.enhancedPrompt)
                            copiedEnhanced = true
                        },
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("btn_quick_copy_enhanced_header")
                    ) {
                        Icon(
                            imageVector = if (copiedEnhanced) Icons.Default.Check else Icons.Default.ContentCopy,
                            contentDescription = "Copy Generated Prompt",
                            tint = if (copiedEnhanced) EmeraldSuccess else CyanAccent,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    if (onViewVersionHistory != null) {
                        Spacer(modifier = Modifier.width(4.dp))
                        IconButton(
                            onClick = onViewVersionHistory,
                            modifier = Modifier
                                .size(28.dp)
                                .testTag("btn_view_version_history")
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "View Version History",
                                tint = VioletLight,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(4.dp))

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("btn_dismiss_comparison")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Dismiss Comparison",
                            tint = colors.textSecondary,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Main Comparison Content: Side-by-Side or Stacked
            if (layoutMode == ComparisonLayoutMode.SIDE_BY_SIDE) {
                // Two equal columns side-by-side
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Left Column: Original Prompt
                    OriginalPromptColumn(
                        text = comparison.originalPrompt,
                        wordCount = comparison.originalWordCount,
                        charCount = comparison.originalPrompt.length,
                        isCopied = copiedOriginal,
                        onCopy = {
                            copyText(context, comparison.originalPrompt)
                            copiedOriginal = true
                        },
                        onRevert = onRevertToOriginal,
                        modifier = Modifier.weight(1f)
                    )

                    // Right Column: Enhanced Prompt
                    EnhancedPromptColumn(
                        text = comparison.enhancedPrompt,
                        wordCount = comparison.enhancedWordCount,
                        charCount = comparison.enhancedPrompt.length,
                        isCopied = copiedEnhanced,
                        onCopy = {
                            copyText(context, comparison.enhancedPrompt)
                            copiedEnhanced = true
                        },
                        onApply = onApplyEnhanced,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                // Stacked View: Top and Bottom
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OriginalPromptColumn(
                        text = comparison.originalPrompt,
                        wordCount = comparison.originalWordCount,
                        charCount = comparison.originalPrompt.length,
                        isCopied = copiedOriginal,
                        onCopy = {
                            copyText(context, comparison.originalPrompt)
                            copiedOriginal = true
                        },
                        onRevert = onRevertToOriginal,
                        modifier = Modifier.fillMaxWidth(),
                        maxHeight = 180
                    )

                    EnhancedPromptColumn(
                        text = comparison.enhancedPrompt,
                        wordCount = comparison.enhancedWordCount,
                        charCount = comparison.enhancedPrompt.length,
                        isCopied = copiedEnhanced,
                        onCopy = {
                            copyText(context, comparison.enhancedPrompt)
                            copiedEnhanced = true
                        },
                        onApply = onApplyEnhanced,
                        modifier = Modifier.fillMaxWidth(),
                        maxHeight = 220
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bottom Highlights: What was improved
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.surfaceElevated)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ImprovementPill(text = "Clarity & Structure", colors = colors)
                    ImprovementPill(text = "Persona & Rules", colors = colors)
                    ImprovementPill(text = "Context Enriched", colors = colors)
                }

                Text(
                    text = "${comparison.originalWordCount} ➔ ${comparison.enhancedWordCount} words",
                    color = VioletLight,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun OriginalPromptColumn(
    text: String,
    wordCount: Int,
    charCount: Int,
    isCopied: Boolean,
    onCopy: () -> Unit,
    onRevert: () -> Unit,
    modifier: Modifier = Modifier,
    maxHeight: Int = 220
) {
    val colors = AppTheme.colors

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(1.dp, colors.border),
        modifier = modifier.testTag("column_original_prompt")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            // Header: "Original Prompt" badge + counts + copy
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.EditNote,
                        contentDescription = null,
                        tint = colors.textSecondary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Original Prompt",
                        color = colors.textSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onCopy,
                        modifier = Modifier
                            .size(24.dp)
                            .testTag("btn_copy_original")
                    ) {
                        Icon(
                            imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
                            contentDescription = "Copy Original",
                            tint = if (isCopied) EmeraldSuccess else colors.textMuted,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            // Stats Sub-header
            Text(
                text = "$wordCount words • $charCount chars",
                color = colors.textMuted,
                fontSize = 10.sp,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            // Scrollable Content Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp, max = maxHeight.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.surface.copy(alpha = 0.6f))
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = text,
                    color = colors.textSecondary,
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Revert / Restore Action Button
            OutlinedButton(
                onClick = onRevert,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.textSecondary),
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp)
                    .testTag("btn_revert_to_original")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Undo,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Restore to Editor",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun EnhancedPromptColumn(
    text: String,
    wordCount: Int,
    charCount: Int,
    isCopied: Boolean,
    onCopy: () -> Unit,
    onApply: () -> Unit,
    modifier: Modifier = Modifier,
    maxHeight: Int = 220
) {
    val colors = AppTheme.colors

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(1.5.dp, VioletPrimary.copy(alpha = 0.5f)),
        modifier = modifier.testTag("column_enhanced_prompt")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            // Header: "Enhanced Prompt" badge + counts + copy
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = VioletLight,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Enhanced Prompt",
                        color = VioletLight,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onCopy,
                        modifier = Modifier
                            .size(24.dp)
                            .testTag("btn_copy_enhanced")
                    ) {
                        Icon(
                            imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
                            contentDescription = "Copy Enhanced",
                            tint = if (isCopied) EmeraldSuccess else CyanAccent,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            // Stats Sub-header
            Text(
                text = "$wordCount words • $charCount chars",
                color = CyanAccent,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            // Scrollable Content Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp, max = maxHeight.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.surface.copy(alpha = 0.8f))
                    .border(0.5.dp, VioletPrimary.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = text,
                    color = colors.textPrimary,
                    fontSize = 12.sp,
                    lineHeight = 17.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Keep / Apply Action Button
            Button(
                onClick = onApply,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp)
                    .testTag("btn_apply_enhanced")
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Active in Editor",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun ImprovementPill(text: String, colors: com.example.ui.theme.AppThemeColors) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = colors.surface,
        border = BorderStroke(0.5.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(CyanAccent)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = text,
                color = colors.textSecondary,
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun PromptComparisonBanner(
    comparison: PromptComparisonData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val colors = AppTheme.colors
    val deltaSign = if (comparison.lengthDeltaPercent >= 0) "+" else ""
    var isCopied by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, VioletPrimary.copy(alpha = 0.5f)),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("btn_open_comparison")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(VioletPrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.CompareArrows,
                        contentDescription = null,
                        tint = VioletLight,
                        modifier = Modifier.size(15.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Side-by-Side Comparison Available",
                        color = colors.textPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Original (${comparison.originalWordCount}w) vs Enhanced (${comparison.enhancedWordCount}w) • $deltaSign${comparison.lengthDeltaPercent}%",
                        color = colors.textMuted,
                        fontSize = 10.sp
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Quick-tap copy icon directly on comparison banner
                IconButton(
                    onClick = {
                        copyText(context, comparison.enhancedPrompt)
                        isCopied = true
                    },
                    modifier = Modifier
                        .size(30.dp)
                        .testTag("btn_quick_copy_banner")
                ) {
                    Icon(
                        imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
                        contentDescription = "Quick Copy Enhanced Prompt",
                        tint = if (isCopied) EmeraldSuccess else CyanAccent,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = "Compare",
                    color = VioletLight,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(3.dp))
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = "Expand Comparison",
                    tint = VioletLight,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

private fun copyText(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    val clip = ClipData.newPlainText("Copied Prompt", text)
    clipboard?.setPrimaryClip(clip)
    Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
}
