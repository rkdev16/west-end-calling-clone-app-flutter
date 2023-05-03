package com.chirp.utils.extentions

import android.content.Context
import androidx.annotation.StringRes
import androidx.fragment.app.Fragment

import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.westendcalling.R


fun Context.showConfirmationDialog(
    title: Int = R.string.alert,
    message: String,
    onResponse: (result: Boolean) -> Unit,
    @StringRes
    positiveText:Int = R.string.yes,
    @StringRes
    negativeText:Int = R.string.no,
    isCancelable : Boolean = false
){

    MaterialAlertDialogBuilder(this)
        .setTitle(title)
        .setMessage(message)
        .setCancelable(isCancelable)
        .setPositiveButton(positiveText){_,_ -> onResponse(true)}
        .setNegativeButton(getString(negativeText)){_,_ -> onResponse(false)}
        .show()



}



fun Context.showSimpleDialog(
    @StringRes
    title: Int = R.string.alert,
    message: String,
    onResponse: () -> Unit,
    @StringRes
    positiveText:Int = R.string.yes,
    isCancelable : Boolean = true
){
    MaterialAlertDialogBuilder(this)
        .setTitle(title)
        .setMessage(message)
        .setCancelable(isCancelable)
        .setPositiveButton(positiveText){_,_ -> onResponse()}
        .show()



}

fun Context.showNoInternetDialog(
    onResponse: (() -> Unit)?,
    isCancelable : Boolean = true
){
    MaterialAlertDialogBuilder(this)
        .setTitle(R.string.alert)
        .setMessage(R.string.message_no_internet)
        .setCancelable(isCancelable)
        .setPositiveButton(R.string.dismiss){_,_ -> onResponse?.let { it() } }
        .show()



}





fun  Fragment.showConfirmationDialog(
    title: Int = R.string.alert,
    message: String,
    onResponse: (result: Boolean) -> Unit,
    @StringRes
    positiveText:Int = R.string.yes,
    @StringRes
    negativeText:Int = R.string.no,
    isCancelable : Boolean = false
){

   requireActivity().showConfirmationDialog(title,message, onResponse, positiveText, negativeText, isCancelable)
}


fun Fragment.showSimpleDialog(
    @StringRes
    title: Int = R.string.alert,
    message: String,
    onResponse: () -> Unit,
    @StringRes
    positiveText:Int = R.string.yes,
    isCancelable : Boolean = true
){
    requireActivity().showSimpleDialog(title, message, onResponse, positiveText, isCancelable)
}



fun Fragment.showNoInternetDialog(

    onResponse: (() -> Unit)? = null,
    isCancelable: Boolean = true
){
    requireActivity().showNoInternetDialog(onResponse, isCancelable)
}








