package id.ac.itera.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val description: String? = null,
    val enum: List<String>? = null,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null
)

private fun teks(keterangan: String, pilihan: List<String>? = null) =
    Skema(type = "STRING", description = keterangan, enum = pilihan)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "judul" to teks("judul laporan singkat, maksimal 6 kata"),
        "lokasi" to teks("gedung dan ruangan, atau Belum disebutkan"),
        "kategori" to teks("kategori kerusakan", Pilihan.KATEGORI),
        "prioritas" to teks("tingkat prioritas", Pilihan.PRIORITAS),
        "deskripsi" to teks("deskripsi rapi 1 sampai 2 kalimat"),
        "alasan" to teks("alasan pemilihan prioritas")
    ),
    required = listOf("judul", "lokasi", "kategori", "prioritas", "deskripsi", "alasan")
)
