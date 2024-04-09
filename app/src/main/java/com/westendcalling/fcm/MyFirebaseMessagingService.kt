package com.westendcalling.fcm

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.accountable.preference.PrefKeys
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.westendcalling.R
import com.westendcalling.activities.MainActivity
import com.westendcalling.activities.pref
import timber.log.Timber
import java.util.Random

private const val CHANNEL_ID = "com.westendcalling.fcm.channel_id"
private const val NOTIFICATION_ID = 111

private const val TAG ="MyFirebaseMessagingService"
class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onCreate() {
        super.onCreate()


        createChannel()

    }


    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelName = "com.westendcallinmg.fcm.channel_name"
            val channelDescription = "This is notification channel for WestEndCalling"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, channelName, importance).apply {
                description = channelDescription
            }

            val notificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)

        }

    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        val title = remoteMessage.notification?.title
        val body = remoteMessage.notification?.body
        val data = remoteMessage.data

        Log.d(TAG, "onMessageReceived: notificaion_data = $data")
        val notificationData: String? = if (data.containsKey("show_id")) data["show_id"].toString() else null
        val notificationType: String? = if (data.containsKey("type")) data["type"] else null
        Timber.d("device_fcm_token -> $title")
        Timber.d("device_fcm_token -> $body")
        Timber.d("device_fcm_token -> $data")
        Timber.d("device_fcm_token -> $notificationData")
        Timber.d("device_fcm_token -> $notificationType")



            showNotification(this,title, body,notificationData,notificationType)
        }



    override fun onNewToken(token: String) {
        Timber.d("device_fcm_token -> $token")
        pref.saveStringValue(PrefKeys.KEY_PREF_DEVICE_FCM_TOKEN,token)
    }



    private fun showNotification(context : Context, title: String?, body: String?, notificationData : String?,notificationType: String?) {

        val bitmap = BitmapFactory.decodeResource(resources,R.mipmap.ic_launcher)
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setWhen(System.currentTimeMillis())
            .setSmallIcon(R.drawable.ic_westend_logo)
            .setLargeIcon(bitmap)
        builder.setAutoCancel(true)


        val notificationIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        if (notificationType != null) {
            notificationIntent.putExtra("show_id", notificationData)
            notificationIntent.putExtra("type", notificationType)
        }

        var contentIntent: PendingIntent? = null
        contentIntent = PendingIntent.getActivity(
                this, getNotificationId(), notificationIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_ONE_SHOT
        )
        builder.setContentIntent(contentIntent)



            with(NotificationManagerCompat.from(this)) {
                notify(getNotificationId() , builder.build())

            }



    }
    private fun getNotificationId(): Int {
        val rnd = Random()
        return 100 + rnd.nextInt(9000)
    }
}