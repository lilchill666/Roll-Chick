package com.kryturylet.rollckikkke.gray.linkBuild

interface LinkBuildingInterface {
    var callback: LinkBuildingCallback?
    suspend fun callback(list : MutableList<Any?>)
}