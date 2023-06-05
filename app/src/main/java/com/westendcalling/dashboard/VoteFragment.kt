package com.westendcalling.dashboard

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.loadProfileFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavBottomGraphDirections
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.ContestantListAdapter
import com.westendcalling.databinding.FragmentVoteBinding
import com.westendcalling.models.AddVoteResModel
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.ShowDetailResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.ShowsViewModel
import timber.log.Timber


class VoteFragment : Fragment(),ContestantListAdapter.ISelectContestant {

private lateinit var binding : FragmentVoteBinding
private var mContestantListAdapter : ContestantListAdapter?=null
    private val navArgs : VoteFragmentArgs by navArgs()
    val contestantIds = ArrayList<String>()
    val contestantName = ArrayList<String>()
    val contestantPosition = ArrayList<Int>()
    private val showsViewModel : ShowsViewModel by viewModels()
    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }

      override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mContestantListAdapter = ContestantListAdapter(requireContext())
          mContestantListAdapter?.setOnSelectedListener(this)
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
        getData()
        setupObserver()
         setUserData()
        setupAdapter()
        setupClickListener()
    }


    private fun getData() {
        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.getShowDetail("Bearer ${pref.token}",navArgs.showId)
        }else{
            showNoInternetDialog()
        }
    }


    private fun setupObserver() {
        showsViewModel.getShowsDetailObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleShowDetailDataResponse(it)
        }
        showsViewModel.getAddVoteObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleAddVoteResponse(it)
        }
    }

    private fun handleAddVoteResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let {  response ->
            if(response.success){

               pref.user = response.userData
                binding.tvRemainingVote.text = buildString {
                    append(getString(R.string.vote_remaining))
                    append(" ")
                    append(pref.user.vote_count)
                }
                val directions = NavGraphDirections.actionGlobalVotingFragment(false)
                mainNavController?.navigate(directions)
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


    private fun handleShowDetailDataResponse(it: CommonResModel<ShowDetailResModel>?) {
        it?.response?.let {  response ->
            if(response.success){
                binding.llNoLiveShow.show(false)
                binding.tvVoteHeader.show(true)
                binding.tvVoteDescription.show(true)
                binding.btVote.show(true)

                mContestantListAdapter?.submitList(response.show.contestants)

                when(response.show.status){
                    1 ->{
                        binding.btVote.isEnabled = true
                        binding.btVote.text = getString(R.string.vote_here)
                        binding.btVote.background = ContextCompat.getDrawable(requireContext(),R.drawable.button_gradient)

                    }
                    2 ->{

                        binding.btVote.isEnabled = false
                        binding.btVote.text = getString(R.string.voting_close)
                        binding.btVote.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_A8)
                    }
                    else -> {
                        binding.btVote.isEnabled = false
                        binding.btVote.text = getString(R.string.voting_comming_soon)
                        binding.btVote.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_ff)
                    }
                }


              /*else if((currentTime?:"" ) <= thresholdTime.toString()){
                binding.btVote.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_primary)
            }else{
                binding.btVote.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_primary)
            }*/

            }else{
                binding.llNoLiveShow.show(true)
                binding.tvVoteHeader.show(false)
                binding.tvVoteDescription.show(false)

                mContestantListAdapter?.submitList(arrayListOf())
               // Global.showMessage(requireView(),response.message)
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






    private fun setUserData() {
        binding.ivUser.loadProfileFromUrl(pref.user.profile?:"")
        binding.tvName.text = pref.user.name
        binding.tvRemainingVote.text = buildString {
            append(getString(R.string.vote_remaining))
            append(" ")
            append(if(pref.user.vote_count == null) 0 else pref.user.vote_count )
        }
    }
    private fun setupAdapter() {
        binding.rvContestant.adapter = mContestantListAdapter
    }

    private fun setupClickListener() {

        binding.ivUser.setSafeOnClickListener{
            val direction = NavBottomGraphDirections.actionGlobalNavProfile()
            findNavController().navigate(direction)
        }

        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }


        binding.btVote.setSafeOnClickListener {

            if (contestantIds.isEmpty()){
                Global.showMessage(requireView(),getString(R.string.please_select_contestant))
            }else{
                val builder = AlertDialog.Builder(requireContext(),R.style.CustomAlertDialog).create()
                val view = layoutInflater.inflate(R.layout.custom_alert_dialog,null)
                val  buttonVote = view.findViewById<Button>(R.id.bt_vote)
                val  buttonChange = view.findViewById<Button>(R.id.bt_change)
                val  message = view.findViewById<TextView>(R.id.tv_message)

                message.text = buildString {
                    if (contestantName.size == 1){
                        append(getString(R.string.are_you_sure_vote))
                        append(" ")
                        append(contestantName.get(0))
                        append("?")
                    }else{
                        append(getString(R.string.are_you_sure_vote))
                        append(" ")
                        append(contestantName.get(0))
                        append(" and ")
                        append(contestantName.get(1))
                        append("?")
                    }

                }
                builder.setView(view)
                builder.setCancelable(true)

                                buttonChange.setOnClickListener {
                    builder.dismiss()
                }
                buttonVote.setOnClickListener {
                    builder.dismiss()
                    if (InternetConnectivity.isConnected(requireContext())){
                        binding.progressBar.show(true)
                        showsViewModel.addVote("Bearer ${pref.token}",navArgs.showId,contestantIds)
                    }else{
                        showNoInternetDialog()
                    }

                }
                builder.setCanceledOnTouchOutside(false)
                builder.show()

            }


        }


    }

    override fun onSelectContestant(position: Int,id: Int?,name : String?) {

        id?.let {
                if (contestantIds.contains(it.toString()) && contestantPosition.contains(position)){
                    mContestantListAdapter?.notifySelectedItem(position,false)
                    contestantIds.remove(it.toString())
                    contestantPosition.remove(position)
                    contestantName.remove(name)
                }else{
                    mContestantListAdapter?.notifySelectedItem(position,true)
                    contestantIds.add(it.toString())
                    contestantPosition.add(position)
                    contestantName.add(name.toString())
                }
            }


        if (contestantIds.size > 2){
            mContestantListAdapter?.notifySelectedItem(contestantPosition.get(0),false)
            contestantIds.removeAt(0)
            contestantPosition.removeAt(0)
            contestantName.removeAt(0)

        }

        }


}