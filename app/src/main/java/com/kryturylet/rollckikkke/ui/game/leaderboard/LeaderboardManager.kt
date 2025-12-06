package com.kryturylet.rollckikkke.ui.game.leaderboard

import com.kryturylet.rollckikkke.gray.getValue
import com.kryturylet.rollckikkke.gray.saveValue

object LeaderboardManager {
    fun getLeaderboard(userData: Pair<String, Long>): Map<String, Long> {
        val opponents = getValue("leaderboard_opponents", null) as? Map<String, Long> ?: run {
            val generated = generateRandomOpponents()
            saveValue("leaderboard_opponents", generated)
            generated
        }

        val fullLeaderboard = opponents + userData

        return fullLeaderboard.entries
            .sortedByDescending { it.value }
            .take(10)
            .associate { it.toPair() }
    }

    fun generateRandomOpponents(): Map<String, Long> {
        val names = listOf(
            "zyzz", "kira", "venomz", "niko", "jaxon", "riley", "skye", "blitz", "lucky", "furyx",
            "ghosty", "mira", "viktor", "rayz", "nova", "s0ul", "clyde", "arwen", "zero", "nexus"
        ).shuffled().take(9)

        return names.associateWith { (1000..5000).random().toLong() }
    }
}