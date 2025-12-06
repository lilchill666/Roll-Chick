package com.kryturylet.rollckikkke.gray.linkBuild

import android.util.Base64

class GetBaseDomain(override var callback: LinkBuildingCallback?) : LinkBuildingInterface {
    override suspend fun callback(list : MutableList<Any?>) {
        list.add(Base64.encodeToString("rollchick.info".toByteArray(), Base64.NO_WRAP))
        callback?.callback(list)
    }
}