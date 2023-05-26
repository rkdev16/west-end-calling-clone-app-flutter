package com.westendcalling.dashboard

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.core.view.get
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.navArgs
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupWithNavController
import com.westendcalling.NavBottomGraphDirections

import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentDashboardBinding


class DashboardFragment : Fragment() {
private lateinit var binding : FragmentDashboardBinding
private val navArgs : DashboardFragmentArgs by navArgs()
    private val navController : NavController by lazy {
        val navHostFragment = childFragmentManager.findFragmentById(R.id.nav_host_fragment_dashboard) as NavHostFragment
        navHostFragment.navController
    }

    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requireActivity().window.clearFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
         binding = FragmentDashboardBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (pref.isFromShowDetailScreen) {
            val direction = NavBottomGraphDirections.actionGlobalNavVote(navArgs.showId,true)
            navController.navigate(direction)
            pref.isFromShowDetailScreen = false
        }
        setupBottomNavBar()
        setMenuItemClickListener()

    }

    private fun setMenuItemClickListener() {
        binding.bottomNavBar.setOnNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // Handle first item selection
                    // ...
                    navController.navigate(R.id.nav_home )
                    return@setOnNavigationItemSelectedListener true
                }
                R.id.nav_vote -> {
                    val direction = NavBottomGraphDirections.actionGlobalNavVote(navArgs.showId,false)
                    navController.navigate(direction)
                    return@setOnNavigationItemSelectedListener true
                }
                R.id.nav_result ->{
                    navController.navigate(R.id.nav_result )
                    return@setOnNavigationItemSelectedListener true
                }
                R.id.nav_profile ->{
                    navController.navigate(R.id.nav_profile )
                    return@setOnNavigationItemSelectedListener true
                }

                // Handle other menu items if needed
                else -> return@setOnNavigationItemSelectedListener false
            }
        }
    }


    private fun setupBottomNavBar() {
        binding.bottomNavBar.setItemIconTintList(null)
        binding.bottomNavBar.setupWithNavController(navController)
    }



}