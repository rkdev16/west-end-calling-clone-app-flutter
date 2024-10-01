package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.text.HtmlCompat
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Constants
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.ContestantAdapter
import com.westendcalling.adapters.JudgesAdapter
import com.westendcalling.dashboard.DashboardFragment
import com.westendcalling.databinding.FragmentShowsDetailBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.ShowDetailResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.viewmodels.ShowsViewModel
import java.text.SimpleDateFormat
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale

class ShowsDetailFragment : Fragment() {
    private lateinit var binding: FragmentShowsDetailBinding
    private var mJudgesAdapter: JudgesAdapter? = null
    private var mContestantAdapter: ContestantAdapter? = null
    private val navArgs : ShowsDetailFragmentArgs by navArgs()
    private val showsViewModel : ShowsViewModel by viewModels()
    var currentTime : String?=""
    private var initialX = 0f
    private var initialY = 0f
    private val mainNavController : NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mContestantAdapter = ContestantAdapter()
        mJudgesAdapter = JudgesAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentShowsDetailBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvShows.background = ContextCompat.getDrawable(requireContext(), R.drawable.img_bg)
        getCurrentTime()
        getData()
        setupObserver()
        setupAdapter()
        setupClickListener()
    }
    private fun getCurrentTime() {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("h:mm aa")
        val currentDate = dateFormat.format(calendar.time)
        currentTime = currentDate.toString()
        Log.d("TAG", "getCurrentTime: $currentTime")
    }
    fun formatDate(source:String) : String {
        return try {
            val date =
                SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(source)

            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(date)
        } catch (e: Exception) {

            ""
        }
    }

    private fun setupObserver() {
        showsViewModel.getShowsDetailObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            binding.scrollView.show(true)
            binding.btVoteHere.show(true)
            handleShowDetailDataResponse(it)
        }
        showsViewModel.getSendNotificationObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleSendNotificationDataResponse(it)
        }
    }

    private fun handleSendNotificationDataResponse(it: CommonResModel<GlobalResModel>?) {
        it?.response?.let {  response ->
            if(response.success){
                Global.showMessage(requireView(),response.message)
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
            binding.btVoteHere.show(true)
            binding.switchCompat.show(true)
            binding.tvNotification.show(true)
            binding.tvNotification.show(true)
            binding.tvHeader.text = response.show.showData.name
            binding.switchCompat.isChecked = response.show.notify_status == 1

            val htmlContent = response.show.showData.address?.replace("<p>", "")?.replace("</p>", "") ?: ""
            binding.tvDateTime.text = HtmlCompat.fromHtml(htmlContent, HtmlCompat.FROM_HTML_MODE_LEGACY)

            binding.tvShowInfo.text = requireContext().getString(R.string.show_information)

            mJudgesAdapter?.submitList(response.show.judges)
            mContestantAdapter?.submitList(response.show.contestants)

               when(response.show.status){
                   1 ->{
                       binding.btVoteHere.isEnabled = true
                       binding.btVoteHere.text = getString(R.string.vote_here)
                       binding.btVoteHere.background = ContextCompat.getDrawable(requireContext(),R.drawable.button_gradient)


                   }
                   2 ->{
                       binding.btVoteHere.isEnabled = false
                       binding.btVoteHere.text = getString(R.string.voting_close)
                       binding.btVoteHere.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_A8)
                   }
                   else -> {
                       binding.btVoteHere.isEnabled = false
                       binding.btVoteHere.text = getString(R.string.voting_comming_soon)
                       binding.btVoteHere.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_ff)
                   }
               }
          /*else if((currentTime?:"" ) <= thresholdTime.toString()){
                binding.btVoteHere.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_primary)
            }else{
                binding.btVoteHere.backgroundTintList = ContextCompat.getColorStateList(requireContext(),R.color.color_primary)
            }*/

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




    private fun getData() {
        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.getShowDetail("Bearer ${pref.token}",navArgs.id)
        }else{
            showNoInternetDialog()
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupClickListener() {

        binding.scrollView.setOnTouchListener { _, event ->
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
            binding.ivBack.setSafeOnClickListener {
                findNavController().navigateUp()
            }


        binding.switchCompat.setSafeOnClickListener {
            if (InternetConnectivity.isConnected(requireContext())){
                binding.progressBar.show(true)
                showsViewModel.sendPushNotification(navArgs.id)
            }else{
                showNoInternetDialog()
            }
        }

            binding.btVoteHere.setSafeOnClickListener {
                pref.isFromShowDetailScreen = true
                val direction = NavGraphDirections.actionGlobalDashboardFragment(navArgs.id)
                mainNavController?.navigate(direction)
            }





        }




    private fun setupAdapter() {
        binding.rvJudges.adapter = mJudgesAdapter
        binding.rvContestant.adapter = mContestantAdapter

    }
}