package com.westendcalling.activities

import android.app.Application
import android.util.Log
import com.accountable.utils.AppLogger
import com.westendcalling.prefrence.PreferenceHelper


val pref : PreferenceHelper by lazy {
    App.prefHelper!!

}

private const val TAG ="App"

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        instance = this
        prefHelper = PreferenceHelper.getPref(this)
        AppLogger.init()

    }


    companion object{

        var prefHelper: PreferenceHelper? =null
        lateinit var instance : App
        private set

    }
}