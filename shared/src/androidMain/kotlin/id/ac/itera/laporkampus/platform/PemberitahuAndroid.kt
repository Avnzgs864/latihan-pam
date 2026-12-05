package id.ac.itera.laporkampus.platform

import android.content.Context
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

const val KANAL_STATUS = "status"

fun buatKanalStatus(context: Context) {
    val kanal = NotificationChannelCompat.Builder(KANAL_STATUS, NotificationManagerCompat.IMPORTANCE_DEFAULT)
        .setName("Status laporan")
        .build()
    NotificationManagerCompat.from(context).createNotificationChannel(kanal)
}

class PemberitahuAndroid(private val context: Context) : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        val nm = NotificationManagerCompat.from(context)
        if (!nm.areNotificationsEnabled()) return
        val notif = NotificationCompat.Builder(context, KANAL_STATUS)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(judul)
            .setContentText(isi)
            .build()
        try {
            nm.notify(judul.hashCode(), notif)
        } catch (e: SecurityException) {
            return
        }
    }
}
