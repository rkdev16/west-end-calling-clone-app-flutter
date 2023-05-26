package com.westendcalling.fragments

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentLoginBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel

class LoginFragment : Fragment() {
private lateinit var binding : FragmentLoginBinding
private val authViewModel : AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requireActivity().window.clearFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater,container,false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupObserver()
        setupClickListener()
    }


    private fun setupObserver() {
        authViewModel.getLoginUserObserver.observe(viewLifecycleOwner) {
            handleLoginResponse(it)
        }
    }

    private fun handleLoginResponse(it: CommonResModel<UserResModel>?) {
        binding.progressBar.show(false)
        it?.response?.let { response ->
            if (response.success) {
                    pref.isUserLogin = true
                     pref.token = response.userData.token
                    pref.user = response.userData
                    val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
                    findNavController().navigate(direction)

            } else {
               Global.showMessage(requireView(), response.message) }


        } ?: run {
            showSimpleDialog(
                title = R.string.alert,
                message = it?.message ?: "",
                positiveText = R.string.dismiss,
                onResponse = {

                }
            )
        }

    }

    private fun setupClickListener() {


        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window,requireView())
        }
        binding.tvSignup.setSafeOnClickListener {
            val direction = LoginFragmentDirections.actionLoginFragmentToSignUpFragment()
            findNavController().navigate(direction)
        }

        binding.btForgotPassword.setSafeOnClickListener {
            val direction = LoginFragmentDirections.actionLoginFragmentToForgotPasswordFragment()
            findNavController().navigate(direction)
        }

        binding.btLogin.setOnClickListener {
            validateData()
        }
    }

    private fun validateData() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()


        if (email.isEmpty()) {
            Global.showMessage(requireView(), getString(R.string.please_enter_email))
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Global.showMessage(requireView(), getString(R.string.please_enter_valid_email))
            return
        }
        if (password.isEmpty()) {
            Global.showMessage(requireView(), getString(R.string.please_enter_password))
            return
        }


        if (InternetConnectivity.isConnected(requireContext())) {
            binding.progressBar.show(true)
            authViewModel.loginUser(email, password)
        } else {
            showNoInternetDialog()
        }

    }

}