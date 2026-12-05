package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel,
    selesai: () -> Unit = {},
    kembali: () -> Unit = {}
) {
    val state by vm.uiState.collectAsState()
    LaunchedEffect(state.pesan) {
        if (state.pesan == PESAN_TERKIRIM) selesai()
    }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        KolomTeks("Judul", state.judul, state.galatJudul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, onValueChange = vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, onValueChange = vm::ubahDeskripsi)
        Text("${state.judul.length} dari 40 karakter")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::kirim, enabled = state.bisaKirim) {
                Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
            }
            OutlinedButton(onClick = vm::kosongkan) { Text("Kosongkan") }
        }
        state.pesan?.takeIf { it != PESAN_TERKIRIM }?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}
