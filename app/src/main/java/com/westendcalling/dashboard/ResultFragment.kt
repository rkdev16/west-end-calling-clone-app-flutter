package com.westendcalling.dashboard

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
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
import com.westendcalling.adapters.ResultAdapter
import com.westendcalling.databinding.FragmentResultBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.ResultResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.viewmodels.ShowsViewModel
import okhttp3.internal.wait

class ResultFragment : Fragment() ,ResultAdapter.IResult {
    private lateinit var binding: FragmentResultBinding
    private val showsViewModel: ShowsViewModel by viewModels()
    private var mTodayResultAdapter: ResultAdapter? = null
    private var mResultAdapter: ResultAdapter? = null
    private val mainNavController: NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mTodayResultAdapter = ResultAdapter(requireContext())
        mResultAdapter = ResultAdapter(requireContext())
        mTodayResultAdapter?.setonResultClickListener(this)
        mResultAdapter?.setonResultClickListener(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentResultBinding.inflate(inflater, container, false)

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.card_gradient)
        getResultData()
        setupObserver()
        setUserData()
        setupAdapter()
        setupClickListener()
    }



    private fun setupObserver() {
        showsViewModel.getTodayShowsObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleTodayShowsResponse(it)
        }
    }

    private fun handleTodayShowsResponse(it: CommonResModel<ResultResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                binding.scrollView.show(true)
                if (response.shows.todayShows.isEmpty()) {
                    binding.ivNoData.show(true)
                   binding.rvTodayResult.show(false)
                } else {
                    binding.rvTodayResult.show(true)
                    binding.ivNoData.show(false)
                    mTodayResultAdapter?.submitList(response.shows.todayShows)
                }
                  if (response.shows.pastShows.isEmpty()) {
                    binding.ivNoDataPast.show(true)
                    mResultAdapter?.submitList(arrayListOf())
                } else {
                    binding.ivNoDataPast.show(false)
                    mResultAdapter?.submitList(response.shows.pastShows)
                }


            } else {
                Global.showMessage(requireView(), response.message)
            }

        } ?: run {
            showSimpleDialog(
                title = R.string.alert,
                message = it?.message ?: "",
                positiveText = R.string.dismiss,
                onResponse = {

                }
            )
        }

    }


        private fun getResultData() {
            if (InternetConnectivity.isConnected(requireContext())) {
                binding.progressBar.show(true)
                showsViewModel.fetchTodayShows("Bearer ${pref.token}")
            } else {
                showNoInternetDialog()
            }
        }

        private fun setUserData() {
//            binding.ivUser.loadProfileFromUrl(pref.user.profile ?: "")
//            val separated: List<String> = pref.user.name?.split(" ") ?: arrayListOf()
//            val firstName = separated[0]
//            var lastName = ""
//            if (separated.size > 1 ){
//                val lastNameUser = separated.drop(1)
//                lastName = lastNameUser.last()
//            }
//            binding.tvName.text = buildString {
//                append(firstName)
//                append(" ")
//                append(lastName)
//            }
            binding.tvRemainingVote.text = buildString {
                append(getString(R.string.vote_remaining))
                append(" ")
                append(if(pref.user.vote_count == null) 0 else pref.user.vote_count )
            }
        }

        private fun setupAdapter() {
            binding.rvTodayResult.adapter = mTodayResultAdapter
            binding.rvPastShows.adapter = mResultAdapter
        }

        private fun setupClickListener() {
//            binding.ivUser.setSafeOnClickListener{
//                val direction = NavBottomGraphDirections.actionGlobalNavProfile()
//                findNavController().navigate(direction)
//            }
            binding.ivNotification.setSafeOnClickListener {
                val direction = NavGraphDirections.actionGlobalNotificationFragment()
                mainNavController?.navigate(direction)
            }

        }

        override fun onResultClick(position: Int,id: Int?) {
            id?.let {
                val direction = NavGraphDirections.actionGlobalWinnerFragment(it.toString())
                mainNavController?.navigate(direction)
            }

        }
    }


