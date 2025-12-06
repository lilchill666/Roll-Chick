package com.kryturylet.rollckikkke.ui.sdkScreens

import android.content.ContextWrapper
import android.provider.Settings
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.kryturylet.rollckikkke.gray.compose.BuildLinkFlow
import com.kryturylet.rollckikkke.gray.compose.SavedLinkFlow
import com.kryturylet.rollckikkke.gray.compose.WhiteFlow
import com.kryturylet.rollckikkke.gray.savedLink.LinkEntity
import com.kryturylet.rollckikkke.gray.savedLink.Retrieve
import com.kryturylet.rollckikkke.gray.savedLink.Save
import com.kryturylet.rollckikkke.gray.state.StatesHolder

@Composable
fun Loading(
    list : MutableList<Any?>?,
    grayCanBeLaunched : MutableState<Boolean>
) {
    val showLoading = remember { mutableStateOf(true) }
    val added = remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        repeat(3) {
            list!!.add(mutableStateOf(false))
            added.value = true
        }
    }
    if (added.value) {
        if (
            try {
                (list!![3] as MutableState<Boolean>?)!!.value
            } catch (_ : Exception) {
                false
            }
        ) {
            LaunchedEffect(Unit) {
                list!!.add(mutableStateOf(false))
            }
            if (grayCanBeLaunched.value) {
                BuildLinkFlow(list, showLoading)
            }
        }
        if (
            try {
                (list!![4] as MutableState<Boolean>?)!!.value
            } catch (_ : Exception) {
                false
            }
        ) {
            SavedLinkFlow(list, showLoading)
        }
        if (
            try {
                (list!![5] as MutableState<Boolean>?)!!.value
            } catch (_ : Exception) {
                false
            }
        ) {
            WhiteFlow(list)
        }
        BackHandler { }
        LaunchedEffect(Unit) {
            if (
                try {
                    Integer.parseInt(
                        Settings.Global.getInt(
                            ((list!![0] as StatesHolder?)!!.context as ContextWrapper?)!!.contentResolver,
                            "adb_enabled",
                            0
                        ).toString()
                    ) == "0".toInt()
                } catch (_ : Exception) {
                    false
                }
            ) {
                (list!![2] as LinkEntity?)!!.linkRetrieve = Retrieve(list).retrieveLinkAndDoNextAction()
                (list[2] as LinkEntity?)!!.linkSave = Save()
            } else {
                (list!![5] as MutableState<Boolean>?)!!.value = true
            }
        }
        if (showLoading.value) {
            LoadingUI()
        }
    }
}

