package com.chirp.network

import java.lang.Exception

sealed class Output<out T: Any>{

    data class Success<out T : Any>(val output: T,val statusCode:Int) : Output<T>()
    data class Error(val statusCode:Int,val errorMessage:String) : Output<Nothing>()
}