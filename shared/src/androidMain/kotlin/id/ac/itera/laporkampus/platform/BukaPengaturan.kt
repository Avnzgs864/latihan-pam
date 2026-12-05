package id.ac.itera.laporkampus.platform

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}
