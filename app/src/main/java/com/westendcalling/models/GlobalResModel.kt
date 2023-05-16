package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class GlobalResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val otp: Long,
)
