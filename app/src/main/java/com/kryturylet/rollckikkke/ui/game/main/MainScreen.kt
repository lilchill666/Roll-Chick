package com.kryturylet.rollckikkke.ui.game.main

import android.util.Log
import android.view.View
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.UiComposable
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.kryturylet.rollckikkke.R
import com.kryturylet.rollckikkke.gray.wevView.AppWebView
import com.kryturylet.rollckikkke.ui.component.button.AppIconBtn
import com.kryturylet.rollckikkke.ui.component.button.AppPrimaryBtn
import com.kryturylet.rollckikkke.ui.game.navigation.Screen
import com.kryturylet.rollckikkke.ui.sdkScreens.LoadingUI

@Suppress("COMPOSE_APPLIER_CALL_MISMATCH")
@Composable
fun MainScreen(navHostController: NavHostController, modifier: Modifier = Modifier, list : Any?) {
    val showLoading = remember { mutableStateOf(false) }
    val showPolicy = remember { mutableStateOf(false) }
    val activity = LocalActivity.current
    if (showPolicy.value) {
        Surface(modifier = Modifier.fillMaxSize()) {
            AndroidView(
                factory = {
                    (AppWebView().getView(list) { v, _ ->
                        showLoading.value = false
                        (activity as ComponentActivity?)?.onBackPressedDispatcher?.addCallback {
                            if ((v as WebView?)!!.canGoBack()) {
                                (v as WebView?)!!.goBack()
                            } else {
                                showPolicy.value = false
                            }
                        }
                    } as View).apply {
                        (this as WebView).loadUrl("https://google.com")
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
            if (showLoading.value) {
                AsyncImage(
                    model = R.drawable.el2,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                LoadingUI()
            }
        }
    } else {
        Box(modifier = modifier.fillMaxSize()) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
                modifier = modifier
                    .fillMaxWidth(0.85f)
                    .padding(top = 32.dp)
                    .align(Alignment.TopCenter)
            ) {

                Column {
                    AppIconBtn(
                        resId = R.drawable.el15,
                        onClick = { navHostController.navigate(Screen.HowToPlay.route) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    AppIconBtn(
                        resId = R.drawable.el12,
                        onClick = { navHostController.navigate(Screen.Leaderboard.route) }
                    )
                }

                AppIconBtn(
                    resId = R.drawable.el16,
                    onClick = { activity!!.finish() }
                )
            }

            Image(
                painter = painterResource(R.drawable.el11),
                contentDescription = "Logo",
                contentScale = ContentScale.Fit,
                modifier = modifier.fillMaxWidth(0.8f).align(Alignment.Center)
            )

            AppPrimaryBtn(
                title = "PLAY",
                onClick = { navHostController.navigate(Screen.Game.route) },
                modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
                    .height(100.dp)
            )

            AppPrimaryBtn(
                title = "POLICY",
                onClick = {
                    showLoading.value = true
                    showPolicy.value = true
                },
                modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 148.dp)
                    .height(100.dp)

            )

            BackHandler { }
        }
    }
}