package com.westendcalling.dashboard

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.adapters.HomeShowAdapter
import com.westendcalling.databinding.FragmentHomeBinding


class HomeFragment : Fragment(),HomeShowAdapter.IShowInfo {
    private lateinit var binding : FragmentHomeBinding
    private var mHomeShowAdapter : HomeShowAdapter ?=null

    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     mHomeShowAdapter = HomeShowAdapter()
        mHomeShowAdapter?.setonClickListener(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding  = FragmentHomeBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
        setupAdapter()
        setupClickListener()
    }

    private fun setupAdapter() {
        binding.rvShows.adapter = mHomeShowAdapter
    }

    private fun setupClickListener() {
        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }
   binding.btApply.setSafeOnClickListener {
       val builder = AlertDialog.Builder(requireContext(),R.style.CustomAlertDialog).create()
       val view = layoutInflater.inflate(R.layout.custom_vote_dialog,null)
       val  buttonOk = view.findViewById<Button>(R.id.bt_ok)
       builder.setView(view)
       builder.setCancelable(true)

       buttonOk.setOnClickListener {
           builder.dismiss()
       }
       builder.setCanceledOnTouchOutside(false)
       builder.show()


   }
    }

    override fun onShowInfo(position: Int) {
        val direction = NavGraphDirections.actionGlobalShowsDetailFragment()
        mainNavController?.navigate(direction)
    }

}
