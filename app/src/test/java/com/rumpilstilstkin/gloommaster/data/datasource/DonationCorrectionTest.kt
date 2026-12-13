package com.rumpilstilstkin.gloommaster.data.datasource

import android.content.SharedPreferences
import io.mockk.every
import io.mockk.mockk
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DonationCorrectionTest {
    private val prefs = mockk<SharedPreferences>()
    private val editor = mockk<SharedPreferences.Editor>(relaxed = true)
    private val values = mutableMapOf<String, Boolean>()

    init {
        every { prefs.edit() } returns editor
        every { prefs.getBoolean(any(), any()) } answers { values[firstArg<String>()] ?: secondArg<Boolean>() }
        every { editor.putBoolean(any(), any()) } answers {
            values[firstArg()] = secondArg()
            editor
        }
    }

    @Test
    fun `the correction flag persists across launches`() {
        val source = CurrentTeamDatasource(prefs)
        assertFalse(source.isDonationCorrectionChecked)
        source.isDonationCorrectionChecked = true
        assertTrue(CurrentTeamDatasource(prefs).isDonationCorrectionChecked)
    }
}
