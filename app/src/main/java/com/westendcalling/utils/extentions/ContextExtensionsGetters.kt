package com.chirp.utils.extentions

import android.content.Context
import android.view.LayoutInflater
import android.view.inputmethod.InputMethodManager


inline val Context.inputMethodManager : InputMethodManager
    get() = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager


inline val Context.inflater : LayoutInflater
    get() = LayoutInflater.from(this)