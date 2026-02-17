package com.westendcalling.activities

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.LayoutInflater
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.accountable.preference.PrefKeys
import com.facebook.FacebookSdk
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.messaging.FirebaseMessaging
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.ActivityMainBinding
import timber.log.Timber
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.westendcalling.databinding.CheckForUpdateVersionDialogBinding
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat


private const val PERMISSION_REQUEST_CODE = 112

private const val TAG ="MainActivity"
class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
   private val navController : NavController by lazy {
       val navHostFragment : NavHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)as NavHostFragment
       navHostFragment.navController
   }

    override fun onRequestPermissionsResult(requestCode: Int,permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        Timber.d( "onRequestPermissionsResult: ${grantResults[0]}")
        when(requestCode){
            PERMISSION_REQUEST_CODE -> {
                if ( grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                    // allow
                    //      Toast.makeText(this, "granted", Toast.LENGTH_SHORT).show()
                    MaterialAlertDialogBuilder(this)
                        .setTitle(getString(R.string.alert))
                        .setMessage(getString(R.string.allowNotification))
                        .setPositiveButton(getString(R.string.cancel)) { dialog, which ->
                            dialog.dismiss()
                        }
                        .setNegativeButton(getString(R.string.ok)){ dialog, which ->
                            dialog.dismiss()
                        }.show()

                    //   Toast.makeText(this, "Please allow notification into setting to view norifications", Toast.LENGTH_SHORT).show()
                    //deny
                }
                return;
            }
        }
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        window.statusBarColor = getColor(android.R.color.transparent)

        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = true

        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)

        // This makes Status Bar icons dark (for light backgrounds)
        windowInsetsController.isAppearanceLightStatusBars = true

        // ADD THIS: This makes the Navigation Gesture handle / Buttons dark
        windowInsetsController.isAppearanceLightNavigationBars = true

        // Ensure the bar itself is transparent so your background shows through
        window.navigationBarColor = android.graphics.Color.TRANSPARENT

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }

        getFcmToken()
        if (Build.VERSION.SDK_INT > 32) {
            if (!shouldShowRequestPermissionRationale("112")){
                getNotificationPermission()
            }
        }
        val type = intent.extras?.getString("type")
       if (type != null) {
           if (intent == null) return
           var delay: Long = 100L
           if (navController.currentDestination?.id == R.id.splashFragment) {
               delay = 3200L
           }
           Handler(Looper.getMainLooper()).postDelayed({
               try {
                   val data = intent.extras?.getString("type")
                   val id = intent.extras?.getString("show_id")
                   Timber.d("onMessageReceived showninfotype:$data ")
                   Timber.d("onMessageReceived showninfoid :$id ")
                   if (data == "show_info") {
                       Timber.d("onMessageReceived showninfo:$id ")
                       val direction =
                           NavGraphDirections.actionGlobalShowsDetailFragment(id ?: "")
                       navController.navigate(direction)
                   } else if (data == "result") {
                       Timber.d("onMessageReceived result:$data ")
                       val direction = NavGraphDirections.actionGlobalWinnerFragment(id ?: "")
                       navController.navigate(direction)
                   } else {

                       val direction = NavGraphDirections.actionGlobalDashboardFragment("")
                       navController.navigate(direction)

                       Timber.d("onMessageReceived:$data ")
                   }
               } catch (e: Exception) {
                   Timber.d("onCreate: exception is = ${e.localizedMessage}")
               }
           }, delay)


       }
        // Check for app update
        checkForUpdate()
    }

    private fun checkForUpdate() {
        try {
            val appUpdateManager = AppUpdateManagerFactory.create(this)
            val appUpdateInfoTask = appUpdateManager.appUpdateInfo

            appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
                if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                    appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                    // Show update dialog and start immediate update
                    showUpdateDialog()
                } else if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                    appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                    // Handle flexible update if needed
                    showUpdateDialog()
                }
            }.addOnFailureListener { e ->
                Log.e("AppUpdate", "Error checking for update: ${e.message}")
            }
        } catch (e: PackageManager.NameNotFoundException) {
            Log.e("TAG", "Package name not found", e)
        }
    }

    // Show dialog to prompt user to update the app
    private fun showUpdateDialog() {
        val binding = CheckForUpdateVersionDialogBinding.inflate(LayoutInflater.from(this))
        val bottomSheetDialog = BottomSheetDialog(this, R.style.AppBottomSheetDialogTheme)
        bottomSheetDialog.setCancelable(true)
        bottomSheetDialog.setContentView(binding.root)
        bottomSheetDialog.show()

        binding.btSkip.setOnClickListener {
            bottomSheetDialog.dismiss()
        }
        binding.btUpdate.setOnClickListener {
            bottomSheetDialog.dismiss()
            openPlayStore()
        }
    }

    private fun openPlayStore() {
        val appPackageName = packageName // This gets the current app's package name
        try {
            // Try to open the app's page in the Play Store directly
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName"))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (e: Exception) {
            // If market:// link fails, open the URL in a browser
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName"))
            startActivity(intent)
        }
    }





    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
        fun getNotificationPermission() {
            try {
                ActivityCompat.requestPermissions(
                    this, arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    PERMISSION_REQUEST_CODE
                )


            } catch (e: java.lang.Exception) {
             Timber.d("Exception ${e.localizedMessage}")
            }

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
        if(intent == null) return
        var delay:Long = 100L


        if(navController.currentDestination?.id == R.id.splashFragment){
            delay = 3200L
        }
        Handler(Looper.getMainLooper()).postDelayed({
            try {

                val data = intent.extras?.getString("type")
                val id = intent.extras?.getString("show_id")
                Timber.d( "onMessageReceived showninfotype:$data ")
                Timber.d( "onMessageReceived showninfoid :$id ")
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