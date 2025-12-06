package com.kryturylet.rollckikkke.gray.linkBuild

import android.util.Base64
import android.util.Log
import androidx.activity.ComponentActivity
import com.google.android.gms.ads.identifier.AdvertisingIdClient
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetGadidValue(override var callback: LinkBuildingCallback?) : LinkBuildingInterface {
    override suspend fun callback(list : MutableList<Any?>) {
        withContext(Dispatchers.IO) {
            list.add(
                Base64.encodeToString(
                    (AdvertisingIdClient.getAdvertisingIdInfo(
                        (((list["0".toInt()] as List<Any?>?)!!["0".toInt()] as StatesHolder?)!!.context as ComponentActivity?)!!
                    ).id ?: "00000000-0000-0000-0000-000000000000").toByteArray(),
                    Base64.NO_WRAP
                )

            )
            callback?.callback(list)
        }
    }
}