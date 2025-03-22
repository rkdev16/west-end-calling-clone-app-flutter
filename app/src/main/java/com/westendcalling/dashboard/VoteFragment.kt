package com.westendcalling.dashboard

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Constants
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.loadProfileFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.ContestantListAdapter
import com.westendcalling.databinding.FragmentVoteBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.ShowDetailResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.ShowsViewModel

class VoteFragment : Fragment(),ContestantListAdapter.ISelectContestant {

private lateinit var binding : FragmentVoteBinding
private var mContestantListAdapter : ContestantListAdapter?=null
    private val navArgs : VoteFragmentArgs by navArgs()
    val contestantIds = ArrayList<String>()
    val contestantName = ArrayList<String>()
    val contestantPosition = ArrayList<Int>()
    private val showsViewModel : ShowsViewModel by viewModels()
    var showId : String = ""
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
            showsViewModel.fetchCurrentShow()
        }else{
            showNoInternetDialog()
        }
    }


    private fun setupObserver() {
        showsViewModel.getShowsDetailObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleShowDetailDataResponse(it)
        }
        showsViewModel.getAddVoteObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleAddVoteResponse(it)
        }
        showsViewModel.getApplyTicketObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleApplyTicketResponse(it)
        }
    }


    private fun handleApplyTicketResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                pref.user = response.userData

                binding.tvRemainingVote.text = buildString {
                    append(getString(R.string.vote_remaining))
                    append(" ")
                    append(pref.user.vote_count)
                }
                binding.etTicketCode.text.clear()
                val builder =
                    AlertDialog.Builder(requireContext(), R.style.CustomAlertDialog).create()
                val view = layoutInflater.inflate(R.layout.custom_vote_dialog, null)
                val buttonOk = view.findViewById<Button>(R.id.bt_ok)
                builder.setView(view)
                builder.setCancelable(true)

                buttonOk.setOnClickListener {
                    builder.dismiss()
                }
                builder.setCanceledOnTouchOutside(false)
                builder.show()
            } else {
                Global.showMessage(requireView(), response.message)
            }

        }
    }

    private fun handleAddVoteResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                contestantIds.removeAll(contestantIds.toSet())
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
                  showId = response.show.showData.id.toString()
                mContestantListAdapter?.submitList(response.show.contestants)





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
//        binding.ivUser.loadProfileFromUrl(pref.user.profile?:"")
//        val separated: List<String> = pref.user.name?.split(" ") ?: arrayListOf()
//        val firstName = separated[0]
//        var lastName = ""
//        if (separated.size > 1 ){
//            val lastNameUser = separated.drop(1)
//            lastName = lastNameUser.last()
//
//        }
//        binding.tvName.text = buildString {
//            append(firstName)
//            append(" ")
//            append(lastName)
//        }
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

//        binding.ivUser.setSafeOnClickListener{
//            val direction = NavBottomGraphDirections.actionGlobalNavProfile()
//            findNavController().navigate(direction)
//        }

        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }


        binding.btVote.setSafeOnClickListener {

            if (contestantIds.isEmpty() || contestantIds.size == 1) {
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
                        showsViewModel.addVote("Bearer ${pref.token}",showId,contestantIds)
                    }else{
                        showNoInternetDialog()
                    }

                }
                builder.setCanceledOnTouchOutside(false)
                builder.show()

            }


        }

//        binding.btWestEnd.setSafeOnClickListener {
//            moveToBrowser(Constants.WEB_SITE_LINK)
//        }

        binding.btApply.setSafeOnClickListener {
            hideKeyboard(requireActivity().window, requireView())
            val ticketCode = binding.etTicketCode.text.toString().trim()

            if (ticketCode.isEmpty()) {
                Global.showMessage(requireView(), getString(R.string.please_enter_ticket_code))
                return@setSafeOnClickListener
            }


            if (InternetConnectivity.isConnected(requireContext())) {
                binding.progressBar.show(true)
                showsViewModel.applyTicket("Bearer ${pref.token}", ticketCode)
            } else {
                showNoInternetDialog()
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
    private fun moveToBrowser(link: String) {
        val browserIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(link)
        )
        startActivity(browserIntent)

    }

}