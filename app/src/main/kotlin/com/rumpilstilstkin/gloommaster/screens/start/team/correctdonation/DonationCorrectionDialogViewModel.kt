package com.rumpilstilstkin.gloommaster.screens.start.team.correctdonation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rumpilstilstkin.gloommaster.domain.usecase.team.ApplyDonationCorrectionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DonationCorrectionDialogViewModel @Inject constructor(
    private val applyDonationCorrectionUseCase: ApplyDonationCorrectionUseCase,
) : ViewModel() {
    private val _complete = Channel<DonationCorrectionDialogComplete>(Channel.BUFFERED)
    val complete = _complete.receiveAsFlow()

    fun onAction(action: DonationCorrectionDialogAction) {
        viewModelScope.launch {
            when (action) {
                is DonationCorrectionDialogAction.Confirm -> {
                    applyDonationCorrectionUseCase(action.teamId, action.correctedValue)
                    _complete.send(DonationCorrectionDialogComplete)
                }
            }
        }
    }
}
