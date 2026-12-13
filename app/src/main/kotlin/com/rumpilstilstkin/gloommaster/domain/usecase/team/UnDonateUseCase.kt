package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class UnDonateUseCase @Inject constructor(
    private val teamRepository: TeamRepository,
    private val getNextChurchValueUseCase: GetNextChurchValueUseCase,
    private val updateTeamProsperityUseCase: UpdateTeamProsperityUseCase,
    private val getTeamProsperityUseCase: GetTeamProsperityUseCase,
) {
    suspend operator fun invoke(): Pair<Int, Int>? {
        val team = teamRepository.currentTeam.first() ?: return null
        if (team.churchValue <= 0) return null

        val oldChurchValue = team.churchValue
        val churchValue = teamRepository.updateChurchDonate(team.teamId, oldChurchValue.minus(10))
        if (oldChurchValue != getNextChurchValueUseCase(churchValue)) return null

        val prosperity = getTeamProsperityUseCase(team.prosperity)
        return updateTeamProsperityUseCase(
            newProsperityLevelValue = (prosperity.prosperityLevelValue - 1).coerceAtLeast(0),
        )
    }
}
