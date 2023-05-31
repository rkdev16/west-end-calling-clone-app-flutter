package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Constants
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.databinding.FragmentVotingBinding


class VotingFragment : Fragment() {
private lateinit var binding : FragmentVotingBinding
private val navArgs : VotingFragmentArgs by navArgs()
    private var initialX = 0f
    private var initialY = 0f
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVotingBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (navArgs.fromWinnerScreen){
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
                                val direction = NavGraphDirections.actionGlobalDashboardFragment("")
                                findNavController().navigate(direction)
                                // Swipe right action detected
                                // Perform your desired action here
                            }
                        }

                        true
                    }
                    else -> false
                }
            }
            binding.tvVoting.setText(R.string.thanks_for_watching)
        }else{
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
                                // Swipe right action detected
                                // Perform your desired action here
                            }
                        }

                        true
                    }
                    else -> false
                }
            }
            binding.tvVoting.setText(R.string.thanks_for_voting)
        }
        setupClickListener()
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }

        binding.ivFacebook.setSafeOnClickListener {
            moveToBrowser(Constants.FACEBOOK_LINK)
        }
        binding.ivInstagram.setSafeOnClickListener {
            moveToBrowser(Constants.INSTAGRAM_LINK)
        }
        binding.ivTwitter.setSafeOnClickListener {
            moveToBrowser(Constants.TWITTER_LINK)
        }
        binding.ivTiktok.setSafeOnClickListener {
            moveToBrowser(Constants.TIK_TOK_LINK)
        }
        binding.ivYoutube.setSafeOnClickListener {
            moveToBrowser(Constants.YOU_TUBE_LINK)
        }


        binding.btWestendCalling.setSafeOnClickListener {
            moveToBrowser(Constants.WEB_SITE_LINK)
        }

    }





    private fun moveToBrowser(link: String) {
        val browserIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(link)
        )
        startActivity(browserIntent)

    }
}