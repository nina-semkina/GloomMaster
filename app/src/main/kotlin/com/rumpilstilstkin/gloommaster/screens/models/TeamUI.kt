package com.rumpilstilstkin.gloommaster.screens.models

import androidx.compose.runtime.Immutable
import com.rumpilstilstkin.gloommaster.domain.entity.DifficultyLevel
import com.rumpilstilstkin.gloommaster.domain.entity.Prosperity
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class TeamUI(
    val teamId: Int,
    val teamLevel: Int,
    val teamName: String,
    val teamReputation: Int,
    val prosperity: Prosperity,
    val shopDiscount: Int,
    val teamAchievements: String,
    val globalAchievements: String,
    val teamScenario: ImmutableList<ShortScenarioUI>,
    val hasActiveScenario: Boolean,
    val churchValue: Int,
    val churchValueForNextProsperity: Int,
) {
    companion object {
        fun fixture() =
            TeamUI(
                teamId = 1,
                teamLevel = 3,
                teamName = "Team 1",
                teamReputation = 1,
                prosperity = Prosperity.fixture(),
                teamAchievements = "Achievement 1, Achievement 2",
                globalAchievements = "Achievement 1, Achievement 2",
                shopDiscount = 0,
                teamScenario =
                    persistentListOf(
                        ShortScenarioUI.fixture(1),
                        ShortScenarioUI.fixture(2),
                    ),
                hasActiveScenario = true,
                churchValue = 0,
                churchValueForNextProsperity = 150,
            )
    }
}

data class ShortTeamInfoUi(
    val teamId: Int,
    val teamName: String,
    val level: DifficultyLevel,
) {
    companion object {
        fun fixture(
            name: String = "TeamName",
            teamId: Int = 1,
            level: DifficultyLevel = DifficultyLevel.NORMAL,
        ) = ShortTeamInfoUi(
            teamId = teamId,
            teamName = name,
            level = level,
        )
    }
}
