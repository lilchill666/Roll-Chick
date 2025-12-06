package com.kryturylet.rollckikkke.ui.game.play.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.kryturylet.rollckikkke.ui.game.play.data.FallingObject
import com.kryturylet.rollckikkke.ui.game.play.data.FallingObjectType
import com.kryturylet.rollckikkke.ui.game.play.data.Player
import com.kryturylet.rollckikkke.ui.game.play.data.getFallingObjectAssets
import com.kryturylet.rollckikkke.ui.game.play.state.GameState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.random.Random

class GameViewModel(
    private val screenWidth: Float,
    private val screenHeight: Float
) : ViewModel() {

    private val _gameState = MutableStateFlow(
        GameState(
            fallingObjects = emptyList(),
            player = Player(
                x = screenWidth / 2,
                y = screenHeight - 150f,
                width = 100f,
                height = 100f
            ),
            score = 0,
            isGameOver = false
        )
    )
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private var lastSpawnTime = System.currentTimeMillis()
    private var gameLoopJob: Job? = null

    init {
        startGameLoop()
    }

    private fun startGameLoop() {
        gameLoopJob?.cancel()
        gameLoopJob = viewModelScope.launch {
            while (true) {
                if (!_isPaused.value && !_gameState.value.isGameOver) {
                    updateGameState()
                }
                delay(16L)
            }
        }
    }

    private fun updateGameState() {
        val state = _gameState.value
        val now = System.currentTimeMillis()
        val spawnDelay = 1000L
        val newObjects = state.fallingObjects.toMutableList()

        if (now - lastSpawnTime >= spawnDelay) {
            newObjects.add(spawnFallingObject())
            lastSpawnTime = now
        }

        var score = state.score
        var isGameOver = false

        val updatedObjects = newObjects.mapNotNull { obj ->
            val newY = obj.y + obj.config.speed
            if (newY > screenHeight + obj.height) return@mapNotNull null

            val moved = obj.copy(y = newY)
            if (collides(moved, state.player)) {
                when (obj.config.type) {
                    FallingObjectType.REGULAR -> score += 1
                    FallingObjectType.DANGER -> {
                        isGameOver = true
                        return@mapNotNull null
                    }
                }
                return@mapNotNull null
            }
            moved
        }

        _gameState.value = state.copy(
            fallingObjects = updatedObjects,
            score = score,
            isGameOver = isGameOver,
        )
    }

    fun movePlayer(newX: Float) {
        _gameState.update { state ->
            state.copy(
                player = state.player.copy(
                    x = newX.coerceIn(0f, screenWidth - state.player.width)
                )
            )
        }
    }

    fun togglePause() {
        _isPaused.value = !_isPaused.value
    }

    fun resetGame() {
        _gameState.value = GameState(
            player = Player(
                x = screenWidth / 2,
                y = screenHeight - 150f,
                width = 100f,
                height = 100f
            ),
            fallingObjects = emptyList(),
            score = 0,
            isGameOver = false
        )
        lastSpawnTime = System.currentTimeMillis()
        _isPaused.value = false
    }

    private fun spawnFallingObject(): FallingObject {
        val config = getFallingObjectAssets().random()
        val size = when (config.type) {
            FallingObjectType.REGULAR -> 100f
            FallingObjectType.DANGER -> 80f
        }
        val x = Random.nextFloat() * (screenWidth - size)
        return FallingObject(
            id = UUID.randomUUID().toString(),
            x = x,
            y = -size,
            width = size,
            height = size,
            config = config
        )
    }

    private fun collides(obj: FallingObject, player: Player): Boolean {
        val marginX = player.width * 0.25f
        val marginY = player.height * 0.25f

        val playerLeft = player.x + marginX
        val playerRight = player.x + player.width - marginX
        val playerTop = player.y + marginY
        val playerBottom = player.y + player.height - marginY

        return obj.x < playerRight &&
                obj.x + obj.width > playerLeft &&
                obj.y < playerBottom &&
                obj.y + obj.height > playerTop
    }

    companion object {
        fun provideFactory(
            gameWidth: Float,
            gameHeight: Float
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return GameViewModel(gameWidth, gameHeight) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
    }
}





