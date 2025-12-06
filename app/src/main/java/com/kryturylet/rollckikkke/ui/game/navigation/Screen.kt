package com.kryturylet.rollckikkke.ui.game.navigation

sealed class Screen(val route: String) {
    data object Menu : Screen("mbjbn8hb89494b8hb94h94bneunvuifev79832fg738")
    data object Leaderboard : Screen("zYOmsVzmmGkDsdmFSMo5eSmXqbZU6wV9m5nMkhcRlU7yzSs70w")
    data object Game : Screen("6JWqhUrGELXkYpN4vaT5fdpxQz3t2UHENcy2EauaBBmnZOTm2c")
    data object HowToPlay : Screen("oQO1ohN0pOlSAAWWGM4OIeF5eI8AevcmZ3tLL8GWadwm7pS6ed")
}