package com.kryturylet.rollckikkke.gray.compose

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.kryturylet.rollckikkke.gray.state.StatesHolder

@Composable
fun WhiteFlow(list : Any?) {
    LaunchedEffect(Unit) {
        ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.loadingState.value = false
        ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.showGame.value = true
    }
}