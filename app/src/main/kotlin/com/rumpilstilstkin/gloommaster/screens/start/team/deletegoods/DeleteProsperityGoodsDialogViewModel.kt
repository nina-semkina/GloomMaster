package com.rumpilstilstkin.gloommaster.screens.start.team.deletegoods

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rumpilstilstkin.gloommaster.domain.usecase.goods.RemoveProsperityGoodsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DeleteProsperityGoodsDialogViewModel @Inject constructor(
    private val removeProsperityGoodsUseCase: RemoveProsperityGoodsUseCase,
) : ViewModel() {
    private val _complete = Channel<DeleteProsperityGoodsDialogComplete>(Channel.BUFFERED)
    val complete = _complete.receiveAsFlow()

    fun onAction(action: DeleteProsperityGoodsDialogAction) {
        viewModelScope.launch {
            when (action) {
                is DeleteProsperityGoodsDialogAction.DeleteProsperityGoods -> {
                    removeProsperityGoodsUseCase(action.teamId, action.previousLevel)
                    _complete.send(DeleteProsperityGoodsDialogComplete)
                }
            }
        }
    }
}
