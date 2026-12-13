package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import com.rumpilstilstkin.gloommaster.domain.entity.ShortTeamInfo
import com.rumpilstilstkin.gloommaster.domain.usecase.goods.GetGoodNumbersForLevelUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UnDonateUseCaseTest {
    private val teams = mockk<TeamRepository>(relaxed = true)
    private val undo =
        UnDonateUseCase(
            teams,
            GetNextChurchValueUseCase(),
            UpdateTeamProsperityUseCase(
                teams,
                GetTeamProsperityUseCase(),
                GetGoodNumbersForLevelUseCase(),
                mockk(),
            ),
            GetTeamProsperityUseCase(),
        )

    private fun givenTeam(prosperity: Int, church: Int = 150) {
        val team = ShortTeamInfo.fixture(teamId = 7, prosperity = prosperity).copy(churchValue = church)
        every { teams.currentTeam } returns flowOf(team)
        coEvery { teams.updateChurchDonate(7, any()) } answers { secondArg<Int>() }
    }

    @Test
    fun `dropping a level reports the team and previous level`() = runTest {
        givenTeam(4)
        assertEquals(7 to 2, undo())
        coVerify(exactly = 1) { teams.updateChurchDonate(7, 140) }
        coVerify {
            teams.updateProsperity(7, 3)
        }
    }

    @Test
    fun `last threshold can undo maximum prosperity`() = runTest {
        givenTeam(64, 1000)
        assertEquals(7 to 9, undo())
        coVerify {
            teams.updateProsperity(7, 63)
        }
    }

    @Test
    fun `losing a point within a level keeps goods`() = runTest {
        givenTeam(5)
        assertNull(undo())
        coVerify { teams.updateProsperity(7, 4) }
    }

    @Test
    fun `landing on a threshold keeps prosperity`() = runTest {
        givenTeam(4, 160)
        assertNull(undo())
        coVerify(exactly = 1) { teams.updateChurchDonate(7, 150) }
        coVerify(exactly = 0) { teams.updateProsperity(any(), any()) }
    }

    @Test
    fun `prosperity cannot go below zero`() = runTest {
        givenTeam(0)
        assertNull(undo())
        coVerify(exactly = 0) { teams.updateProsperity(any(), any()) }
    }

    @Test
    fun `zero church value cannot be decreased`() = runTest {
        givenTeam(4, 0)
        assertNull(undo())
        coVerify(exactly = 0) { teams.updateChurchDonate(any(), any()) }
        coVerify(exactly = 0) { teams.updateProsperity(any(), any()) }
    }

    @Test
    fun `without a current team nothing changes`() = runTest {
        every { teams.currentTeam } returns flowOf(null)
        assertNull(undo())
        coVerify(exactly = 0) { teams.updateChurchDonate(any(), any()) }
        coVerify(exactly = 0) { teams.updateProsperity(any(), any()) }
    }
}
