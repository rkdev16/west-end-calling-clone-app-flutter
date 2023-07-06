package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class ShowDetailResModel(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val show: Show,
)

data class Show(
    @SerializedName("show") val showData: ShowsData,
    @SerializedName("judges") val judges: List<Judges>,
    @SerializedName("contestants") val contestants: List<Contestants>,
    @SerializedName("status") val status: Int,
    @SerializedName("notify_status") val notify_status: Int,

)


data class Judges(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") var name: String?,
    @SerializedName("description") val description : String?,
    @SerializedName("image") val image: String?,
    @SerializedName("created_at") val created_at: String?,
    @SerializedName("updated_at") val updated_at: String?,
)

data class Contestants(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") var name: String?,
    @SerializedName("song_name") val song_name : String?,
    @SerializedName("play_name") val play_name : String?,
    @SerializedName("image") val image: String?,
    @SerializedName("is_vote") val is_vote: Int?,
    @SerializedName("created_at") val created_at: String?,
    @SerializedName("updated_at") val updated_at: String?,
    @SerializedName("audience_status") val audience_status: Int?,
    var isSelected : Boolean=false
)