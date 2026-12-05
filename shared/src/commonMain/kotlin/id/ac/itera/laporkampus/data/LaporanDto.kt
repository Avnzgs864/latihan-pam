package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String? = null,
    val catatan: String? = null
)

@Serializable
data class LaporanBaruDto(val judul: String, val lokasi: String)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        "Ditolak" -> StatusLaporan.Ditolak(catatan.orEmpty())
        else -> StatusLaporan.Baru
    }
)

fun Laporan.keDto() = when (val s = status) {
    StatusLaporan.Baru -> LaporanDto(id, judul, lokasi, "Baru")
    is StatusLaporan.Diproses -> LaporanDto(id, judul, lokasi, "Diproses", petugas = s.petugas)
    is StatusLaporan.Selesai -> LaporanDto(id, judul, lokasi, "Selesai", catatan = s.catatan)
    is StatusLaporan.Ditolak -> LaporanDto(id, judul, lokasi, "Ditolak", catatan = s.alasan)
}
