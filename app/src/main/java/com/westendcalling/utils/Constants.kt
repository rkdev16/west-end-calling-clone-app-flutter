package com.accountable.utils

object Constants {
    const val KEY_BEARER = "Bearer"
    const val API_KEY = "AIzaSyAaVnz03Xmd1cZGKPcVcKFHg0rAX4o_BAs"
    const val IS_DEBUG = true
    const val TERM_CONDITION = "https://accountable.appdeft.biz/api/terms-of-services"




    //patterns

    //(?=.*[@#$%^&+=]) special characters
   // const val PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$"
    const val PASSWORD_PATTERN = "(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z)])(?=.*[@\$%&#]).{8,}"
    const val HEX_DECIMAL_PATTERN = "-?[0-9a-fA-F]+"









    //fragment result request keys


    const val  RK_CREATE_PIN = "request_key_create_pin"
    const val  BK_IS_PIN_CREATE = "bundle_key_is_pin_created"
}