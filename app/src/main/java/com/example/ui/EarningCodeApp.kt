package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.components.AmbientBackground
import com.example.ui.components.BrandTopBar
import com.example.ui.components.UrgencyBannerStrip
import com.example.ui.components.shareApp
import com.example.ui.screens.BenefitsScreen
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.TextMuted
import com.example.viewmodel.EarningCodeViewModel

private fun tabIcons(tab: AppTab): Pair<ImageVector, ImageVector> = when (tab) {
    AppTab.HOME -> Icons.Filled.Home to Icons.Outlined.Home
    AppTab.CALCULATOR -> Icons.Filled.Calculate to Icons.Outlined.Calculate
    AppTab.QUIZ -> Icons.Filled.AutoAwesome to Icons.Outlined.AutoAwesome
    AppTab.BENEFITS -> Icons.Filled.CardGiftcard to Icons.Outlined.CardGiftcard
}

@Composable
fun EarningCodeApp(
    viewModel: EarningCodeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Return to Home tab on Back press when viewing secondary tabs
    BackHandler(
        enabled = uiState.activeTab != AppTab.HOME &&
            !(uiState.activeTab == AppTab.QUIZ && (uiState.quizStep == 2 || uiState.quizStep == 3))
    ) {
        viewModel.selectTab(AppTab.HOME)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = ObsidianBg,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Column(
                    modifier = Modifier
                        .background(ObsidianBg)
                        .statusBarsPadding()
                ) {
                    UrgencyBannerStrip(
                        countdownText = uiState.countdownFormatted,
                        onBookClick = { viewModel.selectTab(AppTab.QUIZ) }
                    )
                    BrandTopBar(
                        onLogoClick = { viewModel.selectTab(AppTab.HOME) },
                        onBookSeatClick = { viewModel.selectTab(AppTab.QUIZ) },
                        onShareClick = { shareApp(context) }
                    )
                    HorizontalDivider(color = GlassBorder)
                }
            },
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        HorizontalDivider(color = GlassBorder)
                        NavigationBar(
                            containerColor = ObsidianDeep,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = uiState.activeTab == tab
                                val (filled, outlined) = tabIcons(tab)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) filled else outlined,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = EmeraldBright,
                                        selectedTextColor = EmeraldBright,
                                        indicatorColor = EmeraldContainer,
                                        unselectedIconColor = TextMuted,
                                        unselectedTextColor = TextMuted
                                    ),
                                    modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            AmbientBackground(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    if (useNavRail) {
                        NavigationRail(
                            containerColor = ObsidianDeep,
                            modifier = Modifier.fillMaxHeight(),
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = uiState.activeTab == tab
                                val (filled, outlined) = tabIcons(tab)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) filled else outlined,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = EmeraldBright,
                                        selectedTextColor = EmeraldBright,
                                        indicatorColor = EmeraldContainer,
                                        unselectedIconColor = TextMuted,
                                        unselectedTextColor = TextMuted
                                    ),
                                    modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                                )
                            }
                        }
                        VerticalDivider(color = GlassBorder)
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(Color.Transparent)
                    ) {
                        AnimatedContent(
                            targetState = uiState.activeTab,
                            transitionSpec = {
                                fadeIn(tween(220)) togetherWith fadeOut(tween(150))
                            },
                            label = "active_tab_content"
                        ) { tab ->
                            when (tab) {
                                AppTab.HOME -> HomeScreen(
                                    uiState = uiState,
                                    onNavigateTab = viewModel::selectTab
                                )
                                AppTab.CALCULATOR -> CalculatorScreen(
                                    uiState = uiState,
                                    onHoursChange = viewModel::updateDailyHours,
                                    onSkillSelect = viewModel::selectSkillLevel,
                                    onGetRoadmapClick = viewModel::navigateToQuizWithEstimatedGoal
                                )
                                AppTab.QUIZ -> QuizScreen(
                                    uiState = uiState,
                                    onSelectStatus = viewModel::selectQuizStatus,
                                    onSelectGoal = viewModel::selectIncomeGoal,
                                    onBackStep = viewModel::goToPreviousQuizStep,
                                    onNameChange = viewModel::updateLeadName,
                                    onPhoneChange = viewModel::updateLeadPhone,
                                    onEmailChange = viewModel::updateLeadEmail,
                                    onStateChange = viewModel::updateLeadState,
                                    onSubmitForm = viewModel::submitLeadForm,
                                    onResetQuiz = viewModel::editOrResetQuiz
                                )
                                AppTab.BENEFITS -> BenefitsScreen(
                                    onBookSeatClick = { viewModel.selectTab(AppTab.QUIZ) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
