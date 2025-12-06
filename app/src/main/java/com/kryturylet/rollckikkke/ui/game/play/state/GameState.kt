package com.kryturylet.rollckikkke.ui.game.play.state

import com.kryturylet.rollckikkke.ui.game.play.data.FallingObject
import com.kryturylet.rollckikkke.ui.game.play.data.Player

data class GameState(
    val player: Player,
    val fallingObjects: List<FallingObject>,
    val score: Int,
    val isGameOver: Boolean
)


