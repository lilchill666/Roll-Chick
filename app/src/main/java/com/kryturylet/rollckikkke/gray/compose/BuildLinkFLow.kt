package com.kryturylet.rollckikkke.gray.compose

import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.util.Base64
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebView
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.core.view.children
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.android.installreferrer.api.InstallReferrerClient
import com.android.installreferrer.api.InstallReferrerStateListener
import com.kryturylet.rollckikkke.App
import com.kryturylet.rollckikkke.gray.linkBuild.LinkBuild
import com.kryturylet.rollckikkke.gray.savedLink.LinkEntity
import com.kryturylet.rollckikkke.gray.savedLink.Save
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import com.kryturylet.rollckikkke.gray.wevView.AppWebView
import com.kryturylet.rollckikkke.ui.sdkScreens.NoConnection
import com.onesignal.OneSignal
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.suspendCoroutine


@Composable
fun BuildLinkFlow(list : Any?, showLoading : MutableState<Boolean>) {
    val pushLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { }
    val activity = LocalActivity.current as AppCompatActivity
    val launchUrlLoading = remember { mutableStateOf(false) }
    LaunchedEffect(launchUrlLoading.value) {
        if (launchUrlLoading.value) {
            launchUrlLoading.value = false
            ((((list as MutableList<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any?>?)!!.last() as suspend () -> Unit).invoke()
        }
    }
    if (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.connectedState.value.not()) {
        val isClickedOnce = remember { mutableStateOf(true) }
        NoConnection {
            if (isClickedOnce.value) {
                isClickedOnce.value = false
                (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.lifecycleScope.launch {
                    if (
                        withContext(Dispatchers.IO) {
                            ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.applicationContext as App).isConnected().length > "10".toInt()
                        }
                    ) {
                        showLoading.value = true
                        ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.connectedState.value = true
                        launchUrlLoading.value = true
                    } else {
                        Toast.makeText(
                            (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!,
                            "No connection!",
                            Toast.LENGTH_SHORT
                        ).show()
                        isClickedOnce.value = true
                    }
                }
            }
        }
    }
    LaunchedEffect(Unit) {
        var gadid : Any? = null
        var oneTime = true
        val view : Any? = AppWebView().getView(list) { v, s ->
            (v?.context as ComponentActivity?)!!.lifecycleScope.launch {
                CookieManager.getInstance().flush()
            }
            if (oneTime) {
                oneTime = false
                if (s!!.contains("http://rollchick.info")) {
                    ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.loadingState.value = false
                    ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.showGame.value = true
                    ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!::class.java.methods.find {
                        it.name == "setRequestedOrientation"
                    }?.invoke(((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?))!!, "1".toInt()))
                    (((list as MutableList<Any?>?)!![2] as LinkEntity?)!!.linkSave as Save?)!!.saveLink(
                        "adaddndn742919voadvm"
                    )
                } else {
                    (((list as MutableList<Any?>?)!![2] as LinkEntity?)!!.linkSave as Save?)!!.saveLink(
                        v::class.java.methods.find {
                            it.name == "getUrl"
                        }!!.invoke(v)!!.toString()
                    )
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        if ((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.checkSelfPermission(
                                "android.permission.POST_NOTIFICATIONS"
                            ) != PackageManager.PERMISSION_GRANTED
                        ) {
                            pushLauncher.launch("android.permission.POST_NOTIFICATIONS")
                        }
                    }
                    OneSignal.initWithContext((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?)!!)
                    OneSignal.setExternalUserId(gadid.toString())
                    OneSignal.setAppId("9e0acfaf-34ac-4943-b2c9-425c6bd715cb")
                    showLoading.value = oneTime
                    (list[1] as MutableState<Boolean>?)!!.value = oneTime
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
        }
        var urlList = mutableListOf<Any?>()
        LinkBuild().build(list).forEachIndexed { i, v ->
            if (i != 0) {
                if (i == 4) {
                    gadid = String(Base64.decode(v.toString(), Base64.NO_WRAP))
                }
                urlList.add(v)
            }
        }
        urlList = urlList.reversed().toMutableList()
        val finalUrl =
            String(Base64.decode(urlList[0].toString(), Base64.NO_WRAP)) +
            String(Base64.decode(urlList[1].toString(), Base64.NO_WRAP)) +
            String(Base64.decode(urlList[2].toString(), Base64.NO_WRAP)) +
            String(Base64.decode(urlList[3].toString(), Base64.NO_WRAP)) +
            "=${Uri.encode(String(Base64.decode(urlList[4].toString(), Base64.NO_WRAP)))}" +
            "&${String(Base64.decode(urlList[6].toString(), Base64.NO_WRAP))}" +
            "=${Uri.encode(String(Base64.decode(urlList[7].toString(), Base64.NO_WRAP)))}" + run {
                val stringBuilder = StringBuilder()
                val map = (urlList[5] as MutableMap<String, Any?>?)
                val ref = suspendCoroutine {
                    with(InstallReferrerClient.newBuilder((((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!).build()) {
                        this.startConnection(
                            object : InstallReferrerStateListener {
                                override fun onInstallReferrerSetupFinished(p0: Int) {
                                    if (p0 == "0".toInt()) {
                                        try {
                                            it.resumeWith(Result.success(this@with.installReferrer.installReferrer))
                                        } catch (_: Exception) {
                                            it.resumeWith(Result.success("null"))
                                        } finally {
                                            this@with.endConnection()
                                        }
                                    } else {
                                        it.resumeWith(Result.success("null"))
                                    }
                                }

                                override fun onInstallReferrerServiceDisconnected() = Unit
                            }
                        )
                    }
                }
                if (map == null) {
                    if (ref == "null") {
                        stringBuilder.append("&sub1=organic&sub2=organic&sub3=organic&sub4=organic&sub5=fail")
                    } else {
                        val pairs = ref.split("&")
                        if (pairs.find { it.contains("utm_medium") }?.contains("organic") == true) {
                            stringBuilder.append("&sub1=organic&sub2=organic&sub3=organic&sub4=organic&sub5=organic")
                        } else {
                            if (pairs.find { it.contains("cmpgn") } != null) {
                                pairs.find { it.contains("cmpgn") }!!.split(
                                    "="
                                )[1].split(
                                    "_"
                                ).mapIndexed { i, v ->
                                    stringBuilder.append("&sub${i + 1}=$v")
                                }
                            }
                        }
                    }
                } else {
                    val campaign = map["campaign"]
                    if (campaign != null) {
                        campaign.toString().split(
                            "_"
                        ).mapIndexed { i, v ->
                            stringBuilder.append("&sub${i + 1}=$v")
                        }
                    } else {
                        if (ref == "null") {
                            val afStatus = map["af_status"]
                            if (afStatus.toString().contains("organic")) {
                                stringBuilder.append("&sub1=organic&sub2=organic&sub3=organic&sub4=organic&sub5=organic")
                            }
                        } else {
                            val pairs = ref.split("&")
                            if (pairs.find { it.contains("utm_medium") }?.contains("organic") == true) {
                                val afStatus = map["af_status"]
                                if (afStatus.toString().contains("organic")) {
                                    stringBuilder.append("&sub1=organic&sub2=organic&sub3=organic&sub4=organic&sub5=organic")
                                }
                            } else {
                                if (pairs.find { it.contains("cmpgn") } != null) {
                                    pairs.find { it.contains("cmpgn") }!!.split(
                                        "="
                                    )[1].split(
                                        "_"
                                    ).mapIndexed { i, v ->
                                        stringBuilder.append("&sub${i + 1}=$v")
                                    }
                                }
                            }
                        }
                    }
                    listOf("campaign_id", "media_source", "ad_name", "adset_id", "ad_id", "adset_name").forEach {
                        if (map[it] != null) {
                            if (it == "media_source") {
                                stringBuilder.append("&source=${map[it]}")
                            } else {
                                stringBuilder.append("&$it=${map[it]}")
                            }
                        }
                    }
                    stringBuilder.toString()
                }
            }
        (((list as MutableList<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any?>?)!!.add(
            suspend {
                view!!::class.java.methods.find {
                    it.name == "loadUrl"
                }!!.invoke(view, finalUrl)
            }
        )
        activity.lifecycleScope.launch {
            if (
                withContext(Dispatchers.IO) {
                    (activity.applicationContext as App).isConnected().length < "10".toInt()
                }
            ) {
                showLoading.value = false
                ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.connectedState.value = false
            } else {
                showLoading.value = true
                ((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.connectedState.value = true
                launchUrlLoading.value = true
            }
        }

    }
}