package com.westendcalling.dashboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.westendcalling.R
import com.westendcalling.adapters.ContestantListAdapter
import com.westendcalling.databinding.FragmentVoteBinding


class VoteFragment : Fragment() {

private lateinit var binding : FragmentVoteBinding
private var mContestantListAdapter : ContestantListAdapter?=null


      override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mContestantListAdapter = ContestantListAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       binding = FragmentVoteBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
        setupAdapter()
        setupClickListener()
    }

    private fun setupAdapter() {
        binding.rvContestant.adapter = mContestantListAdapter
    }

    private fun setupClickListener() {

    }
}