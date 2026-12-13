package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import javax.inject.Inject

class ApplyDonationCorrectionUseCase @Inject constructor(
    private val teamRepository: TeamRepository,
) {
    suspend operator fun invoke(
        teamId: Int,
        correctedValue: Int,
    ) {
        teamRepository.updateChurchDonate(teamId, correctedValue)
    }
}
