package id.ac.itera.laporkampus.platform

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun TombolFotoBukti(onFoto: (ByteArray?) -> Unit) {
    Button(onClick = {
        val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD)
        dialog.isVisible = true
        onFoto(dialog.file?.let { File(dialog.directory, it).readBytes() })
    }) { Text("Pilih foto bukti") }
}
