package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PromptingOptions
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@Composable
fun PromptingOptionsCard(
    options: PromptingOptions,
    onOptionsChanged: (PromptingOptions) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, if (isExpanded) VioletLight.copy(alpha = 0.5f) else colors.border),
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize()
            .testTag("prompting_options_card")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(VioletPrimary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Prompting Options",
                            tint = VioletLight,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Prompting Options",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(CyanAccent.copy(alpha = 0.15f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Custom Controls",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CyanAccent
                                )
                            }
                        }
                        Text(
                            text = if (isExpanded) {
                                "Persona, Framework, Output Format & Directives"
                            } else {
                                "${options.persona} • ${options.framework} • ${options.format}"
                            },
                            fontSize = 11.sp,
                            color = colors.textSecondary,
                            maxLines = 1
                        )
                    }
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = colors.textSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 14.dp)) {
                    HorizontalDivider(color = colors.border, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    // 1. Target Persona / Role
                    OptionSectionTitle(title = "TARGET PERSONA & EXPERTISE", badge = options.persona)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp)
                    ) {
                        items(PromptingOptions.PERSONA_OPTIONS) { persona ->
                            val isSelected = options.persona == persona
                            OptionPill(
                                text = persona,
                                isSelected = isSelected,
                                onClick = { onOptionsChanged(options.copy(persona = persona)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 2. Prompting Framework
                    OptionSectionTitle(title = "PROMPTING ARCHITECTURE / FRAMEWORK", badge = options.framework)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp)
                    ) {
                        items(PromptingOptions.FRAMEWORK_OPTIONS) { framework ->
                            val isSelected = options.framework == framework
                            OptionPill(
                                text = framework,
                                isSelected = isSelected,
                                onClick = { onOptionsChanged(options.copy(framework = framework)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 3. Output Format
                    OptionSectionTitle(title = "DESIRED OUTPUT FORMAT", badge = options.format)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp)
                    ) {
                        items(PromptingOptions.FORMAT_OPTIONS) { format ->
                            val isSelected = options.format == format
                            OptionPill(
                                text = format,
                                isSelected = isSelected,
                                onClick = { onOptionsChanged(options.copy(format = format)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 4. Detail Level
                    OptionSectionTitle(title = "DETAIL DEPTH", badge = options.detailLevel)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PromptingOptions.DETAIL_LEVELS.forEach { level ->
                            val isSelected = options.detailLevel == level
                            Box(modifier = Modifier.weight(1f)) {
                                OptionPill(
                                    text = level,
                                    isSelected = isSelected,
                                    onClick = { onOptionsChanged(options.copy(detailLevel = level)) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 5. Negative Constraints & Quality Guardrails
                    OptionSectionTitle(title = "NEGATIVE GUARDRAILS & DIRECTIVES", badge = null)
                    Spacer(modifier = Modifier.height(6.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ToggleOptionRow(
                            title = "⚡ No Conversational Filler",
                            subtitle = "Forbids 'Sure, I can help' and conversational preamble in AI answers",
                            isChecked = options.noConversationalFiller,
                            onToggle = { onOptionsChanged(options.copy(noConversationalFiller = !options.noConversationalFiller)) }
                        )

                        ToggleOptionRow(
                            title = "🛡️ Strict Grounding & Anti-Hallucination",
                            subtitle = "Ban invented libraries, speculative APIs, or unverifiable claims",
                            isChecked = options.banHallucinations,
                            onToggle = { onOptionsChanged(options.copy(banHallucinations = !options.banHallucinations)) }
                        )

                        ToggleOptionRow(
                            title = "✅ Cognitive Step-by-Step Verification",
                            subtitle = "Requires the model to self-verify constraints before final output",
                            isChecked = options.stepByStepVerification,
                            onToggle = { onOptionsChanged(options.copy(stepByStepVerification = !options.stepByStepVerification)) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OptionSectionTitle(title: String, badge: String?) {
    val colors = AppTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textSecondary,
            letterSpacing = 0.8.sp
        )
        if (badge != null) {
            Text(
                text = badge,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = VioletLight
            )
        }
    }
}

@Composable
private fun OptionPill(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) VioletPrimary.copy(alpha = 0.35f) else colors.surfaceElevated,
        border = BorderStroke(1.dp, if (isSelected) VioletLight else colors.border),
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = VioletLight,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
            }
            Text(
                text = text,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) Color.White else colors.textPrimary
            )
        }
    }
}

@Composable
private fun ToggleOptionRow(
    title: String,
    subtitle: String,
    isChecked: Boolean,
    onToggle: () -> Unit
) {
    val colors = AppTheme.colors
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isChecked) colors.surfaceElevated else colors.surface,
        border = BorderStroke(1.dp, if (isChecked) VioletPrimary.copy(alpha = 0.5f) else colors.border),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onToggle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    color = colors.textSecondary
                )
            }

            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(if (isChecked) VioletLight else colors.surfaceHighlight)
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isChecked) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = VioletPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}
