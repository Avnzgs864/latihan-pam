package id.ac.itera.laporkampus.ai

class AsistenGagal(private val pesan: String = "Asisten sedang tidak bisa dihubungi.") : AsistenLaporan {
    override val nama = "Asisten gagal"

    override suspend fun sarankan(cerita: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException(pesan))
}
