package id.ac.itera.laporkampus.ai

interface AsistenLaporan {
    val nama: String
    suspend fun sarankan(cerita: String): Result<SaranLaporan>
}
