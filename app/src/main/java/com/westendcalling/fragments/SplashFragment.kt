package com.westendcalling.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.westendcalling.NavGraphDirections
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentSplashBinding


private const val TAG ="SplashFragment"

class SplashFragment : Fragment() {
    private lateinit var binding: FragmentSplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



      requireActivity().window.addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        moveToWelcomeScreen()

    }

    private fun moveToWelcomeScreen() {
        Handler(Looper.getMainLooper()).postDelayed({
        if (pref.isFirstVisit){
            val direction = NavGraphDirections.actionGlobalWelcomeScreenFragment()
                view?.findNavController()?.navigate(direction)

        }else if(pref.isUserLogin){
            val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
            view?.findNavController()?.navigate(direction)
        }else{
            val direction = NavGraphDirections.actionGlobalLoginFragment()
            view?.findNavController()?.navigate(direction)
        }
        }, 3000)

    }

}