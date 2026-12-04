package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarProfil(
    bukaDetailTidakAda: () -> Unit,
    cobaRuteStringSalah: () -> Unit
) {
    var ketukan by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Profil", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Refin Agus Saaputra, 124140126")
        Button(onClick = { ketukan++ }) { Text("Ketuk: $ketukan") }
        HorizontalDivider()
        Text("Uji navigasi")
        OutlinedButton(onClick = bukaDetailTidakAda) { Text("Buka detail #99") }
        OutlinedButton(onClick = cobaRuteStringSalah) { Text("navigate(\"detail/abc\")") }
    }
}
