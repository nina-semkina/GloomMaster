package com.rumpilstilstkin.gloommaster.screens.start.team.deletegoods

sealed interface DeleteProsperityGoodsDialogAction {
    data class DeleteProsperityGoods(
        val teamId: Int,
        val previousLevel: Int,
    ) : DeleteProsperityGoodsDialogAction
}

data object DeleteProsperityGoodsDialogComplete
