package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.ui.DaftarLaporan
import id.ac.itera.laporkampus.ui.FormLaporan
import id.ac.itera.laporkampus.ui.FormLaporanRemember
import id.ac.itera.laporkampus.ui.FormLaporanSalah
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanTanpaRemember
import id.ac.itera.laporkampus.ui.FormLaporanVariabelBiasa
import id.ac.itera.laporkampus.ui.TigaGayaState
import id.ac.itera.laporkampus.ui.UjiRotasi

private val DEMO = listOf(
    "Aplikasi", "Var biasa", "remember", "Tanpa remember", "Rotasi",
    "3 gaya", "Hoisting", "Salah"
)

@Composable
fun App() = MaterialTheme {
    var pilihan by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
        PrimaryScrollableTabRow(selectedTabIndex = pilihan) {
            DEMO.forEachIndexed { i, nama ->
                Tab(selected = pilihan == i, onClick = { pilihan = i }, text = { Text(nama) })
            }
        }
        Box(Modifier.weight(1f)) {
            when (pilihan) {
                0 -> AplikasiLaporKampus()
                1 -> Box(Modifier.padding(16.dp)) { FormLaporanVariabelBiasa() }
                2 -> Box(Modifier.padding(16.dp)) { FormLaporanRemember() }
                3 -> Box(Modifier.padding(16.dp)) { FormLaporanTanpaRemember() }
                4 -> UjiRotasi()
                5 -> TigaGayaState()
                6 -> FormLaporan()
                7 -> FormLaporanSalah()
            }
        }
    }
}

@Composable
fun AplikasiLaporKampus() {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Column {
        Button(onClick = { diForm = !diForm }, modifier = Modifier.padding(16.dp)) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        if (diForm) FormLaporanScreen() else DaftarLaporan(daftar, onPilih = { })
    }
}
