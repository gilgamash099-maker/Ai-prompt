package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.PromptEnhancerViewModel
import com.example.ui.PromptEnhancerViewModelFactory
import com.example.ui.components.CustomStyleSubmissionModal
import com.example.ui.components.FillInTheBlanksModal
import com.example.ui.components.GlassToast
import com.example.ui.components.PromptTemplateBottomSheet
import com.example.ui.screens.EnhancerStudioScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.ProvidersConfigScreen
import com.example.ui.screens.TemplateLibraryScreen
import com.example.ui.screens.VideoStudioScreen
import com.example.ui.screens.YouTubeShortsScreen
import com.example.ui.screens.MusicMakerScreen
import com.example.ui.components.SplitScreenComparisonDialog
import com.example.ui.theme.AppTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.VioletLight
import com.example.ui.theme.VioletPrimary
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.PlayArrow

class MainActivity : ComponentActivity() {

    private val viewModel: PromptEnhancerViewModel by viewModels {
        PromptEnhancerViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        handleIncomingIntent(intent)

        setContent {
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            MyApplicationTheme(darkTheme = isDarkTheme) {
                PromptEnhancerApp(
                    viewModel = viewModel,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { viewModel.toggleTheme() }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return

        // 1. Android PROCESS_TEXT action (Context menu in other apps)
        if (intent.action == Intent.ACTION_PROCESS_TEXT) {
            val incomingText = intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString()
            if (!incomingText.isNullOrBlank()) {
                viewModel.onInputTextChanged(incomingText)
                viewModel.setActiveTab(0)
            }
        }

        // 2. Android SEND action (Share sheet)
        if (intent.action == Intent.ACTION_SEND && intent.type == "text/plain") {
            val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
            if (!sharedText.isNullOrBlank()) {
                viewModel.onInputTextChanged(sharedText)
                viewModel.setActiveTab(0)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PromptEnhancerApp(
    viewModel: PromptEnhancerViewModel,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val shortsState by viewModel.shortsState.collectAsStateWithLifecycle()
    val splitScreenState by viewModel.splitScreenState.collectAsStateWithLifecycle()
    val historyList by viewModel.history.collectAsStateWithLifecycle()
    val communityPrompts by viewModel.communityPrompts.collectAsStateWithLifecycle()
    val allVersions by viewModel.allPromptVersions.collectAsStateWithLifecycle()
    val isBatchMode by viewModel.isBatchSelectMode.collectAsStateWithLifecycle()
    val selectedHistoryIds by viewModel.selectedHistoryIds.collectAsStateWithLifecycle()
    val providerConfigs by viewModel.providerConfigs.collectAsStateWithLifecycle()
    val fillInTheBlanksState by viewModel.fillInTheBlanksState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val colors = AppTheme.colors

    val hasGeminiKey = providerConfigs.find { it.providerId == "gemini" }?.apiKey?.isNotBlank() == true ||
        (com.example.BuildConfig.GEMINI_API_KEY.isNotBlank() && com.example.BuildConfig.GEMINI_API_KEY != "MY_GEMINI_API_KEY")

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    val currentTitle = when (uiState.activeTab) {
                        1 -> "YouTube Shorts"
                        4 -> "AI Providers & Keys"
                        5 -> "Prompt History"
                        6 -> "Templates Library"
                        else -> "Prompt Studio"
                    }
                    Text(
                        text = currentTitle,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                },
                navigationIcon = {
                    if (uiState.activeTab != 0) {
                        IconButton(
                            onClick = { viewModel.setActiveTab(0) },
                            modifier = Modifier.testTag("top_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Studio",
                                tint = colors.textPrimary
                            )
                        }
                    } else {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Logo",
                            tint = CyanAccent,
                            modifier = Modifier
                                .padding(start = 14.dp)
                                .testTag("app_logo_icon")
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.setActiveTab(if (uiState.activeTab == 4) 0 else 4) },
                        modifier = Modifier.testTag("top_providers_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Key,
                            contentDescription = "AI Providers & API Keys",
                            tint = if (uiState.activeTab == 4) CyanAccent else if (hasGeminiKey) CyanAccent else colors.textMuted
                        )
                    }
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle Theme",
                            tint = VioletLight
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = colors.bg
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = colors.surface,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .testTag("bottom_navigation_bar")
            ) {
                NavigationBarItem(
                    selected = uiState.activeTab == 0,
                    onClick = { viewModel.setActiveTab(0) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.activeTab == 0) Icons.Filled.AutoAwesome else Icons.Outlined.AutoAwesome,
                            contentDescription = "Studio"
                        )
                    },
                    label = { Text("Studio", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = VioletLight,
                        indicatorColor = VioletPrimary,
                        unselectedIconColor = colors.textMuted,
                        unselectedTextColor = colors.textMuted
                    ),
                    modifier = Modifier.testTag("tab_studio")
                )

                NavigationBarItem(
                    selected = uiState.activeTab == 6,
                    onClick = { viewModel.setActiveTab(6) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.activeTab == 6) Icons.Filled.Description else Icons.Outlined.Description,
                            contentDescription = "Templates"
                        )
                    },
                    label = { Text("Templates", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = CyanAccent,
                        indicatorColor = CyanAccent,
                        unselectedIconColor = colors.textMuted,
                        unselectedTextColor = colors.textMuted
                    ),
                    modifier = Modifier.testTag("tab_templates")
                )

                NavigationBarItem(
                    selected = uiState.activeTab == 1,
                    onClick = { viewModel.setActiveTab(1) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.activeTab == 1) Icons.Filled.PlayArrow else Icons.Outlined.PlayArrow,
                            contentDescription = "Shorts"
                        )
                    },
                    label = { Text("Shorts", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color(0xFFFF0033),
                        indicatorColor = Color(0xFFFF0033),
                        unselectedIconColor = colors.textMuted,
                        unselectedTextColor = colors.textMuted
                    ),
                    modifier = Modifier.testTag("tab_shorts")
                )

                NavigationBarItem(
                    selected = uiState.activeTab == 5,
                    onClick = { viewModel.setActiveTab(5) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.activeTab == 5) Icons.Filled.History else Icons.Outlined.History,
                            contentDescription = "History"
                        )
                    },
                    label = { Text("History", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = VioletLight,
                        indicatorColor = VioletPrimary,
                        unselectedIconColor = colors.textMuted,
                        unselectedTextColor = colors.textMuted
                    ),
                    modifier = Modifier.testTag("tab_history")
                )
            }
        },
        containerColor = colors.bg
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState.activeTab) {
                0 -> EnhancerStudioScreen(
                    state = uiState,
                    viewModel = viewModel,
                    onNavigateToProviders = { viewModel.setActiveTab(4) }
                )
                1 -> YouTubeShortsScreen(
                    state = shortsState,
                    viewModel = viewModel
                )
                4 -> ProvidersConfigScreen(
                    currentProvider = uiState.selectedProvider,
                    providerConfigs = providerConfigs,
                    onSelectProvider = { viewModel.onProviderSelected(it) },
                    onSaveKey = { prov, key -> viewModel.saveProviderKey(prov, key) },
                    onSelectModel = { viewModel.onModelSelected(it) },
                    activeModelId = uiState.selectedModelId
                )
                5 -> HistoryScreen(
                    history = historyList,
                    communityPrompts = communityPrompts,
                    allVersions = allVersions,
                    isBatchMode = isBatchMode,
                    selectedHistoryIds = selectedHistoryIds,
                    onLoadItem = { viewModel.loadHistoryItem(it) },
                    onCopyItem = { viewModel.copyToClipboard(context, it) },
                    onToggleFavorite = { viewModel.toggleHistoryFavorite(it) },
                    onDeleteItem = { viewModel.deleteHistoryItem(it) },
                    onClearAll = { viewModel.clearAllHistory() },
                    onCompareItem = { viewModel.loadComparisonFromHistory(it) },
                    onReapplyItem = { viewModel.reapplyHistoryItem(it) },
                    onUpdateMetadata = { id, name, cat, tags -> viewModel.updatePromptMetadata(id, name, cat, tags) },
                    onToggleBatchMode = { viewModel.toggleBatchMode() },
                    onToggleSelection = { viewModel.toggleHistorySelection(it) },
                    onSelectAll = { viewModel.selectAllHistory(it) },
                    onClearSelection = { viewModel.clearHistorySelection() },
                    onDeleteSelected = { viewModel.deleteSelectedHistory() },
                    onExportSelected = { format -> viewModel.exportSelectedHistory(context, format, historyList) },
                    onSaveVersion = { name, notes -> viewModel.saveCurrentVersion(name, notes) },
                    onRevertVersion = { viewModel.revertToVersion(it) },
                    onShareToCommunity = { title, cat, tags, author, isAnon, promptText, originalInput ->
                        viewModel.shareToCommunity(title, promptText, originalInput, cat, tags, author, isAnon)
                    },
                    onRateCommunity = { id, star -> viewModel.rateCommunityPrompt(id, star) },
                    onToggleCommunityUpvote = { viewModel.toggleCommunityUpvote(it) },
                    onAddCommunityComment = { id, author, comment -> viewModel.addCommunityComment(id, author, comment) },
                    onUseCommunityPrompt = { text ->
                        viewModel.onInputTextChanged(text)
                        viewModel.setActiveTab(0)
                    }
                )
                6 -> TemplateLibraryScreen(
                    viewModel = viewModel
                )
            }

            // Split-Screen Dual Configuration Comparison Dialog
            if (splitScreenState.isOpen) {
                SplitScreenComparisonDialog(
                    state = splitScreenState,
                    onDismiss = { viewModel.closeSplitScreen() },
                    onPromptChanged = { viewModel.updateSplitScreenPrompt(it) },
                    onUpdateConfigA = { viewModel.updateSplitConfigA(it) },
                    onUpdateConfigB = { viewModel.updateSplitConfigB(it) },
                    onRunComparison = { viewModel.runSplitScreenComparison() },
                    onApplyToStudio = { viewModel.applySplitOutcomeToStudio(it) }
                )
            }

            // Predefined Prompt Templates Bottom Sheet Drawer (Coding, Creative Writing, Research)
            if (uiState.isTemplatesDrawerOpen) {
                PromptTemplateBottomSheet(
                    onDismissRequest = { viewModel.closeTemplatesDrawer() },
                    onSelectTemplate = { template ->
                        viewModel.loadTemplateIntoStudio(template)
                    },
                    onFillInTheBlanks = { template ->
                        viewModel.openFillInTheBlanks(template.category, template)
                    }
                )
            }

            // Fill-in-the-Blanks Random Category Modal
            FillInTheBlanksModal(
                state = fillInTheBlanksState,
                viewModel = viewModel,
                onDismiss = { viewModel.closeFillInTheBlanks() }
            )

            // Custom Style Submissions & Community Curation Modal
            if (uiState.showStyleSubmissionSheet) {
                CustomStyleSubmissionModal(
                    viewModel = viewModel,
                    initialTab = uiState.submissionSheetInitialTab,
                    onDismiss = { viewModel.closeStyleSubmissionDialog() }
                )
            }

            // Glass Toast notification at the top
            GlassToast(
                toast = uiState.toast,
                onDismiss = { viewModel.dismissToast() },
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}
