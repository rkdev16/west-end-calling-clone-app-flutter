package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class ShowsResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val shows: List<ShowsData>
)
data class ShowsData(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("date") val date : String?,
    @SerializedName("start_time") val start_time : String?,
    @SerializedName("end_time") val end_time: String?,
    @SerializedName("image") val image: String?,
    @SerializedName("address") val address: String?,
    @SerializedName("venue") val venue: String?,
    @SerializedName("city") val city: String?,
    @SerializedName("result_status") val result_status: Int?,
    @SerializedName("created_at") val created_at: String?,
    @SerializedName("updated_at") val updated_at: String?
)