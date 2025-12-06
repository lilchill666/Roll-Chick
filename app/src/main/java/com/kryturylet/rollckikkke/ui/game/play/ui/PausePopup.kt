package com.kryturylet.rollckikkke.ui.game.play.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kryturylet.rollckikkke.R
import com.kryturylet.rollckikkke.ui.component.button.AppSecondaryBtn
import com.kryturylet.rollckikkke.ui.component.container.AppContainerBox

@Composable
fun PausePopup(onResume: () -> Unit, onHome: () -> Unit, onRestart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f)),
        contentAlignment = Alignment.Center
    ) {
        AppContainerBox(
            resId = R.drawable.el20,
            modifier = Modifier
                .align(Alignment.Center)
                .wrapContentSize(),
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppSecondaryBtn("Home", onClick = { onHome() })
                AppSecondaryBtn("Restart", onClick = { onRestart() })
                AppSecondaryBtn("Resume", onClick = { onResume() })
            }
        }
    }
}