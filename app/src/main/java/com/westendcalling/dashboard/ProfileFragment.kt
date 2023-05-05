package com.westendcalling.dashboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
  private lateinit var binding : FragmentProfileBinding
  private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
        setupListener()
    }

    private fun setupListener() {


     binding.root.setSafeOnClickListener {
         hideKeyboard(requireActivity().window,requireView())
     }
        binding.tvChangePassword.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalChangePasswordFragment()
             mainNavController?.navigate(direction)
        }

        binding.tvEditProfile.setSafeOnClickListener {
            binding.btSignOut.show(false)
            binding.btSave.show(true)

        }
     binding.ivNotification.setSafeOnClickListener {
         val direction = NavGraphDirections.actionGlobalNotificationFragment()
         mainNavController?.navigate(direction)
     }

        binding.btSave.setSafeOnClickListener {
            binding.btSignOut.show(true)
            binding.btSave.show(false)
        }
    }
}