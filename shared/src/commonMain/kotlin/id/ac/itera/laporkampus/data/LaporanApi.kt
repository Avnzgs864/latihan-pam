package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.alamatServer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

val BASE_URL = alamatServer()

class LaporanApi(private val client: HttpClient, private val baseUrl: String = BASE_URL) {
    suspend fun semua(): List<LaporanDto> =
        client.get("$baseUrl/laporan").body()

    suspend fun ambil(id: Int): LaporanDto =
        client.get("$baseUrl/laporan/$id").body()

    suspend fun kirim(baru: LaporanBaruDto): LaporanDto =
        client.post("$baseUrl/laporan") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()

    suspend fun ubah(laporan: LaporanDto): LaporanDto =
        client.put("$baseUrl/laporan/${laporan.id}") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
}
