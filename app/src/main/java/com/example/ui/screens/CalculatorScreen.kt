package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.EarningCodeUiState
import com.example.model.SkillLevel
import com.example.model.formatIndianRupees
import com.example.ui.components.DisclaimerFooter
import com.example.ui.components.EmeraldGradientButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldMain
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldBright
import com.example.ui.theme.ObsidianInput
import com.example.ui.theme.ObsidianSurfaceHigh
import com.example.ui.theme.PlusJakartaFamily
import com.example.ui.theme.TextDim
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.roundToInt

@Composable
fun CalculatorScreen(
    uiState: EarningCodeUiState,
    onHoursChange: (Int) -> Unit,
    onSkillSelect: (SkillLevel) -> Unit,
    onGetRoadmapClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val animatedMonthly by animateIntAsState(
        targetValue = uiState.estimatedMonthlyIncome,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "monthly_income_anim"
    )
    val animatedDaily by animateIntAsState(
        targetValue = uiState.estimatedDailyIncome,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "daily_income_anim"
    )
    val animatedAnnual by animateIntAsState(
        targetValue = uiState.estimatedAnnualIncome,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "annual_income_anim"
    )
    val maxPossibleMonthly = 6 * SkillLevel.PRO.multiplier // 1,44,000
    val barFraction by animateFloatAsState(
        targetValue = (uiState.estimatedMonthlyIncome.toFloat() / maxPossibleMonthly).coerceIn(0.08f, 1f),
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "income_bar_fraction"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SectionHeader(
                eyebrow = stringResource(R.string.calc_eyebrow),
                title = stringResource(R.string.calc_title),
                subtitle = stringResource(R.string.calc_subtitle),
                eyebrowColor = GoldBright
            )

            // Prominent Result Card with Gradient Value
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("calculator_result_card"),
                shape = RoundedCornerShape(24.dp),
                color = Color.Transparent,
                border = BorderStroke(1.dp, EmeraldMain.copy(alpha = 0.45f)),
                shadowElevation = 12.dp
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    EmeraldContainer.copy(alpha = 0.92f),
                                    Color(0xFF0A1412),
                                    Color(0xFF07080C)
                                )
                            )
                        )
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.calc_result_label),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = formatIndianRupees(animatedMonthly),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 44.sp,
                            brush = Brush.horizontalGradient(
                                colors = listOf(EmeraldBright, GoldBright)
                            )
                        ),
                        modifier = Modifier.testTag("calculator_output_amount")
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Animated Visual Progress Meter
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(barFraction)
                                .height(10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(EmeraldMain, EmeraldBright, GoldAccent)
                                    )
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        MiniBreakdownBox(
                            label = stringResource(R.string.calc_daily_label),
                            amount = formatIndianRupees(animatedDaily),
                            color = EmeraldBright,
                            modifier = Modifier.weight(1f)
                        )
                        MiniBreakdownBox(
                            label = stringResource(R.string.calc_annual_label),
                            amount = formatIndianRupees(animatedAnnual),
                            color = GoldBright,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.calc_result_disclaimer),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    EmeraldGradientButton(
                        text = stringResource(R.string.calc_cta),
                        leadingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                        onClick = onGetRoadmapClick,
                        testTag = "calculator_get_roadmap_button"
                    )
                }
            }

            // Interactive Controls Card
            GlassCard(
                contentPadding = PaddingValues(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.calc_hours_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(EmeraldContainer)
                            .border(1.dp, EmeraldMain.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.calc_hours_unit, uiState.dailyHours),
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldBright,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.testTag("calculator_hours_badge")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Slider(
                    value = uiState.dailyHours.toFloat(),
                    onValueChange = { onHoursChange(it.roundToInt()) },
                    valueRange = 1f..6f,
                    steps = 4,
                    colors = SliderDefaults.colors(
                        thumbColor = EmeraldBright,
                        activeTrackColor = EmeraldMain,
                        inactiveTrackColor = ObsidianSurfaceHigh,
                        activeTickColor = Color.Black.copy(alpha = 0.35f),
                        inactiveTickColor = TextDim
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("calculator_hours_slider")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    (1..6).forEach { hr ->
                        val label = when (hr) {
                            1 -> stringResource(R.string.calc_hours_min)
                            6 -> stringResource(R.string.calc_hours_max)
                            else -> hr.toString()
                        }
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (uiState.dailyHours == hr) EmeraldBright else TextDim,
                            fontWeight = if (uiState.dailyHours == hr) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))
                HorizontalDivider(color = GlassBorder)
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = stringResource(R.string.calc_skill_label),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SkillLevel.entries.forEach { level ->
                        val selected = uiState.skillLevel == level
                        val icon = when (level) {
                            SkillLevel.BEGINNER -> Icons.Filled.School
                            SkillLevel.INTERMEDIATE -> Icons.Filled.Bolt
                            SkillLevel.PRO -> Icons.Filled.RocketLaunch
                        }
                        SkillOptionRow(
                            title = stringResource(level.labelRes),
                            rateText = "${formatIndianRupees(level.multiplier)} / घंटा",
                            badgeText = level.badgeText,
                            icon = icon,
                            selected = selected,
                            onClick = { onSkillSelect(level) },
                            testTag = "skill_option_${level.name.lowercase()}"
                        )
                    }
                }
            }

            DisclaimerFooter()
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun MiniBreakdownBox(
    label: String,
    amount: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.Black.copy(alpha = 0.45f))
            .border(1.dp, GlassBorder, RoundedCornerShape(14.dp))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = amount,
            fontFamily = PlusJakartaFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            color = color
        )
    }
}

@Composable
private fun SkillOptionRow(
    title: String,
    rateText: String,
    badgeText: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor = if (selected) EmeraldContainer.copy(alpha = 0.85f) else ObsidianInput
    val borderColor = if (selected) EmeraldMain else GlassBorder
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 58.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = BorderStroke(if (selected) 1.5.dp else 1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (selected) EmeraldMain.copy(alpha = 0.22f)
                        else Color.White.copy(alpha = 0.06f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (selected) EmeraldBright else TextMuted,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (selected) TextPrimary else TextSecondary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = rateText,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (selected) EmeraldBright else TextDim
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        if (selected) EmeraldMain.copy(alpha = 0.25f)
                        else Color.White.copy(alpha = 0.05f)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (selected) EmeraldBright else TextMuted,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
