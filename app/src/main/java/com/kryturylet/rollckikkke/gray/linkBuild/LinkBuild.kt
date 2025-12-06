package com.kryturylet.rollckikkke.gray.linkBuild

import android.content.ContextWrapper
import android.util.Base64
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.appsflyer.AppsFlyerConversionListener
import com.appsflyer.AppsFlyerLib
import com.google.android.gms.ads.identifier.AdvertisingIdClient
import com.kryturylet.rollckikkke.gray.savedLink.LinkEntity
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.suspendCoroutine

class LinkBuild {
    suspend fun build(listOfClasses: Any?) = suspendCoroutine {
        ((((listOfClasses as List<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as List<Any?>?)!![0] as LinkBuildingInterface?)!!.callback = object : LinkBuildingCallback {
            override suspend fun callback(list : MutableList<Any?>) {
                try {
                    it.resumeWith(Result.success(list))
                } catch (e : Exception) {
                    e.printStackTrace()
                }
            }
        }
        (1..7).forEach { n ->
            ((((listOfClasses as List<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as List<Any?>?)!![n] as LinkBuildingInterface?)!!.callback = object : LinkBuildingCallback {
                override suspend fun callback(list : MutableList<Any?>) {
                    ((((listOfClasses as List<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as List<Any?>?)!![n - 1] as LinkBuildingInterface?)!!.callback(list)
                }
            }
        }
        CoroutineScope(Dispatchers.IO).launch {
            ((((listOfClasses as List<Any?>?)!![2] as LinkEntity?)!!.linkBuildList as List<Any?>?)!![7] as LinkBuildingInterface?)!!.callback(mutableListOf(listOfClasses))
        }
    }
}



