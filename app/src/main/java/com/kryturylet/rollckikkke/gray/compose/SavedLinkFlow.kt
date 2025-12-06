package com.kryturylet.rollckikkke.gray.compose

import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebView
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.core.view.children
import androidx.lifecycle.lifecycleScope
import com.kryturylet.rollckikkke.gray.savedLink.LinkEntity
import com.kryturylet.rollckikkke.gray.savedLink.Save
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import com.kryturylet.rollckikkke.gray.wevView.AppWebView
import com.onesignal.OneSignal
import kotlinx.coroutines.launch

@Composable
fun SavedLinkFlow(list: Any?, showLoading : MutableState<Boolean>) {
    LaunchedEffect(Unit) {
        var oneTime = true
        val view : Any? = AppWebView().getView(list) { v, s ->
            (v?.context as ComponentActivity?)!!.lifecycleScope.launch {
                CookieManager.getInstance().flush()
            }
            if (oneTime) {
                oneTime = false
                showLoading.value = oneTime
                ((list as MutableList<Any?>?)!![1] as MutableState<Boolean>?)!!.value = oneTime
                ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.findViewById<View>(
                    android.R.id.content
                ) as ViewGroup).addView(
                    v,
                    FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                    )
                )
                ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!::class.java.methods.find {
                    it.name == "setRequestedOrientation"
                }?.invoke(((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?))!!, "10".toInt()))
                (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.onBackPressedDispatcher.addCallback {
                    with(
                        ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?))!!.findViewById<ViewGroup>(android.R.id.content).children.find {
                            it is WebView
                        }
                    ) {
                        if ((this as WebView?)!!.canGoBack()) {
                            (this as WebView?)!!.goBack()
                        }
                    }
                }
            }
        }
        view!!::class.java.methods.find {
            it.name == "loadUrl"
        }!!.invoke(view,  (((list as MutableList<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!![0])
    }
}