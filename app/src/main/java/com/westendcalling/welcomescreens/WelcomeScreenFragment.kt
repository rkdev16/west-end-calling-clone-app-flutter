package com.westendcalling.welcomescreens

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.google.android.material.tabs.TabLayoutMediator
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.WelcomeScreenAdapter
import com.westendcalling.databinding.FragmentWelcomeScreenBinding
import com.westendcalling.models.WelcomeScreenModel
import timber.log.Timber


class WelcomeScreenFragment : Fragment() {
  private lateinit var binding : FragmentWelcomeScreenBinding
    private var mWelcomeScreenAdapter : WelcomeScreenAdapter?=null


    val tabs : ArrayList<WelcomeScreenModel> by lazy {
        arrayListOf(
            WelcomeScreenModel(
                R.drawable.img_welcome_1,
                getString(R.string.welcome_screen_title_1),
                getString(R.string.welcome_screen_description_1)
            ),
            WelcomeScreenModel(
                R.drawable.img_welcome_2,
                getString(R.string.welcome_screen_title_2),
                getString(R.string.welcome_screen_description_2)
            ),
            WelcomeScreenModel(
                R.drawable.img_welcome_3,
                getString(R.string.welcome_screen_title_3),
                getString(R.string.welcome_screen_description_3)
            ),
            WelcomeScreenModel(
                R.drawable.img_welcome_4,
                getString(R.string.welcome_screen_title_4),
                getString(R.string.welcome_screen_description_4)
            ),


            )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWelcomeScreenBinding.inflate(inflater,container,false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        setupClickListener()
    }


    private fun setupAdapter() {
        mWelcomeScreenAdapter = WelcomeScreenAdapter(tabs)
        binding.viewPagerWelcomeScreen.adapter = mWelcomeScreenAdapter
        binding.dotsIndicator.attachTo(binding.viewPagerWelcomeScreen)



        val onPageChangeCallback =  object  : ViewPager2.OnPageChangeCallback(){
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                when(position){
                    1 ->{
                        binding.tvSkip.show(true)
                        binding.btPrevious.show(true)
                        binding.btNext.setText(R.string.next)
                    }
                    2 -> {
                        binding.tvSkip.show(true)
                        binding.btPrevious.show(true)
                        binding.btNext.setText(R.string.next)
                    }
                    3 ->{
                        binding.tvSkip.show(false)
                        binding.btPrevious.show(true )
                        binding.btNext.setText(R.string.get_started)
                    }
                    else ->{
                        binding.tvSkip.show(true)
                        binding.btPrevious.show(false)
                        binding.btNext.setText(R.string.next)
                    }
                }

            }
        }

        binding.viewPagerWelcomeScreen.unregisterOnPageChangeCallback(onPageChangeCallback)
        binding.viewPagerWelcomeScreen.registerOnPageChangeCallback(onPageChangeCallback)

    }

    private fun setupClickListener() {
        binding.tvSkip.setSafeOnClickListener {
            pref.isFirstVisit = false
            val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
            findNavController().navigate(direction)
            pref.isUserLogin = true
//            val directions = NavGraphDirections.actionGlobalLoginFragment()
//            findNavController().navigate(directions)
        }
        binding.btNext.setSafeOnClickListener {
            var currentPage = binding.viewPagerWelcomeScreen.currentItem
            when(currentPage){
                1 ->{
                    binding.viewPagerWelcomeScreen.setCurrentItem(++currentPage, true)
                }
                2 -> {
                    binding.viewPagerWelcomeScreen.setCurrentItem(++currentPage, true)
                }
                3 ->{
                    pref.isFirstVisit = false
                    pref.isUserLogin = true
                    val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
                    findNavController().navigate(direction)

//                  val direction  = NavGraphDirections.actionGlobalLoginFragment()
//                    findNavController().navigate(direction)
                }
                else ->{
                    binding.viewPagerWelcomeScreen.setCurrentItem(++currentPage, true)
                }
            }
        }

        binding.btPrevious.setSafeOnClickListener {
            var currentPagePrevious = binding.viewPagerWelcomeScreen.currentItem
            when(currentPagePrevious){
                2 ->{
                    binding.viewPagerWelcomeScreen.setCurrentItem(--currentPagePrevious, true)
                }
                3 -> {
                    binding.viewPagerWelcomeScreen.setCurrentItem(--currentPagePrevious, true)
                }
                else ->{
                    binding.viewPagerWelcomeScreen.setCurrentItem(--binding.viewPagerWelcomeScreen.currentItem, true)
                }
            }
        }
    }


}