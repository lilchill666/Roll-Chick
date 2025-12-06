package com.kryturylet.rollckikkke.gray.linkBuild

import android.util.Base64

class GetEndpoint(override var callback: LinkBuildingCallback?) : LinkBuildingInterface {
    override suspend fun callback(list : MutableList<Any?>) {
        list.add(Base64.encodeToString("/chigamepoli/?".toByteArray(), Base64.NO_WRAP))
        callback?.callback(list)
    }
}