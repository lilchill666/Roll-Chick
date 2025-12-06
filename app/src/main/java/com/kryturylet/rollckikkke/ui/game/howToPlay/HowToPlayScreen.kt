package com.kryturylet.rollckikkke.ui.game.howToPlay

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kryturylet.rollckikkke.ui.component.button.AppIconBtn
import com.kryturylet.rollckikkke.ui.component.container.AppContainerBox
import com.kryturylet.rollckikkke.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

@Composable
fun HowToPlayScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize()) {
        Column(modifier = modifier.fillMaxSize()) {
            AppIconBtn(
                resId = R.drawable.el13,
                onClick = { navHostController.popBackStack() },
                modifier = modifier.padding(32.dp)
            )
            Spacer(modifier.height(16.dp))
            AppContainerBox(
                resId = R.drawable.el20,
                innerPadding = PaddingValues(top = 80.dp, bottom = 60.dp, start = 50.dp, end = 60.dp),
                modifier = modifier.weight(1.0f).align(Alignment.CenterHorizontally)
            ) {
                Column {
                    Text(
                        text = "HOW TO PLAY",
                        fontFamily = FontFamily(Font(R.font.font)),
                        color = Color.White,
                        fontSize = 22.sp,
                        style = TextStyle(
                            shadow = Shadow(
                                Color.Black.copy(alpha = 0.5f),
                                offset = Offset(4f, 4f),
                                blurRadius = 8.0f
                            )
                        ),
                        textAlign = TextAlign.Center,
                        modifier = modifier.fillMaxWidth()
                    )
                    Spacer(modifier.height(12.dp))
                    Text(
                        text = """
                            1. Catch the Right Objects!
                               Move the player left or right to catch falling objects. 
                               - Regular objects give +1 point.
                               - Danger objects end the game immediately.
                        
                            2. Reach the Target Score!
                               Each level has a required score to complete. Try to collect enough points before hitting a danger object.
                        
                            3. Avoid Danger!
                               If you catch a danger object, the game is over — be careful!
                        
                            Master your timing, dodge the dangers, and become the ultimate collector!
                        """.trimIndent(),
                        fontFamily = FontFamily(Font(R.font.font)),
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = modifier.fillMaxWidth()
                    )
                }
            }
            Spacer(modifier.height(32.dp))
        }
    }
}