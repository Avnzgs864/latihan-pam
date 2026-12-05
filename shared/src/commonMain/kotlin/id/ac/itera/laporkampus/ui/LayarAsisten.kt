package id.ac.itera.laporkampus.ui

import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(pakaiSaran: (SaranLaporan) -> Unit, vm: AsistenViewModel = koinViewModel()) {
    val state by vm.uiState.collectAsState()
    val cerita by vm.cerita.collectAsState()
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten laporan", fontSize = 24.sp)
        Text(
            "Ceritakan kerusakannya dengan bahasa bebas. Jangan tulis NIM, nomor HP, atau data pribadi.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = cerita,
            onValueChange = vm::ubahCerita,
            label = { Text("Cerita kerusakan") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = vm::minta,
            enabled = cerita.isNotBlank() && state != AsistenUiState.Memuat,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Minta saran") }
        Text(vm.namaAsisten, fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
        when (val s = state) {
            AsistenUiState.Kosong -> Text("Saran AI akan muncul di sini. Kamu tetap bisa mengubahnya sebelum dikirim.")
            AsistenUiState.Memuat -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(24.dp))
                Text("AI sedang menyusun saran", modifier = Modifier.padding(start = 12.dp))
            }
            is AsistenUiState.Saran -> KartuSaran(s.saran, pakai = { vm.pakai(pakaiSaran) }, abaikan = vm::abaikan)
            is AsistenUiState.Gagal -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
                OutlinedButton(onClick = vm::minta) { Text("Coba lagi") }
            }
        }
    }
}

@Composable
fun KartuSaran(saran: SaranLaporan, pakai: () -> Unit, abaikan: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Saran AI", fontWeight = FontWeight.Bold)
            Text(saran.judul, fontSize = 20.sp)
            Text("Lokasi: ${saran.lokasi}")
            Text("Kategori: ${saran.kategori} · Prioritas: ${saran.prioritas}")
            Text(saran.deskripsi)
            if (saran.alasan.isNotBlank()) Text(saran.alasan, fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = pakai) { Text("Pakai") }
                OutlinedButton(onClick = abaikan) { Text("Abaikan") }
            }
        }
    }
}
