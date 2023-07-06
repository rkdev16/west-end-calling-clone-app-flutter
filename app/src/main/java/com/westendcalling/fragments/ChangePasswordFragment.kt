package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.os.Binder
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
import com.chirp.utils.extentions.isStrongPassword
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentChangePasswordBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.viewmodels.AuthViewModel


class ChangePasswordFragment : Fragment() {
private lateinit var binding : FragmentChangePasswordBinding
private val authViewModel : AuthViewModel by viewModels()
    private var initialX = 0f
    private var initialY = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentChangePasswordBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvChangePassword.background = ContextCompat.getDrawable(requireContext(),R.drawable.img_bg)
        setupObserver()
        setupClickListener()

    }

    private fun setupObserver() {
        authViewModel.getChangePasswordObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleChangePasswordResponse(it)
        }
    }

    private fun handleChangePasswordResponse(it: CommonResModel<GlobalResModel>?) {
        it?.response?.let { response ->
            if (response.success){
                showSimpleDialog(
                    title = R.string.success,
                    message = response.message ?: "",
                    positiveText = R.string.ok,
                    onResponse = {
                      findNavController().navigateUp()
                    }
                )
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
        binding.btSave.setSafeOnClickListener {
            validateData()
        }
    }

    private fun validateData() {
        val oldPassword = binding.etOldPassword.text.toString().trim()
        val newPassword = binding.etPassword.text.toString().trim()
        val confPassword = binding.etConfPassword.text.toString().trim()

    if (oldPassword.isEmpty()){
        Global.showMessage(requireView(),getString(R.string.please_enter_old_password))
        return
    }

        if (newPassword.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_password))
            return
        }

        if (!isStrongPassword(newPassword)) {
            Global.showMessage(requireView(),getString(R.string.strong_password))
            return
        }

        if (confPassword.isEmpty()) {
            Global.showMessage(requireView(),getString(R.string.please_enter_confirm_password))
            return
        }
        if (newPassword != confPassword) {
            Global.showMessage(requireView(),getString(R.string.password_not_match))
            return
        }


    if (InternetConnectivity.isConnected(requireContext())){
        pref.user
         binding.progressBar.show(true)
        authViewModel.changePassword("Bearer ${pref.token}",oldPassword, newPassword)
    }else{
     showNoInternetDialog()
    }


    }



}