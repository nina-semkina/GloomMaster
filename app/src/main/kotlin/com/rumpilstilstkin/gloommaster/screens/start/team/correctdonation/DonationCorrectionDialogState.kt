package com.rumpilstilstkin.gloommaster.screens.start.team.correctdonation

sealed interface DonationCorrectionDialogAction {
    data class Confirm(
        val teamId: Int,
        val correctedValue: Int,
    ) : DonationCorrectionDialogAction
}

data object DonationCorrectionDialogComplete
