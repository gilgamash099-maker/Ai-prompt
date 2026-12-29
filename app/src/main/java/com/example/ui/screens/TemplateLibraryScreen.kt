package com.example.ui.screens

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Casino
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.EnhanceStyle
import com.example.data.model.TemplateVariable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCatalog
import com.example.data.model.TemplateCategory
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.themeBg
import com.example.ui.theme.themeBorder
import com.example.ui.theme.themeSurface
import com.example.ui.theme.themeSurfaceElevated
import com.example.ui.theme.themeSurfaceHighlight
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.EnhanceGradient
import com.example.ui.theme.FuchsiaAccent
import com.example.ui.theme.themeTextMuted
import com.example.ui.theme.themeTextPrimary
import com.example.ui.theme.themeTextSecondary
import com.example.ui.theme.VioletDark
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplateLibraryScreen(
    viewModel: PromptEnhancerViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<TemplateCategory?>(null) }
    var selectedStructureTag by remember { mutableStateOf<String?>(null) }
    var filterOnlyUserDefined by remember { mutableStateOf(false) }
    var activeModalTemplate by remember { mutableStateOf<PromptTemplate?>(null) }
    var showCreateTemplateSheet by remember { mutableStateOf(false) }

    val roomTemplates by viewModel.roomTemplates.collectAsStateWithLifecycle()
    val userDefinedTemplates by viewModel.userDefinedTemplates.collectAsStateWithLifecycle()

    val filteredTemplates = remember(roomTemplates, searchQuery, selectedCategory, selectedStructureTag, filterOnlyUserDefined) {
        val baseList = when {
            filterOnlyUserDefined -> roomTemplates.filter { it.isUserDefined }
            selectedStructureTag != null -> {
                when (selectedStructureTag) {
                    "copywriting" -> roomTemplates.filter {
                        it.tags.any { t -> t.contains("Copywriting", ignoreCase = true) || t.contains("Hooks", ignoreCase = true) || t.contains("Sales", ignoreCase = true) || t.contains("Email", ignoreCase = true) } ||
                        it.title.contains("Copywriting", ignoreCase = true) ||
                        it.title.contains("Sales", ignoreCase = true)
                    }
                    "coding" -> roomTemplates.filter { it.category == TemplateCategory.CODING }
                    "seo" -> roomTemplates.filter {
                        it.tags.any { t -> t.contains("SEO", ignoreCase = true) } ||
                        it.title.contains("SEO", ignoreCase = true) ||
                        it.shortDescription.contains("SEO", ignoreCase = true)
                    }
                    else -> roomTemplates
                }
            }
            selectedCategory != null -> roomTemplates.filter { it.category == selectedCategory }
            else -> roomTemplates
        }

        if (searchQuery.isBlank()) {
            baseList
        } else {
            val q = searchQuery.trim().lowercase()
            baseList.filter { template ->
                template.title.lowercase().contains(q) ||
                template.shortDescription.lowercase().contains(q) ||
                template.rolePersona.lowercase().contains(q) ||
                template.tags.any { it.lowercase().contains(q) } ||
                template.category.title.lowercase().contains(q)
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(themeBg)
            .testTag("template_library_screen")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            // Header
            item {
                TemplateHeaderSection(
                    allCount = roomTemplates.size,
                    userCount = userDefinedTemplates.size,
                    onCreateNewClick = { showCreateTemplateSheet = true }
                )
            }

            // Search and Categories
            item {
                TemplateFilterControls(
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
                    selectedCategory = selectedCategory,
                    onCategorySelect = {
                        selectedCategory = it
                        selectedStructureTag = null
                        filterOnlyUserDefined = false
                    },
                    selectedStructureTag = selectedStructureTag,
                    onStructureTagSelect = {
                        selectedStructureTag = it
                        selectedCategory = null
                        filterOnlyUserDefined = false
                    },
                    filterOnlyUserDefined = filterOnlyUserDefined,
                    onToggleUserDefined = {
                        filterOnlyUserDefined = !filterOnlyUserDefined
                        if (filterOnlyUserDefined) {
                            selectedCategory = null
                            selectedStructureTag = null
                        }
                    },
                    allTemplates = roomTemplates,
                    userDefinedCount = userDefinedTemplates.size,
                    onOpenFillInTheBlanks = { viewModel.openFillInTheBlanks() }
                )
            }

            // Template Cards
            if (filteredTemplates.isEmpty()) {
                item {
                    EmptyTemplatesView(
                        onResetFilters = {
                            searchQuery = ""
                            selectedCategory = null
                            selectedStructureTag = null
                            filterOnlyUserDefined = false
                        }
                    )
                }
            } else {
                items(filteredTemplates, key = { it.id }) { template ->
                    TemplateItemCard(
                        template = template,
                        onUseInStudio = {
                            viewModel.loadTemplateIntoStudio(template)
                        },
                        onCustomize = {
                            activeModalTemplate = template
                        },
                        onCopy = {
                            viewModel.copyToClipboard(context, template.render(emptyMap()))
                        },
                        onDelete = if (template.isUserDefined) {
                            { viewModel.deleteTemplate(template.id) }
                        } else null
                    )
                }
            }
        }

        // Customizer & Variable Filler BottomSheet
        activeModalTemplate?.let { template ->
            TemplateCustomizerSheet(
                template = template,
                onDismiss = { activeModalTemplate = null },
                onLoadIntoStudio = { values ->
                    viewModel.loadTemplateIntoStudio(template, values)
                    activeModalTemplate = null
                },
                onCopy = { values ->
                    viewModel.copyToClipboard(context, template.render(values))
                }
            )
        }

        // Create Custom User-Defined Template Sheet
        if (showCreateTemplateSheet) {
            CreateCustomTemplateSheet(
                onDismiss = { showCreateTemplateSheet = false },
                onSaveTemplate = { title, category, role, desc, body, style, tags ->
                    viewModel.saveUserDefinedTemplate(
                        title = title,
                        category = category,
                        shortDescription = desc,
                        rolePersona = role,
                        templateBody = body,
                        recommendedStyle = style,
                        tags = tags
                    )
                    showCreateTemplateSheet = false
                }
            )
        }
    }
}

@Composable
private fun TemplateHeaderSection(
    allCount: Int,
    userCount: Int,
    onCreateNewClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Prompt Templates (500)",
                    color = themeTextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Room database of 500 pre-configured templates across 10 categories",
                    color = themeTextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Room count badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(VioletPrimary.copy(alpha = 0.2f))
                        .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "$allCount in DB",
                        color = CyanAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Add Custom Template Button
                Button(
                    onClick = onCreateNewClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyanAccent.copy(alpha = 0.25f),
                        contentColor = CyanAccent
                    ),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.6f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("btn_create_custom_template")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "+ New",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun TemplateFilterControls(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedCategory: TemplateCategory?,
    onCategorySelect: (TemplateCategory?) -> Unit,
    selectedStructureTag: String?,
    onStructureTagSelect: (String?) -> Unit,
    filterOnlyUserDefined: Boolean,
    onToggleUserDefined: () -> Unit,
    allTemplates: List<PromptTemplate>,
    userDefinedCount: Int,
    onOpenFillInTheBlanks: () -> Unit
) {
    var categoryDropdownExpanded by remember { mutableStateOf(false) }

    val copywritingCount = remember(allTemplates) {
        allTemplates.count {
            it.tags.any { t -> t.contains("Copywriting", ignoreCase = true) || t.contains("Hooks", ignoreCase = true) || t.contains("Sales", ignoreCase = true) || t.contains("Email", ignoreCase = true) } ||
            it.title.contains("Copywriting", ignoreCase = true) ||
            it.title.contains("Sales", ignoreCase = true)
        }
    }
    val codingCount = remember(allTemplates) {
        allTemplates.count { it.category == TemplateCategory.CODING }
    }
    val seoCount = remember(allTemplates) {
        allTemplates.count {
            it.tags.any { t -> t.contains("SEO", ignoreCase = true) } ||
            it.title.contains("SEO", ignoreCase = true) ||
            it.shortDescription.contains("SEO", ignoreCase = true)
        }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = {
                Text(
                    text = "Search coding, research, writing, system design...",
                    color = themeTextMuted,
                    fontSize = 13.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = VioletLight,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear search",
                            tint = themeTextMuted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = themeSurfaceElevated,
                unfocusedContainerColor = themeSurface,
                focusedBorderColor = VioletPrimary,
                unfocusedBorderColor = themeBorder,
                focusedTextColor = themeTextPrimary,
                unfocusedTextColor = themeTextPrimary,
                cursorColor = CyanAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .testTag("template_search_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Category Dropdown + Fill in the Blanks Quick Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(themeSurfaceElevated)
                        .border(1.dp, themeBorder, RoundedCornerShape(10.dp))
                        .clickable { categoryDropdownExpanded = true }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("dropdown_categories_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (selectedCategory == null) "Categories Menu (All 10)" else "${selectedCategory.emoji} ${selectedCategory.title.take(14)}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (selectedCategory == null) themeTextSecondary else VioletLight
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Categories Dropdown",
                        tint = themeTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                DropdownMenu(
                    expanded = categoryDropdownExpanded,
                    onDismissRequest = { categoryDropdownExpanded = false },
                    modifier = Modifier
                        .background(themeSurfaceElevated)
                        .heightIn(max = 350.dp)
                ) {
                    DropdownMenuItem(
                        text = { Text("✨ All Categories (500)", color = themeTextPrimary, fontSize = 12.sp) },
                        onClick = {
                            onCategorySelect(null)
                            categoryDropdownExpanded = false
                        }
                    )
                    TemplateCategory.entries.forEach { cat ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${cat.emoji} ${cat.title} (50)",
                                    color = if (selectedCategory == cat) VioletLight else themeTextPrimary,
                                    fontWeight = if (selectedCategory == cat) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 12.sp
                                )
                            },
                            onClick = {
                                onCategorySelect(cat)
                                categoryDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            // Fill-in-the-Blanks Button
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(VioletPrimary.copy(alpha = 0.2f))
                    .border(1.dp, VioletLight.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                    .clickable { onOpenFillInTheBlanks() }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
                    .testTag("template_fill_in_blanks_button"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Casino,
                    contentDescription = "Fill in the Blanks",
                    tint = VioletLight,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "🎲 Random Blanks",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = VioletLight
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Horizontally scrollable category & structure pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // All Pill
            CategoryFilterPill(
                title = "All",
                emoji = "✨",
                count = allTemplates.size,
                isSelected = selectedCategory == null && selectedStructureTag == null && !filterOnlyUserDefined,
                onClick = {
                    onCategorySelect(null)
                    onStructureTagSelect(null)
                },
                testTag = "filter_all"
            )

            // Copywriting Structure Pill
            CategoryFilterPill(
                title = "Copywriting",
                emoji = "✍️",
                count = copywritingCount,
                isSelected = selectedStructureTag == "copywriting",
                onClick = { onStructureTagSelect(if (selectedStructureTag == "copywriting") null else "copywriting") },
                testTag = "filter_copywriting"
            )

            // Coding Structure Pill
            CategoryFilterPill(
                title = "Coding",
                emoji = "💻",
                count = codingCount,
                isSelected = selectedStructureTag == "coding",
                onClick = { onStructureTagSelect(if (selectedStructureTag == "coding") null else "coding") },
                testTag = "filter_coding"
            )

            // SEO Structure Pill
            CategoryFilterPill(
                title = "SEO",
                emoji = "🔍",
                count = seoCount,
                isSelected = selectedStructureTag == "seo",
                onClick = { onStructureTagSelect(if (selectedStructureTag == "seo") null else "seo") },
                testTag = "filter_seo"
            )

            // Custom (Room DB) Pill
            CategoryFilterPill(
                title = "My Custom",
                emoji = "💾",
                count = userDefinedCount,
                isSelected = filterOnlyUserDefined,
                onClick = onToggleUserDefined,
                testTag = "filter_user_defined"
            )

            TemplateCategory.entries.forEach { cat ->
                val count = remember(allTemplates, cat) {
                    allTemplates.count { it.category == cat }
                }
                CategoryFilterPill(
                    title = cat.title,
                    emoji = cat.emoji,
                    count = count,
                    isSelected = selectedCategory == cat && selectedStructureTag == null && !filterOnlyUserDefined,
                    onClick = {
                        onCategorySelect(if (selectedCategory == cat) null else cat)
                        onStructureTagSelect(null)
                    },
                    testTag = "filter_${cat.id}"
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
    }
}

@Composable
private fun CategoryFilterPill(
    title: String,
    emoji: String,
    count: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) VioletPrimary else themeSurfaceElevated,
        label = "pill_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) CyanAccent else themeBorder,
        label = "pill_border"
    )
    val textColor = if (isSelected) Color.White else themeTextSecondary

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 7.dp)
            .testTag(testTag)
    ) {
        Text(text = emoji, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
        Spacer(modifier = Modifier.width(6.dp))
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(if (isSelected) Color.Black.copy(alpha = 0.25f) else themeBorder)
                .padding(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text(
                text = count.toString(),
                color = if (isSelected) Color.White else themeTextMuted,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TemplateItemCard(
    template: PromptTemplate,
    onUseInStudio: () -> Unit,
    onCustomize: () -> Unit,
    onCopy: () -> Unit,
    onDelete: (() -> Unit)? = null
) {
    val categoryColor = when (template.category) {
        TemplateCategory.GENERAL -> CyanAccent
        TemplateCategory.CODING -> CyanAccent
        TemplateCategory.CREATIVE_WRITING -> FuchsiaAccent
        TemplateCategory.ACADEMIC_RESEARCH -> AmberAccent
        TemplateCategory.BUSINESS_STRATEGY -> EmeraldSuccess
        TemplateCategory.META_PROMPTING -> VioletLight
        TemplateCategory.MARKETING_GROWTH -> FuchsiaAccent
        TemplateCategory.DATA_SCIENCE -> CyanAccent
        TemplateCategory.EDUCATION_TUTORING -> AmberAccent
        TemplateCategory.PRODUCTIVITY_LEGAL -> EmeraldSuccess
        TemplateCategory.GAME_DESIGN_RPG -> VioletLight
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = themeSurface),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 7.dp)
            .border(1.dp, themeBorder, RoundedCornerShape(18.dp))
            .testTag("template_card_${template.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top badges row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Category Chip & User Defined Badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(categoryColor.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(text = template.category.emoji, fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = template.category.title,
                            color = categoryColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (template.isUserDefined) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(AmberAccent.copy(alpha = 0.2f))
                                .border(1.dp, AmberAccent.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 6.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "💾 Room DB",
                                color = AmberAccent,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Recommended Style Chip
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(themeSurfaceElevated)
                        .border(1.dp, themeBorder, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = VioletLight,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = template.recommendedStyle.displayName,
                        color = themeTextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Title
            Text(
                text = template.title,
                color = themeTextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 22.sp
            )

            // Role persona
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Text(
                    text = "Role: ",
                    color = themeTextMuted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = template.rolePersona,
                    color = VioletLight,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Description
            Text(
                text = template.shortDescription,
                color = themeTextSecondary,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Structure Steps Preview
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(themeSurfaceElevated.copy(alpha = 0.6f))
                    .padding(10.dp)
            ) {
                Text(
                    text = "Prompt Structure:",
                    color = themeTextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                template.structureSteps.take(3).forEachIndexed { index, step ->
                    Text(
                        text = "• $step",
                        color = themeTextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                }
                if (template.structureSteps.size > 3) {
                    Text(
                        text = "+ ${template.structureSteps.size - 3} more structural phases...",
                        color = CyanAccent,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Tags flow
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                template.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(themeSurfaceElevated)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "#$tag",
                            color = themeTextMuted,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Action Buttons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Inspect & Customize
                OutlinedButton(
                    onClick = onCustomize,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = themeTextPrimary),
                    border = BorderStroke(1.dp, EnhanceGradient),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = null,
                        tint = CyanAccent,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Fill & Preview",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Start Refinement in Studio
                Button(
                    onClick = onUseInStudio,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(EnhanceGradient)
                        .testTag("btn_start_refinement_${template.id}")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Start Refinement",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Start Refinement",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Quick Copy
                IconButton(
                    onClick = onCopy,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(themeSurfaceElevated)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "Copy Template",
                        tint = themeTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                // Delete Custom Template from Room DB
                if (onDelete != null) {
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFEF5350).copy(alpha = 0.15f))
                            .testTag("delete_template_${template.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete Template",
                            tint = Color(0xFFEF5350),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TemplateCustomizerSheet(
    template: PromptTemplate,
    onDismiss: () -> Unit,
    onLoadIntoStudio: (Map<String, String>) -> Unit,
    onCopy: (Map<String, String>) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val variableValues = remember(template) {
        mutableStateMapOf<String, String>().apply {
            template.variables.forEach { variable ->
                this[variable.key] = variable.defaultValue
            }
        }
    }

    var previewMode by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = themeSurface,
        dragHandle = null,
        modifier = Modifier.imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            // Sheet Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = template.title,
                        color = themeTextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "${template.category.title} • Role: ${template.rolePersona}",
                        color = VioletLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(themeSurfaceElevated)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = themeTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Toggle Tabs between "Fill Parameters" and "Full Preview"
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(themeSurfaceElevated)
                    .padding(3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (!previewMode) VioletPrimary else Color.Transparent)
                        .clickable { previewMode = false }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Customize Variables (${template.variables.size})",
                        color = if (!previewMode) Color.White else themeTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (previewMode) VioletPrimary else Color.Transparent)
                        .clickable { previewMode = true }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Resolved Prompt Preview",
                        color = if (previewMode) Color.White else themeTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (!previewMode) {
                // Structural Overview
                Text(
                    text = "Prompt Architecture Steps",
                    color = themeTextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(themeSurfaceElevated)
                        .padding(12.dp)
                ) {
                    template.structureSteps.forEachIndexed { i, step ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(vertical = 3.dp)
                        ) {
                            Text(
                                text = "${i + 1}.",
                                color = CyanAccent,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = step,
                                color = themeTextSecondary,
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Variables Input Fields
                Text(
                    text = "Fill In Template Variables",
                    color = themeTextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Adjust these parameters or leave default values to tailor the prompt:",
                    color = themeTextMuted,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(10.dp))

                template.variables.forEach { variable ->
                    val currentValue = variableValues[variable.key] ?: variable.defaultValue
                    Column(modifier = Modifier.padding(bottom = 12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = variable.label,
                                color = themeTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "[${variable.key}]",
                                color = CyanAccent,
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = currentValue,
                            onValueChange = { variableValues[variable.key] = it },
                            placeholder = {
                                Text(
                                    text = variable.placeholderHint.ifBlank { variable.defaultValue },
                                    color = themeTextMuted,
                                    fontSize = 12.sp
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = themeSurfaceHighlight,
                                unfocusedContainerColor = themeSurfaceElevated,
                                focusedBorderColor = VioletLight,
                                unfocusedBorderColor = themeBorder,
                                focusedTextColor = themeTextPrimary,
                                unfocusedTextColor = themeTextPrimary
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // Reset Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = "Reset Defaults",
                        color = VioletLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clickable {
                                template.variables.forEach { variable ->
                                    variableValues[variable.key] = variable.defaultValue
                                }
                            }
                            .padding(vertical = 4.dp)
                    )
                }
            } else {
                // Resolved Prompt Preview box
                val renderedPrompt = remember(variableValues.toMap()) {
                    template.render(variableValues.toMap())
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 220.dp, max = 380.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(themeSurfaceElevated)
                        .border(1.dp, themeBorder, RoundedCornerShape(14.dp))
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp)
                ) {
                    Text(
                        text = renderedPrompt,
                        color = themeTextPrimary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { onCopy(variableValues.toMap()) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = themeTextPrimary),
                    border = BorderStroke(1.dp, EnhanceGradient),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = null,
                        tint = CyanAccent,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Copy Prompt", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { onLoadIntoStudio(variableValues.toMap()) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(EnhanceGradient)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Send to Studio",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyTemplatesView(onResetFilters: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 60.dp, start = 30.dp, end = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(themeSurfaceElevated),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = VioletLight,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "No matching templates found",
            color = themeTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Try clearing your search query or selecting a different category.",
            color = themeTextSecondary,
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onResetFilters,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary)
        ) {
            Text("Show All Templates", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun CreateCustomTemplateSheet(
    onDismiss: () -> Unit,
    onSaveTemplate: (
        title: String,
        category: TemplateCategory,
        rolePersona: String,
        shortDescription: String,
        templateBody: String,
        recommendedStyle: EnhanceStyle,
        tags: List<String>
    ) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var title by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(TemplateCategory.CODING) }
    var rolePersona by remember { mutableStateOf("") }
    var shortDescription by remember { mutableStateOf("") }
    var templateBody by remember { mutableStateOf("") }
    var selectedStyle by remember { mutableStateOf(EnhanceStyle.CODING) }
    var tagsInput by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = themeSurface,
        scrimColor = Color.Black.copy(alpha = 0.7f),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.imePadding().testTag("sheet_create_custom_template")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "New Room DB Template",
                        color = themeTextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Persisted locally in Android Room database",
                        color = themeTextSecondary,
                        fontSize = 12.sp
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = themeTextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Title
            Text("Template Title", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("e.g., Microservices Migration Planner", color = themeTextMuted, fontSize = 13.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = themeSurfaceElevated,
                    unfocusedContainerColor = themeSurfaceElevated,
                    focusedBorderColor = VioletPrimary,
                    unfocusedBorderColor = themeBorder,
                    focusedTextColor = themeTextPrimary,
                    unfocusedTextColor = themeTextPrimary
                ),
                modifier = Modifier.fillMaxWidth().testTag("input_template_title")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Category Selector
            Text("Category (Use-Case)", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                TemplateCategory.entries.forEach { cat ->
                    val isSelected = selectedCategory == cat
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) VioletPrimary else themeSurfaceElevated)
                            .border(1.dp, if (isSelected) CyanAccent else themeBorder, RoundedCornerShape(14.dp))
                            .clickable { selectedCategory = cat }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("create_cat_${cat.id}")
                    ) {
                        Text(
                            text = "${cat.emoji} ${cat.title}",
                            color = if (isSelected) Color.White else themeTextSecondary,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Role Persona
            Text("Role Persona", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = rolePersona,
                onValueChange = { rolePersona = it },
                placeholder = { Text("e.g., Principal Distributed Systems Architect", color = themeTextMuted, fontSize = 13.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = themeSurfaceElevated,
                    unfocusedContainerColor = themeSurfaceElevated,
                    focusedBorderColor = VioletPrimary,
                    unfocusedBorderColor = themeBorder,
                    focusedTextColor = themeTextPrimary,
                    unfocusedTextColor = themeTextPrimary
                ),
                modifier = Modifier.fillMaxWidth().testTag("input_template_role")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Short Description
            Text("Short Description", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = shortDescription,
                onValueChange = { shortDescription = it },
                placeholder = { Text("Briefly explain what this prompt template accomplishes...", color = themeTextMuted, fontSize = 13.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = themeSurfaceElevated,
                    unfocusedContainerColor = themeSurfaceElevated,
                    focusedBorderColor = VioletPrimary,
                    unfocusedBorderColor = themeBorder,
                    focusedTextColor = themeTextPrimary,
                    unfocusedTextColor = themeTextPrimary
                ),
                modifier = Modifier.fillMaxWidth().testTag("input_template_desc")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Template Body
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Prompt Template Body", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text("Use [VarName] for placeholders", color = CyanAccent, fontSize = 10.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = templateBody,
                onValueChange = { templateBody = it },
                placeholder = {
                    Text(
                        text = "You are an expert [Role]. Help me design [System] considering [Constraints]. Provide step-by-step guidance...",
                        color = themeTextMuted,
                        fontSize = 12.sp
                    )
                },
                minLines = 4,
                maxLines = 8,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = themeSurfaceElevated,
                    unfocusedContainerColor = themeSurfaceElevated,
                    focusedBorderColor = VioletPrimary,
                    unfocusedBorderColor = themeBorder,
                    focusedTextColor = themeTextPrimary,
                    unfocusedTextColor = themeTextPrimary
                ),
                modifier = Modifier.fillMaxWidth().testTag("input_template_body")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Tags input
            Text("Tags (comma separated)", color = themeTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = tagsInput,
                onValueChange = { tagsInput = it },
                placeholder = { Text("e.g., kotlin, architecture, room, database", color = themeTextMuted, fontSize = 13.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = themeSurfaceElevated,
                    unfocusedContainerColor = themeSurfaceElevated,
                    focusedBorderColor = VioletPrimary,
                    unfocusedBorderColor = themeBorder,
                    focusedTextColor = themeTextPrimary,
                    unfocusedTextColor = themeTextPrimary
                ),
                modifier = Modifier.fillMaxWidth().testTag("input_template_tags")
            )

            Spacer(modifier = Modifier.height(20.dp))

            val isFormValid = title.isNotBlank() && templateBody.isNotBlank()
            // Save Button
            Button(
                onClick = {
                    if (isFormValid) {
                        val parsedTags = tagsInput.split(",").map { it.trim() }.filter { it.isNotBlank() }
                        onSaveTemplate(
                            title.trim(),
                            selectedCategory,
                            rolePersona.ifBlank { "Domain Expert" }.trim(),
                            shortDescription.ifBlank { title }.trim(),
                            templateBody.trim(),
                            selectedStyle,
                            if (parsedTags.isEmpty()) listOf("custom", selectedCategory.id) else parsedTags
                        )
                    }
                },
                enabled = isFormValid,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .then(
                        if (isFormValid) Modifier.background(EnhanceGradient)
                        else Modifier.background(themeSurfaceHighlight)
                    )
                    .testTag("btn_save_template_room")
            ) {
                Text(
                    text = "Save to Room Database",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

