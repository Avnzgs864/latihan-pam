package id.ac.itera.laporkampus.platform

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import java.io.ByteArrayOutputStream

enum class IzinKamera { Belum, Diberikan, Ditolak, DitolakPermanen }

private tailrec fun Context.cariActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.cariActivity()
    else -> null
}

private fun Bitmap.keJpeg(): ByteArray {
    val keluar = ByteArrayOutputStream()
    compress(Bitmap.CompressFormat.JPEG, 85, keluar)
    return keluar.toByteArray()
}

@Composable
fun TombolFoto(onFoto: (ByteArray?) -> Unit) {
    val context = LocalContext.current
    var izin by remember { mutableStateOf(IzinKamera.Belum) }
    val kamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        onFoto(bitmap?.keJpeg())
    }
    val minta = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { boleh ->
        izin = when {
            boleh -> IzinKamera.Diberikan
            context.cariActivity()?.let {
                ActivityCompat.shouldShowRequestPermissionRationale(it, Manifest.permission.CAMERA)
            } == true -> IzinKamera.Ditolak
            else -> IzinKamera.DitolakPermanen
        }
        if (boleh) kamera.launch(null) else onFoto(null)
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Button(onClick = { minta.launch(Manifest.permission.CAMERA) }) { Text("Ambil foto bukti") }
        when (izin) {
            IzinKamera.Ditolak -> Text(
                "Izin kamera ditolak. Foto membantu petugas melihat kerusakan, tapi laporan tetap bisa dikirim tanpa foto.",
                color = MaterialTheme.colorScheme.error
            )
            IzinKamera.DitolakPermanen -> Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Izin kamera dimatikan. Laporan tetap bisa dikirim tanpa foto.",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = { bukaPengaturan(context) }) { Text("Buka Pengaturan") }
            }
            else -> Unit
        }
    }
}
