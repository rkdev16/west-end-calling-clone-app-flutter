package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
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
import com.westendcalling.BuildConfig
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.adapters.RunnerUpAdapter
import com.westendcalling.adapters.WinnerScreenJudgesAdapter
import com.westendcalling.databinding.FragmentWinnerBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.WinnerScreenResModel
import com.westendcalling.viewmodels.ShowsViewModel
import java.io.File
import java.io.FileOutputStream

class WinnerFragment : Fragment() {
    private lateinit var binding: FragmentWinnerBinding
    private val showsViewModel: ShowsViewModel by viewModels()
    private val navArgs : WinnerFragmentArgs by  navArgs()
    private var mWinnerScreenJudgesAdapter: WinnerScreenJudgesAdapter? = null
    private var mRunnerUpAdapter: RunnerUpAdapter? = null
    private var initialX = 0f
    private var initialY = 0f
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mWinnerScreenJudgesAdapter = WinnerScreenJudgesAdapter()
        mRunnerUpAdapter = RunnerUpAdapter(requireContext())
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
            if (response.success) {
                // Show content
                binding.scroolView.show(true)
                binding.tvTitle.text = response.winnerData.showData.name
                binding.tvDate.text = Global.formatDateWinner(response.winnerData.showData.date ?: "")

                // Judges Winner (First Winner)
                if (response.winnerData.winners.isNotEmpty()) {
                    val firstWinner = response.winnerData.winners[0]
                    binding.ivJudgesWinner.loadFromUrl(firstWinner.image ?: "")
                    binding.tvWinnerNameJudgesWinner.text = firstWinner.name
                }

                // Audience Winner (Last Winner)
                if (response.winnerData.winners.size > 1) {
                    val lastWinner = response.winnerData.winners.last()
                    binding.ivAudience.loadFromUrl(lastWinner.image ?: "")
                    binding.tvWinnerNameAudience.text = lastWinner.name
                }

                // Runner-Up Data (Winners between First and Last)
                val runnerUpWinners = response.winnerData.winners.drop(1).dropLast(1) // Skip first and last winners

                // Conditional display of Judges
                if (runnerUpWinners.size <= 2) {
                    // Show Judges section
                    binding.rvJudges.show(true)
                    binding.tvJudgesHeader.show(true)
                } else {
                    // Hide Judges section
                    binding.rvJudges.show(false)
                    binding.tvJudgesHeader.show(false)
                }

                if (runnerUpWinners.isNotEmpty()) {
                    // Assuming you have 6 runner-up slots (const_runner_first to const_runner_six)
                    // Show the first runner-up slot
                    binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                    binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name
                    binding.constRunnerFirst.show(true) // Ensure first runner-up is visible

                    // Handle the visibility of the other runner-up slots
                    when (runnerUpWinners.size) {
                        1 -> {
                            // Hide all other runner-up slots if there's only one runner-up
                            binding.constRunnerSecond.show(false)
                            binding.constRunnerThird.show(false)
                            binding.constRunnerFour.show(false)
                            binding.constRunnerFive.show(false)
                            binding.constRunnerSix.show(false)
                        }
                        2 -> {
                            // Show second runner-up slot, hide the rest

                            binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                            binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name

                            binding.ivRunnerUpSecond.loadFromUrl(runnerUpWinners[1].image ?: "")
                            binding.tvRunnerUpNameSecond.text = runnerUpWinners[1].name



                            binding.constRunnerFirst.show(true)
                            binding.constRunnerSecond.show(true)
                            binding.constRunnerThird.show(false)
                            binding.constRunnerFour.show(false)
                            binding.constRunnerFive.show(false)
                            binding.constRunnerSix.show(false)
                        }
                        3 -> {
                            // Show up to third runner-up slot, hide the rest

                            binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                            binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name

                            binding.ivRunnerUpSecond.loadFromUrl(runnerUpWinners[1].image ?: "")
                            binding.tvRunnerUpNameSecond.text = runnerUpWinners[1].name

                            binding.ivRunnerUpThird.loadFromUrl(runnerUpWinners[2].image ?: "")
                            binding.tvRunnerUpNameThird.text = runnerUpWinners[2].name

                            binding.constRunnerFirst.show(true)
                            binding.constRunnerSecond.show(true)
                            binding.constRunnerThird.show(true)
                            binding.constRunnerFour.show(false)
                            binding.constRunnerFive.show(false)
                            binding.constRunnerSix.show(false)
                        }
                        4 -> {
                            // Show up to fourth runner-up slot, hide the rest

                            binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                            binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name

                            binding.ivRunnerUpSecond.loadFromUrl(runnerUpWinners[1].image ?: "")
                            binding.tvRunnerUpNameSecond.text = runnerUpWinners[1].name

                            binding.ivRunnerUpThird.loadFromUrl(runnerUpWinners[2].image ?: "")
                            binding.tvRunnerUpNameThird.text = runnerUpWinners[2].name

                            binding.ivRunnerUpFour.loadFromUrl(runnerUpWinners[3].image ?: "")
                            binding.tvRunnerUpNameFour.text = runnerUpWinners[3].name

                            binding.constRunnerFirst.show(true)
                            binding.constRunnerSecond.show(true)
                            binding.constRunnerThird.show(true)
                            binding.constRunnerFour.show(true)
                            binding.constRunnerFive.show(false)
                            binding.constRunnerSix.show(false)
                        }
                        5 -> {
                            // Show up to fifth runner-up slot, hide the rest

                            binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                            binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name

                            binding.ivRunnerUpSecond.loadFromUrl(runnerUpWinners[1].image ?: "")
                            binding.tvRunnerUpNameSecond.text = runnerUpWinners[1].name

                            binding.ivRunnerUpFour.loadFromUrl(runnerUpWinners[2].image ?: "")
                            binding.tvRunnerUpNameFour.text = runnerUpWinners[2].name

                            binding.ivRunnerUpFive.loadFromUrl(runnerUpWinners[3].image ?: "")
                            binding.tvRunnerUpNameFive.text = runnerUpWinners[3].name

                            binding.ivRunnerUpSix.loadFromUrl(runnerUpWinners[4].image ?: "")
                            binding.tvRunnerUpNameSix.text = runnerUpWinners[4].name

                            binding.constRunnerFirst.show(true)
                            binding.constRunnerSecond.show(true)
                            binding.constRunnerThird.show(false)
                            binding.constRunnerFour.show(true)
                            binding.constRunnerFive.show(true)
                            binding.constRunnerSix.show(true)
                        }
                        6 -> {
                            // Show all six runner-up slots

                            binding.ivRunnerUpFirst.loadFromUrl(runnerUpWinners[0].image ?: "")
                            binding.tvRunnerUpNameFirst.text = runnerUpWinners[0].name

                            binding.ivRunnerUpSecond.loadFromUrl(runnerUpWinners[1].image ?: "")
                            binding.tvRunnerUpNameSecond.text = runnerUpWinners[1].name

                            binding.ivRunnerUpThird.loadFromUrl(runnerUpWinners[2].image ?: "")
                            binding.tvRunnerUpNameThird.text = runnerUpWinners[2].name

                            binding.ivRunnerUpFour.loadFromUrl(runnerUpWinners[3].image ?: "")
                            binding.tvRunnerUpNameFour.text = runnerUpWinners[3].name

                            binding.ivRunnerUpFive.loadFromUrl(runnerUpWinners[4].image ?: "")
                            binding.tvRunnerUpNameFive.text = runnerUpWinners[4].name

                            binding.ivRunnerUpSix.loadFromUrl(runnerUpWinners[5].image ?: "")
                            binding.tvRunnerUpNameSix.text = runnerUpWinners[5].name

                            binding.constRunnerFirst.show(true)
                            binding.constRunnerSecond.show(true)
                            binding.constRunnerThird.show(true)
                            binding.constRunnerFour.show(true)
                            binding.constRunnerFive.show(true)
                            binding.constRunnerSix.show(true)
                        }
                    }
                }else{
                    binding.constRunnerFirst.show(false)
                    binding.constRunnerSecond.show(false)
                    binding.constRunnerThird.show(false)
                    binding.constRunnerFour.show(false)
                    binding.constRunnerFive.show(false)
                    binding.constRunnerSix.show(false)
                }

                // Update adapters for judges and runner-up lists
                mWinnerScreenJudgesAdapter?.submitList(response.winnerData.judges)

            } else {
                Global.showMessage(requireView(), response.message)
            }
        } ?: run {
            showSimpleDialog(
                title = R.string.alert,
                message = it?.message ?: "",
                positiveText = R.string.dismiss,
                onResponse = { }
            )
        }
    }




//    private fun handleResultData(it: CommonResModel<WinnerScreenResModel>?) {
//        it?.response?.let { response ->
//        if (response.success){
//               binding.scroolView.show(true)
//               binding.tvTitle.text = response.winnerData.showData.name
//               binding.tvDate.text = Global.formatDateWinner(response.winnerData.showData.date?:"")
//             mWinnerScreenJudgesAdapter?.submitList(response.winnerData.judges)
//             mRunnerUpAdapter?.submitList(response.winnerData.winners.drop(1))
//
//            if (response.winnerData.winners.isNotEmpty()){
//                binding.ivJudgesWinner.loadFromUrl(response.winnerData.winners[0].image?:"")
//                binding.tvWinnerNameJudgesWinner.text = response.winnerData.winners[0].name
//            }
//
//        }else{
//            Global.showMessage(requireView(),response.message)
//        }
//
//        }?:run{
//            showSimpleDialog(
//                title = R.string.alert,
//                message = it?.message ?: "",
//                positiveText = R.string.dismiss,
//                onResponse = {
//
//                }
//            )
//        }
//    }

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
//        binding.rvRunnerUp.adapter = mRunnerUpAdapter
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupClickListener() {


        binding.scroolView.setOnTouchListener { _, event ->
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
                        if (diffX < 0) {
                         val direction = NavGraphDirections.actionGlobalVotingFragment(true)
                            findNavController().navigate(direction)
                        }else{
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
        binding.ivNext.setSafeOnClickListener {
            val directions = NavGraphDirections.actionGlobalVotingFragment(true)
            findNavController().navigate(directions)
        }


//        binding.ivShare.setSafeOnClickListener {
//            val screenshotBitmap = captureScreenshot()
//            val screenshotUri = screenshotBitmap?.let { saveScreenshot(it) }
//            screenshotUri?.let { shareScreenshot(it) }
//        }
    }

    private fun captureScreenshot(): Bitmap? {
        try {
            // Take the screenshot
            val view = requireActivity().window.decorView.rootView
            view.isDrawingCacheEnabled = true
            val bitmap = Bitmap.createBitmap(view.drawingCache)
            view.isDrawingCacheEnabled = false
            return bitmap
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }


    private fun saveScreenshot(bitmap: Bitmap): Uri? {
        val imageFile = File(requireActivity().getExternalFilesDir(null), "screenshot.png")
        val outputStream = FileOutputStream(imageFile)
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStream)
        outputStream.flush()
        outputStream.close()
        return FileProvider.getUriForFile(
            requireContext(),
            BuildConfig.APPLICATION_ID + ".fileprovider",
            imageFile
        )
    }


    private fun shareScreenshot(uri: Uri?) {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "image/png"
        intent.putExtra(Intent.EXTRA_STREAM, uri)
        startActivity(Intent.createChooser(intent, "Share Screenshot"))
    }









}