package com.kryturylet.rollckikkke.ui.sdkScreens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kryturylet.rollckikkke.R

@Composable
fun NoConnection(click : () -> Unit) {
    BackHandler { }
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.8F)
                .fillMaxHeight(0.4F)
                .align(Alignment.Center)
        ) {
            Image(
                painter = painterResource(R.drawable.el20),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = "No connection\nTap the button to retry"
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth(0.6F)
                .fillMaxHeight(0.15F)
                .align(Alignment.BottomCenter)
                .offset(y = (-20).dp)
                .clickable(true) { click() }
        ) {
            Image(
                painter = painterResource(R.drawable.el21),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = "Reconnect"
            )
        }
    }
}