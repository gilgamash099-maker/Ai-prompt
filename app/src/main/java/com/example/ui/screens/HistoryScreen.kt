package com.example.ui.screens

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.automirrored.filled.Input
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CommunityPromptEntity
import com.example.data.local.PromptHistoryEntity
import com.example.data.local.PromptVersionEntity
import com.example.data.model.EnhanceStyle
import com.example.data.model.ExportFormat
import com.example.data.model.ProviderType
import com.example.data.model.RtlDetector
import com.example.ui.components.CommunityCommentsDialog
import com.example.ui.components.PromptTaggingDialog
import com.example.ui.components.RateCommunityPromptDialog
import com.example.ui.components.SUGGESTED_PROMPT_CATEGORIES
import com.example.ui.components.SaveVersionDialog
import com.example.ui.components.SharePromptToCommunityDialog
import com.example.ui.components.VersionHistoryComparisonDialog
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceElevated
import com.example.ui.theme.RoseError
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HistoryScreen(
    history: List<PromptHistoryEntity>,
    communityPrompts: List<CommunityPromptEntity> = emptyList(),
    allVersions: List<PromptVersionEntity> = emptyList(),
    isBatchMode: Boolean = false,
    selectedHistoryIds: Set<Long> = emptySet(),
    onLoadItem: (PromptHistoryEntity) -> Unit,
    onCopyItem: (String) -> Unit,
    onToggleFavorite: (PromptHistoryEntity) -> Unit,
    onDeleteItem: (Long) -> Unit,
    onClearAll: () -> Unit,
    onCompareItem: ((PromptHistoryEntity) -> Unit)? = null,
    onReapplyItem: (PromptHistoryEntity) -> Unit,
    onUpdateMetadata: (id: Long, customName: String, category: String, tags: String) -> Unit,
    onToggleBatchMode: () -> Unit,
    onToggleSelection: (Long) -> Unit,
    onSelectAll: (List<Long>) -> Unit,
    onClearSelection: () -> Unit,
    onDeleteSelected: () -> Unit,
    onExportSelected: (ExportFormat) -> Unit,
    onSaveVersion: (versionName: String, notes: String) -> Unit,
    onRevertVersion: (PromptVersionEntity) -> Unit,
    onShareToCommunity: (title: String, category: String, tags: String, author: String, isAnonymous: Boolean, promptText: String, originalInput: String) -> Unit,
    onRateCommunity: (id: String, star: Int) -> Unit,
    onToggleCommunityUpvote: (id: String) -> Unit,
    onAddCommunityComment: (id: String, author: String, comment: String) -> Unit,
    onUseCommunityPrompt: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var topTabIndex by remember { mutableStateOf(0) } // 0: My History & Versions, 1: Community Library
    var showClearDialog by remember { mutableStateOf(false) }
    var showBatchDeleteDialog by remember { mutableStateOf(false) }
    var filterFavoritesOnly by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryFilter by remember { mutableStateOf("All") }
    var selectedTagFilter by remember { mutableStateOf<String?>(null) }
    val expandedItemIds = remember { mutableStateMapOf<Long, Boolean>() }
    var showExportMenu by remember { mutableStateOf(false) }

    // Dialogs state
    var taggingTargetItem by remember { mutableStateOf<PromptHistoryEntity?>(null) }
    var saveVersionTargetItem by remember { mutableStateOf<PromptHistoryEntity?>(null) }
    var versionHistoryTargetGroupKey by remember { mutableStateOf<String?>(null) }
    var shareCommunityTargetItem by remember { mutableStateOf<PromptHistoryEntity?>(null) }
    var showCommunityShareFromScreen by remember { mutableStateOf(false) }
    var ratingTargetCommunityPrompt by remember { mutableStateOf<CommunityPromptEntity?>(null) }
    var commentsTargetCommunityPrompt by remember { mutableStateOf<CommunityPromptEntity?>(null) }

    val dateFormatter = remember { SimpleDateFormat("MMM d, HH:mm", Locale.getDefault()) }

    // Filtered History
    val displayedList = remember(history, filterFavoritesOnly, searchQuery, selectedCategoryFilter, selectedTagFilter) {
        var list = history
        if (filterFavoritesOnly) {
            list = list.filter { it.isFavorite }
        }
        if (selectedCategoryFilter != "All") {
            list = list.filter { it.category.equals(selectedCategoryFilter, ignoreCase = true) }
        }
        if (!selectedTagFilter.isNullOrBlank()) {
            list = list.filter { it.tags.contains(selectedTagFilter!!, ignoreCase = true) }
        }
        if (searchQuery.isNotBlank()) {
            val q = searchQuery.trim().lowercase()
            list = list.filter {
                it.customName.lowercase().contains(q) ||
                    it.category.lowercase().contains(q) ||
                    it.tags.lowercase().contains(q) ||
                    it.originalText.lowercase().contains(q) ||
                    it.enhancedText.lowercase().contains(q)
            }
        }
        list
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Top Segmented Tabs: My History vs Community Library
        TabRow(
            selectedTabIndex = topTabIndex,
            containerColor = DarkSurface,
            contentColor = CyanAccent,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[topTabIndex]),
                    color = CyanAccent
                )
            }
        ) {
            Tab(
                selected = topTabIndex == 0,
                onClick = { topTabIndex = 0 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.History, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("My Prompts & Versions (${history.size})", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                },
                modifier = Modifier.testTag("tab_my_history")
            )
            Tab(
                selected = topTabIndex == 1,
                onClick = { topTabIndex = 1 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Public, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Community Library (${communityPrompts.size})", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                },
                modifier = Modifier.testTag("tab_community_library")
            )
        }

        if (topTabIndex == 1) {
            // Community Library Tab
            CommunityLibraryScreen(
                prompts = communityPrompts,
                onUsePromptInStudio = onUseCommunityPrompt,
                onCopyPrompt = onCopyItem,
                onOpenShareDialog = { showCommunityShareFromScreen = true },
                onRatePrompt = { ratingTargetCommunityPrompt = it },
                onToggleUpvote = onToggleCommunityUpvote,
                onOpenComments = { commentsTargetCommunityPrompt = it },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            // My History & Versions Tab
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                // Header & Action Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Saved Enhancements",
                            color = TextPrimaryDark,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isBatchMode) "${selectedHistoryIds.size} of ${displayedList.size} selected" else "${displayedList.size} prompts found",
                            color = TextSecondaryDark,
                            fontSize = 11.sp
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        // Batch Mode Toggle Button
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isBatchMode) Color(0x3306B6D4) else DarkSurface)
                                .border(1.dp, if (isBatchMode) CyanAccent else DarkBorder, RoundedCornerShape(8.dp))
                                .clickable { onToggleBatchMode() }
                                .padding(horizontal = 8.dp, vertical = 5.dp)
                                .testTag("batch_mode_toggle_button")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Checklist,
                                    contentDescription = null,
                                    tint = if (isBatchMode) CyanAccent else TextSecondaryDark,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isBatchMode) "Exit Batch" else "Batch Mode",
                                    color = if (isBatchMode) CyanAccent else TextSecondaryDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        // Clear All button
                        if (history.isNotEmpty() && !isBatchMode) {
                            IconButton(onClick = { showClearDialog = true }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Delete, contentDescription = "Clear All", tint = TextMutedDark, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search by name, category, tag, or text...", color = TextMutedDark, fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(18.dp)) },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear", tint = TextMutedDark, modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("history_search_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = DarkBorder,
                        focusedTextColor = TextPrimaryDark,
                        unfocusedTextColor = TextPrimaryDark
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Filter Chips Row (Favorites + Categories)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        // Favorites chip
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (filterFavoritesOnly) Color(0x33F59E0B) else DarkSurface)
                                .border(1.dp, if (filterFavoritesOnly) AmberAccent else DarkBorder, RoundedCornerShape(8.dp))
                                .clickable { filterFavoritesOnly = !filterFavoritesOnly }
                                .padding(horizontal = 8.dp, vertical = 5.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (filterFavoritesOnly) Icons.Default.Star else Icons.Default.StarBorder,
                                    contentDescription = null,
                                    tint = if (filterFavoritesOnly) AmberAccent else TextMutedDark,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "Favorites",
                                    color = if (filterFavoritesOnly) AmberAccent else TextSecondaryDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    // "All" Category
                    item {
                        val isAllSelected = selectedCategoryFilter == "All" && selectedTagFilter == null
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isAllSelected) Color(0x338B5CF6) else DarkSurface)
                                .border(1.dp, if (isAllSelected) VioletLight else DarkBorder, RoundedCornerShape(8.dp))
                                .clickable {
                                    selectedCategoryFilter = "All"
                                    selectedTagFilter = null
                                }
                                .padding(horizontal = 8.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "All",
                                color = if (isAllSelected) VioletLight else TextSecondaryDark,
                                fontSize = 11.sp,
                                fontWeight = if (isAllSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }

                    // Suggested Categories
                    items(SUGGESTED_PROMPT_CATEGORIES) { cat ->
                        val isSelected = selectedCategoryFilter.equals(cat, ignoreCase = true)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) Color(0x3306B6D4) else DarkSurface)
                                .border(1.dp, if (isSelected) CyanAccent else DarkBorder, RoundedCornerShape(8.dp))
                                .clickable {
                                    selectedCategoryFilter = cat
                                    selectedTagFilter = null
                                }
                                .padding(horizontal = 8.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = cat,
                                color = if (isSelected) CyanAccent else TextSecondaryDark,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                // Batch Mode Control Bar
                AnimatedVisibility(visible = isBatchMode) {
                    Column {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(DarkSurfaceElevated)
                                .border(1.dp, CyanAccent, RoundedCornerShape(10.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Button(
                                    onClick = { onSelectAll(displayedList.map { it.id }) },
                                    colors = ButtonDefaults.buttonColors(containerColor = DarkSurface),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Text("Select All", color = CyanAccent, fontSize = 11.sp)
                                }
                                Button(
                                    onClick = onClearSelection,
                                    colors = ButtonDefaults.buttonColors(containerColor = DarkSurface),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Text("Clear", color = TextMutedDark, fontSize = 11.sp)
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                // Export Dropdown Button
                                Box {
                                    Button(
                                        onClick = { showExportMenu = true },
                                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(30.dp).testTag("batch_export_button")
                                    ) {
                                        Icon(Icons.Default.FileDownload, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text("Export (${selectedHistoryIds.size})", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }

                                    DropdownMenu(
                                        expanded = showExportMenu,
                                        onDismissRequest = { showExportMenu = false },
                                        modifier = Modifier.background(DarkSurfaceElevated)
                                    ) {
                                        ExportFormat.entries.forEach { format ->
                                            DropdownMenuItem(
                                                text = { Text(format.displayName, color = TextPrimaryDark, fontSize = 12.sp) },
                                                onClick = {
                                                    showExportMenu = false
                                                    onExportSelected(format)
                                                }
                                            )
                                        }
                                    }
                                }

                                // Delete Selected Button
                                if (selectedHistoryIds.isNotEmpty()) {
                                    Button(
                                        onClick = { showBatchDeleteDialog = true },
                                        colors = ButtonDefaults.buttonColors(containerColor = RoseError),
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(30.dp).testTag("batch_delete_button")
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text("Delete", color = Color.White, fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Prompts List
                if (displayedList.isEmpty()) {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.History, contentDescription = null, tint = TextMutedDark, modifier = Modifier.size(44.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (filterFavoritesOnly) "No favorite prompts match criteria" else "No saved prompts match query",
                                color = TextSecondaryDark,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Refined prompts in Studio will automatically be saved here.", color = TextMutedDark, fontSize = 11.sp)
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(displayedList, key = { it.id }) { item ->
                            val style = EnhanceStyle.fromId(item.styleId)
                            val provider = ProviderType.fromId(item.providerId)
                            val isRtl = RtlDetector.isRtl(item.enhancedText)
                            val isExpanded = expandedItemIds[item.id] == true
                            val isSelected = selectedHistoryIds.contains(item.id)
                            val versionsForThisItem = allVersions.filter {
                                (item.versionGroupKey.isNotBlank() && it.groupKey == item.versionGroupKey) || it.historyId == item.id
                            }

                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0x2206B6D4) else DarkSurface),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) CyanAccent else DarkBorder
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("history_item_${item.id}")
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    // Row 1: Checkbox (batch) + Title / Category + Time + Favorite
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            if (isBatchMode) {
                                                Checkbox(
                                                    checked = isSelected,
                                                    onCheckedChange = { onToggleSelection(item.id) },
                                                    colors = CheckboxDefaults.colors(
                                                        checkedColor = CyanAccent,
                                                        uncheckedColor = TextSecondaryDark
                                                    ),
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }

                                            // Category Pill
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(Color(0x3306B6D4))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = item.category.ifBlank { "General" },
                                                    color = CyanAccent,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }

                                            // Style Pill
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(Color(0x338B5CF6))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = style.displayName,
                                                    color = VioletLight,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }

                                            // Provider Pill
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(Color(0x22FFFFFF))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = provider.displayName,
                                                    color = TextSecondaryDark,
                                                    fontSize = 10.sp
                                                )
                                            }
                                        }

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = dateFormatter.format(Date(item.timestamp)),
                                                color = TextMutedDark,
                                                fontSize = 10.sp
                                            )
                                            IconButton(
                                                onClick = { onToggleFavorite(item) },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(
                                                    imageVector = if (item.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                                                    contentDescription = "Favorite",
                                                    tint = if (item.isFavorite) AmberAccent else TextMutedDark,
                                                    modifier = Modifier.size(17.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Custom Name / Title
                                    if (item.customName.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = item.customName,
                                            color = TextPrimaryDark,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    // Tags
                                    if (item.tags.isNotBlank()) {
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            item.tags.split(",").map { it.trim() }.filter { it.isNotBlank() }.forEach { tag ->
                                                Box(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(4.dp))
                                                        .background(DarkSurfaceElevated)
                                                        .clickable {
                                                            selectedTagFilter = if (selectedTagFilter == tag) null else tag
                                                        }
                                                        .padding(horizontal = 5.dp, vertical = 2.dp)
                                                ) {
                                                    Text(text = "#$tag", color = if (selectedTagFilter == tag) CyanAccent else TextMutedDark, fontSize = 10.sp)
                                                }
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                    }

                                    // Original Input snippet
                                    Text(
                                        text = "Original: ${item.originalText}",
                                        color = TextSecondaryDark,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    // Enhanced snippet
                                    Text(
                                        text = item.enhancedText,
                                        color = TextPrimaryDark,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp,
                                        maxLines = if (isExpanded) 100 else 3,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    if (item.enhancedText.length > 130) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .clickable { expandedItemIds[item.id] = !isExpanded }
                                                .padding(vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = if (isExpanded) "Collapse" else "Expand Full Text",
                                                color = CyanAccent,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Icon(
                                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                                contentDescription = null,
                                                tint = CyanAccent,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Action Toolbar Row
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Left Side Actions: Re-apply, Tag, Share to Community
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            // 🔄 Re-apply Button
                                            Button(
                                                onClick = { onReapplyItem(item) },
                                                colors = ButtonDefaults.buttonColors(containerColor = Color(0x3306B6D4)),
                                                shape = RoundedCornerShape(6.dp),
                                                modifier = Modifier
                                                    .height(30.dp)
                                                    .testTag("reapply_button_${item.id}")
                                            ) {
                                                Icon(Icons.Default.Refresh, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(13.dp))
                                                Spacer(modifier = Modifier.width(3.dp))
                                                Text("Re-apply", color = CyanAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            }

                                            // 🏷️ Tag & Categorize Button
                                            IconButton(
                                                onClick = { taggingTargetItem = item },
                                                modifier = Modifier.size(30.dp).testTag("tag_item_${item.id}")
                                            ) {
                                                Icon(Icons.Default.Label, contentDescription = "Tag & Categorize", tint = TextMutedDark, modifier = Modifier.size(16.dp))
                                            }

                                            // 🌍 Share to Community Gallery
                                            IconButton(
                                                onClick = { shareCommunityTargetItem = item },
                                                modifier = Modifier.size(30.dp).testTag("share_community_item_${item.id}")
                                            ) {
                                                Icon(Icons.Default.Public, contentDescription = "Share to Community", tint = CyanAccent, modifier = Modifier.size(16.dp))
                                            }

                                            // 🔖 Save Version
                                            IconButton(
                                                onClick = { saveVersionTargetItem = item },
                                                modifier = Modifier.size(30.dp).testTag("save_version_item_${item.id}")
                                            ) {
                                                Icon(Icons.Default.BookmarkBorder, contentDescription = "Save Version", tint = AmberAccent, modifier = Modifier.size(16.dp))
                                            }

                                            // Versions counter / button
                                            if (versionsForThisItem.isNotEmpty()) {
                                                Box(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(6.dp))
                                                        .background(Color(0x338B5CF6))
                                                        .clickable {
                                                            versionHistoryTargetGroupKey = item.versionGroupKey.ifBlank { "grp_${item.id}" }
                                                        }
                                                        .padding(horizontal = 6.dp, vertical = 4.dp)
                                                ) {
                                                    Text("${versionsForThisItem.size} ver", color = VioletLight, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                                }
                                            }
                                        }

                                        // Right Side Actions: Compare, Copy, Load, Delete
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            if (onCompareItem != null) {
                                                IconButton(
                                                    onClick = { onCompareItem(item) },
                                                    modifier = Modifier.size(30.dp)
                                                ) {
                                                    Icon(Icons.AutoMirrored.Filled.CompareArrows, contentDescription = "Compare", tint = TextMutedDark, modifier = Modifier.size(16.dp))
                                                }
                                            }

                                            IconButton(
                                                onClick = { onCopyItem(item.enhancedText) },
                                                modifier = Modifier.size(30.dp)
                                            ) {
                                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = CyanAccent, modifier = Modifier.size(15.dp))
                                            }

                                            // Load into Studio
                                            Button(
                                                onClick = { onLoadItem(item) },
                                                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                                shape = RoundedCornerShape(6.dp),
                                                modifier = Modifier.height(30.dp)
                                            ) {
                                                Icon(Icons.AutoMirrored.Filled.Input, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                                                Spacer(modifier = Modifier.width(3.dp))
                                                Text("Load", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            }

                                            // Delete single
                                            IconButton(
                                                onClick = { onDeleteItem(item.id) },
                                                modifier = Modifier.size(30.dp)
                                            ) {
                                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = TextMutedDark, modifier = Modifier.size(15.dp))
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

    // --- DIALOGS ---

    // Clear All Confirmation
    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear All History?", color = TextPrimaryDark, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
            text = { Text("This will permanently remove all saved prompts from local storage.", color = TextSecondaryDark, fontSize = 13.sp) },
            confirmButton = {
                Button(
                    onClick = {
                        onClearAll()
                        showClearDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoseError)
                ) {
                    Text("Clear All", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("Cancel", color = TextSecondaryDark)
                }
            },
            containerColor = DarkSurfaceElevated
        )
    }

    // Batch Delete Confirmation
    if (showBatchDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showBatchDeleteDialog = false },
            title = { Text("Delete ${selectedHistoryIds.size} Prompts?", color = TextPrimaryDark, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to delete the ${selectedHistoryIds.size} selected prompts?", color = TextSecondaryDark, fontSize = 13.sp) },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteSelected()
                        showBatchDeleteDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoseError)
                ) {
                    Text("Delete Selected", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showBatchDeleteDialog = false }) {
                    Text("Cancel", color = TextSecondaryDark)
                }
            },
            containerColor = DarkSurfaceElevated
        )
    }

    // Tagging Dialog
    taggingTargetItem?.let { target ->
        PromptTaggingDialog(
            initialCustomName = target.customName,
            initialCategory = target.category,
            initialTags = target.tags,
            onDismiss = { taggingTargetItem = null },
            onSave = { name, cat, tags ->
                onUpdateMetadata(target.id, name, cat, tags)
                taggingTargetItem = null
            }
        )
    }

    // Save Version Dialog (from history card)
    saveVersionTargetItem?.let { target ->
        SaveVersionDialog(
            currentText = target.enhancedText,
            suggestedVersionNumber = target.versionNumber + 1,
            onDismiss = { saveVersionTargetItem = null },
            onSave = { name, notes ->
                onSaveVersion(name, notes)
                saveVersionTargetItem = null
            }
        )
    }

    // Version History & Comparison Dialog
    versionHistoryTargetGroupKey?.let { groupKey ->
        val groupVersions = allVersions.filter { it.groupKey == groupKey }
        VersionHistoryComparisonDialog(
            versions = groupVersions,
            currentEditorText = history.firstOrNull { it.versionGroupKey == groupKey }?.enhancedText ?: "",
            onRevertToVersion = { ver ->
                onRevertVersion(ver)
                versionHistoryTargetGroupKey = null
            },
            onDismiss = { versionHistoryTargetGroupKey = null }
        )
    }

    // Share to Community Dialog (from history card)
    shareCommunityTargetItem?.let { target ->
        SharePromptToCommunityDialog(
            promptText = target.enhancedText,
            originalInput = target.originalText,
            initialTitle = target.customName.ifBlank { "Optimized ${target.styleId.replaceFirstChar { it.uppercase() }} Prompt" },
            initialCategory = target.category.ifBlank { "General" },
            initialTags = target.tags.ifBlank { "prompt-engineering, ai" },
            onDismiss = { shareCommunityTargetItem = null },
            onShare = { title, cat, tags, author, anon ->
                onShareToCommunity(title, cat, tags, author, anon, target.enhancedText, target.originalText)
                shareCommunityTargetItem = null
            }
        )
    }

    // Share to Community Dialog (from header button)
    if (showCommunityShareFromScreen) {
        val latestHistory = history.firstOrNull()
        SharePromptToCommunityDialog(
            promptText = latestHistory?.enhancedText ?: "Act as a senior expert...",
            originalInput = latestHistory?.originalText ?: "",
            initialTitle = latestHistory?.customName ?: "",
            onDismiss = { showCommunityShareFromScreen = false },
            onShare = { title, cat, tags, author, anon ->
                onShareToCommunity(
                    title,
                    cat,
                    tags,
                    author,
                    anon,
                    latestHistory?.enhancedText ?: "Act as a senior expert...",
                    latestHistory?.originalText ?: ""
                )
                showCommunityShareFromScreen = false
            }
        )
    }

    // Rate Community Prompt Dialog
    ratingTargetCommunityPrompt?.let { prompt ->
        RateCommunityPromptDialog(
            promptTitle = prompt.title,
            initialRating = prompt.userRating.coerceAtLeast(5),
            onDismiss = { ratingTargetCommunityPrompt = null },
            onSubmitRating = { star ->
                onRateCommunity(prompt.id, star)
                ratingTargetCommunityPrompt = null
            }
        )
    }

    // Community Comments Dialog
    commentsTargetCommunityPrompt?.let { prompt ->
        CommunityCommentsDialog(
            prompt = prompt,
            onAddComment = { author, comment ->
                onAddCommunityComment(prompt.id, author, comment)
            },
            onDismiss = { commentsTargetCommunityPrompt = null }
        )
    }
}
