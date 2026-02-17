package com.accountable.utils

object Constants {
    const val KEY_BEARER = "Bearer"
    const val IS_DEBUG = true
        const val WEB_SITE_LINK = ""
    const val FACEBOOK_LINK = ""
    const val INSTAGRAM_LINK = ""
    const val TWITTER_LINK = ""
    const val YOU_TUBE_LINK = ""
    const val TIK_TOK_LINK = ""
    const val PRIVACY_POLICY = ""
    const val TERMS_OF_SERVICE = ""




    //patterns

    //(?=.*[@#$%^&+=]) special characters
   // const val PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$"
    const val PASSWORD_PATTERN = "(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z)])(?=.*[@\$%&#]).{8,}"
    const val HEX_DECIMAL_PATTERN = "-?[0-9a-fA-F]+"









    //fragment result request keys


    const val  RK_CREATE_PIN = "request_key_create_pin"
    const val  BK_IS_PIN_CREATE = "bundle_key_is_pin_created"
}