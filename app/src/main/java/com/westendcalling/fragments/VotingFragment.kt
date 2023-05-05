package com.westendcalling.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.R
import com.westendcalling.databinding.FragmentVotingBinding


class VotingFragment : Fragment() {
private lateinit var binding : FragmentVotingBinding
private val navArgs : VotingFragmentArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVotingBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (navArgs.fromWinnerScreen){
            binding.tvVoting.setText(R.string.thanks_for_watching)
        }else{
            binding.tvVoting.setText(R.string.thanks_for_voting)
        }
        setupClickListener()
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
    }
}