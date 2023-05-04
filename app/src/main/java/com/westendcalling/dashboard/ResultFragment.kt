package com.westendcalling.dashboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.westendcalling.R
import com.westendcalling.adapters.ResultAdapter
import com.westendcalling.databinding.FragmentResultBinding

class ResultFragment : Fragment() {
    private lateinit var binding : FragmentResultBinding
    private var mResultAdapter : ResultAdapter ?= null

   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     mResultAdapter = ResultAdapter()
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
        setupAdapter()
        setupClickListener()
    }

    private fun setupAdapter() {
        binding.rvTodayResult.adapter = mResultAdapter
        binding.rvPastShows.adapter =  mResultAdapter
    }

    private fun setupClickListener() {

    }
}