package com.rumpilstilstkin.gloommaster.screens.start.team.deletegoods

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rumpilstilstkin.gloommaster.screens.core.OverlayContract

object DeleteProsperityGoodsDialogContract : OverlayContract<Pair<Int, Int>, Unit> {
    @Composable
    override fun Content(
        input: Pair<Int, Int>,
        onDismissWithResult: (Unit?) -> Unit,
    ) {
        DeleteProsperityGoodsDialogRoute(
            decrease = input,
            close = onDismissWithResult,
        )
    }
}

@Composable
fun DeleteProsperityGoodsDialogRoute(
    decrease: Pair<Int, Int>,
    close: (Unit?) -> Unit,
    viewModel: DeleteProsperityGoodsDialogViewModel = hiltViewModel(),
) {
    val (teamId, previousLevel) = decrease
    val complete by viewModel.complete.collectAsStateWithLifecycle(initialValue = null)

    LaunchedEffect(complete) {
        complete?.let {
            close(Unit)
        }
    }

    DeleteProsperityGoodsDialog(
        previousLevel = previousLevel,
        close = { close(null) },
        deleteGoods = {
            viewModel.onAction(DeleteProsperityGoodsDialogAction.DeleteProsperityGoods(teamId, previousLevel))
        },
    )
}
