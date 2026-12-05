package id.ac.itera.laporkampus.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.LocalDate

@Serializable
data class LaporanServer(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String = "Baru",
    val petugas: String? = null,
    val catatan: String? = null,
    val dibuatPada: String = LocalDate.now().toString()
)

@Serializable
data class LaporanBaru(val judul: String, val lokasi: String)

@Serializable
data class Galat(val pesan: String)

private val daftar = mutableListOf(
    LaporanServer(1, "Proyektor mati", "GKU 1 R201", dibuatPada = "2026-10-01"),
    LaporanServer(2, "AC mati", "GKU 2 R305", "Diproses", petugas = "Pak Joko", dibuatPada = "2026-10-02"),
    LaporanServer(3, "Keran bocor", "Perpustakaan", "Selesai", catatan = "Keran diganti", dibuatPada = "2026-10-02"),
    LaporanServer(4, "Kursi patah", "GKU 3 R102", dibuatPada = "2026-10-03"),
    LaporanServer(5, "Lampu koridor redup", "Gedung E", "Diproses", petugas = "Bu Sari", dibuatPada = "2026-10-04"),
    LaporanServer(6, "Wifi putus", "Labtek 1", "Ditolak", catatan = "Bukan wewenang sarpras", dibuatPada = "2026-10-04"),
    LaporanServer(7, "Pintu toilet macet", "GKU 2 Lantai 1", dibuatPada = "2026-10-05"),
    LaporanServer(8, "Papan tulis rusak", "GKU 1 R105", "Diproses", petugas = "Pak Andi", dibuatPada = "2026-10-06"),
    LaporanServer(9, "Stopkontak gosong", "Labtek 3", dibuatPada = "2026-10-07"),
    LaporanServer(10, "Atap bocor", "Masjid Kampus", dibuatPada = "2026-10-08")
)

fun main() {
    val port = System.getenv("PORT")?.toIntOrNull() ?: 8080
    val jeda = System.getenv("JEDA_MS")?.toLongOrNull() ?: 0L
    println("Server LaporKampus jalan di http://localhost:$port/laporan")
    embeddedServer(CIO, port = port, host = "0.0.0.0") {
        install(ContentNegotiation) {
            json(Json { prettyPrint = true; encodeDefaults = true; explicitNulls = false })
        }
        routing {
            get("/") { call.respond(Galat("Server LaporKampus, buka /laporan")) }
            route("/laporan") {
                get {
                    delay(jeda)
                    call.respond(synchronized(daftar) { daftar.toList() })
                }
                post {
                    val baru = call.receive<LaporanBaru>()
                    if (baru.judul.isBlank() || baru.lokasi.isBlank()) {
                        call.respond(HttpStatusCode.BadRequest, Galat("judul dan lokasi wajib diisi"))
                        return@post
                    }
                    val tersimpan = synchronized(daftar) {
                        LaporanServer((daftar.maxOfOrNull { it.id } ?: 0) + 1, baru.judul, baru.lokasi).also { daftar += it }
                    }
                    call.respond(HttpStatusCode.Created, tersimpan)
                }
                get("/{id}") {
                    val laporan = call.parameters["id"]?.toIntOrNull()?.let { id -> synchronized(daftar) { daftar.find { it.id == id } } }
                    if (laporan == null) call.respond(HttpStatusCode.NotFound, Galat("laporan tidak ditemukan"))
                    else call.respond(laporan)
                }
                put("/{id}") {
                    val id = call.parameters["id"]?.toIntOrNull()
                    val isi = call.receive<LaporanServer>()
                    val hasil = synchronized(daftar) {
                        val i = daftar.indexOfFirst { it.id == id }
                        if (i < 0) null else isi.copy(id = daftar[i].id, dibuatPada = daftar[i].dibuatPada).also { daftar[i] = it }
                    }
                    if (hasil == null) call.respond(HttpStatusCode.NotFound, Galat("laporan tidak ditemukan"))
                    else call.respond(hasil)
                }
                delete("/{id}") {
                    val id = call.parameters["id"]?.toIntOrNull()
                    val terhapus = synchronized(daftar) { daftar.removeIf { it.id == id } }
                    call.respond(if (terhapus) HttpStatusCode.NoContent else HttpStatusCode.NotFound)
                }
            }
        }
    }.start(wait = true)
}
