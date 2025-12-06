package com.kryturylet.rollckikkke

import android.app.Application
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.kryturylet.rollckikkke.gray.initStorage
import com.kryturylet.rollckikkke.gray.setValue
import java.net.HttpURLConnection
import java.net.URL

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        initStorage(this)
        setValue(
            "vnjn3829890fbn2",
            System.currentTimeMillis() + (("1892".toInt().."2212".toInt()).random()..("3212".toInt().."5671".toInt()).random()).random().toLong()
        )
    }
    fun isConnected() : String {
        fun generateString1() : String {
            return List(("1".toLong().toInt().."9".toLong().toInt()).random()) {("1".toLong().toInt().."9".toFloat().toInt()).random()}.joinToString().filter { it != " ".first() && it != ",".first() }
        }
        fun generateString2() : String {
            return List(("11".toLong().toInt()..("12".toLong().toInt().."60".toLong().toInt()).random()).random()) {"1".toLong().toInt().."9".toFloat().toInt()}.joinToString().filter { it != " ".first() && it != ",".first() }
        }
        fun finalCheck() : Boolean {
            val connection = URL("https://google.com").openConnection() as HttpURLConnection
            connection.connectTimeout = "3200".toFloat().toInt()
            connection.readTimeout = "3200".toFloat().toInt()
            connection.requestMethod = "HEAD"
            val result = try {
                connection.connect()
                connection.responseCode in "200".toLong().toInt().."299".toLong().toInt()
            } catch (e: Exception) {
                e.printStackTrace()
                "false".toBoolean()
            } finally {
                connection.disconnect()
            }
            return result
        }
        val service = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkCapabilities = service.getNetworkCapabilities(service.activeNetwork ?: return generateString1()) ?: return generateString1()
        if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
            return if (finalCheck()) {
                generateString2()
            } else {
                generateString1()
            }
        }
        if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) {
            return if (finalCheck()) {
                generateString2()
            } else {
                generateString1()
            }
        }
        if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) {
            return if (finalCheck()) {
                generateString2()
            } else {
                generateString1()
            }
        }
        if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) {
            return if (finalCheck()) {
                generateString2()
            } else {
                generateString1()
            }
        }
        return generateString1()
    }
}