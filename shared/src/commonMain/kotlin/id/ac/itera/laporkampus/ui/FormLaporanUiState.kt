package id.ac.itera.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val foto: ByteArray? = null,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val judulCukup: Boolean
        get() = judul.trim().length >= 3

    val galatJudul: String?
        get() = if (judul.isNotEmpty() && !judulCukup) "Judul minimal 3 huruf" else null

    val bisaKirim: Boolean
        get() = judulCukup && lokasi.isNotBlank() && !sedangMengirim
}
