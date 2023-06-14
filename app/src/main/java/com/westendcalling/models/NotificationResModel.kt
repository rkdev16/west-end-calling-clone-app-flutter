package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class NotificationResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val notification: List<NotificationData>,
)

data class NotificationData(
    @SerializedName("id") val id: Int?,
    @SerializedName("user_id") var user_id: Int?,
    @SerializedName("message") var message: String?,
    @SerializedName("created_at") val created_at: String?,
    @SerializedName("updated_at") val updated_at: String?,
)
