package com.westendcalling.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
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
import com.westendcalling.databinding.FragmentForgotPasswordBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.viewmodels.AuthViewModel


class ForgotPasswordFragment : Fragment() {
private lateinit var binding : FragmentForgotPasswordBinding
private val authViewModel : AuthViewModel by viewModels()
private var emailAddress : String=""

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
                    val direction = ForgotPasswordFragmentDirections.actionForgotPasswordFragmentToVerifyOtpFragment(response.otp.toString(),emailAddress)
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
          hideKeyboard(requireActivity().window,requireView())
          validateData()
      }
    }

    private fun validateData() {
        val email = binding.etEmail.text.toString()



        if (email.isEmpty()) {
            Global.showMessage(requireView(), getString(R.string.please_enter_email))
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Global.showMessage(requireView(), getString(R.string.please_enter_valid_email))
            return
        }

         emailAddress = email
        if (InternetConnectivity.isConnected(requireContext())) {
            binding.progressBar.show(true)
            authViewModel.forgotPassword(email)
        } else {
            showNoInternetDialog()
        }

    }
}