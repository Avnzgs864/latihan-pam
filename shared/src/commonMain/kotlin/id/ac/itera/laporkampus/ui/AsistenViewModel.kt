package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.ai.pesanAsisten
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val uiState = _uiState.asStateFlow()

    private val _cerita = MutableStateFlow("")
    val cerita = _cerita.asStateFlow()

    val namaAsisten: String get() = asisten.nama

    fun ubahCerita(teks: String) {
        _cerita.value = teks.take(500)
    }

    fun minta() {
        val teks = _cerita.value
        if (teks.isBlank() || _uiState.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _uiState.value = AsistenUiState.Memuat
            _uiState.value = asisten.sarankan(teks).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal(pesanAsisten(it)) }
            )
        }
    }

    fun abaikan() {
        _uiState.value = AsistenUiState.Kosong
    }

    fun pakai(simpan: (SaranLaporan) -> Unit) {
        val s = _uiState.value as? AsistenUiState.Saran ?: return
        simpan(s.saran)
        _cerita.value = ""
        _uiState.value = AsistenUiState.Kosong
    }
}
