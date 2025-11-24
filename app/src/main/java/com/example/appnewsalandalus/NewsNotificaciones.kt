package com.example.appnewsalandalus

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import androidx.core.app.NotificationCompat

class NewsNotificaciones : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        try {
            val channelId = "canalNoticias"
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId, "Noticias diarias", NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Notificaciones automáticas de nuevas noticias"
                    enableLights(true)
                    lightColor = Color.BLUE
                }
                notificationManager.createNotificationChannel(channel)
            }

            val pendingIntent = PendingIntent.getActivity(
                context, 0, Intent(context, AppActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setLargeIcon(BitmapFactory.decodeResource(context.resources, R.mipmap.ic_launcher))
                .setContentTitle("Noticias disponibles")
                .setContentText("Ya puedes consultar las últimas noticias del día.")
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build()

            notificationManager.notify(1, notification)
        } catch (e: Exception) {
            android.util.Log.e("NewsNotificaciones", "Error al mostrar notificación", e)
        }
    }
}
