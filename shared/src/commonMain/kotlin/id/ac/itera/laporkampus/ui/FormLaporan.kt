package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        KolomTeks("Deskripsi", deskripsi) { deskripsi = it }
        Text("Pratinjau: $judul di $lokasi")
        OutlinedButton(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) { Text("Kosongkan") }
    }
}
