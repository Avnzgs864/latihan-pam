package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.data.contoh
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

@Composable
fun LayarUtama(semua: List<Laporan>) {
    val aktif = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            Text(
                "${aktif.size} laporan aktif",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            DaftarLaporan(aktif, onPilih = { println("Dipilih #${it.id}") })
        }
    }
}

@Preview(widthDp = 360, heightDp = 640)
@Composable
fun PratinjauLayarUtama() = MaterialTheme {
    LayarUtama(contoh)
}
