package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import androidx.savedstate.read
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.SumberDraf
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.klikTab
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarScreen
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.LayarProfil

private const val SEGARKAN = "segarkan"

fun pilihAsisten(kunci: String): AsistenLaporan =
    if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci)

@Composable
fun App(driverFactory: DriverFactory, pemberitahu: Pemberitahu, kunciGemini: String = "") = MaterialTheme {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val asisten = remember { pilihAsisten(kunciGemini) }
    LaporKampusApp(db, pemberitahu, asisten)
}

@Composable
fun LaporKampusApp(db: LaporKampusDb, pemberitahu: Pemberitahu, asisten: AsistenLaporan = AsistenPalsu()) {
    val sumber = remember { SumberLaporanOffline(db, LaporanApi(buatClient())) }
    val draf = remember { SumberDraf(db.drafQueries) }
    val nav = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { klikTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> { entry ->
                val vm = viewModel { DaftarViewModel(sumber) }
                val segarkan by entry.savedStateHandle.getStateFlow(SEGARKAN, false).collectAsState()
                LaunchedEffect(segarkan) {
                    if (segarkan) {
                        vm.segarkan()
                        entry.savedStateHandle[SEGARKAN] = false
                    }
                }
                DaftarScreen(
                    vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber, pemberitahu) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state,
                    kembali = { nav.popBackStack() },
                    ubahStatus = vm::ubahStatus,
                    cobaLagi = vm::muat
                )
            }
            composable<RuteForm> {
                val vm = viewModel { FormLaporanViewModel(sumber, draf) }
                FormLaporanScreen(
                    vm,
                    selesai = {
                        nav.previousBackStackEntry?.savedStateHandle?.set(SEGARKAN, true)
                        nav.popBackStack()
                    },
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(asisten) },
                    pakaiSaran = { saran ->
                        draf.simpan(saran.judul, saran.lokasi, "${saran.deskripsi} (${saran.kategori}, prioritas ${saran.prioritas})")
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> {
                LayarProfil(
                    bukaDetailTidakAda = { nav.navigate(RuteDetail(99)) },
                    cobaRuteStringSalah = { nav.navigate("detail/abc") }
                )
            }
            composable(
                "detail/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.IntType })
            ) { entry ->
                val itemId = entry.arguments?.read { getInt("itemId") } ?: -1
                Text("Detail rute string #$itemId", modifier = Modifier.padding(16.dp))
            }
        }
    }
}
