package com.kryturylet.rollckikkke.ui.game.play.data

import com.kryturylet.rollckikkke.R

fun getFallingObjectAssets(): List<FallingObjectConfig> {
    return listOf(
        FallingObjectConfig(R.drawable.el17, speed = 2, type = FallingObjectType.REGULAR),
        FallingObjectConfig(R.drawable.el18, speed = 3, type = FallingObjectType.REGULAR),
        FallingObjectConfig(R.drawable.el19, speed = 4, type = FallingObjectType.REGULAR),
        FallingObjectConfig(R.drawable.el17, speed = 5, type = FallingObjectType.REGULAR),
        FallingObjectConfig(R.drawable.el18, speed = 6, type = FallingObjectType.REGULAR),
        FallingObjectConfig(R.drawable.el19, speed = 7, type = FallingObjectType.REGULAR),

        FallingObjectConfig(R.drawable.el3, speed = 1, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el4, speed = 2, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el5, speed = 3, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el6, speed = 4, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el3, speed = 5, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el4, speed = 6, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el5, speed = 7, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el6, speed = 8, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el3, speed = 9, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el4, speed = 10, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el5, speed = 10, type = FallingObjectType.DANGER),
        FallingObjectConfig(R.drawable.el6, speed = 10, type = FallingObjectType.DANGER)
    )
}

