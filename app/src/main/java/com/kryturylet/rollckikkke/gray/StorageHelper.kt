package com.kryturylet.rollckikkke.gray

import android.content.ContextWrapper
import android.content.SharedPreferences
import android.util.Log
import androidx.core.content.edit

fun setValue(key: Any, value: Any) = saveValue(key, value)

fun getValue(key: Any, defaultValue: Any? = null) = loadValue(key, defaultValue)

var sp : Any? = null

fun initStorage(context: Any?) {
    sp = (context as ContextWrapper?)!!.getSharedPreferences(
        "begb98NBV8dsa",
        0
    )
}

fun saveValue(key: Any, value: Any) {
    (sp as SharedPreferences).edit {
        when (value) {
            is String -> {
                putString(key.toString(), value)
            }

            is Int -> {
                putInt(key.toString(), value)
            }

            is Float -> {
                putFloat(key.toString(), value)
            }

            is Long -> {
                putLong(key.toString(), value)
            }

            is Boolean -> {
                putBoolean(key.toString(), value)
            }

            else -> {
                putString(key.toString(), value.toString())
            }
        }
    }
}

fun loadValue(key: Any, defaultValue: Any? = null): Any? {
    when (defaultValue) {
        is String -> {
            return (sp as SharedPreferences?)!!.getString(key.toString(), defaultValue)
        }

        is Int -> {
            return (sp as SharedPreferences?)!!.getInt(key.toString(), defaultValue)
        }

        is Float -> {
            return (sp as SharedPreferences?)!!.getFloat(key.toString(), defaultValue)
        }

        is Long -> {
            return (sp as SharedPreferences?)!!.getLong(key.toString(), defaultValue)
        }

        is Boolean -> {
            return (sp as SharedPreferences?)!!.getBoolean(key.toString(), defaultValue)
        }

        else -> {
            return (sp as SharedPreferences?)!!.getString(key.toString(), defaultValue.toString())
        }
    }
}
