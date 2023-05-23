package com.westendcalling.models

import com.google.gson.annotations.SerializedName

data class TodayData(
    val id: Int?=null,
   val name: String?=null,
   val date : String?=null,
  val start_time : String?=null,
    val end_time: String?=null,
 val image: String?=null,
 val created_at: String?=null,
  val updated_at: String?=null,
)
