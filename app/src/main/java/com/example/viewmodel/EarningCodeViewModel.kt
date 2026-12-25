package com.example.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.LeadPreferences
import com.example.model.AppTab
import com.example.model.COUNTDOWN_INITIAL_SECONDS
import com.example.model.EarningCodeUiState
import com.example.model.IncomeGoal
import com.example.model.LeadSubmission
import com.example.model.QuizStatus
import com.example.model.SkillLevel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class EarningCodeViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = LeadPreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(EarningCodeUiState())
    val uiState: StateFlow<EarningCodeUiState> = _uiState.asStateFlow()

    init {
        startCountdownLoop()
        restoreLocalState()
    }

    private fun startCountdownLoop() {
        viewModelScope.launch {
            while (isActive) {
                delay(1000L)
                _uiState.update { state ->
                    val next = if (state.remainingSeconds <= 0) {
                        COUNTDOWN_INITIAL_SECONDS
                    } else {
                        state.remainingSeconds - 1
                    }
                    state.copy(remainingSeconds = next)
                }
            }
        }
    }

    private fun restoreLocalState() {
        viewModelScope.launch {
            val savedCalc = preferences.calcPrefsFlow.firstOrNull()
            if (savedCalc != null) {
                val (hours, skillName) = savedCalc
                val skill = runCatching { SkillLevel.valueOf(skillName) }.getOrNull()
                    ?: SkillLevel.BEGINNER
                _uiState.update {
                    it.copy(
                        dailyHours = hours.coerceIn(1, 6),
                        skillLevel = skill
                    )
                }
            }

            val savedLead = preferences.savedLeadFlow.firstOrNull()
            if (savedLead != null) {
                _uiState.update {
                    it.copy(
                        savedSubmission = savedLead,
                        leadName = savedLead.name,
                        leadPhone = savedLead.phone,
                        leadEmail = savedLead.email,
                        leadState = savedLead.state,
                        selectedStatus = QuizStatus.entries.find { s -> s.value == savedLead.status },
                        selectedGoal = IncomeGoal.entries.find { g -> g.value == savedLead.goal },
                        quizStep = 4
                    )
                }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun navigateToQuizWithEstimatedGoal() {
        val monthly = _uiState.value.estimatedMonthlyIncome
        val goal = when {
            monthly >= 100000 -> IncomeGoal.GOAL_3
            monthly >= 45000 -> IncomeGoal.GOAL_2
            else -> IncomeGoal.GOAL_1
        }
        _uiState.update { state ->
            if (state.savedSubmission != null && state.quizStep == 4) {
                state.copy(activeTab = AppTab.QUIZ)
            } else {
                state.copy(
                    activeTab = AppTab.QUIZ,
                    selectedGoal = goal
                )
            }
        }
    }

    fun updateDailyHours(hours: Int) {
        val clamped = hours.coerceIn(1, 6)
        _uiState.update { it.copy(dailyHours = clamped) }
        viewModelScope.launch {
            preferences.saveCalculatorSettings(clamped, _uiState.value.skillLevel.name)
        }
    }

    fun selectSkillLevel(level: SkillLevel) {
        _uiState.update { it.copy(skillLevel = level) }
        viewModelScope.launch {
            preferences.saveCalculatorSettings(_uiState.value.dailyHours, level.name)
        }
    }

    fun selectQuizStatus(status: QuizStatus) {
        _uiState.update {
            it.copy(
                selectedStatus = status,
                quizStep = 2,
                quizErrorRes = null
            )
        }
    }

    fun selectIncomeGoal(goal: IncomeGoal) {
        _uiState.update {
            it.copy(
                selectedGoal = goal,
                quizStep = 3,
                quizErrorRes = null
            )
        }
    }

    fun goToPreviousQuizStep() {
        _uiState.update { state ->
            val prev = when (state.quizStep) {
                3 -> 2
                2 -> 1
                else -> 1
            }
            state.copy(quizStep = prev, quizErrorRes = null)
        }
    }

    fun updateLeadName(value: String) {
        _uiState.update { it.copy(leadName = value, quizErrorRes = null) }
    }

    fun updateLeadPhone(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(10)
        _uiState.update { it.copy(leadPhone = digitsOnly, quizErrorRes = null) }
    }

    fun updateLeadEmail(value: String) {
        _uiState.update { it.copy(leadEmail = value, quizErrorRes = null) }
    }

    fun updateLeadState(value: String) {
        _uiState.update { it.copy(leadState = value, quizErrorRes = null) }
    }

    fun submitLeadForm() {
        val current = _uiState.value
        val name = current.leadName.trim()
        val phone = current.leadPhone.filter { it.isDigit() }
        val email = current.leadEmail.trim()
        val state = current.leadState.trim()

        if (name.isEmpty() || phone.length != 10) {
            _uiState.update { it.copy(quizErrorRes = R.string.err_name_phone) }
            return
        }

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(quizErrorRes = R.string.err_email) }
            return
        }

        if (state.isEmpty()) {
            _uiState.update { it.copy(quizErrorRes = R.string.err_state) }
            return
        }

        val statusText = current.selectedStatus?.value ?: QuizStatus.STUDENT.value
        val goalText = current.selectedGoal?.value ?: IncomeGoal.GOAL_1.value

        val submission = LeadSubmission(
            name = name,
            phone = phone,
            email = email,
            state = state,
            status = statusText,
            goal = goalText
        )

        _uiState.update {
            it.copy(
                savedSubmission = submission,
                quizStep = 4,
                quizErrorRes = null
            )
        }

        viewModelScope.launch {
            preferences.saveLead(submission)
        }
    }

    fun editOrResetQuiz() {
        _uiState.update {
            it.copy(
                quizStep = 1,
                quizErrorRes = null,
                savedSubmission = null
            )
        }
        viewModelScope.launch {
            preferences.clearLead()
        }
    }
}
