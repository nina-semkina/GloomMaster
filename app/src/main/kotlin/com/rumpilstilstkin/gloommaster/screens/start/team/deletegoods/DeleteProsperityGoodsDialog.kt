package com.rumpilstilstkin.gloommaster.screens.start.team.deletegoods

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.rumpilstilstkin.gloommaster.R
import com.rumpilstilstkin.gloommaster.designsystem.components.dialogs.ConfirmationDeleteDialog
import com.rumpilstilstkin.gloommaster.designsystem.theme.GloomhavenMasterTheme

@Composable
fun DeleteProsperityGoodsDialog(
    previousLevel: Int,
    deleteGoods: () -> Unit,
    close: () -> Unit,
) {
    ConfirmationDeleteDialog(
        title = stringResource(R.string.delete_prosperity_goods_dialog_title),
        description =
            stringResource(
                R.string.delete_prosperity_goods_dialog_description,
                previousLevel,
            ),
        onDeleteConfirm = deleteGoods,
        onClose = close,
    )
}

@Preview(locale = "ru", widthDp = 320)
@Composable
private fun DonationCorrectionDialogPreview() {
    GloomhavenMasterTheme {
        DeleteProsperityGoodsDialog(
            previousLevel = 4,
            deleteGoods = {},
            close = {},
        )
    }
}
