package com.westendcalling.dashboard

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.accountable.preference.PrefKeys
import com.accountable.utils.Global
import com.canhub.cropper.CropImageContract
import com.canhub.cropper.CropImageView
import com.canhub.cropper.options
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.extentions.hideKeyboard
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.loadProfileFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.chirp.utils.extentions.show
import com.chirp.utils.extentions.showConfirmationDialog
import com.chirp.utils.extentions.showNoInternetDialog
import com.chirp.utils.extentions.showSimpleDialog
import com.westendcalling.NavGraphDirections
import com.westendcalling.R
import com.westendcalling.activities.pref
import com.westendcalling.databinding.FragmentProfileBinding
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.UserData
import com.westendcalling.models.UserResModel
import com.westendcalling.viewmodels.AuthViewModel
import okhttp3.MultipartBody

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private val authViewModel: AuthViewModel by viewModels()
    private val mainNavController: NavController? by lazy { activity?.findNavController(R.id.nav_host_fragment) }
    private var mImage: MultipartBody.Part? = null


    @SuppressLint("NotifyDataSetChanged")
    private val cropImageResult = registerForActivityResult(CropImageContract()) { result ->
        if (result.isSuccessful) {


            binding.ivUserProfile.loadFromUrl(result.uriContent.toString())
            mImage = Global.prepareImagePart("image", result.uriContent, requireContext())
            //  Timber.d( "setEditPostData: ${result.uriContent}")

        }


    }


    private val cameraPermissionResult =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if (it) {
                startCrop()
            } else {
                Global.showMessage(requireView(), getString(R.string.permission_Denied))
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mcvUserProfile.background = ContextCompat.getDrawable(requireContext(), R.drawable.card_gradient)
        setUserData()

        setupObserver()
        setupListener()
    }

    private fun setupObserver() {
        authViewModel.getUserProfileObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleUserProfileData(it)
        }
        authViewModel.getDeleteAccountObserver.observe(viewLifecycleOwner) {
            binding.progressBar.show(false)
            handleDeleteAccount(it)
        }
    }

    private fun handleDeleteAccount(it: CommonResModel<GlobalResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                pref.isUserLogin =false
                val direction = NavGraphDirections.actionGlobalLoginFragment()
                mainNavController?.navigate(direction)
            } else {
                Global.showMessage(requireView(), response.message)
            }

        } ?: run {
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

    private fun updateDeviceToken() {
        authViewModel.updateFcmToken("Bearer ${pref.token}", "")
    }

    private fun handleUserProfileData(it: CommonResModel<UserResModel>?) {
        it?.response?.let { response ->
            if (response.success) {
                pref.user = response.userData
                showSimpleDialog(
                    title = R.string.success,
                    message = response.message ?: "",
                    positiveText = R.string.ok,
                    onResponse = {

                    }
                )
                setUserData()
                setEnableStatus(false)
                binding.btSignOut.show(true)

            } else {
                Global.showMessage(requireView(), response.message)
            }

        } ?: run {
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

    private fun setUserData() {
    if (pref.user.social_provider.isNullOrEmpty()){
        binding.tvChangePassword.show(true)
    }else{
        binding.tvChangePassword.show(false)
    }

        binding.ivUserProfile.loadProfileFromUrl(pref.user.profile ?: "")
        binding.ivUser.loadProfileFromUrl(pref.user.profile ?: "")

        val separated: List<String> = pref.user.name?.split(" ") ?: arrayListOf()
        val firstName = separated[0]
        var lastName = ""
        if (separated.size > 1 ){
            val lastNameUser = separated.drop(1)
            lastName = lastNameUser.last()

        }
        binding.etFirstName.setText(firstName)
        binding.etLastName.setText(lastName)
        binding.tvName.text = buildString {
            append(firstName)
            append(" ")
            append(lastName)
        }

        binding.etEmail.setText(pref.user.email)
        binding.tvRemainingVote.text = buildString {
            append(getString(R.string.vote_remaining))
            append(" ")
            append(if(pref.user.vote_count == null) 0 else pref.user.vote_count )
        }

    }


    private fun setupListener() {


        binding.root.setSafeOnClickListener {
            hideKeyboard(requireActivity().window, requireView())
        }
        binding.tvChangePassword.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalChangePasswordFragment()
            mainNavController?.navigate(direction)
        }

        binding.tvEditProfile.setSafeOnClickListener {
            setEnableStatus(true)
            binding.btSignOut.show(false)

        }

        binding.ivCamera.setSafeOnClickListener {
            captureImage()
        }


        binding.ivNotification.setSafeOnClickListener {
            val direction = NavGraphDirections.actionGlobalNotificationFragment()
            mainNavController?.navigate(direction)
        }

        binding.btSave.setSafeOnClickListener {
            validateData()

        }
        binding.btSignOut.setSafeOnClickListener {
            showConfirmationDialog(
                title = R.string.alert,
                message =  "Are you sure you want to logout?",
                positiveText = R.string.logout,
                negativeText = R.string.cancel,
                onResponse = {
                    if(it){
                        updateDeviceToken()
                        pref.isUserLogin = false
                        val direction = NavGraphDirections.actionGlobalLoginFragment()
                        mainNavController?.navigate(direction)
                    }

                }
            )
        }

        binding.btDeleteAccount.setSafeOnClickListener {
            showConfirmationDialog(
                title = R.string.alert,
                message =  "Are you sure you want to delete account?",
                positiveText = R.string.delete,
                negativeText = R.string.cancel,
                onResponse = {
                    if(it){
                        if (InternetConnectivity.isConnected(requireContext())) {
                            binding.progressBar.show(true)
                            authViewModel.deleteAccount()

                        } else {
                            showNoInternetDialog()
                        }
                    }

                }
            )


        }
    }

    private fun validateData() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()


        if (firstName.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_first_name))
            return
        }

        if (lastName.isEmpty()){
            Global.showMessage(requireView(),getString(R.string.please_enter_last_name))
            return
        }

        if (InternetConnectivity.isConnected(requireContext())) {
            binding.progressBar.show(true)
            authViewModel.updateProfile("Bearer ${pref.token}",firstName,lastName,mImage)

        } else {
            showNoInternetDialog()
        }


    }

    private fun setEnableStatus(status: Boolean) {
        binding.etFirstName.isEnabled = status
        binding.etLastName.isEnabled = status
        binding.btSave.show(status)
        binding.ivCamera.show(status)
    }


    private fun captureImage() {
        if (Global.hasPermissions(requireContext(), arrayOf(android.Manifest.permission.CAMERA))) {
            startCrop()
            // chooseFromCamera()
        } else {
            cameraPermissionResult.launch(android.Manifest.permission.CAMERA)
        }

    }

    private fun startCrop() {
        // start picker to get image for cropping and then use the image in cropping activity
        cropImageResult.launch(
            options {
                setAspectRatio(1, 1)
                setGuidelines(CropImageView.Guidelines.OFF)
                setImageSource(
                    includeCamera = true, includeGallery = true,
                )
                //  multiImagePickerResult
            }
        )

    }
}