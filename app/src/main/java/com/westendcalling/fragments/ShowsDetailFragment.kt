package com.westendcalling.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.R
import com.westendcalling.adapters.ContestantAdapter
import com.westendcalling.adapters.JudgesAdapter
import com.westendcalling.databinding.FragmentShowsDetailBinding

class ShowsDetailFragment : Fragment() {
    private lateinit var binding: FragmentShowsDetailBinding
    private var mJudgesAdapter: JudgesAdapter? = null
    private var mContestantAdapter: ContestantAdapter? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mContestantAdapter = ContestantAdapter()
        mJudgesAdapter = JudgesAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentShowsDetailBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvShows.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.img_bg)
        setupAdapter()
        setupClickListener()
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupAdapter() {
        binding.rvJudges.adapter = mJudgesAdapter
        binding.rvContestant.adapter = mContestantAdapter

    }
}