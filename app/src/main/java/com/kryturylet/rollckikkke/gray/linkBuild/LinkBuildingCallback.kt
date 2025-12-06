package com.kryturylet.rollckikkke.gray.linkBuild

interface LinkBuildingCallback {
    suspend fun callback(list : MutableList<Any?>)
}