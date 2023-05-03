package com.westendcalling.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.R
import com.westendcalling.databinding.FragmentForgotPasswordBinding


class ForgotPasswordFragment : Fragment() {
private lateinit var binding : FragmentForgotPasswordBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentForgotPasswordBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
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
        binding.ivBack.setSafeOnClickListener{
            findNavController().navigateUp()
        }


        binding.tvLogin.setSafeOnClickListener {
            findNavController().navigateUp()
        }


      binding.btSend.setSafeOnClickListener {
          val direction = ForgotPasswordFragmentDirections.actionForgotPasswordFragmentToVerifyOtpFragment()
          findNavController().navigate(direction)
      }
    }
}