package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

const val PESAN_TERKIRIM = "Laporan terkirim"

fun FormLaporanUiState.keLaporan() = Laporan(0, judul.trim(), lokasi.trim(), null)

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val draf: PenyimpanDraf
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        draf.ambil()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi, deskripsi = d.deskripsi) }
        }
        viewModelScope.launch {
            _uiState
                .map { Triple(it.judul, it.lokasi, it.deskripsi) }
                .distinctUntilChanged()
                .debounce(500)
                .collect { (judul, lokasi, deskripsi) -> draf.simpan(judul, lokasi, deskripsi) }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, pesan = null) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun lampirkanFoto(data: ByteArray?) {
        if (data != null) _uiState.update { it.copy(foto = data) }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                draf.hapus()
                FormLaporanUiState(pesan = PESAN_TERKIRIM)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
