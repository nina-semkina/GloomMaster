package com.rumpilstilstkin.gloommaster.domain.usecase.team

import com.rumpilstilstkin.gloommaster.data.TeamRepository
import javax.inject.Inject

class GetDonationCorrectionUseCase @Inject constructor(
    private val teamRepository: TeamRepository,
) {
    operator fun invoke(churchValue: Int): Int? {
        if (!teamRepository.beginDonationCorrectionCheck()) return null
        if (churchValue < INITIAL_DONATION) return null
        return churchValue - INITIAL_DONATION
    }

    private companion object {
        const val INITIAL_DONATION = 100
    }
}
