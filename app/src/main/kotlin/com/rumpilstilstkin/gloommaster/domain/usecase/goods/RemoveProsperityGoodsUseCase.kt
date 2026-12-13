package com.rumpilstilstkin.gloommaster.domain.usecase.goods

import com.rumpilstilstkin.gloommaster.data.GoodsRepository
import javax.inject.Inject

class RemoveProsperityGoodsUseCase @Inject constructor(
    private val goodsRepository: GoodsRepository,
    private val getGoodNumbersForLevelUseCase: GetGoodNumbersForLevelUseCase,
) {
    suspend operator fun invoke(
        teamId: Int,
        previousLevel: Int,
    ) {
        val numbers = getGoodNumbersForLevelUseCase(previousLevel)
        goodsRepository.removeGoodsFromTeamByNumbers(teamId, numbers)
    }
}
