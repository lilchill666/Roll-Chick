package com.kryturylet.rollckikkke.ui.game.play.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kryturylet.rollckikkke.ui.component.button.AppIconBtn
import com.kryturylet.rollckikkke.ui.component.button.AppPrimaryBtn
import com.kryturylet.rollckikkke.ui.component.container.AppContainerBox
import com.kryturylet.rollckikkke.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.kryturylet.rollckikkke.gray.getValue
import com.kryturylet.rollckikkke.gray.saveValue

@Composable
fun GameOverPopup(score: Long, onHome: () -> Unit, onRestart: () -> Unit) {
    var best by remember { mutableLongStateOf(getValue("best_score", 0L) as Long) }
    if (score > best) {
        best = score.toLong()
        saveValue("best_score", best)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f)),
        contentAlignment = Alignment.Center
    ) {
        AppIconBtn(
            resId = R.drawable.el13, onClick = { onHome() }, modifier = Modifier
                .padding(32.dp)
                .align(
                    Alignment.TopStart
                )
        )

        AppContainerBox(
            resId = R.drawable.el20,
            modifier = Modifier
                .align(Alignment.Center)
                .wrapContentHeight(),
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                Text(
                    text = "GAME OVER!",
                    fontSize = 24.sp,
                    fontFamily = FontFamily(Font(R.font.font)),
                    color = Color.White
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "SCORE: $score",
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.font)),
                    color = Color.White
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "BEST: $best",
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.font)),
                    color = Color.White
                )
            }
        }
        AppPrimaryBtn(
            title = "RESTART",
            onClick = { onRestart() },
            modifier = Modifier
                .padding(bottom = 32.dp)
                .align(Alignment.BottomCenter)
        )
    }
}