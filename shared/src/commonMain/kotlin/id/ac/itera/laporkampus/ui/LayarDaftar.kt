package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.data.contoh
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    susunan: Arrangement.Vertical = Arrangement.spacedBy(12.dp)
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = susunan
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}

@Preview(heightDp = 400)
@Composable
fun PratinjauSpacedBy() = MaterialTheme {
    LayarDaftar(contoh, Arrangement.spacedBy(12.dp))
}

@Preview(heightDp = 400)
@Composable
fun PratinjauSpaceBetween() = MaterialTheme {
    LayarDaftar(contoh, Arrangement.SpaceBetween)
}

@Preview(heightDp = 400)
@Composable
fun PratinjauCenter() = MaterialTheme {
    LayarDaftar(contoh, Arrangement.Center)
}
