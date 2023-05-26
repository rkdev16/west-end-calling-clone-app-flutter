package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class AddVoteResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("vote_left")
    val vote_left: Int,
)
