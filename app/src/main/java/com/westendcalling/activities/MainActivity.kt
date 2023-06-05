package com.westendcalling.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
   private val navController : NavController by lazy {
       val navHostFragment : NavHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)as NavHostFragment
       navHostFragment.navController
   }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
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
}