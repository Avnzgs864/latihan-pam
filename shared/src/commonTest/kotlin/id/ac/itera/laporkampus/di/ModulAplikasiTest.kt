package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenGagal
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.data.DrafUji
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberUji
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.AsistenUiState
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<PenyimpanDraf> { DrafUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelMemakaiAsistenDariModulUji() {
        val vm = get<AsistenViewModel>()
        assertEquals("Asisten gagal", vm.namaAsisten)
        assertEquals(AsistenUiState.Kosong, vm.uiState.value)
    }

    @Test
    fun detailViewModelMenerimaIdDariParameter() {
        assertIs<DetailViewModel>(get<DetailViewModel> { parametersOf(7) })
    }

    @Test
    fun sumberDibagiSemuaLayar() {
        assertSame(get<Sumber<Laporan>>(), get<Sumber<Laporan>>())
    }
}
