package com.rumpilstilstkin.gloommaster.screens.start.team.correctdonation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rumpilstilstkin.gloommaster.domain.entity.TeamInfo
import com.rumpilstilstkin.gloommaster.screens.core.OverlayContract

object DonationCorrectionDialogContract : OverlayContract<Pair<TeamInfo, Int>, Unit> {
    @Composable
    override fun Content(
        input: Pair<TeamInfo, Int>,
        onDismissWithResult: (Unit?) -> Unit,
    ) {
        DonationCorrectionDialogRoute(
            offer = input,
            close = onDismissWithResult,
        )
    }
}

@Composable
fun DonationCorrectionDialogRoute(
    offer: Pair<TeamInfo, Int>,
    close: (Unit?) -> Unit,
    viewModel: DonationCorrectionDialogViewModel = hiltViewModel(),
) {
    val (team, correctedValue) = offer
    val complete by viewModel.complete.collectAsStateWithLifecycle(initialValue = null)

    LaunchedEffect(complete) {
        complete?.let {
            close(Unit)
        }
    }

    DonationCorrectionDialog(
        close = { close(null) },
        confirm = {
            viewModel.onAction(DonationCorrectionDialogAction.Confirm(team.id, correctedValue))
        },
    )
}
