package com.kryturylet.rollckikkke.ui.sdkScreens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kryturylet.rollckikkke.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun LoadingUI() {
    val infiniteTransition = rememberInfiniteTransition()
    val scope = rememberCoroutineScope()
    var progress by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(key1 = Unit) {
        infinityLoaderProgress(scope) { currentProgress ->
            progress = currentProgress
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        Text(
            text = "${progress.roundToInt()}%",
            color = Color(0xFFF6F6F6),
            fontSize = 48.sp,
            modifier = Modifier.align(Alignment.Center),
            style = TextStyle(fontWeight = FontWeight.Bold)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 44.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(311.dp)
                    .height(36.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress / 100f)
                        .height(36.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF143567),
                                    Color(0xFF333746)
                                )
                            ),
                            RoundedCornerShape(20.dp)
                        )
                )
            }
        }
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.Center)
        ) {
            val density = LocalDensity.current
            val resources = listOf(
                R.drawable.el17,
                R.drawable.el18,
                R.drawable.el19,
                R.drawable.el17,
                R.drawable.el18,
                R.drawable.el19,
                R.drawable.el17,
                R.drawable.el18,
                R.drawable.el19,
                R.drawable.el7
            )
            resources.forEachIndexed { index, resourceId ->
                val angle = (360f / resources.size) * index
                val itemRotation by infiniteTransition.animateFloat(
                    initialValue = angle,
                    targetValue = angle + 360f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(3000, easing = LinearEasing),
                        repeatMode = RepeatMode.Restart
                    ), label = ""
                )
                val radius = 120.dp
                val radiusPx = with(density) { radius.toPx() }
                val x = (radiusPx * cos(Math.toRadians(itemRotation.toDouble()))).toFloat()
                val y = (radiusPx * sin(Math.toRadians(itemRotation.toDouble()))).toFloat()
                Image(
                    painter = painterResource(id = resourceId),
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .offset {
                            IntOffset(
                                x = x.roundToInt(),
                                y = y.roundToInt()
                            )
                        }
                        .align(Alignment.Center),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

private fun infinityLoaderProgress(scope: CoroutineScope, currentProgress: (Float) -> Unit) {
    scope.launch {
        repeat(1000) {
            val delayTime = ((it / 10).coerceAtLeast(1) * 1.75f).toLong()
            if ((it / 10) >= 90) delay(((it / 10) * 5).toLong())
            else delay(delayTime)
            currentProgress(it.toFloat() / 10)
        }
    }
}