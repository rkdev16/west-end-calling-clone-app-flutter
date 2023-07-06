package com.westendcalling.dashboard

import android.app.AlertDialog
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.accountable.preference.PrefKeys
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.loadProfileFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showConfirmationDialog
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavBottomGraphDirections
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.HomeShowAdapter
import com.westendcalling.databinding.FragmentHomeBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel
import com.westendcalling.viewmodels.ShowsViewModel
import java.text.SimpleDateFormat
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Calendar


class HomeFragment : Fragment(),HomeShowAdapter.IShowInfo {
    private lateinit var binding : FragmentHomeBinding
    private var mHomeShowAdapter : HomeShowAdapter ?=null
    private val showsViewModel : ShowsViewModel by viewModels()
    private val authViewModel : AuthViewModel by viewModels()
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


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(),R.drawable.card_gradient)
        setUserData()
        updateDeviceToken()
        setupObserver()
         getHomeShows()
        setupAdapter()
        setupClickListener()

    }

    private fun updateDeviceToken() {
        authViewModel.updateFcmToken("Bearer ${pref.token}", pref.getStringValue(PrefKeys.KEY_PREF_DEVICE_FCM_TOKEN)?:"")
    }

    private fun setUserData() {
        binding.ivUser.loadProfileFromUrl(pref.user.profile?:"")
        val separated: List<String> = pref.user.name?.split(" ") ?: arrayListOf()
        val firstName = separated[0]
        var lastName = ""
        if (separated.size > 1 ){
            val lastNameUser = separated.drop(1)
            lastName = lastNameUser.last()

        }
        binding.tvName.text = buildString {
            append(firstName)
            append(" ")
            append(lastName)
        }
        binding.tvRemainingVote.text = buildString {
            append(getString(R.string.vote_remaining))
            append(" ")
            append(if(pref.user.vote_count == null) 0 else pref.user.vote_count )
        }
    }

    private fun setupObserver() {
        showsViewModel.getShowsObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleHomeShowsResponse(it)

        }
        showsViewModel.getApplyTicketObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleApplyTicketResponse(it)
        }


    }

    private fun handleApplyTicketResponse(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
            if (response.success){
                pref.user = response.userData

                binding.tvRemainingVote.text = buildString {
                    append(getString(R.string.vote_remaining))
                    append(" ")
                    append(pref.user.vote_count)
                }
                binding.etTicketCode.text.clear()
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
            }else{
                Global.showMessage(requireView(),response.message)
            }

        }
    }

    private fun handleHomeShowsResponse(it: CommonResModel<ShowsResModel>?) {
        it?.response?.let { response ->
        if (response.success){
         if (response.shows.isEmpty()){
             binding.ivNoData.show(true)
             mHomeShowAdapter?.submitList(arrayListOf())
         }else{
             binding.ivNoData.show(false)
             mHomeShowAdapter?.submitList(response.shows)
         }
        }else{
            Global.showMessage(requireView(),response.message)
        }

        }?:run{
            showSimpleDialog(
                title = R.string.alert,

                message =   if (it?.statusCode == 401) "Unauthenticated" else it?.message?:"",
                positiveText =  if (it?.statusCode == 401) R.string.login else R.string.dismiss,
                isCancelable = false,
                onResponse = {
                    if (it?.statusCode == 401){
                        pref.isUserLogin =false
                        val direction = NavGraphDirections.actionGlobalLoginFragment()
                        mainNavController?.navigate(direction)
                    }
                }
            )
        }
    }


    private fun getHomeShows() {
        if(InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.homeShows("Bearer ${pref.token}")
        }else{
            showNoInternetDialog()
        }
    }

    private fun setupAdapter() {
        binding.rvShows.adapter = mHomeShowAdapter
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
   binding.btApply.setSafeOnClickListener {
          hideKeyboard(requireActivity().window,requireView())
       val ticketCode  = binding.etTicketCode.text.toString().trim()

       if (ticketCode.isEmpty()){
           Global.showMessage(requireView(),getString(R.string.please_enter_ticket_code))
           return@setSafeOnClickListener
       }


        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.applyTicket("Bearer ${pref.token}",ticketCode)
         }else{
            showNoInternetDialog()
         }



   }
    }

    override fun onShowInfo(position: Int,id : Int?) {
        id?.let {

            val direction = NavBottomGraphDirections.actionGlobalShowsDetailFragment2(it.toString())
            findNavController().navigate(direction)
          /*  val direction = NavGraphDirections.actionGlobalShowsDetailFragment(it.toString())
            mainNavController?.navigate(direction)*/
        }

    }

}
