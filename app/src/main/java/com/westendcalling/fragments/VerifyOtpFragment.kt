package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.FragmentVerifyOtpBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.viewmodels.AuthViewModel


class VerifyOtpFragment : Fragment() {
private lateinit var binding : FragmentVerifyOtpBinding
private val navArgs : VerifyOtpFragmentArgs by navArgs()
    var timer : CountDownTimer?=null
    private var timeLeft: Long = 0
    private var resendOtp : String?=null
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
    binding = FragmentVerifyOtpBinding.inflate(inflater,container,false)
        return binding.root
    }
    class GenericKeyEvent internal constructor(private val currentView: EditText, private val previousView: EditText?) : View.OnKeyListener{
        override fun onKey(p0: View?, keyCode: Int, event: KeyEvent?): Boolean {
            if(event!!.action == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_DEL && currentView.id != R.id.et_otp_1 && currentView.text.isEmpty()) {
                previousView!!.text = null
                previousView.requestFocus()
                return true
            }
            return false
        }
    }

    class GenericTextWatcher internal constructor(private val context: Context, private val currentView: View, private val nextView: View?) :
        TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

        }

        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        }

        override fun afterTextChanged(editable: Editable) {
            val text = editable.toString()
            when (currentView.id) {
                R.id.et_otp_1 -> if (text.length == 1)nextView!!.requestFocus()
                R.id.et_otp_2 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.et_otp_3 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.et_otp_4 -> if (text.length == 1) Global.hideKeyboard(context,currentView)


            }
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        resendTimer()
        setupObserver()
        setOtpText()
        setupClickListener()
    }
    private fun setupObserver() {
        authViewModel.getForgotPasswordObserver.observe(viewLifecycleOwner){
            handleForgotPasswordResponse(it)
        }

    }

    private fun handleForgotPasswordResponse(it: CommonResModel<GlobalResModel>?) {
        it?.response?.let { response ->
            if (response.success){
               resendOtp = response.otp.toString()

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



        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window,requireView())
        }
        binding.ivBack.setSafeOnClickListener{
            findNavController().navigateUp()
        }
        binding.btVerify.setSafeOnClickListener {
            hideKeyboard(requireActivity().window,requireView())
            val inputOtp = buildString {
                append(binding.etOtp1.text.toString().trim())
                append(binding.etOtp2.text.toString().trim())
                append(binding.etOtp3.text.toString().trim())
                append(binding.etOtp4.text.toString().trim())
            }
            if (inputOtp.isEmpty()){
                Global.showMessage(requireView(),getString(R.string.please_enter_otp))
                return@setSafeOnClickListener
            }
            val direction = VerifyOtpFragmentDirections.actionVerifyOtpFragmentToCreatePasswordFragment(navArgs.email)
            findNavController().navigate(direction)

          /*  if (inputOtp == navArgs.serverOtp || inputOtp == resendOtp){
                timer?.cancel()
                val direction = VerifyOtpFragmentDirections.actionVerifyOtpFragmentToCreatePasswordFragment(navArgs.email)
                    findNavController().navigate(direction)

            }else{
                Global.showMessage(requireView(),getString(R.string.please_enter_correct_otp))
            }
*/
        }
        binding.tvResend.setOnClickListener {
            if (InternetConnectivity.isConnected(requireContext())) {
                binding.etOtp1.text?.clear()
                binding.etOtp2.text?.clear()
                binding.etOtp3.text?.clear()
                binding.etOtp4.text?.clear()
                //      binding.progressBar.show(true)
                resendTimer()
               authViewModel.forgotPassword(navArgs.email)

            }else{
                showNoInternetDialog()
            }
        }

    }


    private fun setOtpText() {
        binding.etOtp1.addTextChangedListener(GenericTextWatcher(requireContext(),binding.etOtp1,binding.etOtp2))
        binding.etOtp2.addTextChangedListener(GenericTextWatcher( requireContext(),binding.etOtp2, binding.etOtp3))
        binding.etOtp3.addTextChangedListener(GenericTextWatcher(requireContext(),binding.etOtp3, binding.etOtp4))
        binding.etOtp4.addTextChangedListener(GenericTextWatcher(requireContext(),binding.etOtp4, null))
        binding.etOtp1.setOnKeyListener(GenericKeyEvent(binding.etOtp1, null))
        binding.etOtp2.setOnKeyListener(GenericKeyEvent(binding.etOtp2, binding.etOtp1))
        binding.etOtp3.setOnKeyListener(GenericKeyEvent(binding.etOtp3, binding.etOtp2))
        binding.etOtp4.setOnKeyListener(GenericKeyEvent(binding.etOtp4, binding.etOtp3))
    }


    private fun resendTimer() {
        timer = object : CountDownTimer(55000, 1000) {

            // Callback function, fired on regular interval
            override fun onTick(millisUntilFinished: Long) {
                timeLeft = millisUntilFinished
                binding.tvResend.text = (" in " + timeLeft / 1000 + "s")
                binding.tvResend.isEnabled = false
                binding.tvResend.isFocusable = false
            }

            // Callback function, fired
            // when the time is up
            override fun onFinish() {
                binding.tvResend.setText(R.string.resend)
                binding.tvResend.isEnabled = true
                binding.tvResend.isFocusable = true

            }
        }
        timer?.start()
    }
    override fun onPause() {
        super.onPause()
        timer?.onTick(timeLeft)
    }



}