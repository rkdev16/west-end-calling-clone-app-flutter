package com.westendcalling.network

import com.westendcalling.models.*
import com.westendcalling.models.GlobalResModel
import kotlinx.coroutines.Deferred
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*


interface RetrofitService {

    @FormUrlEncoded
    @POST("register")
    fun registerUserAsync(
        @Field("first_name") first_name: String,
        @Field("last_name") last_name: String,
        @Field("email") email: String,
        @Field("password") password: String,
    ): Deferred<Response<UserResModel>>

    @FormUrlEncoded
    @POST("login")
    fun loginAsync(
        @Field("email") email: String,
        @Field("password") password: String,
    ): Deferred<Response<UserResModel>>

    @FormUrlEncoded
    @POST("device-id-login")
    fun deviceLoginAsync(
        @Field("device_id") deviceId: String,
    ): Deferred<Response<UserResModel>>


    @FormUrlEncoded
    @POST("social-login")
    fun socialLoginAsync(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("social_id") social_id : String,
        @Field("social_provider") social_provider : String,
    ): Deferred<Response<UserResModel>>


    @FormUrlEncoded
    @POST("forgot-password")
    fun forgotPasswordAsync(
        @Field("email") email: String,
    ): Deferred<Response<GlobalResModel>>


    @FormUrlEncoded
    @POST("update-password")
    fun updatePasswordAsync(
        @Field("email") email: String,
        @Field("password") password: String,
    ): Deferred<Response<GlobalResModel>>




    @GET("profile")
    fun userProfileAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<UserResModel>>

    @Multipart
    @POST("update-profile")
    fun updateProfileAsync(
        @Header("Authorization") token: String,
        @Part("first_name") first_name: RequestBody,
        @Part("last_name") last_name: RequestBody,
        @Part image: MultipartBody.Part?,
        @Header("X-Requested-With") xRequest : String?= "XMLHttpRequest"
    ): Deferred<Response<UserResModel>>



    @FormUrlEncoded
    @POST("change-password")
    fun changePasswordAsync(
        @Header("Authorization") token: String,
        @Field("old_password") old_password: String,
        @Field("new_password") new_password: String,
    ): Deferred<Response<GlobalResModel>>



    @FormUrlEncoded
    @POST("update-device-token")
    fun fcmTokenAsync(
        @Header("Authorization") token: String,
        @Field("device_token")deviceToken:String,
        ):Deferred<Response<GlobalResModel>>


    @GET("shows")
    fun homeShowsAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<ShowsResModel>>

  @GET("show-detail/{show_id}")
    fun shoeDetailAsync(
        @Header("Authorization") token: String,
        @Path("show_id") showId: String,
    ): Deferred<Response<ShowDetailResModel>>

@GET("today-shows")
    fun todayShowsAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<ResultResModel>>

@GET("current-show-contestants")
    fun currentShowsAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<ShowDetailResModel>>



    @FormUrlEncoded
    @POST("vote")
    fun addVoteAsync(
        @Header("Authorization") token: String,
        @Field("show_id") showId: String,
        @Field("contestant_id[]") contestantId: ArrayList<String>,
    ): Deferred<Response<UserResModel>>

  @FormUrlEncoded
    @POST("apply-ticket")
    fun applyTicketAsync(
        @Header("Authorization") token: String,
        @Field("code") code: String,
    ): Deferred<Response<UserResModel>>

    @GET("result/{show_id}")
    fun resultShowsAsync(
        @Header("Authorization") token: String,
        @Path("show_id") showId: String,
    ): Deferred<Response<WinnerScreenResModel>>


 @GET("notifications")
    fun notificationAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<NotificationResModel>>

 @GET("send-notification-toggle/{show_id}")
    fun sendNotificationAsync(
        @Header("Authorization") token: String,
        @Path("show_id") show_id: String,
    ): Deferred<Response<GlobalResModel>>


    @GET("delete-account")
    fun deleteAccountAsync(
        @Header("Authorization") token: String,
    ): Deferred<Response<GlobalResModel>>


}