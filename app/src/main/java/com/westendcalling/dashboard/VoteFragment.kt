package com.westendcalling.dashboard

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.ContestantListAdapter
import com.westendcalling.databinding.FragmentVoteBinding
import timber.log.Timber


class VoteFragment : Fragment() {

private lateinit var binding : FragmentVoteBinding
private var mContestantListAdapter : ContestantListAdapter?=null
    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }

      override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mContestantListAdapter = ContestantListAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       binding = FragmentVoteBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
         setUserData()
        setupAdapter()
        setupClickListener()
    }
    private fun setUserData() {
        binding.ivUser.loadFromUrl(pref.user.profile?:"")
        binding.tvName.text = pref.user.name
    }
    private fun setupAdapter() {
        binding.rvContestant.adapter = mContestantListAdapter
    }

    private fun setupClickListener() {
        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }


        binding.btVote.setSafeOnClickListener {
            val builder = AlertDialog.Builder(requireContext(),R.style.CustomAlertDialog).create()
            val view = layoutInflater.inflate(R.layout.custom_alert_dialog,null)
            val  buttonVote = view.findViewById<Button>(R.id.bt_vote)
            val  buttonChange = view.findViewById<Button>(R.id.bt_change)
            builder.setView(view)
            builder.setCancelable(true)
            buttonChange.setOnClickListener {
                builder.dismiss()
            }
            buttonVote.setOnClickListener {
                builder.dismiss()
               val directions = NavGraphDirections.actionGlobalVotingFragment(false)
                mainNavController?.navigate(directions)
            }
            builder.setCanceledOnTouchOutside(false)
            builder.show()

        }


    }
}