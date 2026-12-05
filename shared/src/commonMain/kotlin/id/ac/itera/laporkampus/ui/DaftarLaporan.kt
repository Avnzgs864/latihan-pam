package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    val gulir = rememberLazyListState()
    LaunchedEffect(semua.firstOrNull()?.id) { gulir.scrollToItem(0) }
    LazyColumn(
        state = gulir,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            SideEffect { println("LazyColumn menggambar kartu #${laporan.id}") }
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

@Composable
fun DaftarLaporanColumn(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { laporan ->
            SideEffect { println("Column menggambar kartu #${laporan.id}") }
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}
