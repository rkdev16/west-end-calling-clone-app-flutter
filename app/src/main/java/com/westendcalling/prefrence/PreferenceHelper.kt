package com.westendcalling.prefrence

import android.content.Context
import android.content.SharedPreferences
import com.accountable.preference.PrefKeys
import com.google.gson.Gson
import com.westendcalling.models.UserData


class PreferenceHelper {
    companion object {

        private val helper = PreferenceHelper()
        private lateinit var preferences: SharedPreferences


        fun getPref(context: Context): PreferenceHelper {
            preferences =
                context.getSharedPreferences(PrefKeys.KEY_PREF_NAME, Context.MODE_PRIVATE)
            return helper
        }

    }
    var token:String?
        get() = preferences.getString(PrefKeys.KEY_USER_ACCESS_TOKEN,null)
        set(value) = preferences.edit().putString(PrefKeys.KEY_USER_ACCESS_TOKEN,value).apply()




    var user: UserData
        get() = Gson().fromJson(preferences.getString(PrefKeys.KEY_PREF_USER,"{}"),
            UserData::class.java
        )
        set(value) = preferences.edit().putString(PrefKeys.KEY_PREF_USER, Gson().toJson(value)).apply()



    var isFirstVisit : Boolean
        get() = preferences.getBoolean(PrefKeys.KEY_PREF_IS_FIRST_VISIT,true)
        set(value) = preferences.edit().putBoolean(PrefKeys.KEY_PREF_IS_FIRST_VISIT,value).apply()

 var isUserLogin : Boolean
        get() = preferences.getBoolean(PrefKeys.KEY_PREF_IS_USER_LOGIN,false)
        set(value) = preferences.edit().putBoolean(PrefKeys.KEY_PREF_IS_USER_LOGIN,value).apply()



    fun saveStringValue(key: String, value: String) {
        preferences.edit().putString(key, value).apply()
    }

    fun getStringValue(key: String, defaultValue: String? = null): String? {
        return preferences.getString(key, defaultValue)
    }

    var isFromShowDetailScreen : Boolean
        get() = preferences.getBoolean(PrefKeys.KEY_PREF_IS_FROM_SHOW_DETAIL_SCREEN,false)
        set(value) = preferences.edit().putBoolean(PrefKeys.KEY_PREF_IS_FROM_SHOW_DETAIL_SCREEN,value).apply()









}