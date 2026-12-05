package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.data.tidakDitemukan
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan, val pesan: String? = null) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
    data class Gagal(val pesan: String) : DetailUiState()
}

class DetailViewModel(private val id: Int, private val sumber: Sumber<Laporan>) : ViewModel() {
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
                DetailUiState.Ada(sumber.ubah(sekarang.laporan.copy(status = status)))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                sekarang.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
