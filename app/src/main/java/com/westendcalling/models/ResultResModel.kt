package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class ResultResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val shows: TodayShows,
)

data class TodayShows(
    @SerializedName("todays_shows") val todayShows: List<ShowsData>,
    @SerializedName("past_shows") val pastShows: List<ShowsData>,

        )
