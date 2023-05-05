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
import com.westendcalling.adapters.NotificationAdapter
import com.westendcalling.databinding.FragmentNotificationBinding

class NotificationFragment : Fragment() {
private lateinit var binding : FragmentNotificationBinding
private var mNotificationAdapter : NotificationAdapter?=null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     mNotificationAdapter = NotificationAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNotificationBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvNotification.background = ContextCompat.getDrawable(requireContext(),R.drawable.img_bg)
        setupAdapter()
        setupClickListener()

    }

    private fun setupAdapter() {
        binding.rvNotification.adapter = mNotificationAdapter
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
    }
}