package com.chirp.utils.extentions

import android.content.Context
import android.content.res.ColorStateList
import android.text.SpannableString
import android.text.Spanned
import android.text.style.UnderlineSpan
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.ColorRes
import androidx.annotation.StringRes
import androidx.constraintlayout.widget.Group
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.accountable.utils.Constants
import com.accountable.utils.Global
import com.bumptech.glide.Glide

import com.google.android.material.snackbar.Snackbar
import com.westendcalling.R
import java.util.regex.Pattern


fun ImageView.loadFromUrl(url:String){

    Glide.with(this)
        .load(Global.getCompleteUrl(url))
        .error(R.drawable.img_user_placeholder)
        .placeholder(R.drawable.img_user_placeholder)
        .into(this)
}

fun ImageView.loadProfileFromUrl(url:String){
  Glide.with(this)
        .load(Global.getCompleteUrl(url))
        .error(R.drawable.wec_logo)
        .placeholder(R.drawable.wec_logo)
        .into(this)
}

 fun ImageView.loadFromImageUrl(url:String){
     Glide.with(this)
        .load(Global.getCompleteUrl(url))
        .error(R.drawable.img_post_placeholder)
        .placeholder(R.drawable.img_post_placeholder)
        .into(this)
}



inline fun View.setSafeOnClickListener(interval : Int =1000, crossinline action : (View) -> Unit){

    setOnClickListener(object: View.OnClickListener{
        var lastTime = 0L
        override fun onClick(v: View) {
            val now = System.currentTimeMillis()
            if(now -lastTime >interval){
                action(v)
                lastTime = now
            }
        }

    })
}



fun Context.hideKeyboard(window:Window,view:View?){
    if(view?.windowToken !=null){
        inputMethodManager.hideSoftInputFromWindow(view.windowToken,0)
        view.clearFocus()
    }
    window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
}



fun Fragment.hideKeyboard(window: Window,view: View?){
    requireActivity().hideKeyboard(window, view)

}





fun  Fragment.isShowKeyboard() : Boolean{
    return  requireActivity().inputMethodManager.isAcceptingText
}


fun  Fragment.showKeyboard(window: Window,view: View?){
    if(view?.windowToken !=null){
        requireActivity().inputMethodManager.showSoftInput(view,InputMethodManager.SHOW_FORCED)
    }
}



fun  Fragment.shortToast(message:String){
    Toast.makeText(requireActivity(), message, Toast.LENGTH_SHORT).show()

}

fun  Fragment.longToast(message:String){
    Toast.makeText(requireActivity(), message, Toast.LENGTH_LONG).show()

}

fun Fragment.shortSnackbar(view: View, message:String){
    val snackbar : Snackbar = Snackbar.make(view,message,Snackbar.LENGTH_SHORT)/*
    snackbar.setBackgroundTint(color(R.color.color_amount_bg))
    snackbar.setTextColor(color(R.color.color_text_primary))*/
    snackbar.show()
}

fun Fragment.longSnackbar(view: View, message:String){
    val snackbar : Snackbar = Snackbar.make(view,message,Snackbar.LENGTH_LONG)
   /* snackbar.setBackgroundTint(color(R.color.color_text_secondary))
    snackbar.setTextColor(color(R.color.color_text_primary))*/
    snackbar.show()

}




fun Fragment.color(@ColorRes resId:Int): Int = ContextCompat.getColor(requireActivity(),resId)
fun Fragment.colors(@ColorRes resId:Int): ColorStateList? = ContextCompat.getColorStateList(requireActivity(),resId)
fun Fragment.string(@StringRes resId:Int): String = requireActivity().getString(resId)




fun Fragment.isStrongPassword(password:String):Boolean{
    val pattern = Pattern.compile(Constants.PASSWORD_PATTERN)
    return  pattern.matcher(password).matches()
}


fun Fragment.isValidHexDecimal(hexDecimalString:String):Boolean{
    val pattern = Pattern.compile(Constants.HEX_DECIMAL_PATTERN)
    return  pattern.matcher(hexDecimalString).matches()
}



fun Group.setOnGroupClickListener(action : (View) -> Unit){

    referencedIds.forEach { id ->
        rootView.findViewById<View>(id).setSafeOnClickListener {
            action(it)
        }
    }
}

fun TextView.underline() {
    val text = this.text.toString().trim()
    val ss = SpannableString(text)
    ss.setSpan(UnderlineSpan(),0,ss.length,Spanned.SPAN_EXCLUSIVE_INCLUSIVE)
    this.text = ss
}





fun View.show(isShown:Boolean){
    this.visibility = if(isShown) View.VISIBLE else View.GONE

}



fun  Context.stringToHex(value:String) : String{
    val sb  = StringBuffer()
    val ch: CharArray = value.toCharArray()
    for (i in ch.indices) {
        val hexString = Integer.toHexString(ch[i].code)
        sb.append(hexString)
    }

    return  sb.toString()

}

fun  Fragment.stringToHex(value:String):String{
    return  requireActivity().stringToHex(value)
}