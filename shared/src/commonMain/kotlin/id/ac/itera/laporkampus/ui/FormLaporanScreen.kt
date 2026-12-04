package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsState()
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
        state.pesan?.let { Text(it) }
    }
}
