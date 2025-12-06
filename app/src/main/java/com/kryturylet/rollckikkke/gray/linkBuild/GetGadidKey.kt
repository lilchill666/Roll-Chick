package com.kryturylet.rollckikkke.gray.linkBuild

import android.util.Base64

class GetGadidKey(override var callback: LinkBuildingCallback?) : LinkBuildingInterface {
    override suspend fun callback(list : MutableList<Any?>) {
        list.add(Base64.encodeToString("advertising_id".toByteArray(), Base64.NO_WRAP))
        callback?.callback(list)
    }
}