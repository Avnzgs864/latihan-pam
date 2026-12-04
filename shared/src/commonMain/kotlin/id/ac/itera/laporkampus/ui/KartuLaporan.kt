package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.contoh
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    laporan.judul,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!ringkas) Text(laporan.lokasi, color = Color.Gray)
            }
            LabelStatus(laporan.status)
        }
    }
}

@Composable
fun KartuTigaCara(laporan: Laporan, bukaDetail: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KartuLaporan(laporan)
        KartuLaporan(laporan, ringkas = true)
        KartuLaporan(laporan, onKlik = { bukaDetail(laporan.id) })
    }
}

@Preview(widthDp = 360)
@Composable
fun PratinjauKartuTigaCara() = MaterialTheme {
    KartuTigaCara(contoh[0], bukaDetail = { println("Buka detail #$it") })
}
