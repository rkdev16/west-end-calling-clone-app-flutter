package com.westendcalling.fragments

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {
private lateinit var binding : FragmentLoginBinding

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
        setupClickListener()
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
            val direction  = NavGraphDirections.actionGlobalDashboardFragment()
            findNavController().navigate(direction)
        }
    }

}