package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class WinnerScreenResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val winnerData: WinnerData,
)

data class WinnerData(
    @SerializedName("show") val showData: ShowsData,
    @SerializedName("winners") val winners: List<Contestants>,
    @SerializedName("judges") val judges: List<Judges>,
)
