package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.EarningCodeUiState
import com.example.model.IncomeGoal
import com.example.model.IndianStates
import com.example.model.LeadSubmission
import com.example.model.QuizStatus
import com.example.model.buildLeadWhatsAppUrl
import com.example.model.buildPersonalizedRoadmap
import com.example.ui.components.DisclaimerFooter
import com.example.ui.components.EmeraldGradientButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.WhatsAppFilledButton
import com.example.ui.components.openExternalUrl
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldMain
import com.example.ui.theme.ErrorContainer
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianInput
import com.example.ui.theme.ObsidianSurfaceHigh
import com.example.ui.theme.PlusJakartaFamily
import com.example.ui.theme.TextDim
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun QuizScreen(
    uiState: EarningCodeUiState,
    onSelectStatus: (QuizStatus) -> Unit,
    onSelectGoal: (IncomeGoal) -> Unit,
    onBackStep: () -> Unit,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onStateChange: (String) -> Unit,
    onSubmitForm: () -> Unit,
    onResetQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Allow hardware back press to step backward inside quiz steps 2 & 3
    BackHandler(enabled = uiState.quizStep == 2 || uiState.quizStep == 3) {
        onBackStep()
    }

    val scrollState = rememberScrollState()
    val animatedProgress by animateFloatAsState(
        targetValue = uiState.quizProgressPercent / 100f,
        animationSpec = tween(350),
        label = "quiz_progress_anim"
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
                eyebrow = stringResource(R.string.quiz_eyebrow),
                title = stringResource(R.string.quiz_title),
                subtitle = stringResource(R.string.quiz_subtitle),
                eyebrowColor = EmeraldBright
            )

            GlassCard(
                contentPadding = PaddingValues(20.dp),
                modifier = Modifier.testTag("quiz_container_card")
            ) {
                if (uiState.quizStep < 4) {
                    // Progress Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(R.string.quiz_step_label, uiState.quizStep),
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = stringResource(
                                R.string.quiz_progress_label,
                                uiState.quizProgressPercent
                            ),
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(animatedProgress)
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(EmeraldBright, GoldAccent)
                                    )
                                )
                        )
                    }
                    Spacer(modifier = Modifier.height(22.dp))
                }

                AnimatedContent(
                    targetState = uiState.quizStep,
                    transitionSpec = {
                        fadeIn(tween(240)) togetherWith fadeOut(tween(180))
                    },
                    label = "quiz_step_transition"
                ) { step ->
                    when (step) {
                        1 -> QuizStepOne(
                            selected = uiState.selectedStatus,
                            onSelect = onSelectStatus
                        )
                        2 -> QuizStepTwo(
                            selected = uiState.selectedGoal,
                            onSelect = onSelectGoal,
                            onBack = onBackStep
                        )
                        3 -> QuizStepThreeForm(
                            uiState = uiState,
                            onNameChange = onNameChange,
                            onPhoneChange = onPhoneChange,
                            onEmailChange = onEmailChange,
                            onStateChange = onStateChange,
                            onBack = onBackStep,
                            onSubmit = onSubmitForm
                        )
                        else -> QuizConfirmationStep(
                            submission = uiState.savedSubmission ?: LeadSubmission(
                                name = uiState.leadName,
                                phone = uiState.leadPhone,
                                email = uiState.leadEmail,
                                state = uiState.leadState,
                                status = uiState.selectedStatus?.value ?: "छात्र",
                                goal = uiState.selectedGoal?.value ?: "₹15,000 - ₹30,000"
                            ),
                            onReset = onResetQuiz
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
private fun QuizStepOne(
    selected: QuizStatus?,
    onSelect: (QuizStatus) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = stringResource(R.string.quiz_step1_q),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))

        val rows = QuizStatus.entries.chunked(2)
        rows.forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { status ->
                    val icon = when (status) {
                        QuizStatus.STUDENT -> Icons.Filled.School
                        QuizStatus.JOB -> Icons.Filled.BusinessCenter
                        QuizStatus.HOMEMAKER -> Icons.Filled.HomeWork
                        QuizStatus.BUSINESS -> Icons.Filled.Store
                    }
                    QuizStatusCard(
                        label = stringResource(status.labelRes),
                        icon = icon,
                        isEmerald = status.isEmeraldAccent,
                        isSelected = selected == status,
                        onClick = { onSelect(status) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quiz_status_${status.name.lowercase()}")
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizStatusCard(
    label: String,
    icon: ImageVector,
    isEmerald: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = if (isEmerald) EmeraldBright else GoldBright
    val iconBg = if (isEmerald) EmeraldContainer else GoldContainer
    Surface(
        modifier = modifier
            .heightIn(min = 108.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (isSelected) EmeraldContainer.copy(alpha = 0.7f) else ObsidianInput,
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) EmeraldMain else GlassBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun QuizStepTwo(
    selected: IncomeGoal?,
    onSelect: (IncomeGoal) -> Unit,
    onBack: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.quiz_step2_q),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))

        IncomeGoal.entries.forEach { goal ->
            val isSelected = selected == goal
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelect(goal) }
                    .testTag("quiz_goal_${goal.name.lowercase()}"),
                shape = RoundedCornerShape(16.dp),
                color = if (isSelected) EmeraldContainer.copy(alpha = 0.75f) else ObsidianInput,
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) EmeraldMain else GlassBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(goal.labelRes),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = EmeraldBright,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        TextButton(
            onClick = onBack,
            modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("quiz_back_to_step1_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.quiz_back),
                style = MaterialTheme.typography.labelMedium,
                color = TextMuted
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuizStepThreeForm(
    uiState: EarningCodeUiState,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onStateChange: (String) -> Unit,
    onBack: () -> Unit,
    onSubmit: () -> Unit
) {
    var stateDropdownExpanded by remember { mutableStateOf(false) }
    val statusText = uiState.selectedStatus?.value ?: QuizStatus.STUDENT.value
    val goalText = uiState.selectedGoal?.value ?: IncomeGoal.GOAL_1.value

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = EmeraldMain,
        unfocusedBorderColor = GlassBorder,
        focusedContainerColor = ObsidianInput,
        unfocusedContainerColor = ObsidianInput,
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        cursorColor = EmeraldBright,
        focusedPlaceholderColor = TextDim,
        unfocusedPlaceholderColor = TextDim,
        focusedLeadingIconColor = EmeraldBright,
        unfocusedLeadingIconColor = TextMuted
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Personalized Summary Box
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(EmeraldContainer.copy(alpha = 0.72f))
                .border(1.dp, EmeraldMain.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = EmeraldBright,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.quiz_plan_ready),
                    style = MaterialTheme.typography.titleSmall,
                    color = EmeraldBright,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.quiz_summary, statusText, goalText),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }

        // Name Field
        LabeledField(label = stringResource(R.string.form_name_label)) {
            OutlinedTextField(
                value = uiState.leadName,
                onValueChange = onNameChange,
                placeholder = { Text(stringResource(R.string.form_name_placeholder)) },
                leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lead_name_input")
            )
        }

        // Phone Field
        LabeledField(label = stringResource(R.string.form_phone_label)) {
            OutlinedTextField(
                value = uiState.leadPhone,
                onValueChange = onPhoneChange,
                placeholder = { Text(stringResource(R.string.form_phone_placeholder)) },
                leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lead_phone_input")
            )
        }

        // Email Field
        LabeledField(label = stringResource(R.string.form_email_label)) {
            OutlinedTextField(
                value = uiState.leadEmail,
                onValueChange = onEmailChange,
                placeholder = { Text(stringResource(R.string.form_email_placeholder)) },
                leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Done
                ),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lead_email_input")
            )
        }

        // State Dropdown Field (25 Indian states/UTs)
        LabeledField(label = stringResource(R.string.form_state_label)) {
            ExposedDropdownMenuBox(
                expanded = stateDropdownExpanded,
                onExpandedChange = { stateDropdownExpanded = !stateDropdownExpanded }
            ) {
                val displayText = IndianStates
                    .find { it.hindiValue == uiState.leadState }
                    ?.displayLabel ?: uiState.leadState

                OutlinedTextField(
                    value = displayText,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text(stringResource(R.string.form_state_placeholder)) },
                    leadingIcon = { Icon(Icons.Filled.LocationOn, contentDescription = null) },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = null,
                            tint = TextSecondary
                        )
                    },
                    colors = fieldColors,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true)
                        .testTag("lead_state_dropdown")
                )
                ExposedDropdownMenu(
                    expanded = stateDropdownExpanded,
                    onDismissRequest = { stateDropdownExpanded = false },
                    modifier = Modifier
                        .background(ObsidianSurfaceHigh)
                        .heightIn(max = 280.dp)
                ) {
                    IndianStates.forEach { stateOption ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = stateOption.displayLabel,
                                    color = if (uiState.leadState == stateOption.hindiValue) {
                                        EmeraldBright
                                    } else {
                                        TextPrimary
                                    },
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            onClick = {
                                onStateChange(stateOption.hindiValue)
                                stateDropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = uiState.quizErrorRes != null) {
            uiState.quizErrorRes?.let { resId ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ErrorContainer,
                    border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_error_banner")
                ) {
                    Text(
                        text = stringResource(resId),
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorRose,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(2.dp))
        EmeraldGradientButton(
            text = stringResource(R.string.form_submit),
            onClick = onSubmit,
            testTag = "quiz_submit_button"
        )

        TextButton(
            onClick = onBack,
            modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("quiz_back_to_step2_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.quiz_back),
                style = MaterialTheme.typography.labelMedium,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun LabeledField(
    label: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            fontWeight = FontWeight.SemiBold
        )
        content()
    }
}

@Composable
private fun QuizConfirmationStep(
    submission: LeadSubmission,
    onReset: () -> Unit
) {
    val context = LocalContext.current
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_roadmap_banner_1798119769292)
    } else null
    val roadmap = remember(submission.status, submission.goal) {
        buildPersonalizedRoadmap(submission.status, submission.goal)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quiz_confirmation_view"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .border(1.dp, EmeraldMain.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
        ) {
            AsyncImage(
                model = R.drawable.img_roadmap_banner_1798119769292,
                contentDescription = stringResource(R.string.cd_roadmap_banner),
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, ObsidianBg.copy(alpha = 0.85f))
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(EmeraldContainer.copy(alpha = 0.92f))
                    .border(2.dp, EmeraldBright, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.DoneAll,
                    contentDescription = null,
                    tint = EmeraldBright,
                    modifier = Modifier.size(34.dp)
                )
            }
        }

        Text(
            text = stringResource(R.string.success_title),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Text(
            text = stringResource(
                R.string.success_body,
                submission.name,
                submission.state,
                submission.status,
                submission.goal,
                submission.email
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        WhatsAppFilledButton(
            text = stringResource(R.string.success_whatsapp_cta),
            onClick = { openExternalUrl(context, buildLeadWhatsAppUrl(submission)) },
            testTag = "whatsapp_join_group_button"
        )

        // Personalized Action Roadmap
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ObsidianInput)
                .border(1.dp, GlassBorder, RoundedCornerShape(16.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.roadmap_steps_title),
                style = MaterialTheme.typography.titleSmall,
                color = GoldBright,
                fontWeight = FontWeight.Bold
            )
            roadmap.forEach { step ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(EmeraldContainer)
                            .border(1.dp, EmeraldMain.copy(alpha = 0.4f), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = step.stepNumber,
                            fontFamily = PlusJakartaFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp,
                            color = EmeraldBright
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = step.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = step.detail,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        OutlinedButton(
            onClick = onReset,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, GlassBorder),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("quiz_reset_button")
        ) {
            Icon(
                imageVector = Icons.Filled.Edit,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.success_edit_cta),
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary
            )
        }
    }
}
