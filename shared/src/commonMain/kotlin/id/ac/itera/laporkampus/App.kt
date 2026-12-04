package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.banyak
import id.ac.itera.laporkampus.data.contoh
import id.ac.itera.laporkampus.ui.BarisLokasi
import id.ac.itera.laporkampus.ui.DaftarLaporan
import id.ac.itera.laporkampus.ui.DaftarLaporanColumn
import id.ac.itera.laporkampus.ui.FotoLaporan
import id.ac.itera.laporkampus.ui.FotoLaporanTertukar
import id.ac.itera.laporkampus.ui.KartuTigaCara
import id.ac.itera.laporkampus.ui.LayarDaftar
import id.ac.itera.laporkampus.ui.LayarUtama
import id.ac.itera.laporkampus.ui.SapaanPelapor
import id.ac.itera.laporkampus.ui.TombolAksi
import id.ac.itera.laporkampus.ui.UrutanModifier

private val DEMO = listOf(
    "Utama", "Sapaan", "Tombol", "spacedBy", "SpaceBetween", "Center",
    "Lokasi", "Box", "Modifier", "Kartu", "200 Lazy", "200 Column"
)

@Composable
fun App() = MaterialTheme {
    var pilihan by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
        PrimaryScrollableTabRow(selectedTabIndex = pilihan) {
            DEMO.forEachIndexed { i, nama ->
                Tab(selected = pilihan == i, onClick = { pilihan = i }, text = { Text(nama) })
            }
        }
        Box(Modifier.weight(1f)) {
            when (pilihan) {
                0 -> LayarUtama(contoh)
                1 -> SapaanPelapor(nama = "Refin Agus Saaputra")
                2 -> TombolAksi()
                3 -> LayarDaftar(contoh, Arrangement.spacedBy(12.dp))
                4 -> LayarDaftar(contoh, Arrangement.SpaceBetween)
                5 -> LayarDaftar(contoh, Arrangement.Center)
                6 -> Box(Modifier.padding(16.dp)) { BarisLokasi("GKU 1 R201", "08.10") }
                7 -> Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    FotoLaporan(contoh[1])
                    FotoLaporanTertukar(contoh[1])
                }
                8 -> Box(Modifier.padding(16.dp)) { UrutanModifier() }
                9 -> Box(Modifier.padding(16.dp)) {
                    KartuTigaCara(contoh[0], bukaDetail = { println("Buka detail #$it") })
                }
                10 -> DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
                11 -> DaftarLaporanColumn(banyak, onPilih = { println("Dipilih #${it.id}") })
            }
        }
    }
}
