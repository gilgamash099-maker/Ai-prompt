package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CustomStyleSubmissionEntity
import com.example.data.model.EnhanceStyle
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.VioletDark
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@Composable
fun EnhanceStyleChipSelector(
    selectedStyle: EnhanceStyle,
    onStyleSelected: (EnhanceStyle) -> Unit,
    activeCuratedStyles: List<CustomStyleSubmissionEntity> = emptyList(),
    selectedCustomStyle: CustomStyleSubmissionEntity? = null,
    onCustomStyleSelected: (CustomStyleSubmissionEntity) -> Unit = {},
    onOpenCustomStyleModal: (initialTab: Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    var moreStylesDropdownExpanded by remember { mutableStateOf(false) }

    val isAnyCustomSelected = selectedCustomStyle != null
    val totalStylesCount = 7 + activeCuratedStyles.size

    Column(modifier = modifier.fillMaxWidth()) {
        // Section Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "REFINEMENT STYLE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textSecondary,
                    letterSpacing = 0.8.sp
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(VioletPrimary.copy(alpha = 0.15f))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "$totalStylesCount Styles",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = VioletLight
                    )
                }
            }

            // Quick action to submit/curate new styles
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = colors.surfaceElevated,
                border = BorderStroke(0.8.dp, CyanAccent.copy(alpha = 0.5f)),
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .clickable { onOpenCustomStyleModal(0) }
                    .testTag("submit_style_header_shortcut")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Submit Style",
                        tint = CyanAccent,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "+ Custom Style",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyanAccent
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // --- Predefined Refinement Style Dropdown Selection Menu Button ---
        var styleDropdownExpanded by remember { mutableStateOf(false) }

        Box(modifier = Modifier.fillMaxWidth()) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(1.2.dp, VioletPrimary.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { styleDropdownExpanded = true }
                    .testTag("refinement_style_dropdown_button")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (isAnyCustomSelected) selectedCustomStyle?.iconEmoji ?: "✨" else selectedStyle.iconEmoji,
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (isAnyCustomSelected) selectedCustomStyle?.styleName ?: "Custom" else selectedStyle.refinementActionLabel,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = VioletPrimary.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "${if (isAnyCustomSelected) selectedCustomStyle?.temperature ?: 0.7f else selectedStyle.temperature}x temp",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = VioletLight,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                            Text(
                                text = if (isAnyCustomSelected) selectedCustomStyle?.description ?: "" else selectedStyle.description,
                                fontSize = 11.sp,
                                color = colors.textSecondary,
                                maxLines = 1
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = colors.surfaceElevated,
                        border = BorderStroke(1.dp, colors.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Choose Style",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = VioletLight
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Open Style Dropdown",
                                tint = VioletLight,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            DropdownMenu(
                expanded = styleDropdownExpanded,
                onDismissRequest = { styleDropdownExpanded = false },
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .background(colors.surfaceElevated)
                    .heightIn(max = 440.dp)
            ) {
                Text(
                    text = "PREDEFINED REFINEMENT STYLES",
                    color = VioletLight,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                EnhanceStyle.entries.forEach { style ->
                    val isSelected = !isAnyCustomSelected && style == selectedStyle
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(text = style.iconEmoji, fontSize = 18.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = style.refinementActionLabel,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            color = if (isSelected) VioletLight else colors.textPrimary,
                                            fontSize = 13.sp
                                        )
                                        if (style.isPredefined7) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Surface(
                                                shape = RoundedCornerShape(3.dp),
                                                color = VioletPrimary.copy(alpha = 0.2f)
                                            ) {
                                                Text(
                                                    text = "Popular",
                                                    fontSize = 9.sp,
                                                    color = VioletLight,
                                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = style.description,
                                        fontSize = 11.sp,
                                        color = colors.textMuted,
                                        maxLines = 1
                                    )
                                }
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Selected",
                                        tint = VioletLight,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        },
                        onClick = {
                            onStyleSelected(style)
                            styleDropdownExpanded = false
                        }
                    )
                }

                if (activeCuratedStyles.isNotEmpty()) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = colors.border)
                    Text(
                        text = "COMMUNITY & CUSTOM STYLES",
                        color = CyanAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    activeCuratedStyles.forEach { customStyle ->
                        val isSelected = isAnyCustomSelected && selectedCustomStyle?.id == customStyle.id
                        DropdownMenuItem(
                            text = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(text = customStyle.iconEmoji, fontSize = 18.sp)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = customStyle.styleName,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            color = if (isSelected) CyanAccent else colors.textPrimary,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = customStyle.description,
                                            fontSize = 11.sp,
                                            color = colors.textMuted,
                                            maxLines = 1
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = CyanAccent,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            },
                            onClick = {
                                onCustomStyleSelected(customStyle)
                                styleDropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Horizontal Chip Selector (Predefined 7 + Curated Custom Styles + More Styles Dropdown)
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("refinement_style_horizontal_chips"),
            contentPadding = PaddingValues(horizontal = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Built-in 7 Predefined Styles
            items(EnhanceStyle.PREDEFINED_7, key = { it.id }) { style ->
                val isSelected = !isAnyCustomSelected && style == selectedStyle

                val animatedBorderColor by animateColorAsState(
                    targetValue = if (isSelected) VioletLight else colors.border,
                    animationSpec = tween(durationMillis = 200),
                    label = "chipBorder"
                )

                val backgroundColor = if (isSelected) {
                    VioletPrimary.copy(alpha = 0.28f)
                } else {
                    colors.surface
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = backgroundColor,
                    border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, animatedBorderColor),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onStyleSelected(style) }
                        .testTag("style_chip_${style.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = style.iconEmoji,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = style.refinementActionLabel,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else colors.textPrimary
                        )
                        if (isSelected) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(VioletLight),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = VioletDark,
                                    modifier = Modifier.size(11.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Curated Custom Styles submitted and activated
            items(activeCuratedStyles, key = { it.id }) { customStyle ->
                val isSelected = isAnyCustomSelected && selectedCustomStyle?.id == customStyle.id

                val animatedBorderColor by animateColorAsState(
                    targetValue = if (isSelected) CyanAccent else colors.border,
                    animationSpec = tween(durationMillis = 200),
                    label = "customChipBorder"
                )

                val backgroundColor = if (isSelected) {
                    CyanAccent.copy(alpha = 0.20f)
                } else {
                    colors.surface
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = backgroundColor,
                    border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, animatedBorderColor),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onCustomStyleSelected(customStyle) }
                        .testTag("custom_style_chip_${customStyle.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = customStyle.iconEmoji,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(
                                text = customStyle.styleName,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) CyanAccent else colors.textPrimary
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = EmeraldSuccess.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "★",
                                fontSize = 9.sp,
                                color = EmeraldSuccess,
                                modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
                            )
                        }
                        if (isSelected) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(CyanAccent),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = Color.Black,
                                    modifier = Modifier.size(11.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Trailing "+ More / Curate" chip
            item {
                Box {
                    val isMoreBuiltInSelected = !isAnyCustomSelected && !selectedStyle.isPredefined7

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isMoreBuiltInSelected) VioletPrimary.copy(alpha = 0.28f) else colors.surfaceElevated,
                        border = BorderStroke(1.dp, if (isMoreBuiltInSelected) CyanAccent else colors.border),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { moreStylesDropdownExpanded = true }
                            .testTag("more_styles_chip_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = "More Styles",
                                tint = if (isMoreBuiltInSelected) CyanAccent else colors.textSecondary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isMoreBuiltInSelected) selectedStyle.displayName else "More...",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isMoreBuiltInSelected) CyanAccent else colors.textSecondary
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Expand",
                                tint = colors.textSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = moreStylesDropdownExpanded,
                        onDismissRequest = { moreStylesDropdownExpanded = false },
                        modifier = Modifier
                            .background(colors.surfaceElevated)
                            .heightIn(max = 420.dp)
                    ) {
                        // Community & Custom Styles Section
                        Text(
                            text = "CUSTOM & COMMUNITY STYLES",
                            color = CyanAccent,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )

                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = null,
                                        tint = CyanAccent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "Submit New Prompt Style...",
                                            color = CyanAccent,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = "Define custom prompt template & temperature",
                                            color = colors.textSecondary,
                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            },
                            onClick = {
                                moreStylesDropdownExpanded = false
                                onOpenCustomStyleModal(0)
                            },
                            modifier = Modifier.testTag("dropdown_submit_style_item")
                        )

                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = EmeraldSuccess,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "Curation & Review Hub...",
                                            color = colors.textPrimary,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = "Review, curate & activate submissions",
                                            color = colors.textSecondary,
                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            },
                            onClick = {
                                moreStylesDropdownExpanded = false
                                onOpenCustomStyleModal(1)
                            },
                            modifier = Modifier.testTag("dropdown_curation_hub_item")
                        )

                        HorizontalDivider(
                            color = colors.border,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )

                        Text(
                            text = "BUILT-IN SPECIALIZED STYLES",
                            color = VioletLight,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )

                        EnhanceStyle.MORE_STYLES.forEach { style ->
                            val isSelected = !isAnyCustomSelected && style == selectedStyle
                            DropdownMenuItem(
                                text = {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(text = style.iconEmoji, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = style.displayName,
                                                color = if (isSelected) CyanAccent else colors.textPrimary,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                                fontSize = 13.sp
                                            )
                                            Text(
                                                text = style.description,
                                                color = colors.textSecondary,
                                                fontSize = 10.sp,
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
                                    onStyleSelected(style)
                                    moreStylesDropdownExpanded = false
                                },
                                modifier = Modifier.testTag("more_style_item_${style.id}")
                            )
                        }
                    }
                }
            }
        }
    }
}
