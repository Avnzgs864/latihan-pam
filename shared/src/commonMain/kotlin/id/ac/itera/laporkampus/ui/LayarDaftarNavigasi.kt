package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.data.PenyimpananLaporan

@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(start = 16.dp, top = 16.dp))
            Text(
                "${daftar.size} laporan",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            DaftarLaporan(daftar, onPilih = { bukaDetail(it.id) })
        }
    }
}
