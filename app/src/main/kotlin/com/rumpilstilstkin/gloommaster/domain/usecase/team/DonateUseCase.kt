package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class DonateUseCase @Inject constructor(
    private val teamRepository: TeamRepository,
    private val getNextChurchValueUseCase: GetNextChurchValueUseCase,
    private val updateTeamProsperityUseCase: UpdateTeamProsperityUseCase,
    private val getTeamProsperityUseCase: GetTeamProsperityUseCase,
) {
    suspend operator fun invoke() {
        val team = teamRepository.currentTeam.first() ?: return
        val oldChurchValue = team.churchValue
        val churchValue =
            teamRepository.updateChurchDonate(
                team.teamId,
                oldChurchValue.plus(10),
            )
        val prosperity = getTeamProsperityUseCase(team.prosperity)
        if (churchValue == getNextChurchValueUseCase(oldChurchValue)) {
            val newProsperityLevelValue =
                prosperity.prosperityLevelValue
                    .plus(1)
                    .coerceAtMost(prosperity.prosperityRange.last)

            updateTeamProsperityUseCase(newProsperityLevelValue)
        }
    }
}
