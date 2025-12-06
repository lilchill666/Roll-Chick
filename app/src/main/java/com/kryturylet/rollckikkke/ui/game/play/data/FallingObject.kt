package com.kryturylet.rollckikkke.ui.game.play.data

data class FallingObject(
    val id: String,
    var x: Float,
    var y: Float,
    val width: Float,
    val height: Float,
    val config: FallingObjectConfig
)
