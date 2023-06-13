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



    /*



     @FormUrlEncoded
        @POST("location")
        fun addLocationAsync(
            @Field("celebrate_life_id") celebrate_life_id: String,
            @Field("latitude") lat: String,
            @Field("longitude") long: String,
        ): Deferred<Response<AddTributeResModel>>

        @Multipart
        @POST("add-profile")
        fun addTributeAsync(
            @Part("living_tribute") living_tribute: RequestBody,
            @Part("user_name") your_name: RequestBody,
            @Part("user_phone_number") phoneNumber: RequestBody,
            @Part("user_email") user_email: RequestBody,
            @Part("email") email: RequestBody,
            @Part("full_name_at_birth") full_name_at_birth: RequestBody,
            @Part("full_name_at_death") full_name_at_death: RequestBody,
            @Part("born_state") born_state: RequestBody,
            @Part("city_of_birth") city_of_birth: RequestBody,
            @Part("mm_yy") mm: RequestBody,
            @Part("yy") yy: RequestBody,
            @Part("country_of_death") country_of_death: RequestBody,
            @Part image: MultipartBody.Part?
        ): Deferred<Response<AddPostResModel>>
        @FormUrlEncoded
        @POST("search-profile")
        fun searchTributeAsync(
            @Field("living_tribute") living_tribute: String,
            @Field("mm_yy") mm: String,
            @Field("yy") yy: String,
            @Field("full_name_at_birth") full_name_at_birth: String,
            @Field("full_name_at_death") full_name_at_death: String,
            @Field("born_state") born_state: String,
            @Field("city_of_birth") city_of_birth: String,
            @Field("country_of_death") country_of_death : String,
            @Field("email") email : String,
        ): Deferred<Response<AddPostResModel>>


     @Multipart
        @POST("add-tribute")
        fun addTributeCommentAsync(
            @Part("celebrate_life_id") living_tribute: RequestBody,
            @Part("type") mm: RequestBody,
            @Part("tribute_text") yy: RequestBody,
            @Part image: MultipartBody.Part?
        ): Deferred<Response<AddTributeResModel>>


        @GET("report-image-or-content")
        fun reportListAsync(
        ): Deferred<Response<ReportResModel>>


      @GET("tribute-detail/{id}")
        fun postDetailAsync(
          @Path("id") id : String
        ): Deferred<Response<HomeDataResModel>>



    */


}