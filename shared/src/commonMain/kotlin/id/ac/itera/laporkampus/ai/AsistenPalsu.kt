package id.ac.itera.laporkampus.ai

import kotlinx.coroutines.delay

class AsistenPalsu(private val jeda: Long = 800) : AsistenLaporan {
    override val nama = "Asisten palsu"
    val riwayat = mutableListOf<String>()

    override suspend fun sarankan(cerita: String): Result<SaranLaporan> {
        riwayat += cerita
        delay(jeda)
        val kecil = cerita.lowercase()
        val kategori = when {
            "ac" in kecil.split(" ", ",", ".") -> "AC"
            "lampu" in kecil || "listrik" in kecil || "stopkontak" in kecil -> "Listrik"
            "air" in kecil || "keran" in kecil || "wastafel" in kecil -> "Air"
            "kursi" in kecil || "meja" in kecil || "pintu" in kecil -> "Furnitur"
            "wifi" in kecil || "internet" in kecil -> "Jaringan"
            "sampah" in kecil || "kotor" in kecil -> "Kebersihan"
            else -> "Lainnya"
        }
        val prioritas = if ("bahaya" in kecil || "percikan" in kecil || "bocor" in kecil) "Tinggi" else "Sedang"
        val lokasi = Regex("""(GKU\s*\d|Gedung\s*[A-Z]|Labtek\s*\d)(\s*R(uang)?\s*\d{2,3})?""", RegexOption.IGNORE_CASE)
            .find(cerita)?.value?.trim() ?: "Belum disebutkan"
        return Result.success(
            SaranLaporan(
                judul = "$kategori bermasalah",
                lokasi = lokasi,
                kategori = kategori,
                prioritas = prioritas,
                deskripsi = samarkan(cerita.trim()).replaceFirstChar { it.uppercase() }.take(160),
                alasan = "Saran dari asisten palsu untuk percobaan tanpa internet."
            )
        )
    }
}
