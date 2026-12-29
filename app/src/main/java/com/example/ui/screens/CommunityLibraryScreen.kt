package com.example.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.filled.Input
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.data.model.CommunityPromptCategories
import com.example.data.model.CommunityPromptJsonConverter
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceElevated
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class CommunitySort(val label: String, val emoji: String) {
    TOP_RATED("Top Rated", "⭐"),
    MOST_UPVOTED("Most Upvoted", "🔥"),
    NEWEST("Newest", "🕒")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommunityLibraryScreen(
    prompts: List<CommunityPromptEntity>,
    onUsePromptInStudio: (String) -> Unit,
    onCopyPrompt: (String) -> Unit,
    onOpenShareDialog: () -> Unit,
    onRatePrompt: (CommunityPromptEntity) -> Unit,
    onToggleUpvote: (String) -> Unit,
    onOpenComments: (CommunityPromptEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(CommunityPromptCategories.ALL) }
    var selectedSort by remember { mutableStateOf(CommunitySort.TOP_RATED) }
    val expandedPromptIds = remember { mutableStateMapOf<String, Boolean>() }
    val dateFormatter = remember { SimpleDateFormat("MMM d", Locale.getDefault()) }

    // Filter & Sort
    val filteredPrompts = remember(prompts, searchQuery, selectedCategory, selectedSort) {
        var list = prompts

        if (selectedCategory != CommunityPromptCategories.ALL) {
            list = list.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }

        if (searchQuery.isNotBlank()) {
            val q = searchQuery.trim().lowercase()
            list = list.filter {
                it.title.lowercase().contains(q) ||
                    it.promptText.lowercase().contains(q) ||
                    it.tags.lowercase().contains(q) ||
                    it.authorName.lowercase().contains(q)
            }
        }

        when (selectedSort) {
            CommunitySort.TOP_RATED -> list.sortedByDescending { it.rating }
            CommunitySort.MOST_UPVOTED -> list.sortedByDescending { it.upvotes }
            CommunitySort.NEWEST -> list.sortedByDescending { it.timestamp }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Community Prompt Library",
                    color = TextPrimaryDark,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Discover battle-tested prompts curated by the community",
                    color = TextSecondaryDark,
                    fontSize = 11.sp
                )
            }

            Button(
                onClick = onOpenShareDialog,
                colors = ButtonDefaults.buttonColors(containerColor = CyanAccent),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .height(36.dp)
                    .testTag("community_share_prompt_header_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Share Prompt", color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search by title, keyword, tag (#coding), or author...", color = TextMutedDark, fontSize = 12.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(18.dp)) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("community_search_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CyanAccent,
                unfocusedBorderColor = DarkBorder,
                focusedTextColor = TextPrimaryDark,
                unfocusedTextColor = TextPrimaryDark
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Category Filter Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(CommunityPromptCategories.LIST) { cat ->
                val isSelected = selectedCategory == cat
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) Color(0x3306B6D4) else DarkSurface)
                        .border(1.dp, if (isSelected) CyanAccent else DarkBorder, RoundedCornerShape(8.dp))
                        .clickable { selectedCategory = cat }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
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

        Spacer(modifier = Modifier.height(8.dp))

        // Sort Selector Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredPrompts.size} community prompts",
                color = TextMutedDark,
                fontSize = 11.sp
            )

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CommunitySort.entries.forEach { sort ->
                    val isSelected = selectedSort == sort
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) Color(0x338B5CF6) else DarkSurface)
                            .border(1.dp, if (isSelected) VioletLight else DarkBorder, RoundedCornerShape(6.dp))
                            .clickable { selectedSort = sort }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "${sort.emoji} ${sort.label}",
                            color = if (isSelected) VioletLight else TextMutedDark,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (filteredPrompts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No prompts found matching your criteria", color = TextSecondaryDark, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    TextButton(onClick = {
                        searchQuery = ""
                        selectedCategory = CommunityPromptCategories.ALL
                    }) {
                        Text("Reset Filters", color = CyanAccent, fontSize = 12.sp)
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredPrompts, key = { it.id }) { prompt ->
                    val isExpanded = expandedPromptIds[prompt.id] == true
                    val commentCount = remember(prompt.commentsJson) {
                        CommunityPromptJsonConverter.parseComments(prompt.commentsJson).size
                    }

                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("community_item_${prompt.id}")
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            // Top Row: Category + Author + Date
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color(0x3306B6D4))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = prompt.category,
                                            color = CyanAccent,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    // Author pill
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color(0x228B5CF6))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        if (prompt.isAnonymous) {
                                            Icon(
                                                Icons.Default.VisibilityOff,
                                                contentDescription = null,
                                                tint = VioletLight,
                                                modifier = Modifier.size(10.dp)
                                            )
                                            Spacer(modifier = Modifier.width(3.dp))
                                            Text("Anonymous", color = VioletLight, fontSize = 10.sp)
                                        } else {
                                            Text(prompt.authorName, color = VioletLight, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                                        }
                                    }
                                }

                                Text(
                                    text = dateFormatter.format(Date(prompt.timestamp)),
                                    color = TextMutedDark,
                                    fontSize = 10.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Prompt Title
                            Text(
                                text = prompt.title,
                                color = TextPrimaryDark,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 18.sp
                            )

                            if (prompt.originalInput.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Origin: \"${prompt.originalInput}\"",
                                    color = TextSecondaryDark,
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Prompt Body Preview / Full
                            Text(
                                text = prompt.promptText,
                                color = TextPrimaryDark,
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                                maxLines = if (isExpanded) 100 else 3,
                                overflow = TextOverflow.Ellipsis
                            )

                            if (prompt.promptText.length > 140) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clickable { expandedPromptIds[prompt.id] = !isExpanded }
                                        .padding(vertical = 2.dp)
                                ) {
                                    Text(
                                        text = if (isExpanded) "Show Less" else "Read Full Prompt",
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

                            // Tags row
                            if (prompt.tags.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    prompt.tags.split(",").map { it.trim() }.filter { it.isNotBlank() }.forEach { tag ->
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(DarkSurfaceElevated)
                                                .padding(horizontal = 5.dp, vertical = 2.dp)
                                        ) {
                                            Text(text = "#$tag", color = TextMutedDark, fontSize = 10.sp)
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Interactive Action Footer
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Upvote + Rating + Comments
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Upvote Pill
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (prompt.isUpvoted) Color(0x33F43F5E) else DarkSurfaceElevated)
                                            .border(1.dp, if (prompt.isUpvoted) Color(0xFFF43F5E) else DarkBorder, RoundedCornerShape(8.dp))
                                            .clickable { onToggleUpvote(prompt.id) }
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                            .testTag("community_upvote_${prompt.id}")
                                    ) {
                                        Icon(
                                            Icons.Default.LocalFireDepartment,
                                            contentDescription = null,
                                            tint = if (prompt.isUpvoted) Color(0xFFF43F5E) else TextMutedDark,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(
                                            text = "${prompt.upvotes}",
                                            color = if (prompt.isUpvoted) Color(0xFFF43F5E) else TextSecondaryDark,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    // Rating Pill
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(DarkSurfaceElevated)
                                            .border(1.dp, DarkBorder, RoundedCornerShape(8.dp))
                                            .clickable { onRatePrompt(prompt) }
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                            .testTag("community_rate_${prompt.id}")
                                    ) {
                                        Icon(Icons.Default.Star, contentDescription = null, tint = AmberAccent, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(
                                            text = "${prompt.rating}",
                                            color = AmberAccent,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = " (${prompt.ratingCount})",
                                            color = TextMutedDark,
                                            fontSize = 10.sp
                                        )
                                    }

                                    // Comments Pill
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(DarkSurfaceElevated)
                                            .clickable { onOpenComments(prompt) }
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                            .testTag("community_comments_${prompt.id}")
                                    ) {
                                        Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, tint = TextMutedDark, modifier = Modifier.size(13.dp))
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(text = "$commentCount", color = TextSecondaryDark, fontSize = 11.sp)
                                    }
                                }

                                // Actions: Share, Copy, Use in Studio
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Android Share
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, "✨ ${prompt.title}\n\n${prompt.promptText}")
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Community Prompt"))
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share", tint = TextMutedDark, modifier = Modifier.size(15.dp))
                                    }

                                    // Copy
                                    IconButton(
                                        onClick = { onCopyPrompt(prompt.promptText) },
                                        modifier = Modifier.size(32.dp).testTag("community_copy_${prompt.id}")
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = CyanAccent, modifier = Modifier.size(15.dp))
                                    }

                                    // Use in Studio Button
                                    Button(
                                        onClick = { onUsePromptInStudio(prompt.promptText) },
                                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier
                                            .height(32.dp)
                                            .testTag("community_use_${prompt.id}")
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.Input, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Use", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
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
