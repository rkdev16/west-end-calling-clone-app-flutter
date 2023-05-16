package com.westendcalling.activities

import android.app.Application
import com.accountable.utils.AppLogger
import com.westendcalling.prefrence.PreferenceHelper


val pref : PreferenceHelper by lazy {
    App.prefHelper!!

}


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