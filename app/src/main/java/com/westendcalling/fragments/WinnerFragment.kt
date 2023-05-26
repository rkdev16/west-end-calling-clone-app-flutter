package com.westendcalling.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Global
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.WinnerScreenJudgesAdapter
import com.westendcalling.databinding.FragmentWinnerBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.WinnerScreenResModel
import com.westendcalling.viewmodels.ShowsViewModel

class WinnerFragment : Fragment() {
    private lateinit var binding: FragmentWinnerBinding
    private val showsViewModel: ShowsViewModel by viewModels()
    private val navArgs : WinnerFragmentArgs by  navArgs()
    private var mWinnerScreenJudgesAdapter: WinnerScreenJudgesAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mWinnerScreenJudgesAdapter = WinnerScreenJudgesAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,

        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWinnerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getResultData()
        setupObserver()
        setupAdapter()
        setupClickListener()

    }

    private fun setupObserver() {
        showsViewModel.getShowResultObserver.observe(viewLifecycleOwner){
            binding.progressBar.show(false)
            handleResultData(it)
        }
    }

    private fun handleResultData(it: CommonResModel<WinnerScreenResModel>?) {
        it?.response?.let { response ->

        if (response.success){


             mWinnerScreenJudgesAdapter?.submitList(response.winnerData.judges)
            binding.circleImageView2.loadFromUrl(response.winnerData.winners[0].image?:"")
            binding.tvWinnerName.text = response.winnerData.winners[0].name
            binding.ivRunnerUp1.loadFromUrl(response.winnerData.winners[1].image?:"")
            binding.tvRunnerup1Name.text = response.winnerData.winners[1].name
            binding.ivRunnerUp2.loadFromUrl(response.winnerData.winners[2].image?:"")
            binding.tvRunnerup2Name.text = response.winnerData.winners[2].name
            binding.ivRunnerUp3.loadFromUrl(response.winnerData.winners[3].image?:"")
            binding.tvRunnerup3Name.text = response.winnerData.winners[3].name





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

    private fun getResultData() {
        if (InternetConnectivity.isConnected(requireContext())){
            binding.progressBar.show(true)
            showsViewModel.showResult("Bearer ${pref.token}",navArgs.showId)
        }else{
            showNoInternetDialog()
        }
    }

    private fun setupAdapter() {
        binding.rvJudges.adapter = mWinnerScreenJudgesAdapter
    }

    private fun setupClickListener() {
        binding.ivBack.setSafeOnClickListener {
            findNavController().navigateUp()
        }
        binding.ivNext.setSafeOnClickListener {
            val directions = NavGraphDirections.actionGlobalVotingFragment(true)
            findNavController().navigate(directions)
        }
    }
}