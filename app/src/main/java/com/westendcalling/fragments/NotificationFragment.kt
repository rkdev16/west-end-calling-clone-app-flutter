package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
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
    private var initialX = 0f
    private var initialY = 0f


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

    @SuppressLint("ClickableViewAccessibility")
    private fun setupClickListener() {

        binding.root.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = event.x
                    initialY = event.y
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val diffX = event.x - initialX
                    val diffY = event.y - initialY

                    if (kotlin.math.abs(diffX) > kotlin.math.abs(diffY)) {
                        if (diffX > 0) {
                            findNavController().navigateUp()
                        }
                    }

                    true
                }
                else -> false
            }
        }
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
    }
}