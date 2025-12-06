package com.kryturylet.rollckikkke.ui.game.play.data

data class FallingObjectConfig(
    val drawableRes: Int,
    val speed: Int,
    val type: FallingObjectType,
    val multiplier: Float = 1f
)