package com.kryturylet.rollckikkke.gray.state

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

class StatesHolder(val context: Any?) {
    val loadingState = mutableStateOf(true)
    val connectedState = mutableStateOf(true)
    val showGame = mutableStateOf(false)
//    var list : Any? = null
//    fun addState(state : Any?) {
//        if (list == null) {
//            list = mutableListOf<Any?>()
//        }
//        (list as MutableList<Any?>?)!!.add(state)
//    }
}