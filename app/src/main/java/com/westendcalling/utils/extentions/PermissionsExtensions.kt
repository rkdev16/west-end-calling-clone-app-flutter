package com.chirp.utils.extentions

import android.Manifest.permission_group.CAMERA
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment


inline fun Fragment.askForSinglePermission(
    crossinline  onDenied : () -> Unit = {},
    crossinline  onGranted : () -> Unit  ={}
): ActivityResultLauncher<String> = registerForActivityResult(ActivityResultContracts.RequestPermission()){
        if(it){
            onGranted()
        }else{
            onDenied()
        }
    }



inline fun  Fragment.askCameraPermission(
crossinline onGranted: () -> Unit,
crossinline  onDenied: () -> Unit
) = askForSinglePermission(onDenied, onGranted).launch(CAMERA)

