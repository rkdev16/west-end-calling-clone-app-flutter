package com.accountable.utils

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.database.Cursor
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.google.android.material.snackbar.Snackbar
import com.westendcalling.R
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.Random
import java.util.TimeZone


object Global {


    fun showMessage(rootView: View, message: String, length: Int = Snackbar.LENGTH_SHORT) {
        val sb = Snackbar.make(rootView, message, length)
        sb.setBackgroundTint(Color.BLACK)
        sb.show()

    }

    fun getCompleteUrl(source: String?): String {
        if (source == null) return ""
        return if (source.startsWith("https")) {
            source
        } else {
            /*  ApiFactory.IMAGE_BASE_URL +*/ source
        }
    }


    fun getTimeDifference(starSource: String?, endSource: String?): String {
        if (starSource == "0") return ""

        Log.d(
            "TAG",
            "getTimeDifference: startSource = $starSource =========  endSoure = $endSource"
        )


        if (starSource.isNullOrEmpty() || endSource.isNullOrEmpty()) return "No Time Available"
        starSource

        // val formatter: DateTimeFormatter =
        //  DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH)
        // val date: LocalDateTime = LocalDateTime.parse(d.toString(), formatter)

        val sdfStart = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        sdfStart.timeZone = TimeZone.getTimeZone("UTC")
        val sdfEnd = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())


        val dateStart = sdfStart.parse(starSource)
        val dateEnd = sdfEnd.parse(endSource)
        val timeDifference = (dateEnd?.time ?: 0) - (dateStart?.time ?: 0)
        val numDays = (timeDifference / (1000 * 60 * 60 * 24)).toInt()
        val hours = (timeDifference / (1000 * 60 * 60)).toInt()
        val minute = (timeDifference / (1000 * 60)).toInt()
        val seconds = (timeDifference / 1000).toInt()

        Log.d(
            "TAG",
            "getTimeDifference: timeDifference = $timeDifference , numDays  =$numDays ,hours = $hours ,minutes = $minute , seconds = $seconds"
        )

        return when {
            hours > 73 -> "${formatItemListingDate(starSource)}"
            hours > 23 -> "Yesterday"
            minute > 59 -> "$hours hours ago"
            seconds > 59 -> "$minute m ago"
            else -> {
                "just now"
            }
        }
        return "just now"
    }

    //2021-02-25 11:17:04
    fun formatItemListingDate(source: String): String {
        var sdf = SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss.sss'Z'", Locale.getDefault())
        return try {
            val sourceDate = sdf.parse(source)
            sdf = SimpleDateFormat("MMM dd,yyyy", Locale.getDefault())
            sdf.format(sourceDate ?: Date())
        } catch (e: ParseException) {
            ""

        }
    }

    fun formatDate(source: String): String {
        return try {
            val date =
                SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(source)

            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(date)
        } catch (e: Exception) {
            ""
        }
    }


    fun formatDateWinner(source: String): String {
        return try {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val date = dateFormat.parse(source)

            if (date != null) {
                val day = SimpleDateFormat("d", Locale.getDefault()).format(date).toInt()
                val dayWithSuffix = getDayWithSuffix(day)
                val monthAndYear = SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(date)

                "$dayWithSuffix $monthAndYear"
            } else {
                ""
            }
        } catch (e: Exception) {
            ""
        }
    }

    fun getDayWithSuffix(day: Int): String {
        return when {
            day in 11..13 -> "${day}th" // Special case for 11th, 12th, 13th
            day % 10 == 1 -> "${day}st"
            day % 10 == 2 -> "${day}nd"
            day % 10 == 3 -> "${day}rd"
            else -> "${day}th"
        }
    }


    fun loadImageFile(
        context: Context,
        source: String?,
        imageView: ImageView,
        placeholder: Int = R.drawable.img_post_placeholder
    ) {
        Glide.with(context)
            .load(getCompleteUrl(source))
            .placeholder(placeholder)
            .diskCacheStrategy(DiskCacheStrategy.DATA)
            .error(placeholder)
            .into(imageView)
    }


    fun getProgressDialog(context: Context): Dialog {
        val dialog = Dialog(context)
        dialog.setCancelable(false)
        // dialog.setContentView(R.layout.layout_global_progress)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val params = dialog.window?.attributes
        params?.gravity = Gravity.CENTER
        return dialog
    }

    @Throws(IOException::class)
    fun createImgFile(context: Context): File {
        val timeStemp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val imgFileName = "JPEG_" + timeStemp + "_"
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)

        return File.createTempFile(
            imgFileName,  //prefix
            ".jpg",  //suffix
            storageDir //directory
        )
    }

    fun requiredRational(activity: Activity?, permissions: String?): Boolean {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity!!, permissions!!)
    }

    fun getRealPathFromURI(context: Context, contentUri: Uri?): String? {
        if (contentUri == null) return ""
        var path: String? = null
        val proj = arrayOf(MediaStore.MediaColumns.DATA)
        val cursor: Cursor? = context.contentResolver.query(contentUri, proj, null, null, null)
        cursor?.let {
            if (it.moveToFirst()) {
                val column_index: Int = it.getColumnIndexOrThrow(MediaStore.MediaColumns.DATA)
                path = it.getString(column_index)
            }
            cursor.close()
        }
        return path
    }

    fun hideKeyboard(context: Context, view: View) {
        val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }


    fun hasFeatureCamera(context: Context): Boolean {
        val pm = context.packageManager
        return pm.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)
    }

    fun hasPermissions(context: Context, permissions: Array<String>): Boolean {
        var allGranted = false

        for (permission in permissions) {
            allGranted = (ContextCompat.checkSelfPermission(
                context,
                permission
            ) == PackageManager.PERMISSION_GRANTED)
        }

        return allGranted
    }


    /*
        fun getGooglePlaceImageUrl(placeImgReference: String): String {
            return "https://maps.googleapis.com/maps/api/place/photo?maxwidth=400&photo_reference=$placeImgReference&key=${Constants.API_KEY}"
        }*/

    fun openLink(context: Context, url: String) {
        Intent(Intent.ACTION_VIEW, Uri.parse(url)).also {
            context.startActivity(it)
        }
    }

    private fun getDateTimeFromMillis(millis: Long, format: String) {
        SimpleDateFormat(format, Locale.getDefault())
        val calendar: Calendar = Calendar.getInstance()
        calendar.timeInMillis = millis
    }

    fun prepareImagePart(partName: String, uri: Uri?, context: Context): MultipartBody.Part? {
        if (uri == null) return null
        try {
            // val inputStream = context.contentResolver?.openInputStream(Uri.parse(uri))
            val inputStream = context.contentResolver?.openInputStream(uri)
            // Log.d("TAG", "prepareFilePart: input Stream = $inputStream")
            val bitmap = BitmapFactory.decodeStream(inputStream)
            val outputStream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream)
            //   val byteArray = getStreamByteFromImage(context, uri)
            val byteArray = outputStream.toByteArray()

            val requestBody =
                byteArray.toRequestBody("file/*".toMediaTypeOrNull(), 0, byteArray.size)

            return MultipartBody.Part.createFormData(
                partName, "accountable_${Random().nextInt(1000)}.jpg", requestBody
            )

        } catch (e: Exception) {
            Log.e("Exception", "prepareFilePart: exception = ${e.localizedMessage}")
            return null
        }
        //  val file = File(filePath)
        //  val requestBody = saveBitmapToFile(file).asRequestBody("multipart/form-data".toMediaTypeOrNull())
        //  return MultipartBody.Part.createFormData(partName, file.name, requestBody)
    }

    fun prepareMediaPart(partName: String, uri: String?, context: Context): MultipartBody.Part? {
        if (uri == null) return null
        try {
            val inputFile = File(uri)
            val uri = Uri.fromFile(inputFile)

            val requestBody = context.contentResolver.openInputStream(uri)?.use { inputStream ->
                val buffer = ByteArray(inputStream.available())
                inputStream.read(buffer)
                RequestBody.create("video/mp4".toMediaTypeOrNull(), buffer)
            }
            /* val contentResolver = context.contentResolver
             val inputStream = contentResolver.openInputStream(uri)

             val videoBytes = inputStream?.readBytes()*/

            if (requestBody != null) {
                return MultipartBody.Part.createFormData(partName, "video/mp4", requestBody)

                // Use the video part in a Multipart request
            }
            return null

        } catch (e: Exception) {
            Log.e("Exception", "prepareFilePart: exception = ${e.localizedMessage}")
            return null
        }

        //  val file = File(filePath)
        //  val requestBody = saveBitmapToFile(file).asRequestBody("multipart/form-data".toMediaTypeOrNull())
        //  return MultipartBody.Part.createFormData(partName, file.name, requestBody)
    }


    fun shortSnackbar(view: View, message: String) {
        val snackbar: Snackbar = Snackbar.make(view, message, Snackbar.LENGTH_SHORT)
        snackbar.show()
    }


}