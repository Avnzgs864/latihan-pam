package id.ac.itera.laporkampus.ui

import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun DaftarScreen(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit, vm: DaftarViewModel = koinViewModel()) {
    val state by vm.uiState.collectAsState()
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            DaftarUiState.Memuat -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Text("Memuat laporan dari server", modifier = Modifier.padding(top = 12.dp))
            }
            is DaftarUiState.Berhasil -> Column {
                s.pesan?.let { PitaOffline(it, vm::segarkan) }
                LayarDaftar(s.laporan, bukaDetail, bukaForm)
            }
            is DaftarUiState.Gagal -> PesanGagal(s.pesan, vm::segarkan)
            DaftarUiState.Kosong -> PesanKosong(bukaForm)
        }
    }
}

@Composable
fun PitaOffline(teks: String, onCobaLagi: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFFF6EDCF)).padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(teks, Modifier.weight(1f))
        TextButton(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(pesan, textAlign = TextAlign.Center)
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}

@Composable
fun PesanKosong(bukaForm: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Belum ada laporan. Jadilah yang pertama melapor.", textAlign = TextAlign.Center)
        Button(onClick = bukaForm) { Text("Buat laporan") }
    }
}
