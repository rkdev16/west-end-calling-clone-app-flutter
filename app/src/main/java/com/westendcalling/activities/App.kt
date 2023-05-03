package com.westendcalling.activities

import android.app.Application
import com.accountable.utils.AppLogger


/*val pref : PreferenceHelper by lazy {
    App.prefHelper!!

}*/

// This is my application class

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
        AppLogger.init()

    }


    companion object{

      //  var prefHelper: PreferenceHelper? =null
        lateinit var instance : App
        private set

    }
}