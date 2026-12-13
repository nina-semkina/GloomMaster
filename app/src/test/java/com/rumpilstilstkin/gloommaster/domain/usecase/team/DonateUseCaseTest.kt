package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import com.rumpilstilstkin.gloommaster.domain.entity.ShortTeamInfo
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Test

class DonateUseCaseTest {
    private val teamRepository: TeamRepository = mockk()
    private val updateTeamProsperityUseCase: UpdateTeamProsperityUseCase = mockk(relaxed = true)
    private val donate =
        DonateUseCase(
            teamRepository,
            GetNextChurchValueUseCase(),
            updateTeamProsperityUseCase,
            GetTeamProsperityUseCase(),
        )

    private fun givenTeam(church: Int, prosperity: Int = 0) {
        val team = ShortTeamInfo.fixture(teamId = 7, prosperity = prosperity).copy(churchValue = church)
        every { teamRepository.currentTeam } returns flowOf(team)
        coEvery { teamRepository.updateChurchDonate(7, any()) } answers { secondArg<Int>() }
    }

    @Test
    fun `reaching the next threshold bumps prosperity`() = runTest {
        givenTeam(church = 140)
        donate()
        coVerify(exactly = 1) { teamRepository.updateChurchDonate(7, 150) }
        coVerify(exactly = 1) { updateTeamProsperityUseCase(1) }
    }

    @Test
    fun `at the level cap donation requests a level up`() = runTest {
        givenTeam(church = 140, prosperity = 3)
        donate()
        coVerify(exactly = 1) { teamRepository.updateChurchDonate(7, 150) }
        coVerify(exactly = 1) { updateTeamProsperityUseCase(3) }
    }

    @Test
    fun `donation below the threshold only increases the church value`() = runTest {
        givenTeam(church = 130)
        donate()
        coVerify(exactly = 1) { teamRepository.updateChurchDonate(7, 140) }
        coVerify(exactly = 0) { updateTeamProsperityUseCase(any()) }
    }

    @Test
    fun `without a current team nothing changes`() = runTest {
        every { teamRepository.currentTeam } returns flowOf(null)
        donate()
        coVerify(exactly = 0) { teamRepository.updateChurchDonate(any(), any()) }
        coVerify(exactly = 0) { updateTeamProsperityUseCase(any()) }
    }

    @Test
    fun `donation at maximum prosperity requests an increase rather than a decrease`() = runTest {
        givenTeam(church = 140, prosperity = 64)
        donate()
        coVerify(exactly = 1) { teamRepository.updateChurchDonate(7, 150) }
        coVerify(exactly = 1) { updateTeamProsperityUseCase(1) }
    }
}
