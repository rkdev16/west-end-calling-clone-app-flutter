package com.westendcalling.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.accountable.preference.PrefKeys
import com.facebook.FacebookSdk
import com.google.firebase.messaging.FirebaseMessaging
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.ActivityMainBinding
import com.westendcalling.prefrence.PreferenceHelper
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
   private val navController : NavController by lazy {
       val navHostFragment : NavHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)as NavHostFragment
       navHostFragment.navController
   }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        FacebookSdk.sdkInitialize(getApplicationContext())
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getFcmToken()
    }


    private fun getFcmToken() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                return@addOnCompleteListener
            }
            val token = task.result

           pref.saveStringValue(PrefKeys.KEY_PREF_DEVICE_FCM_TOKEN, token)


        }
    }


    @Deprecated("Deprecated in Java")
    override fun onBackPressed(){
        val currentPosition = navController.currentDestination?.id
        if (currentPosition == R.id.successfullyChangePasswordFragment){
            val direction = NavGraphDirections.actionGlobalLoginFragment()
            navController.navigate(direction)
        }else{
            super.onBackPressed()
        }

    }

    override fun onNewIntent(intent: Intent?) {
        handleNotificationData(intent)
        super.onNewIntent(intent)
    }

    private fun handleNotificationData(intent: Intent?) {
        if(intent ==null) return
        var delay:Long = 100L


        if(navController.currentDestination?.id == R.id.splashFragment){
            delay = 3200L
        }
        Handler(Looper.myLooper()!!).postDelayed({
            try {
                val data = intent.extras!!.getString("type")
                val id = intent.extras!!.getString("id")
                    if (data == "show_info") {
                        Timber.d( "onMessageReceived showninfo:$id ")
                        val direction =
                            NavGraphDirections.actionGlobalShowsDetailFragment(id?:"")
                        navController.navigate(direction)
                    } else if(data =="result") {
                        Timber.d( "onMessageReceived result:$data ")
                        val direction =    NavGraphDirections.actionGlobalWinnerFragment(id?:"")
                        navController.navigate(direction)
                    }else{
                        val direction = NavGraphDirections.actionGlobalDashboardFragment("")
                        navController.navigate(direction)

                        Timber.d( "onMessageReceived:$data ")
                }
            } catch (e: Exception) {
                Timber.d( "onCreate: exception is = ${e.localizedMessage}")
            }
        },delay)
    }
}