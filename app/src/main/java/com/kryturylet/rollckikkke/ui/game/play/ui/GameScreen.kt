package com.kryturylet.rollckikkke.ui.game.play.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.kryturylet.rollckikkke.ui.component.button.AppIconBtn
import com.kryturylet.rollckikkke.ui.game.play.data.Player
import com.kryturylet.rollckikkke.ui.game.play.vm.GameViewModel
import com.kryturylet.rollckikkke.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

@Composable
fun GameScreen(
    navHostController: NavHostController
) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.toFloat()
    val screenHeight = configuration.screenHeightDp.toFloat()

    val viewModel: GameViewModel = viewModel(
        factory = GameViewModel.provideFactory(screenWidth, screenHeight)
    )

    val state by viewModel.gameState.collectAsState()
    val isPaused by viewModel.isPaused.collectAsState()

    GameLifecycleManager(onPause = viewModel::togglePause)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(id = R.drawable.el2),
            contentDescription = "Application background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        PlayerItem(
            player = state.player,
            isPaused = isPaused,
            isGameOver = state.isGameOver,
            screenWidth = screenWidth,
            onMove = viewModel::movePlayer
        )

        state.fallingObjects.forEach { obj ->
            key(obj.id) {
                Image(
                    painter = painterResource(id = obj.config.drawableRes),
                    contentDescription = null,
                    modifier = Modifier
                        .offset(x = obj.x.dp, y = obj.y.dp)
                        .size(obj.width.dp, obj.height.dp)
                )
            }
        }

        Row(
            Modifier
                .align(Alignment.TopCenter)
                .padding(top = 24.dp, start = 24.dp, end = 24.dp)
                .fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically
        ) {
            Text(
                text = "Score: ${state.score}",
                color = Color.White,
                fontFamily = FontFamily(Font(R.font.font)),
                fontSize = 24.sp
            )


            AppIconBtn(
                resId = R.drawable.el13,
                onClick = { viewModel.togglePause() },
                size = DpSize(64.dp, 64.dp),
            )
        }

        BackHandler {
            navHostController.popBackStack()
            viewModel.togglePause()
        }

        if (isPaused && !state.isGameOver) {
            PausePopup(
                onHome = { navHostController.popBackStack() },
                onResume = { viewModel.togglePause() },
                onRestart = { viewModel.resetGame() })
        }

        if (state.isGameOver) {
            GameOverPopup(
                state.score.toLong(),
                onHome = { navHostController.popBackStack() },
                onRestart = { viewModel.resetGame() })

        }
    }
}

@Composable
fun PlayerItem(
    player: Player,
    isPaused: Boolean,
    isGameOver: Boolean,
    screenWidth: Float,
    onMove: (Float) -> Unit
) {
    var currentX by remember { mutableFloatStateOf(player.x) }
    var isMoving by remember { mutableStateOf(false) }
    val maxX = screenWidth - player.width

    val jumpY = remember { Animatable(0f) }

    LaunchedEffect(isMoving && !isPaused && !isGameOver) {
        if (isMoving && !isPaused && !isGameOver) {
            while (true) {
                jumpY.animateTo(
                    targetValue = -20f,
                    animationSpec = tween(durationMillis = 300, easing = LinearEasing)
                )
                jumpY.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 300, easing = LinearEasing)
                )
            }
        } else {
            jumpY.snapTo(0f)
        }
    }

    LaunchedEffect(player.x) {
        currentX = player.x
    }

    Image(
        painter = painterResource(R.drawable.el7),
        contentDescription = "Player",
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .graphicsLayer { translationY = jumpY.value }
            .offset(x = currentX.dp, y = player.y.dp)
            .size(player.width.dp, player.height.dp)
            .pointerInput(isPaused, isGameOver) {
                detectDragGestures(
                    onDragStart = { isMoving = true },
                    onDragEnd = { isMoving = false },
                    onDragCancel = { isMoving = false },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        if (!isPaused && !isGameOver) {
                            val newX = (currentX + dragAmount.x).coerceIn(0f, maxX)
                            currentX = newX
                            onMove(newX)
                        }
                    }
                )
            }
    )
}





