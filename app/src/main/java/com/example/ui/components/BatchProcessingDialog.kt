package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Stop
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.BatchItemStatus
import com.example.data.model.BatchProcessingModeType
import com.example.data.model.BatchProcessState
import com.example.data.model.BatchPromptItem
import com.example.data.model.EnhanceStyle
import com.example.data.model.ExportFormat
import com.example.data.model.PromptTemplate
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCard
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@Composable
fun BatchProcessingDialog(
    state: BatchProcessState,
    availableTemplates: List<PromptTemplate>,
    onDismiss: () -> Unit,
    onRawInputChanged: (String) -> Unit,
    onDelimiterChanged: (String) -> Unit,
    onModeTypeChanged: (BatchProcessingModeType) -> Unit,
    onEnhanceStyleChanged: (EnhanceStyle) -> Unit,
    onTemplateChanged: (String?) -> Unit,
    onParseRawInput: () -> Unit,
    onRemoveItem: (String) -> Unit,
    onClearAll: () -> Unit,
    onStartProcessing: () -> Unit,
    onCancelProcessing: () -> Unit,
    onCopyAll: () -> Unit,
    onExport: (ExportFormat) -> Unit,
    onSaveAllToHistory: () -> Unit
) {
    val clipboardManager = LocalClipboardManager.current
    var showExportMenu by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = {
            if (!state.isProcessing) onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, DarkBorder, RoundedCornerShape(20.dp)),
            color = Color(0xFF0F172A)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "⚡ Batch Processing Studio",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimaryDark
                            )
                        }
                        Text(
                            text = "Import multiple raw prompts and process them simultaneously",
                            fontSize = 12.sp,
                            color = TextSecondaryDark
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        enabled = !state.isProcessing,
                        modifier = Modifier.testTag("batch_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = if (state.isProcessing) TextSecondaryDark.copy(alpha = 0.4f) else TextPrimaryDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Mode Selector Tabs (Styles vs Templates)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkSurface)
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val isStyle = state.modeType == BatchProcessingModeType.ENHANCE_STYLE
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isStyle) VioletPrimary else Color.Transparent)
                            .clickable { onModeTypeChanged(BatchProcessingModeType.ENHANCE_STYLE) }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "✨ Enhance Styles",
                            fontSize = 12.sp,
                            fontWeight = if (isStyle) FontWeight.Bold else FontWeight.Normal,
                            color = if (isStyle) Color.White else TextSecondaryDark
                        )
                    }

                    val isTemplate = state.modeType == BatchProcessingModeType.TEMPLATE
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isTemplate) CyanAccent.copy(alpha = 0.8f) else Color.Transparent)
                            .clickable { onModeTypeChanged(BatchProcessingModeType.TEMPLATE) }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📋 Advanced Templates",
                            fontSize = 12.sp,
                            fontWeight = if (isTemplate) FontWeight.Bold else FontWeight.Normal,
                            color = if (isTemplate) Color.Black else TextSecondaryDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Sub-selector based on mode
                if (state.modeType == BatchProcessingModeType.ENHANCE_STYLE) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(EnhanceStyle.entries) { style ->
                            val isSelected = state.selectedEnhanceStyle == style
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) VioletPrimary.copy(alpha = 0.25f) else DarkCard,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) VioletLight else DarkBorder
                                ),
                                modifier = Modifier.clickable { onEnhanceStyleChanged(style) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(style.iconEmoji, fontSize = 13.sp)
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = style.displayName,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) VioletLight else TextPrimaryDark
                                    )
                                }
                            }
                        }
                    }
                } else {
                    // Template Picker Row
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(availableTemplates) { template ->
                            val isSelected = state.selectedTemplateId == template.id
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) CyanAccent.copy(alpha = 0.2f) else DarkCard,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) CyanAccent else DarkBorder
                                ),
                                modifier = Modifier.clickable { onTemplateChanged(template.id) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(template.category.emoji, fontSize = 13.sp)
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = template.title,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) CyanAccent else TextPrimaryDark
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Import Section (Input text field + Delimiter selector + Parse button)
                if (state.items.isEmpty() || !state.isProcessing) {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Import Raw Prompts",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimaryDark
                                )

                                // Delimiter chooser
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text("Split by:", fontSize = 10.sp, color = TextSecondaryDark)
                                    listOf(
                                        "newlines" to "Lines",
                                        "numbered" to "1. 2. 3.",
                                        "double_newlines" to "Paragraphs"
                                    ).forEach { (key, label) ->
                                        val isSel = state.delimiterType == key
                                        Text(
                                            text = label,
                                            fontSize = 10.sp,
                                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSel) CyanAccent else TextSecondaryDark,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(if (isSel) CyanAccent.copy(alpha = 0.15f) else Color.Transparent)
                                                .clickable { onDelimiterChanged(key) }
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = state.rawInputText,
                                onValueChange = onRawInputChanged,
                                placeholder = {
                                    Text(
                                        "Paste raw prompts here (separated by newlines or numbered list):\n1. Build a modern landing page for an AI startup\n2. Write a Python script to scrape RSS feeds\n3. Create a recipe for sourdough bread",
                                        fontSize = 11.sp,
                                        color = TextSecondaryDark.copy(alpha = 0.7f)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(95.dp)
                                    .testTag("batch_input_field"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = DarkCard,
                                    unfocusedContainerColor = DarkCard,
                                    focusedBorderColor = VioletLight,
                                    unfocusedBorderColor = DarkBorder,
                                    focusedTextColor = TextPrimaryDark,
                                    unfocusedTextColor = TextPrimaryDark
                                ),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Button(
                                    onClick = onParseRawInput,
                                    enabled = state.rawInputText.isNotBlank(),
                                    colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.testTag("batch_parse_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PlaylistAdd,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = Color.White
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Add to Queue", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }

                // Processing Progress Bar & Status (when active)
                if (state.isProcessing || state.completedCount > 0) {
                    val progress = if (state.totalCount > 0) {
                        state.completedCount.toFloat() / state.totalCount.toFloat()
                    } else 0f

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(DarkSurface)
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (state.isProcessing) "Processing prompts..." else "Batch complete!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (state.isProcessing) CyanAccent else Color(0xFF10B981)
                            )
                            Text(
                                text = "${state.completedCount}/${state.totalCount} completed (${(progress * 100).toInt()}%)",
                                fontSize = 11.sp,
                                color = TextSecondaryDark
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape),
                            color = CyanAccent,
                            trackColor = DarkCard
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }

                // Queue Header with Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Queue (${state.items.size} prompts)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimaryDark
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (state.items.isNotEmpty() && !state.isProcessing) {
                            TextButton(onClick = onClearAll) {
                                Text("Clear", fontSize = 11.sp, color = TextSecondaryDark)
                            }
                        }

                        if (state.isProcessing) {
                            Button(
                                onClick = onCancelProcessing,
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Stop, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Stop", fontSize = 11.sp, color = Color.White)
                            }
                        } else {
                            Button(
                                onClick = onStartProcessing,
                                enabled = state.items.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = CyanAccent),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("batch_start_button")
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Black)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Process All", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Prompt Items List
                if (state.items.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.PlaylistAdd,
                                contentDescription = null,
                                tint = TextSecondaryDark.copy(alpha = 0.5f),
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No prompts in queue yet",
                                fontSize = 13.sp,
                                color = TextSecondaryDark
                            )
                            Text(
                                text = "Paste raw prompts above to populate queue",
                                fontSize = 11.sp,
                                color = TextSecondaryDark.copy(alpha = 0.6f)
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.items, key = { it.id }) { item ->
                            BatchPromptItemCard(
                                item = item,
                                isProcessingActive = state.isProcessing,
                                onRemove = { onRemoveItem(item.id) },
                                onCopyEnhanced = {
                                    clipboardManager.setText(AnnotatedString(item.enhancedPrompt))
                                }
                            )
                        }
                    }
                }

                // Batch Output Actions Bar (Bottom when completed items exist)
                val hasCompleted = state.items.any { it.status == BatchItemStatus.COMPLETED }
                if (hasCompleted) {
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkSurface)
                            .border(1.dp, DarkBorder, RoundedCornerShape(12.dp))
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${state.completedCount} Ready",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF10B981)
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            // Copy All
                            IconButton(
                                onClick = onCopyAll,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(DarkCard)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copy All",
                                    tint = CyanAccent,
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            // Save to Room History
                            IconButton(
                                onClick = onSaveAllToHistory,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(DarkCard)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Save,
                                    contentDescription = "Save to History",
                                    tint = VioletLight,
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            // Export Dropdown
                            Box {
                                Button(
                                    onClick = { showExportMenu = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp),
                                        tint = Color.White
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Export", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }

                                DropdownMenu(
                                    expanded = showExportMenu,
                                    onDismissRequest = { showExportMenu = false },
                                    modifier = Modifier.background(DarkSurface)
                                ) {
                                    ExportFormat.entries.forEach { format ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(format.displayName, fontSize = 12.sp, color = TextPrimaryDark)
                                            },
                                            onClick = {
                                                showExportMenu = false
                                                onExport(format)
                                            }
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

@Composable
fun BatchPromptItemCard(
    item: BatchPromptItem,
    isProcessingActive: Boolean,
    onRemove: () -> Unit,
    onCopyEnhanced: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            when (item.status) {
                BatchItemStatus.PROCESSING -> CyanAccent
                BatchItemStatus.COMPLETED -> Color(0xFF10B981).copy(alpha = 0.5f)
                BatchItemStatus.FAILED -> Color(0xFFEF4444).copy(alpha = 0.5f)
                BatchItemStatus.PENDING -> DarkBorder
            }
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            // Top Row: Status badge + Duration + Remove button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    when (item.status) {
                        BatchItemStatus.PENDING -> {
                            Icon(
                                imageVector = Icons.Default.HourglassEmpty,
                                contentDescription = "Pending",
                                tint = TextSecondaryDark,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Pending", fontSize = 10.sp, color = TextSecondaryDark)
                        }
                        BatchItemStatus.PROCESSING -> {
                            CircularProgressIndicator(
                                modifier = Modifier.size(12.dp),
                                strokeWidth = 2.dp,
                                color = CyanAccent
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Processing...", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CyanAccent)
                        }
                        BatchItemStatus.COMPLETED -> {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Completed",
                                tint = Color(0xFF10B981),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Completed (${item.durationMs}ms)", fontSize = 10.sp, color = Color(0xFF10B981))
                        }
                        BatchItemStatus.FAILED -> {
                            Icon(
                                imageVector = Icons.Default.Error,
                                contentDescription = "Failed",
                                tint = Color(0xFFEF4444),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Failed", fontSize = 10.sp, color = Color(0xFFEF4444))
                        }
                    }
                }

                if (!isProcessingActive && item.status != BatchItemStatus.PROCESSING) {
                    IconButton(
                        onClick = onRemove,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Remove",
                            tint = TextSecondaryDark.copy(alpha = 0.6f),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Raw input text
            Text(
                text = item.rawPrompt,
                fontSize = 11.sp,
                color = TextPrimaryDark,
                maxLines = if (item.status == BatchItemStatus.COMPLETED) 2 else 4,
                overflow = TextOverflow.Ellipsis
            )

            // Enhanced output text (when completed)
            if (item.status == BatchItemStatus.COMPLETED && item.enhancedPrompt.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(DarkCard)
                        .padding(8.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "✨ Enhanced Prompt",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = VioletLight
                            )
                            IconButton(
                                onClick = onCopyEnhanced,
                                modifier = Modifier.size(20.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copy",
                                    tint = CyanAccent,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.enhancedPrompt,
                            fontSize = 11.sp,
                            color = TextPrimaryDark,
                            lineHeight = 15.sp
                        )
                    }
                }
            }

            // Error display if failed
            if (item.status == BatchItemStatus.FAILED && item.errorMessage != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.errorMessage,
                    fontSize = 10.sp,
                    color = Color(0xFFEF4444)
                )
            }
        }
    }
}
