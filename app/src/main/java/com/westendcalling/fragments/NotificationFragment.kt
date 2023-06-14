package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.R
import com.westendcalling.adapters.NotificationAdapter
import com.westendcalling.databinding.FragmentNotificationBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.NotificationResModel
import com.westendcalling.viewmodels.ShowsViewModel

class NotificationFragment : Fragment() {
private lateinit var binding : FragmentNotificationBinding
private var mNotificationAdapter : NotificationAdapter?=null
    private val showsViewModel : ShowsViewModel by viewModels()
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
        setupObserver()
        getNotificationData()
        setupClickListener()

    }

    private fun setupObserver() {
        showsViewModel.getNotificationObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleNotificationResponse(it)
        }
    }

    private fun handleNotificationResponse(it: CommonResModel<NotificationResModel>?) {
        it?.response?.let{ response ->
        if(response.success){
            if (response.notification.isEmpty()){
                mNotificationAdapter?.submitList(arrayListOf())
                binding.animationViewNoData.show(true)
            }else{
                mNotificationAdapter?.submitList(response.notification)
                binding.animationViewNoData.show(false)
            }
        }else{
            Global.showMessage(requireView(),response.message)
        }

        }?:run{
            showSimpleDialog(
                title = R.string.alert,
                message = it?.message ?: "",
                positiveText = R.string.dismiss,
                onResponse = {

                }
            )
        }
    }

    private fun getNotificationData() {
        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.getNotification()
        }else{
            showNoInternetDialog()
        }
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