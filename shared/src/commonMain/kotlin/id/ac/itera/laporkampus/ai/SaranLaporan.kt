package id.ac.itera.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val judul: String,
    val lokasi: String,
    val kategori: String,
    val prioritas: String,
    val deskripsi: String,
    val alasan: String = ""
)
