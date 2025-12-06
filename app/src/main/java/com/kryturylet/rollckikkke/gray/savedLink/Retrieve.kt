package com.kryturylet.rollckikkke.gray.savedLink

import android.util.Log
import androidx.compose.runtime.MutableState
import com.kryturylet.rollckikkke.gray.getValue
import com.kryturylet.rollckikkke.gray.linkBuild.GetAppsFlyerIdKey
import com.kryturylet.rollckikkke.gray.linkBuild.GetAppsFlyerIdValue
import com.kryturylet.rollckikkke.gray.linkBuild.GetAppsFlyerMap
import com.kryturylet.rollckikkke.gray.linkBuild.GetBaseDomain
import com.kryturylet.rollckikkke.gray.linkBuild.GetEndpoint
import com.kryturylet.rollckikkke.gray.linkBuild.GetGadidKey
import com.kryturylet.rollckikkke.gray.linkBuild.GetGadidValue
import com.kryturylet.rollckikkke.gray.linkBuild.GetHttps

class Retrieve(private var list : MutableList<Any?>?) {
    fun retrieveLinkAndDoNextAction() {
        val savedLink = getValue(
            "vdmkslkv39234vmnnA",
            "mvdaov919247ndndsada"
        )
        if (savedLink == null || savedLink == "mvdaov919247ndndsada") {
            if ((list!![2] as LinkEntity?)!!.linkBuildList == null) {
                (list!![2] as LinkEntity?)!!.linkBuildList = mutableListOf<Any?>()
            }
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetHttps(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetBaseDomain(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetEndpoint(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetGadidKey(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetGadidValue(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetAppsFlyerMap(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetAppsFlyerIdKey(null)
            )
            ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                GetAppsFlyerIdValue(null)
            )
            (list!![3] as MutableState<Boolean>?)!!.value = true
        } else {
            if (savedLink == "adaddndn742919voadvm") {
                (list!![5] as MutableState<Boolean>?)!!.value = true
            } else {
                if ((list!![2] as LinkEntity?)!!.linkBuildList == null) {
                    (list!![2] as LinkEntity?)!!.linkBuildList = mutableListOf<Any?>()
                }
                ((list!![2] as LinkEntity?)!!.linkBuildList as MutableList<Any>?)!!.add(
                    savedLink
                )
                (list!![4] as MutableState<Boolean>?)!!.value = true
            }
        }
    }
}