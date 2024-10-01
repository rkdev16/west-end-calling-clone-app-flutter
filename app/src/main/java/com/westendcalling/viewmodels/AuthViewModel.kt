package com.westendcalling.viewmodels

import android.app.Application
import android.content.Context
import android.media.Image
import androidx.lifecycle.AndroidViewModel
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.SingleLiveEvent
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.repository.AuthRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import kotlin.coroutines.CoroutineContext

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val authRepo: AuthRepository by lazy { AuthRepository(ApiFactory.makeServiceApi()) }

    private val mContext: Context get() = getApplication<Application>().applicationContext
    private val parentJob = Job()
    private val coroutineContext: CoroutineContext get() = parentJob + Dispatchers.IO
    private val scope: CoroutineScope = CoroutineScope(coroutineContext)


    private val liveDataRegisterUser = SingleLiveEvent<CommonResModel<UserResModel>>()
    private val liveDataLoginUser = SingleLiveEvent<CommonResModel<UserResModel>>()
    private val liveDataForgotPassword = SingleLiveEvent<CommonResModel<GlobalResModel>>()
    private val liveDataProfile = SingleLiveEvent<CommonResModel<UserResModel>>()
    private val liveDataChangePassword = SingleLiveEvent<CommonResModel<GlobalResModel>>()
    private val liveDataUpdateDeviceToken = SingleLiveEvent<CommonResModel<GlobalResModel>>()
    private val liveDataDeleteAccount = SingleLiveEvent<CommonResModel<GlobalResModel>>()


    val getRegisterUserObserver get() = liveDataRegisterUser
    val getLoginUserObserver get() = liveDataLoginUser
    val getForgotPasswordObserver get() = liveDataForgotPassword
    val getUserProfileObserver get() = liveDataProfile
    val getChangePasswordObserver get() = liveDataChangePassword
    val getUpdateDeviceTokenObserver get() = liveDataUpdateDeviceToken
    val getDeleteAccountObserver get() = liveDataDeleteAccount





    fun registerUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.registerUser(firstName, lastName, email, password)
                result?.let {
                    liveDataRegisterUser.postValue(it)
                }


            }
        }
    }


    fun loginUser(
        email: String,
        password: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.login(email, password)
                result?.let {

                    liveDataLoginUser.postValue(it)
                }
            }

        }
    }


    fun deviceLogin(
        deviceId: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.deviceLogin(deviceId)
                result?.let {
                    liveDataLoginUser.postValue(it)
                }
            }

        }
    }


 fun socialLoginUser(
        name: String,
        email: String,
        socialId: String,
        socialProvider: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.socialLogin(name, email, socialId, socialProvider)
                result?.let {

                    liveDataLoginUser.postValue(it)
                }
            }

        }
    }


    fun forgotPassword(
        email: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.forgotPassword(email)
                result?.let {

                    liveDataForgotPassword.postValue(it)
                }
            }
        }
    }


    fun updatePassword(
        email: String,
        password: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.updatePassword(email, password)
                result?.let {

                    liveDataForgotPassword.postValue(it)
                }
            }
        }
    }

    fun getUserProfile(
        token :String
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.userProfile(token)
                result?.let {

                    liveDataProfile.postValue(it)
                }
            }
        }
    }


    fun updateProfile(
        token :String,
        firstName: String,
        lastName: String,
        image: MultipartBody.Part?
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.updateProfile(token, firstName, lastName, image)
                result?.let {

                    liveDataProfile.postValue(it)
                }
            }
        }
    }


    fun changePassword(
        token: String,
        oldPassword : String,
        newPassword: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = authRepo.changePassword(token, oldPassword, newPassword)
                result?.let {

                    liveDataChangePassword.postValue(it)
                }
            }
        }
    }

    fun updateFcmToken(token: String, fcmToken: String) {

        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
               val result = authRepo.updateFcmToken(token, fcmToken)
                result?.let {
                    liveDataUpdateDeviceToken.postValue(it)
                }


            }

        }

    }


 fun deleteAccount() {

        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
               val result = authRepo.deleteAccount()
                result?.let {
                    liveDataDeleteAccount.postValue(it)
                }


            }

        }

    }




}

