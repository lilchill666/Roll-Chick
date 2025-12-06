package com.kryturylet.rollckikkke.ui.game.leaderboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
import com.kryturylet.rollckikkke.gray.getValue

@Composable
fun LeaderboardScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf(getValue("profile_name", "You") as String) }
    var score by remember { mutableLongStateOf(getValue("best_score", 0L) as Long) }

    Box(modifier.fillMaxSize()) {
        Column(modifier = modifier.fillMaxWidth()) {
            AppIconBtn(
                resId = R.drawable.el13,
                onClick = { navHostController.popBackStack() },
                modifier = modifier
                    .align(Alignment.Start)
                    .padding(32.dp)
            )
            AppContainerBox(
                resId = R.drawable.el20,
                innerPadding = PaddingValues(top = 80.dp, bottom = 60.dp, start = 50.dp, end = 60.dp),
                modifier = modifier
                    .align(Alignment.CenterHorizontally)
                    .weight(1.0f)
                    .padding(vertical = 32.dp)
            ) {
                val leaderboard = LeaderboardManager.getLeaderboard(Pair(name, score))
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "LEADERBOARD",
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
                    leaderboard.entries.forEachIndexed { index, entry ->
                        LeaderboardItem(
                            position = index + 1,
                            name = entry.key,
                            score = entry.value,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
            Spacer(modifier.height(48.dp))
        }
    }
}

@Composable
fun LeaderboardItem(position: Int, name: String, score: Long, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(
                id = R.drawable.el23
            ),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(vertical = 8.dp)
                .align(Alignment.Center)
        ) {
            Text(
                text = position.toString(),
                fontFamily = FontFamily(Font(R.font.font)),
                fontSize = 16.sp,
                color = Color.White
            )
            Text(
                text = name.toString(),
                fontFamily = FontFamily(Font(R.font.font)),
                fontSize = 16.sp,
                color = Color.White
            )
            Text(
                text = score.toString(),
                fontFamily = FontFamily(Font(R.font.font)),
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.offset(x = (-16).dp)
            )
        }
    }
}