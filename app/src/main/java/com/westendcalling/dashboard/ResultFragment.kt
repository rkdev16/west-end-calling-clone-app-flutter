package com.westendcalling.dashboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.ResultAdapter
import com.westendcalling.databinding.FragmentResultBinding
import okhttp3.internal.wait

class ResultFragment : Fragment() ,ResultAdapter.IResult{
    private lateinit var binding : FragmentResultBinding
    private var mResultAdapter : ResultAdapter ?= null
    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }
   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     mResultAdapter = ResultAdapter()
       mResultAdapter?.setonResultClickListener(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentResultBinding.inflate(inflater,container,false)

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
        setUserData()
        setupAdapter()
        setupClickListener()
    }

    private fun setUserData() {
        binding.ivUser.loadFromUrl(pref.user.profile?:"")
        binding.tvName.text = pref.user.name
    }

    private fun setupAdapter() {
        binding.rvTodayResult.adapter = mResultAdapter
        binding.rvPastShows.adapter =  mResultAdapter
    }

    private fun setupClickListener() {
        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }

    }

    override fun onResultClick(position: Int) {
        val direction = NavGraphDirections.actionGlobalWinnerFragment()
        mainNavController?.navigate(direction)
    }
}