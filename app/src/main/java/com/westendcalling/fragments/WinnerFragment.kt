package com.westendcalling.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.view.GestureDetector
import android.view.GestureDetector.SimpleOnGestureListener
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.view.GestureDetectorCompat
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
import com.westendcalling.models.GlobalResModel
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

        if (response.success){
               binding.scroolView.show(true)
               binding.tvTitle.text = response.winnerData.showData.name
               binding.tvDate.text = Global.formatDate(response.winnerData.showData.date?:"")
             mWinnerScreenJudgesAdapter?.submitList(response.winnerData.judges)
             mRunnerUpAdapter?.submitList(response.winnerData.winners.drop(1))
            binding.circleImageView2.loadFromUrl(response.winnerData.winners[0].image?:"")
            binding.tvWinnerName.text = response.winnerData.winners[0].name
          /*  binding.ivRunnerUp1.loadFromUrl(response.winnerData.winners[1].image?:"")
            binding.tvRunnerup1Name.text = response.winnerData.winners[1].name
            binding.ivRunnerUp2.loadFromUrl(response.winnerData.winners[2].image?:"")
            binding.tvRunnerup2Name.text = response.winnerData.winners[2].name
            binding.ivRunnerUp3.loadFromUrl(response.winnerData.winners[3].image?:"")
            binding.tvRunnerup3Name.text = response.winnerData.winners[3].name
*/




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
        binding.rvRunnerUp.adapter = mRunnerUpAdapter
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


        binding.ivShare.setSafeOnClickListener {
            val screenshotBitmap = captureScreenshot()
            val screenshotUri = screenshotBitmap?.let { saveScreenshot(it) }
            screenshotUri?.let { shareScreenshot(it) }
        }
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