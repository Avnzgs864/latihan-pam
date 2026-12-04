package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contoh)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
        lama + Laporan(idBaru, judul, lokasi, null)
    }

    fun ubahStatus(id: Int, status: StatusLaporan) = _daftar.update { lama ->
        lama.map { if (it.id == id) it.copy(status = status) else it }
    }
}
