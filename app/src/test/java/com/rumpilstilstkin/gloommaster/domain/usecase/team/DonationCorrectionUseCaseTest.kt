package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DonationCorrectionUseCaseTest {
    private val teams = mockk<TeamRepository>(relaxUnitFun = true)
    private val getOffer = GetDonationCorrectionUseCase(teams)

    @Test
    fun `offer shows the reduced amount without updating the team`() = runTest {
        every { teams.beginDonationCorrectionCheck() } returns true andThen false
        assertEquals(150, getOffer(250))
        assertNull(getOffer(250))
        coVerify(exactly = 0) { teams.updateChurchDonate(any(), any()) }
    }

    @Test
    fun `initial donation can be reduced to zero but never below zero`() {
        every { teams.beginDonationCorrectionCheck() } returns true
        assertEquals(0, getOffer(100))
        assertNull(getOffer(90))
    }

    @Test
    fun `confirmation updates only the donation`() = runTest {
        coEvery { teams.updateChurchDonate(7, 150) } returns 150
        ApplyDonationCorrectionUseCase(teams)(7, 150)
        coVerify(exactly = 1) { teams.updateChurchDonate(7, 150) }
        coVerify(exactly = 0) { teams.updateProsperity(any(), any()) }
    }
}
