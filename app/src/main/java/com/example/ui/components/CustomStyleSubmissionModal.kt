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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CustomStyleSubmissionEntity
import com.example.data.model.ContentModerationEngine
import com.example.data.model.SubmissionStatus
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoseError
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomStyleSubmissionModal(
    viewModel: PromptEnhancerViewModel,
    initialTab: Int = 0,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val colors = AppTheme.colors
    var selectedTab by remember { mutableIntStateOf(initialTab) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.surface,
        dragHandle = null,
        modifier = Modifier
            .fillMaxHeight(0.94f)
            .testTag("custom_style_modal_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 12.dp)
        ) {
            // Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(VioletPrimary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Styles Hub",
                            tint = CyanAccent,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Prompt Styles & Instructions Hub",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "Discover, share, rate & curate custom styles and instructions",
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                    }
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_style_modal_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = colors.textSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 3 Navigation Tabs
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = colors.surfaceElevated,
                contentColor = CyanAccent,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = CyanAccent
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Explore, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Discover & Rate",
                                fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    },
                    modifier = Modifier.testTag("modal_tab_discover")
                )

                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PostAdd, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Create & Share",
                                fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    },
                    modifier = Modifier.testTag("modal_tab_create")
                )

                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Security, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Moderation",
                                fontWeight = if (selectedTab == 2) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    },
                    modifier = Modifier.testTag("modal_tab_moderation")
                )
            }

            // Tab Content
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                when (selectedTab) {
                    0 -> DiscoverCommunityHub(
                        viewModel = viewModel,
                        onCreateNewClick = { selectedTab = 1 },
                        onDismiss = onDismiss
                    )
                    1 -> SubmitStyleForm(
                        viewModel = viewModel,
                        onSubmitted = {
                            selectedTab = 0
                        }
                    )
                    2 -> CurationReviewHub(
                        viewModel = viewModel,
                        onDismiss = onDismiss
                    )
                }
            }
        }
    }
}

/**
 * Tab 0: Discover Community Prompts & Custom Instructions
 * Allows filtering by category, search, itemType, rating, sharing, and reporting.
 */
@Composable
private fun DiscoverCommunityHub(
    viewModel: PromptEnhancerViewModel,
    onCreateNewClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = AppTheme.colors
    val context = LocalContext.current
    val uiState = viewModel.uiState.value
    val allSubmissions = uiState.allSubmissions

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("ALL") }
    var selectedType by remember { mutableStateOf("ALL") } // ALL, STYLE, CUSTOM_INSTRUCTIONS
    var sortOrder by remember { mutableStateOf("HIGHEST_RATED") } // HIGHEST_RATED, MOST_SHARED, NEWEST

    // Reporting dialog state
    var reportingItem by remember { mutableStateOf<CustomStyleSubmissionEntity?>(null) }
    var reportReason by remember { mutableStateOf("Spam or low quality") }

    val categories = listOf("ALL", "Marketing & Copy", "Engineering", "Reasoning", "Executive", "Custom Instructions", "Creative Writing", "Academic", "Community")

    // Filter and sort items
    val filteredItems = remember(allSubmissions, searchQuery, selectedCategory, selectedType, sortOrder) {
        allSubmissions.filter { item ->
            // Moderation check: only show items not rejected by moderation
            item.moderationStatus != "REJECTED" && item.status != SubmissionStatus.REJECTED.id
        }.filter { item ->
            if (selectedType == "ALL") true else item.itemType == selectedType
        }.filter { item ->
            if (selectedCategory == "ALL") true else item.category.equals(selectedCategory, ignoreCase = true)
        }.filter { item ->
            if (searchQuery.isBlank()) true else {
                item.styleName.contains(searchQuery, ignoreCase = true) ||
                item.description.contains(searchQuery, ignoreCase = true) ||
                item.tags.contains(searchQuery, ignoreCase = true) ||
                item.authorName.contains(searchQuery, ignoreCase = true)
            }
        }.sortedWith(
            when (sortOrder) {
                "HIGHEST_RATED" -> compareByDescending<CustomStyleSubmissionEntity> { it.rating }
                    .thenByDescending { it.ratingCount }
                "MOST_SHARED" -> compareByDescending<CustomStyleSubmissionEntity> { it.shareCount }
                "NEWEST" -> compareByDescending { it.submittedAt }
                else -> compareByDescending { it.rating }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("discover_community_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Search & Quick Stats Banner
        item {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.surfaceElevated,
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search styles, instructions, tags, authors...", fontSize = 12.sp) },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = CyanAccent, modifier = Modifier.size(18.dp))
                        },
                        trailingIcon = {
                            if (searchQuery.isNotBlank()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear", tint = colors.textMuted, modifier = Modifier.size(16.dp))
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("community_search_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = colors.border,
                            focusedContainerColor = colors.surface,
                            unfocusedContainerColor = colors.surface
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Type Filter: ALL, Enhancement Styles, Custom Instructions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            "ALL" to "All Items",
                            "STYLE" to "✨ Styles (${allSubmissions.count { it.itemType == "STYLE" }})",
                            "CUSTOM_INSTRUCTIONS" to "📝 System Instructions (${allSubmissions.count { it.itemType == "CUSTOM_INSTRUCTIONS" }})"
                        ).forEach { (typeKey, label) ->
                            val isSelected = selectedType == typeKey
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) VioletPrimary.copy(alpha = 0.25f) else colors.surface)
                                    .border(1.dp, if (isSelected) CyanAccent else colors.border, RoundedCornerShape(8.dp))
                                    .clickable { selectedType = typeKey }
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) CyanAccent else colors.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Categorization & Sorting Bar
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Category Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    categories.forEach { cat ->
                        val isSelected = selectedCategory == cat
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = VioletPrimary,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("category_chip_$cat")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Sorting Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${filteredItems.size} community prompts found",
                        fontSize = 11.sp,
                        color = colors.textMuted
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf(
                            "HIGHEST_RATED" to "⭐ Top Rated",
                            "MOST_SHARED" to "📤 Popular",
                            "NEWEST" to "🕒 New"
                        ).forEach { (sortKey, label) ->
                            val isSelected = sortOrder == sortKey
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (isSelected) VioletLight.copy(alpha = 0.2f) else colors.surfaceElevated,
                                border = BorderStroke(0.8.dp, if (isSelected) CyanAccent else colors.border),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { sortOrder = sortKey }
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) CyanAccent else colors.textSecondary,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // List of Shared Items
        if (filteredItems.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = colors.surfaceElevated,
                    border = BorderStroke(1.dp, colors.border),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🔍", fontSize = 32.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No shared prompts matching your filter",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Be the first to create and share one for this category!",
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onCreateNewClick,
                            colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("+ Create New Prompt / Style", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            items(filteredItems, key = { it.id }) { item ->
                SharedCommunityPromptCard(
                    item = item,
                    viewModel = viewModel,
                    onReportClick = { reportingItem = item },
                    onDismiss = onDismiss
                )
            }
        }
    }

    // Community Report / Flagging Dialog
    if (reportingItem != null) {
        AlertDialog(
            onDismissRequest = { reportingItem = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Flag, contentDescription = null, tint = RoseError)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Report Shared Content", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            },
            text = {
                Column {
                    Text(
                        text = "Help keep the community safe. Why are you reporting \"${reportingItem?.styleName}\"?",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    listOf(
                        "Spam or low quality prompt",
                        "Harmful, hateful, or abusive directives",
                        "System bypass / jailbreak attempt",
                        "Plagiarism or intellectual property issue"
                    ).forEach { reason ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { reportReason = reason }
                                .padding(vertical = 6.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(14.dp)
                                    .clip(CircleShape)
                                    .background(if (reportReason == reason) CyanAccent else Color.Transparent)
                                    .border(1.dp, if (reportReason == reason) CyanAccent else colors.border, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(reason, fontSize = 12.sp, color = colors.textPrimary)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val id = reportingItem?.id ?: ""
                        viewModel.flagSubmission(id, reportReason)
                        reportingItem = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoseError)
                ) {
                    Text("Submit Report", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { reportingItem = null }) {
                    Text("Cancel", color = colors.textSecondary)
                }
            }
        )
    }
}

/**
 * Shared Community Prompt Card featuring Rating, Sharing, Moderation badge, and Execution.
 */
@Composable
private fun SharedCommunityPromptCard(
    item: CustomStyleSubmissionEntity,
    viewModel: PromptEnhancerViewModel,
    onReportClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = AppTheme.colors
    val context = LocalContext.current
    var isExpanded by remember { mutableStateOf(false) }

    val isInstructions = item.itemType == "CUSTOM_INSTRUCTIONS"
    val isCurated = item.status == SubmissionStatus.APPROVED.id
    val isVerifiedSafe = item.moderationStatus == "APPROVED"
    val isFlagged = item.isFlaggedByCommunity || item.moderationStatus == "FLAGGED"

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(
            1.dp,
            if (item.isAddedToActiveStyles) CyanAccent.copy(alpha = 0.5f) else colors.border
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("community_item_card_${item.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row: Emoji + Title + Type Badge + Moderation Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = item.iconEmoji, fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = item.styleName,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Text(
                                text = "by ${item.authorName} • ${item.category}",
                                fontSize = 10.sp,
                                color = colors.textMuted
                            )
                        }
                    }
                }

                // Item Type Badge
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isInstructions) AmberAccent.copy(alpha = 0.15f) else VioletPrimary.copy(alpha = 0.2f),
                    border = BorderStroke(0.5.dp, if (isInstructions) AmberAccent else VioletLight)
                ) {
                    Text(
                        text = if (isInstructions) "INSTRUCTIONS" else "STYLE",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isInstructions) AmberAccent else CyanAccent,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Description
            Text(
                text = item.description,
                fontSize = 12.sp,
                color = colors.textSecondary,
                lineHeight = 16.sp
            )

            // Tags (if any)
            if (item.tags.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    item.tags.split(",").map { it.trim() }.filter { it.isNotBlank() }.forEach { tag ->
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = colors.surfaceHighlight,
                            modifier = Modifier.padding(vertical = 1.dp)
                        ) {
                            Text(
                                text = "#$tag",
                                fontSize = 9.sp,
                                color = CyanAccent,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // RATING & SHARING ROW
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.surface)
                    .border(0.8.dp, colors.border, RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Interactive 5-Star Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "⭐ ${String.format(Locale.US, "%.1f", item.rating)}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = AmberAccent
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "(${item.ratingCount})",
                        fontSize = 10.sp,
                        color = colors.textMuted
                    )
                    Spacer(modifier = Modifier.width(8.dp))

                    // 5-Star selector buttons
                    Row {
                        (1..5).forEach { star ->
                            val isFilled = star <= item.userRating || (item.userRating == 0 && star <= item.rating.toInt())
                            Icon(
                                imageVector = if (isFilled) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = "Rate $star stars",
                                tint = if (isFilled) AmberAccent else colors.textMuted.copy(alpha = 0.5f),
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .clickable {
                                        viewModel.rateSubmission(item.id, star)
                                    }
                                    .testTag("rate_star_${item.id}_$star")
                            )
                        }
                    }
                }

                // Share & Report Icons
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Share Counter & Button
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { viewModel.shareSubmission(context, item) }
                            .padding(horizontal = 6.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share",
                            tint = CyanAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "${item.shareCount}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                    }

                    // Community Report Flag
                    IconButton(
                        onClick = onReportClick,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Flag,
                            contentDescription = "Report",
                            tint = if (isFlagged) RoseError else colors.textMuted.copy(alpha = 0.6f),
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Safety & Verification Trust Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (isVerifiedSafe) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Moderation Safe & Approved", fontSize = 10.sp, color = EmeraldSuccess)
                    } else if (isFlagged) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = AmberAccent, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Community Flagged - Under Review", fontSize = 10.sp, color = AmberAccent)
                    } else {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Automated Safety Verified", fontSize = 10.sp, color = CyanAccent)
                    }
                }

                // Expand/Collapse directives view
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { isExpanded = !isExpanded }
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isExpanded) "Hide Directives" else "View Directives",
                        fontSize = 10.sp,
                        color = VioletLight
                    )
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = VioletLight,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            // Expandable Directives Viewer
            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = colors.bg,
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = if (isInstructions) "CUSTOM SYSTEM INSTRUCTIONS:" else "PROMPT TUNING TEMPLATE:",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textMuted
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.promptTemplate,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                color = colors.textPrimary,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = colors.border.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(8.dp))

            // Primary Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isInstructions) {
                    // Apply Custom Instructions to Studio
                    Button(
                        onClick = {
                            viewModel.applyCustomInstructionsToStudio(item.promptTemplate, item.styleName)
                            onDismiss()
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AmberAccent, contentColor = Color.Black),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("apply_instructions_button_${item.id}")
                    ) {
                        Icon(Icons.Default.PostAdd, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Apply to Studio Instructions", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                } else {
                    // Activate Style in Studio
                    Button(
                        onClick = {
                            viewModel.activateStyleInStudio(item)
                            onDismiss()
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary, contentColor = Color.White),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("use_style_button_${item.id}")
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Use Style in Studio", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

/**
 * Tab 1: Create & Share Form
 * Allows creating either Custom Enhancement Styles or Custom Instructions.
 * Includes automated Content Moderation scan with live feedback before publishing.
 */
@Composable
private fun SubmitStyleForm(
    viewModel: PromptEnhancerViewModel,
    onSubmitted: () -> Unit
) {
    val colors = AppTheme.colors
    val scrollState = rememberScrollState()

    var itemType by remember { mutableStateOf("STYLE") } // STYLE or CUSTOM_INSTRUCTIONS
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var promptTemplate by remember { mutableStateOf("") }
    var temperature by remember { mutableFloatStateOf(0.40f) }
    var authorName by remember { mutableStateOf("") }
    var tagsInput by remember { mutableStateOf("") }
    var selectedEmoji by remember { mutableStateOf("✨") }
    var selectedCategory by remember { mutableStateOf("Community") }

    val isStyle = itemType == "STYLE"
    val emojis = listOf("✨", "🏛️", "⚖️", "🐛", "🧭", "📋", "⚡", "💡", "🧠", "🎨", "💻", "🔬", "🛡️", "🚀", "📝", "🎯")
    val categories = if (isStyle) {
        listOf("Community", "Marketing & Copy", "Engineering", "Reasoning", "Executive", "Creative Writing", "Academic")
    } else {
        listOf("Custom Instructions", "Engineering", "Executive", "Creative Writing", "Academic", "Community")
    }

    // Live safety audit evaluation
    val safetyAudit = remember(name, description, promptTemplate, tagsInput) {
        if (name.isBlank() && promptTemplate.isBlank()) null
        else ContentModerationEngine.auditContent(
            title = name,
            description = description,
            templateOrInstructions = promptTemplate,
            tags = tagsInput
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        // Item Type Selector (Custom Style vs Custom Instructions)
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = colors.surfaceElevated,
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = "WHAT WOULD YOU LIKE TO CREATE?",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textMuted,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isStyle) VioletPrimary.copy(alpha = 0.3f) else colors.surface)
                            .border(1.dp, if (isStyle) CyanAccent else colors.border, RoundedCornerShape(8.dp))
                            .clickable {
                                itemType = "STYLE"
                                selectedEmoji = "✨"
                                selectedCategory = "Community"
                            }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "✨ Custom Style",
                            fontSize = 12.sp,
                            fontWeight = if (isStyle) FontWeight.Bold else FontWeight.Medium,
                            color = if (isStyle) CyanAccent else colors.textSecondary
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (!isStyle) AmberAccent.copy(alpha = 0.25f) else colors.surface)
                            .border(1.dp, if (!isStyle) AmberAccent else colors.border, RoundedCornerShape(8.dp))
                            .clickable {
                                itemType = "CUSTOM_INSTRUCTIONS"
                                selectedEmoji = "📝"
                                selectedCategory = "Custom Instructions"
                            }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📝 Custom Instructions",
                            fontSize = 12.sp,
                            fontWeight = if (!isStyle) FontWeight.Bold else FontWeight.Medium,
                            color = if (!isStyle) AmberAccent else colors.textSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Emoji & Name
        Text(
            text = if (isStyle) "Style Name" else "Instructions Title",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.surfaceElevated)
                    .border(1.dp, colors.border, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = selectedEmoji, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(10.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = {
                    Text(
                        if (isStyle) "e.g. Viral Thread Architect" else "e.g. Senior Staff Software Directives",
                        fontSize = 12.sp
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("style_name_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyanAccent,
                    unfocusedBorderColor = colors.border,
                    focusedContainerColor = colors.surfaceElevated,
                    unfocusedContainerColor = colors.surfaceElevated
                )
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Choose Emoji
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            emojis.forEach { emoji ->
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(if (selectedEmoji == emoji) CyanAccent.copy(alpha = 0.25f) else colors.surfaceElevated)
                        .border(1.dp, if (selectedEmoji == emoji) CyanAccent else colors.border, CircleShape)
                        .clickable { selectedEmoji = emoji },
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = emoji, fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Category Picker
        Text(
            text = "Category",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = selectedCategory == cat
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VioletPrimary,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("submit_category_$cat")
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Description
        Text(
            text = "Summary / Purpose",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            placeholder = { Text("Briefly explain what this prompt does and its key strengths...", fontSize = 12.sp) },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
                .testTag("style_desc_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CyanAccent,
                unfocusedBorderColor = colors.border,
                focusedContainerColor = colors.surfaceElevated,
                unfocusedContainerColor = colors.surfaceElevated
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Prompt Directives or Custom Instructions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isStyle) "Enhancement Tuning Directives" else "System Instructions Directives",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = "${promptTemplate.length} chars",
                fontSize = 10.sp,
                color = colors.textMuted
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = promptTemplate,
            onValueChange = { promptTemplate = it },
            placeholder = {
                Text(
                    text = if (isStyle)
                        "You are an expert editor. Transform the user's query...\n1. Scrutinize assumptions\n2. Require concrete examples\n3. Output ONLY the refined prompt text."
                    else
                        "You are a Senior Principal Architect. Directives:\n1. Zero sycophancy or fluff\n2. Provide complete code without placeholders\n3. Scrutinize concurrency and memory constraints.",
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp, max = 220.dp)
                .testTag("style_template_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CyanAccent,
                unfocusedBorderColor = colors.border,
                focusedContainerColor = colors.surfaceElevated,
                unfocusedContainerColor = colors.surfaceElevated
            )
        )

        if (isStyle) {
            Spacer(modifier = Modifier.height(14.dp))

            // Temperature Slider (For Styles)
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = colors.surfaceElevated,
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Model Temperature", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = String.format(Locale.US, "%.2f", temperature),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent
                        )
                    }
                    Slider(
                        value = temperature,
                        onValueChange = { temperature = (Math.round(it * 20) / 20.0f) },
                        valueRange = 0.0f..1.0f,
                        steps = 19,
                        modifier = Modifier.fillMaxWidth(),
                        colors = SliderDefaults.colors(thumbColor = CyanAccent, activeTrackColor = VioletLight)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Author Handle & Tags
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = authorName,
                onValueChange = { authorName = it },
                placeholder = { Text("Author handle (@name)", fontSize = 11.sp) },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyanAccent,
                    unfocusedBorderColor = colors.border,
                    focusedContainerColor = colors.surfaceElevated,
                    unfocusedContainerColor = colors.surfaceElevated
                )
            )

            OutlinedTextField(
                value = tagsInput,
                onValueChange = { tagsInput = it },
                placeholder = { Text("Tags (comma separated)", fontSize = 11.sp) },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyanAccent,
                    unfocusedBorderColor = colors.border,
                    focusedContainerColor = colors.surfaceElevated,
                    unfocusedContainerColor = colors.surfaceElevated
                )
            )
        }

        // Live Automated Safety & Policy Audit Display
        if (safetyAudit != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = when (safetyAudit.moderationStatus) {
                    "APPROVED" -> EmeraldSuccess.copy(alpha = 0.12f)
                    "FLAGGED" -> AmberAccent.copy(alpha = 0.12f)
                    else -> RoseError.copy(alpha = 0.12f)
                },
                border = BorderStroke(
                    1.dp,
                    when (safetyAudit.moderationStatus) {
                        "APPROVED" -> EmeraldSuccess.copy(alpha = 0.5f)
                        "FLAGGED" -> AmberAccent.copy(alpha = 0.5f)
                        else -> RoseError.copy(alpha = 0.5f)
                    }
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (safetyAudit.isSafe) Icons.Default.CheckCircle else Icons.Default.Warning,
                        contentDescription = null,
                        tint = if (safetyAudit.isSafe) EmeraldSuccess else RoseError,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (safetyAudit.isSafe) "🛡️ Safety Scan Passed (Score ${safetyAudit.safetyScore}/100)" else "⚠️ Moderation Policy Notice",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (safetyAudit.isSafe) EmeraldSuccess else RoseError
                        )
                        Text(
                            text = safetyAudit.feedbackMessage,
                            fontSize = 10.sp,
                            color = colors.textSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Submit Button
        Button(
            onClick = {
                viewModel.submitNewStyle(
                    name = name,
                    description = description,
                    promptTemplate = promptTemplate,
                    temperature = temperature,
                    iconEmoji = selectedEmoji,
                    category = selectedCategory,
                    authorName = authorName.ifBlank { "Community Member" },
                    itemType = itemType,
                    tags = tagsInput
                )
                onSubmitted()
            },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isStyle) VioletPrimary else AmberAccent,
                contentColor = if (isStyle) Color.White else Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("submit_community_prompt_button")
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Publish & Share to Community",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

/**
 * Tab 2: Curation & Moderation Hub
 * Review all submissions, audit safety scores, handle community flags, and approve/reject.
 */
@Composable
private fun CurationReviewHub(
    viewModel: PromptEnhancerViewModel,
    onDismiss: () -> Unit
) {
    val colors = AppTheme.colors
    val uiState = viewModel.uiState.value
    val allSubmissions = uiState.allSubmissions
    val currentFilter = uiState.submissionStatusFilter

    val filteredList = when (currentFilter) {
        "PENDING_REVIEW" -> allSubmissions.filter { it.status == SubmissionStatus.PENDING_REVIEW.id }
        "APPROVED" -> allSubmissions.filter { it.status == SubmissionStatus.APPROVED.id }
        "FLAGGED" -> allSubmissions.filter { it.isFlaggedByCommunity || it.moderationStatus == "FLAGGED" }
        "REJECTED" -> allSubmissions.filter { it.status == SubmissionStatus.REJECTED.id }
        else -> allSubmissions
    }

    val pendingCount = allSubmissions.count { it.status == SubmissionStatus.PENDING_REVIEW.id }
    val approvedCount = allSubmissions.count { it.status == SubmissionStatus.APPROVED.id }
    val flaggedCount = allSubmissions.count { it.isFlaggedByCommunity || it.moderationStatus == "FLAGGED" }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("curation_review_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Statistics Overview Card
        item {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.surfaceElevated,
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatMetric(label = "Total", count = allSubmissions.size, tint = colors.textPrimary)
                    Box(modifier = Modifier.width(1.dp).height(26.dp).background(colors.border))
                    StatMetric(label = "Pending", count = pendingCount, tint = AmberAccent)
                    Box(modifier = Modifier.width(1.dp).height(26.dp).background(colors.border))
                    StatMetric(label = "Curated", count = approvedCount, tint = EmeraldSuccess)
                    Box(modifier = Modifier.width(1.dp).height(26.dp).background(colors.border))
                    StatMetric(label = "Flagged", count = flaggedCount, tint = RoseError)
                }
            }
        }

        // Status Filter Chips
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.FilterList,
                    contentDescription = "Filter",
                    tint = colors.textMuted,
                    modifier = Modifier.size(16.dp)
                )

                listOf(
                    "ALL" to "All (${allSubmissions.size})",
                    "PENDING_REVIEW" to "Pending ($pendingCount)",
                    "FLAGGED" to "Flagged ($flaggedCount)",
                    "APPROVED" to "Curated ($approvedCount)",
                    "REJECTED" to "Rejected"
                ).forEach { (filterKey, label) ->
                    val isSelected = currentFilter == filterKey
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setSubmissionStatusFilter(filterKey) },
                        label = { Text(text = label, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = VioletPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("filter_chip_$filterKey")
                    )
                }
            }
        }

        if (filteredList.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "🛡️", fontSize = 32.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No submissions in this moderation queue",
                            fontSize = 13.sp,
                            color = colors.textSecondary
                        )
                    }
                }
            }
        } else {
            items(filteredList, key = { it.id }) { submission ->
                ModerationQueueCard(
                    submission = submission,
                    viewModel = viewModel,
                    onDismiss = onDismiss
                )
            }
        }
    }
}

@Composable
private fun StatMetric(label: String, count: Int, tint: Color) {
    val colors = AppTheme.colors
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count.toString(),
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = tint
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = colors.textMuted
        )
    }
}

@Composable
private fun ModerationQueueCard(
    submission: CustomStyleSubmissionEntity,
    viewModel: PromptEnhancerViewModel,
    onDismiss: () -> Unit
) {
    val colors = AppTheme.colors
    var isExpanded by remember { mutableStateOf(false) }
    val isCurated = submission.status == SubmissionStatus.APPROVED.id
    val isPending = submission.status == SubmissionStatus.PENDING_REVIEW.id
    val isRejected = submission.status == SubmissionStatus.REJECTED.id
    val isFlagged = submission.isFlaggedByCommunity || submission.moderationStatus == "FLAGGED"

    val statusBadgeColor = when {
        isFlagged -> RoseError
        isCurated -> EmeraldSuccess
        isPending -> AmberAccent
        else -> colors.textMuted
    }

    val statusLabel = when {
        isFlagged -> "COMMUNITY FLAGGED"
        isCurated -> "APPROVED"
        isPending -> "PENDING REVIEW"
        else -> "REVISION NEEDED"
    }

    val dateFormat = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }
    val formattedDate = remember(submission.submittedAt) { dateFormat.format(Date(submission.submittedAt)) }

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceElevated),
        border = BorderStroke(
            1.dp,
            if (isFlagged) RoseError.copy(alpha = 0.6f) else colors.border
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("moderation_card_${submission.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = submission.iconEmoji, fontSize = 22.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = submission.styleName,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "by ${submission.authorName} • $formattedDate • ${submission.category}",
                            fontSize = 10.sp,
                            color = colors.textMuted
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = statusBadgeColor.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, statusBadgeColor.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = statusLabel,
                        color = statusBadgeColor,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = submission.description,
                fontSize = 12.sp,
                color = colors.textSecondary,
                lineHeight = 16.sp
            )

            if (submission.moderationReason.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = RoseError.copy(alpha = 0.1f),
                    border = BorderStroke(0.8.dp, RoseError.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Moderation Note: ${submission.moderationReason}",
                        fontSize = 10.sp,
                        color = RoseError,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Expandable directives preview
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .clickable { isExpanded = !isExpanded }
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isExpanded) "Hide Template Content" else "Audit Template Content",
                    fontSize = 11.sp,
                    color = VioletLight,
                    fontWeight = FontWeight.Medium
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = VioletLight,
                    modifier = Modifier.size(16.dp)
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = colors.bg,
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = submission.promptTemplate,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            color = colors.textPrimary,
                            lineHeight = 15.sp,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = colors.border.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(8.dp))

            // Moderator Decision Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.deleteSubmission(submission.id) },
                    modifier = Modifier.size(30.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete",
                        tint = RoseError.copy(alpha = 0.7f),
                        modifier = Modifier.size(18.dp)
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (isFlagged) {
                        OutlinedButton(
                            onClick = {
                                viewModel.updateModeration(submission.id, "APPROVED", "Cleared by moderator", false)
                            },
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, EmeraldSuccess),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("Clear Flag", color = EmeraldSuccess, fontSize = 11.sp)
                        }
                    }

                    OutlinedButton(
                        onClick = { viewModel.rejectSubmission(submission.id, "Violates community guidelines") },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, RoseError.copy(alpha = 0.6f)),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("Reject", color = RoseError, fontSize = 11.sp)
                    }

                    Button(
                        onClick = {
                            viewModel.approveAndAddStyle(submission.id, "Approved by moderator")
                            viewModel.updateModeration(submission.id, "APPROVED", "Verified compliant", false)
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess, contentColor = Color.White),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Approve & Curate", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
