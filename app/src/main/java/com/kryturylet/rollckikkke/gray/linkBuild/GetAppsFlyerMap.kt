package com.kryturylet.rollckikkke.gray.linkBuild

import android.content.ContextWrapper
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.appsflyer.AppsFlyerConversionListener
import com.appsflyer.AppsFlyerLib
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GetAppsFlyerMap(override var callback: LinkBuildingCallback?) : LinkBuildingInterface, AppsFlyerConversionListener {
    private var b = false
    private var result : Any? = -1
    override suspend fun callback(list : MutableList<Any?>) {
        val appsClient = AppsFlyerLib.getInstance()
        appsClient.init(
            "2pnQFxVjksijZpwmE4butK",
            this,
            (((list["0".toInt()] as List<Any?>?)!!["0".toInt()] as StatesHolder?)!!.context as ContextWrapper?)!!
        )
        appsClient.start((((list["0".toInt()] as List<Any?>?)!!["0".toInt()] as StatesHolder?)!!.context as ContextWrapper?)!!)
        (((list["0".toInt()] as List<Any?>?)!!["0".toInt()] as StatesHolder?)!!.context as ComponentActivity?)!!.lifecycleScope.launch {
            while (result == -1) {
                delay(20)
            }
            list.add(result)
            callback?.callback(list)
        }
    }

    override fun onConversionDataSuccess(p0: Map<String?, Any?>?) {
        if (!b) {
            b = true
            result = p0
        }
    }

    override fun onConversionDataFail(p0: String?) {
        if (!b) {
            b = true
            result = null
        }
    }

    override fun onAppOpenAttribution(p0: Map<String?, String?>?) = Unit

    override fun onAttributionFailure(p0: String?) = Unit
}