package com.westendcalling.fragments

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.navigation.fragment.findNavController
import com.accountable.utils.Global
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.FragmentVerifyOtpBinding


class VerifyOtpFragment : Fragment() {
private lateinit var binding : FragmentVerifyOtpBinding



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
        setOtpText()
        setupClickListener()
    }

    private fun setupClickListener() {
        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window,requireView())
        }
        binding.ivBack.setSafeOnClickListener{
            findNavController().navigateUp()
        }
        binding.btVerify.setSafeOnClickListener {
            val direction = VerifyOtpFragmentDirections.actionVerifyOtpFragmentToCreatePasswordFragment()
            findNavController().navigate(direction)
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

}