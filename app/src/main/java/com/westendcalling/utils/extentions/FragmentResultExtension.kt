package com.chirp.utils.extentions

import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

inline fun Fragment.fragmentBooleanResult(
    requestKey: String,
    bundleKey: String,
    crossinline onDenied: () -> Unit = {},
    crossinline onGranted: () -> Unit
) {
    setFragmentResultListener(requestKey) { _, bundle ->
        if (bundle.getBoolean(bundleKey, false)) onGranted() else onDenied()
    }
}