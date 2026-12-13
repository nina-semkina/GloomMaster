package com.rumpilstilstkin.gloommaster.data.datasource

import android.content.SharedPreferences
import androidx.core.content.edit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CurrentTeamDatasource @Inject constructor(
    private val preference: SharedPreferences,
) {
    var currentTeam: Int
        get() = preference.getInt(CURRENT_TEAM, EMPTY_TEAM)
        set(value) {
            preference.edit { putInt(CURRENT_TEAM, value) }
        }

    var isDonationCorrectionChecked: Boolean
        get() = preference.getBoolean(DONATION_CORRECTION_CHECKED, false)
        set(value) = preference.edit { putBoolean(DONATION_CORRECTION_CHECKED, value) }

    companion object {
        private const val DONATION_CORRECTION_CHECKED = "donationCorrectionChecked"
        private const val CURRENT_TEAM = "currentTeam"
        const val EMPTY_TEAM = -1
    }
}
