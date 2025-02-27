package com.westendcalling.fragments

import android.app.Activity
import android.content.Intent
import android.content.IntentSender
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Global
import com.bumptech.glide.Glide
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.GraphRequest
import com.facebook.login.LoginBehavior
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.auth.api.identity.SignInCredential
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentLoginBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel
import timber.log.Timber
import java.io.File

private const val RC_SIGN_IN_GOOGLE = 101
class LoginFragment : Fragment() {
    private lateinit var binding: FragmentLoginBinding
    private val authViewModel: AuthViewModel by viewModels()
    private var mGoogleSignInClient: GoogleSignInClient? = null
    private var mCallbackManager: CallbackManager? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mCallbackManager = CallbackManager.Factory.create()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()

        mGoogleSignInClient = GoogleSignIn.getClient(requireContext(), gso)
        requireActivity().window.clearFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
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

    private fun setupClickListener() {
        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window, requireView())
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

        binding.ivGoogle.setSafeOnClickListener {
               signInGoogle()


        }

        binding.ivFacebook.setSafeOnClickListener {
//            signInFacebook()
        }
    }

//    private fun signInFacebook() {
//        val loginManager: LoginManager = LoginManager.getInstance()
//        // disconnectFromFacebook()
//        loginManager.setLoginBehavior(LoginBehavior.WEB_ONLY)
//
//        loginManager.logInWithReadPermissions(
//            this,
//            listOf("public_profile", "email")
//        )
//
//        loginManager.registerCallback(mCallbackManager, object : FacebookCallback<LoginResult> {
//            override fun onSuccess(result: LoginResult) {
//
//                Timber.d("onSuccess: $result")
//                result.let {
//                    val request = GraphRequest.newMeRequest(
//                        it.accessToken
//                    ) { jsonObject, response ->
//                        jsonObject?.let { it ->
//                            try {
//                                val fbId = it.getString("id")
//                                val name =
//                                    "${it.getString("first_name")} ${it.optString("last_name")}"
//                                var email = it.optString("email")
//                                if (email.isNullOrEmpty()) email = "$fbId@facebook.com"
//                                val url = "http://graph.facebook.com/$fbId/picture?type=large"
//
//                                Timber.d("onSuccess: $jsonObject")
//
//                                /*   authViewModel.socialLogin(
//                                        email,
//                                        mDeviceUDID?:"",
//                                        mDeviceToken?:"",
//                                        name,
//                                        "",
//                                        fbId,
//                                        "",
//                                        "Facebook",
//                                        url
//                                    )
//*/
//                            } catch (e: Exception) {
//                                Timber.d("onSuccess: ")
//                                Global.showMessage(binding.root, e.localizedMessage)
//                            }
//
//                        }
//
//                    }
//
//                    val params = Bundle()
//                    params.putString(
//                        "fields",
//                        "id, first_name, last_name, email,gender, birthday, location"
//                    )
//
//
//                    request.parameters = params
//                    request.executeAsync()
//
//                }
//
//
//                /*  helper?.saveBoolean(PrefKeys.KEY_IS_USER_LOG_IN, true)
//                      Toast.makeText(this@LoginActivity, "Success", Toast.LENGTH_LONG).show()
//                      moveTo(MainActivity())*/
//
//            }
//
//            override fun onCancel() {
//                Toast.makeText(requireContext(), "cancel", Toast.LENGTH_LONG).show()
//
//            }
//
//            override fun onError(error: FacebookException) {
//                Toast.makeText(requireContext(), error.toString(), Toast.LENGTH_LONG).show()
//            }
//
//        })
//    }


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


    private fun signInGoogle() {
        mGoogleSignInClient?.signOut()
        val signInIntent = mGoogleSignInClient?.signInIntent
        if (signInIntent != null) {
            startActivityForResult(signInIntent, RC_SIGN_IN_GOOGLE)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Timber.d("onActivityResult: $resultCode   $requestCode")


        // if (resultCode == RESULT_OK) {
        if (resultCode == Activity.RESULT_OK) {


            if (requestCode == RC_SIGN_IN_GOOGLE) {
                val task: Task<GoogleSignInAccount> =
                    GoogleSignIn.getSignedInAccountFromIntent(data)
                googleSignIn(task)
                Timber.d("onActivityResult: ${task.result.id}")
            } else {
                mCallbackManager?.onActivityResult(requestCode, resultCode, data)
            }

        } else {
            Timber.e("error while signing In")
        }
    }


    private fun googleSignIn(task: Task<GoogleSignInAccount>) {
        if (InternetConnectivity.isConnected(requireContext())) {
            try {
                val account = task.getResult(ApiException::class.java)
                binding.progressBar.show(true)
                authViewModel.socialLoginUser(
                    account.displayName ?: "",
                    account.email ?: "",
                    account.id ?: "",
                    "GOOGLE"
                )

            } catch (e: java.lang.Exception) {
                Timber.w("signInResult:failed code= ${e.localizedMessage}")
            }

        } else {
            showNoInternetDialog()
        }
    }



}