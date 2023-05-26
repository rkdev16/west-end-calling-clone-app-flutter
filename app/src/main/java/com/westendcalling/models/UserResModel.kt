package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class UserResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val userData: UserData,

)

data class UserData(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") var name: String?,
    @SerializedName("first_name") val first_name : String?,
    @SerializedName("last_name") val last_name : String?,
    @SerializedName("email") val email: String?,
    @SerializedName("email_verified_at") val email_verified_at: String?,
    @SerializedName("role") val role: String?,
    @SerializedName("profile") val profile: String?,
    @SerializedName("social_id") val social_id: String?,
    @SerializedName("social_provider") val social_provider: String?,
    @SerializedName("device_token") val device_token: String?,
    @SerializedName("device_type") val device_type: String?,
    @SerializedName("vote_count") var vote_count: Int?=0,
    @SerializedName("created_at") val createdAt: String?,
    @SerializedName("updated_at") val updatedAt: String?,
    @SerializedName("token") val token: String?, )
