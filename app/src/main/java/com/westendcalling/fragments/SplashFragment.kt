package com.westendcalling.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings.Secure
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentSplashBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel


private const val TAG ="SplashFragment"

class SplashFragment : Fragment() {
    private lateinit var binding: FragmentSplashBinding
    private val authViewModel: AuthViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requireActivity().window.addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupObserver()

        // get device id
        getDeviceId()

//        moveToWelcomeScreen()

    }

    private fun setupObserver() {
        authViewModel.getLoginUserObserver.observe(viewLifecycleOwner) {
            handleLoginResponse(it)
        }
    }

    private fun handleLoginResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                pref.token = response.userData.token
                pref.user = response.userData
                Log.e(TAG, "handleLoginResponse: ${pref.user.vote_count}", )
                if (pref.isUserLogin) {
                    val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
                    findNavController().navigate(direction)
                } else {
                    val direction = NavGraphDirections.actionGlobalWelcomeScreenFragment()
                    findNavController().navigate(direction)
                }
            } else {
                Global.showMessage(requireView(), response.message)
            }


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

    private fun getDeviceId() {
        val deviceId = Secure.getString(requireContext().contentResolver, Secure.ANDROID_ID)
        Log.e(TAG, "getDeviceId: $deviceId")
        if (InternetConnectivity.isConnected(requireContext())) {
            authViewModel.deviceLogin(deviceId)
        } else {
            showNoInternetDialog()
        }
    }


    private fun moveToWelcomeScreen() {
        Handler(Looper.getMainLooper()).postDelayed({
            if (pref.isFirstVisit) {
                val direction = NavGraphDirections.actionGlobalWelcomeScreenFragment()
                findNavController().navigate(direction)

            } else if (pref.isUserLogin) {
                val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
                findNavController().navigate(direction)
            } else {
                val direction = NavGraphDirections.actionGlobalLoginFragment()
                findNavController().navigate(direction)
            }
        }, 3000)

    }

}