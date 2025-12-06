package com.kryturylet.rollckikkke.ui.game

import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kryturylet.rollckikkke.ui.game.play.ui.GameScreen
import com.kryturylet.rollckikkke.ui.ScreenOrientation
import com.kryturylet.rollckikkke.ui.game.howToPlay.HowToPlayScreen
import com.kryturylet.rollckikkke.ui.game.leaderboard.LeaderboardScreen
import com.kryturylet.rollckikkke.ui.game.main.MainScreen
import com.kryturylet.rollckikkke.ui.game.navigation.Screen
import com.kryturylet.rollckikkke.ui.setOrientation

@Composable
fun GameNavHost(list: Any?) {
    val navController = rememberNavController()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        setOrientation(context, ScreenOrientation.Portrait)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Screen.Menu.route,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            composable(Screen.Menu.route) {
                MainScreen(navController, list = list)
            }
            composable(Screen.Leaderboard.route) {
                LeaderboardScreen(navController)
            }
            composable(Screen.HowToPlay.route) {
                HowToPlayScreen(navController)
            }
            composable(Screen.Game.route) {
                GameScreen(navController)
            }
        }
    }
}