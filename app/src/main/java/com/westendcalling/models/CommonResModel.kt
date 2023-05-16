package com.westendcalling.models

data class CommonResModel<T>(
    val response : T?,
    val statusCode : Int,
    val message:String?
    )
