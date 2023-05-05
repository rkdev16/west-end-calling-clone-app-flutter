package com.westendcalling.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.adapters.WinnerScreenJudgesAdapter
import com.westendcalling.databinding.FragmentWinnerBinding

class WinnerFragment : Fragment() {
    private lateinit var binding: FragmentWinnerBinding
    private var mWinnerScreenJudgesAdapter: WinnerScreenJudgesAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mWinnerScreenJudgesAdapter = WinnerScreenJudgesAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,

        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWinnerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvWinner.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.img_bg)

        setupAdapter()
        setupClickListener()

    }

    private fun setupAdapter() {
        binding.rvJudges.adapter = mWinnerScreenJudgesAdapter
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
        binding.ivNext.setSafeOnClickListener {
            val directions = NavGraphDirections.actionGlobalVotingFragment(true)
            findNavController().navigate(directions)
        }
    }
}