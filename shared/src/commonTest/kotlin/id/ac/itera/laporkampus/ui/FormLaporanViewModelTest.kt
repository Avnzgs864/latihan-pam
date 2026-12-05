package id.ac.itera.laporkampus.ui

import id.ac.itera.laporkampus.data.DrafUji
import id.ac.itera.laporkampus.data.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    private val sumber = SumberUji()
    private val draf = DrafUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
        assertNull(draf.isi)
    }

    @Test
    fun kirimGagalTidakMenghapusIsian() = runTest {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertEquals("AC mati", vm.uiState.value.judul)
        assertNotNull(vm.uiState.value.pesan)
        assertEquals(0, sumber.terkirim.size)
    }

    @Test
    fun judulLebihDari40KarakterDipotong() {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("a".repeat(55))
        assertEquals(40, vm.uiState.value.judul.length)
    }
}
