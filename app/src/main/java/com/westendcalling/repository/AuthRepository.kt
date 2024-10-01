package com.westendcalling.repository

import com.westendcalling.activities.pref
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.network.RetrofitService
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class AuthRepository(private val apiService: RetrofitService) : BaseRepository() {

    suspend fun registerUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = {
                    apiService.registerUserAsync(firstName, lastName, email, password).await()
                }
            )
        } catch (e: Exception) {
            null
        }
    }


    suspend fun login(
        email: String,
        password: String,
    ): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = { apiService.loginAsync(email, password).await() },
            )
        } catch (e: Exception) {
            null
        }
    }

    suspend fun deviceLogin(deviceId: String): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = { apiService.deviceLoginAsync(deviceId).await() },
            )
        } catch (e: Exception) {
            null
        }
    }


    suspend fun socialLogin(
        name: String,
        email: String,
        socialId: String,
        socialProvider: String,
    ): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = {
                    apiService.socialLoginAsync(name, email, socialId, socialProvider).await()
                },
            )
        } catch (e: Exception) {
            null
        }
    }

    suspend fun forgotPassword(
        email: String,
        ): CommonResModel<GlobalResModel>? {
        return try {
            safeApiCall(
                call = { apiService.forgotPasswordAsync(email).await() },
            )

        } catch (e: Exception) {
            null
        }
    }

    suspend fun updatePassword(
        email: String,
        password: String,

        ): CommonResModel<GlobalResModel>? {
        return try {
            safeApiCall(
                call = { apiService.updatePasswordAsync(email, password).await() },
            )
        } catch (e: Exception) {
            null
        }
    }

    suspend fun userProfile(
      token : String
        ): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = { apiService.userProfileAsync(token).await() },
            )
        } catch (e: Exception) {
            null
        }
    }

 suspend fun updateProfile(
      token : String,
      firstName: String,
      lastName: String,
      image : MultipartBody.Part?

        ): CommonResModel<UserResModel>? {
        return try {
            safeApiCall(
                call = { apiService.updateProfileAsync(
                    token,
                    firstName.toRequestBody("multipart/form-data".toMediaTypeOrNull()),
                    lastName.toRequestBody("multipart/form-data".toMediaTypeOrNull()),
                    image
                ).await() },
            )
        } catch (e: Exception) {
            null
        }
    }

suspend fun changePassword(
      token : String,
      oldPassword: String,
      newPassword: String,
        ): CommonResModel<GlobalResModel>? {
        return try {
            safeApiCall(
                call = { apiService.changePasswordAsync(
                    token,
                    oldPassword,
                    newPassword
                ).await() },
            )
        } catch (e: Exception) {
            null
        }
    }


    suspend fun updateFcmToken(
        token:String,
        fcmToken:String
    ): CommonResModel<GlobalResModel>?{
        return try {
            safeApiCall(call = {apiService.fcmTokenAsync(token, fcmToken).await()},
            )
        }catch (e:Exception) {
            null
        }
    }


 suspend fun deleteAccount(
    ): CommonResModel<GlobalResModel>?{
        return try {
            safeApiCall(call = {apiService.deleteAccountAsync("Bearer ${pref.token}").await()},
            )
        }catch (e:Exception) {
            null
        }
    }





}