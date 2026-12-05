package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.data.tidakDitemukan
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.platform.Pemberitahu
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

fun namaStatus(s: StatusLaporan) = when (s) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan, val pesan: String? = null) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
    data class Gagal(val pesan: String) : DetailUiState()
}

class DetailViewModel(
    private val id: Int,
    private val sumber: Sumber<Laporan>,
    private val pemberitahu: Pemberitahu? = null
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            _uiState.value = try {
                DetailUiState.Ada(sumber.ambil(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (e.tidakDitemukan()) DetailUiState.TidakDitemukan else DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }

    fun ubahStatus(status: StatusLaporan) {
        val sekarang = _uiState.value as? DetailUiState.Ada ?: return
        viewModelScope.launch {
            _uiState.value = try {
                val baru = sumber.ubah(sekarang.laporan.copy(status = status))
                pemberitahu?.tampilkan("Laporan #$id", "Status berubah menjadi ${namaStatus(baru.status)}")
                DetailUiState.Ada(baru)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                sekarang.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
