package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.text.style.TextAppearanceSpan
import android.text.style.UnderlineSpan
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Constants
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.isStrongPassword
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showConfirmationDialog
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentSignUpBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel
import java.util.regex.Pattern

private const val  TERMOFSERVICE = "Term of Service"
private const val  PRIVACYPOLICY = "Privacy Policy"
class SignUpFragment : Fragment() {
private lateinit var binding  : FragmentSignUpBinding
private val authViewModel : AuthViewModel by viewModels()
    private var initialX = 0f
    private var initialY = 0f


    val termOfService: ClickableSpan = object : ClickableSpan() {
        override fun onClick(view: View) {
          openTermServicePage()
        }

        override fun updateDrawState(ds: TextPaint) {
            super.updateDrawState(ds)
            ds.isUnderlineText = false
        }
    }

    private fun openTermServicePage() {
        val direction = NavGraphDirections.actionGlobalTermServiceFragment(Constants.TERMS_OF_SERVICE,"Terms of Service")
        findNavController().navigate(direction)
    }

    val privacyPolicy: ClickableSpan = object : ClickableSpan() {
        override fun onClick(view: View) {
           openPrivacyPolicyPage()
        }
        override fun updateDrawState(ds: TextPaint) {
            super.updateDrawState(ds)
            ds.isUnderlineText = false
        }


    }

    private fun openPrivacyPolicyPage() {
        val direction = NavGraphDirections.actionGlobalTermServiceFragment(Constants.PRIVACY_POLICY,"Privacy Policy")
        findNavController().navigate(direction)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSignUpBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupObserver()
        setupClickListener()


        val spannableString: Spannable = SpannableString(getString(R.string.term_of_service))
        spannableString.setSpan(termOfService, 15,30,  Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(privacyPolicy, 35, 49, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(ForegroundColorSpan(Color.WHITE), 15, 30, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(StyleSpan(Typeface.BOLD), 15, 30, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(UnderlineSpan(), 0, 0, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(ForegroundColorSpan(Color.WHITE), 35, 49, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
         spannableString.setSpan(StyleSpan(Typeface.BOLD), 35, 49, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)



        binding.tvTermCondition.setMovementMethod(LinkMovementMethod.getInstance())
        binding.tvTermCondition.text = spannableString
    }

    private fun setupObserver() {
        authViewModel.getRegisterUserObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleRegisterUserResponse(it)
        }
    }

    private fun handleRegisterUserResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
         if(response.success){
             pref.isUserLogin = true
             pref.user = response.userData
             pref.token = response.userData.token
             showSimpleDialog(
                 title = R.string.success,
                 message = response.message ?: "",
                 positiveText = R.string.ok,
                 onResponse = {
                     val direction = NavGraphDirections.actionGlobalDashboardFragment("1")
                     findNavController().navigate(direction)
                 }
             )

         }else{
             Global.showMessage(requireView(),response.message)
         }
        }?:run {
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

        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window,requireView())
        }

        binding.tvSignIn.setSafeOnClickListener {
            findNavController().navigateUp()
        }

        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
        binding.checkBox.setOnClickListener {
            toggleCheck()
        }


        binding.btRegister.setSafeOnClickListener {
            validateData()
        }
    }

    private fun toggleCheck() {
        binding.checkBox.isSelected = !binding.checkBox.isSelected
    }

    private fun validateData() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confPassword = binding.etConfPassword.text.toString().trim()
        val termAndCondition = binding.checkBox


     if (firstName.isEmpty()){
         Global.showMessage(requireView(),getString(R.string.please_enter_first_name))
         return
     }

        if (lastName.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_last_name))
            return
        }

        if (email.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_email))
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            Global.showMessage(requireView(),getString(R.string.please_enter_valid_email))
            return
        }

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

        if (!termAndCondition.isSelected){
            Global.showMessage(requireView(),getString(R.string.please_accept_term_conditions))
            return
        }

        if(InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            authViewModel.registerUser(firstName, lastName, email, password)
        }else{
            showNoInternetDialog()
        }

    }
}