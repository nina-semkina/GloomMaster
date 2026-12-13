package com.rumpilstilstkin.gloommaster.screens.start.team.correctdonation

import androidx.lifecycle.viewModelScope
import app.cash.turbine.test
import com.rumpilstilstkin.gloommaster.domain.entity.TeamInfo
import com.rumpilstilstkin.gloommaster.domain.usecase.team.ApplyDonationCorrectionUseCase
import com.rumpilstilstkin.gloommaster.domain.usecase.team.GetCurrentTeamUseCase
import com.rumpilstilstkin.gloommaster.domain.usecase.team.GetDonationCorrectionUseCase
import com.rumpilstilstkin.gloommaster.screens.core.ScreenEffect
import com.rumpilstilstkin.gloommaster.screens.start.StartScreenState
import com.rumpilstilstkin.gloommaster.screens.start.StartScreenViewModel
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DonationCorrectionDialogViewModelTest {
    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `start screen opens one dialog for an eligible team`() = runTest {
        val team = mockk<TeamInfo>(relaxed = true)
        every { team.churchValue } returns 250
        val current = mockk<GetCurrentTeamUseCase>()
        every { current() } returns flowOf(null, team, team)
        val getCorrection = mockk<GetDonationCorrectionUseCase>()
        every { getCorrection(250) } returns 150 andThen null
        val start = StartScreenViewModel(current, getCorrection)
        try {
            start.screenEvents.test {
                start.uiState.first { it is StartScreenState.Team }
                assertTrue(awaitItem() is ScreenEffect.OpenDialog)
                expectNoEvents()
            }
        } finally {
            start.viewModelScope.cancel()
        }
    }

    @Test
    fun `dialog applies the correction only on confirmation and then completes`() = runTest {
        val applyCorrection = mockk<ApplyDonationCorrectionUseCase>(relaxed = true)
        val dialog = DonationCorrectionDialogViewModel(applyCorrection)
        coVerify(exactly = 0) { applyCorrection(any(), any()) }
        dialog.onAction(DonationCorrectionDialogAction.Confirm(7, 150))
        dialog.complete.first()
        coVerify(exactly = 1) { applyCorrection(7, 150) }
    }
}
