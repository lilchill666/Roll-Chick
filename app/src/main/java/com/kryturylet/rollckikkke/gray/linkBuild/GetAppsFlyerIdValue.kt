package com.kryturylet.rollckikkke.gray.linkBuild

import android.content.ContextWrapper
import android.util.Base64
import com.appsflyer.AppsFlyerLib
import com.kryturylet.rollckikkke.gray.state.StatesHolder

class GetAppsFlyerIdValue(override var callback: LinkBuildingCallback?) : LinkBuildingInterface {
    override suspend fun callback(list : MutableList<Any?>) {
        list.add(
            Base64.encodeToString(
                AppsFlyerLib.getInstance().getAppsFlyerUID(
                    (((list["0".toInt()] as List<Any?>?)!!["0".toInt()] as StatesHolder?)!!.context as ContextWrapper?)!!
                ).toString().toByteArray(),
                Base64.NO_WRAP
            )
        )
        callback?.callback(list)
    }
}