package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.contoh
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        LabelStatus(laporan.status)
    }
}

@Composable
fun FotoLaporanTertukar(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        LabelStatus(laporan.status)
        FotoAtauKosong(laporan.fotoUrl)
    }
}

@Preview(widthDp = 360)
@Composable
fun PratinjauFotoLaporan() {
    FotoLaporan(contoh[1])
}

@Preview(widthDp = 360)
@Composable
fun PratinjauFotoLaporanTertukar() {
    FotoLaporanTertukar(contoh[1])
}
