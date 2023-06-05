package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.isStrongPassword
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.R
import com.westendcalling.databinding.FragmentCreatePasswordBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.viewmodels.AuthViewModel


class CreatePasswordFragment : Fragment() {
private lateinit var binding : FragmentCreatePasswordBinding
private val authViewModel : AuthViewModel by viewModels()
    private val navArgs : CreatePasswordFragmentArgs by navArgs()
    private var initialX = 0f
    private var initialY = 0f


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreatePasswordBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupObserver()
        setupClickListener()
    }


    private fun setupObserver() {
        authViewModel.getForgotPasswordObserver.observe(viewLifecycleOwner){
            handleForgotPasswordResponse(it)
        }

    }

    private fun handleForgotPasswordResponse(it: CommonResModel<GlobalResModel>?) {
        binding.progressBar.show(false)
        it?.response?.let { response ->
            if (response.success){
                val direction = CreatePasswordFragmentDirections.actionCreatePasswordFragmentToSuccessfullyChangePasswordFragment()
                findNavController().navigate(direction)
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
        binding.ivBack.setSafeOnClickListener{
            findNavController().navigateUp()
        }
        binding.btResetPassword.setSafeOnClickListener {
            validateData()

        }


    }

    private fun validateData() {
        val password = binding.etPassword.text.toString().trim()
        val confPassword = binding.etConfPassword.text.toString().trim()


        if (password.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_password))
            return
        }

        if (!isStrongPassword(password)) {
            Global.showMessage(requireView(),getString(R.string.strong_password))
            return
        }

        if (confPassword.isEmpty()) {
            Global.showMessage(requireView(),getString(R.string.please_enter_confirm_password))
            return
        }
        if (password != confPassword) {
            Global.showMessage(requireView(),getString(R.string.password_not_match))
            return
        }

        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            authViewModel.updatePassword(navArgs.email,password)
        }else{
            showNoInternetDialog()
        }
    }
}