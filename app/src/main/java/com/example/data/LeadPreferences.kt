package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.LeadSubmission
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.earningCodeDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "earning_code_prefs"
)

class LeadPreferences(private val context: Context) {

    private object Keys {
        val LEAD_NAME = stringPreferencesKey("lead_name")
        val LEAD_PHONE = stringPreferencesKey("lead_phone")
        val LEAD_EMAIL = stringPreferencesKey("lead_email")
        val LEAD_STATE = stringPreferencesKey("lead_state")
        val LEAD_STATUS = stringPreferencesKey("lead_status")
        val LEAD_GOAL = stringPreferencesKey("lead_goal")
        val CALC_HOURS = intPreferencesKey("calc_hours")
        val CALC_SKILL = stringPreferencesKey("calc_skill")
    }

    val savedLeadFlow: Flow<LeadSubmission?> = context.earningCodeDataStore.data.map { prefs ->
        val name = prefs[Keys.LEAD_NAME].orEmpty()
        val phone = prefs[Keys.LEAD_PHONE].orEmpty()
        val email = prefs[Keys.LEAD_EMAIL].orEmpty()
        val state = prefs[Keys.LEAD_STATE].orEmpty()
        val status = prefs[Keys.LEAD_STATUS].orEmpty()
        val goal = prefs[Keys.LEAD_GOAL].orEmpty()
        if (name.isNotBlank() && phone.length == 10 && email.isNotBlank() && state.isNotBlank()) {
            LeadSubmission(
                name = name,
                phone = phone,
                email = email,
                state = state,
                status = status,
                goal = goal
            )
        } else {
            null
        }
    }

    val calcPrefsFlow: Flow<Pair<Int, String>?> = context.earningCodeDataStore.data.map { prefs ->
        val hours = prefs[Keys.CALC_HOURS]
        val skill = prefs[Keys.CALC_SKILL]
        if (hours != null && skill != null) hours to skill else null
    }

    suspend fun saveLead(lead: LeadSubmission) {
        context.earningCodeDataStore.edit { prefs ->
            prefs[Keys.LEAD_NAME] = lead.name
            prefs[Keys.LEAD_PHONE] = lead.phone
            prefs[Keys.LEAD_EMAIL] = lead.email
            prefs[Keys.LEAD_STATE] = lead.state
            prefs[Keys.LEAD_STATUS] = lead.status
            prefs[Keys.LEAD_GOAL] = lead.goal
        }
    }

    suspend fun clearLead() {
        context.earningCodeDataStore.edit { prefs ->
            prefs.remove(Keys.LEAD_NAME)
            prefs.remove(Keys.LEAD_PHONE)
            prefs.remove(Keys.LEAD_EMAIL)
            prefs.remove(Keys.LEAD_STATE)
            prefs.remove(Keys.LEAD_STATUS)
            prefs.remove(Keys.LEAD_GOAL)
        }
    }

    suspend fun saveCalculatorSettings(hours: Int, skillName: String) {
        context.earningCodeDataStore.edit { prefs ->
            prefs[Keys.CALC_HOURS] = hours
            prefs[Keys.CALC_SKILL] = skillName
        }
    }
}
