package com.kryturylet.rollckikkke

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updatePadding
import coil3.compose.AsyncImage
import com.kryturylet.rollckikkke.gray.getValue
import com.kryturylet.rollckikkke.gray.savedLink.LinkEntity
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import com.kryturylet.rollckikkke.ui.game.GameNavHost
import com.kryturylet.rollckikkke.ui.sdkScreens.Loading
import kotlinx.coroutines.delay

class AppActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        window.decorView.setBackgroundColor(Color.BLACK)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                hide(WindowInsetsCompat.Type.systemBars())
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { v, i ->
            val systemBarsInsets = i.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.updatePadding(
                left = systemBarsInsets.left,
                bottom = systemBarsInsets.bottom,
                top = systemBarsInsets.top,
                right = systemBarsInsets.right
            )
            WindowInsetsCompat.CONSUMED
        }
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalActivity.current
            val background = remember { mutableStateOf(true) }
            if (background.value) {
                AsyncImage(
                    model = R.drawable.el2,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            LaunchedEffect(Unit) {
                this@AppActivity::class.java.methods.find {
                    it.name == "setRequestedOrientation"
                }!!.invoke(this@AppActivity, 1)
            }
            val statesHolder = remember { StatesHolder(context) }
            val list : MutableList<Any?> = remember {
                mutableListOf( //3 - build, 4 - saved, 5 - white
                    statesHolder,
                    background,
                    LinkEntity(null, null, null)
                )
            }
            val grayCanBeLaunched = remember { mutableStateOf(false) }
            if (statesHolder.loadingState.value) {
                Loading(list, grayCanBeLaunched)
                LaunchedEffect(Unit) {
                    while (
                        with(
                            (getValue(
                                "vnjn3829890fbn2",
                                -1L
                            ) as Long?)!!
                        ) {
                            this == -1L || System.currentTimeMillis() <= this
                        }
                    ) {
                        delay(20)
                    }
                    grayCanBeLaunched.value = true
                }
            }
            if (statesHolder.showGame.value) {
                GameNavHost(list)
            }
        }
    }
}