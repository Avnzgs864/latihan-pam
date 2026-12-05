package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.AsistenGagal
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.pesanAsisten
import id.ac.itera.laporkampus.ai.samarkan
import id.ac.itera.laporkampus.ai.susunPrompt
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.toByteArray
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AsistenGeminiTest {
    private var bodyTerakhir = ""
    private var kunciTerakhir: String? = null
    private var urlTerakhir = ""

    private fun client(status: HttpStatusCode, isi: String) = HttpClient(MockEngine { req ->
        bodyTerakhir = req.body.toByteArray().decodeToString()
        kunciTerakhir = req.headers["x-goog-api-key"]
        urlTerakhir = req.url.toString()
        respond(isi, status, headersOf(HttpHeaders.ContentType, "application/json"))
    }) {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        expectSuccess = true
    }

    private val jawabanBenar = """
        {"candidates":[{"content":{"role":"model","parts":[{"text":"{\"judul\":\"AC mati di R305\",\"lokasi\":\"GKU 2 R305\",\"kategori\":\"AC\",\"prioritas\":\"Sedang\",\"deskripsi\":\"AC tidak menyala sejak pagi.\",\"alasan\":\"Mengganggu kuliah tapi tidak berbahaya.\"}"}]},"finishReason":"STOP"}]}
    """.trimIndent()

    @Test
    fun jawabanDibacaDuaKali() = runBlocking {
        val hasil = AsistenGemini("kunci-uji", client(HttpStatusCode.OK, jawabanBenar)).sarankan("AC di GKU 2 R305 mati")
        val saran = hasil.getOrThrow()
        assertEquals("GKU 2 R305", saran.lokasi)
        assertEquals("AC", saran.kategori)
        assertEquals("kunci-uji", kunciTerakhir)
        assertFalse("kunci-uji" in urlTerakhir)
        assertTrue("gemini-3.5-flash-lite:generateContent" in urlTerakhir)
        assertTrue("\"responseSchema\"" in bodyTerakhir)
        assertTrue("\"responseMimeType\":\"application/json\"" in bodyTerakhir)
    }

    @Test
    fun kunciSalahJadiPesanJelas() = runBlocking {
        val hasil = AsistenGemini("salah", client(HttpStatusCode.Forbidden, "{}")).sarankan("lampu mati")
        assertTrue(hasil.isFailure)
        assertEquals("Kunci API tidak valid atau belum diisi.", pesanAsisten(hasil.exceptionOrNull()!!))
    }

    @Test
    fun jawabanBukanJsonTidakCrash() = runBlocking {
        val rusak = """{"candidates":[{"content":{"parts":[{"text":"maaf saya tidak bisa"}]}}]}"""
        val hasil = AsistenGemini("k", client(HttpStatusCode.OK, rusak)).sarankan("lampu mati")
        assertEquals("Jawaban AI tidak bisa dibaca.", pesanAsisten(hasil.exceptionOrNull()!!))
    }

    @Test
    fun asistenGagalMengembalikanFailure() = runBlocking {
        assertTrue(AsistenGagal().sarankan("apa saja").isFailure)
    }

    @Test
    fun dataPribadiDisamarkanSebelumDikirim() {
        val prompt = susunPrompt("saya 120000001, hp 0800-0000-0000, surel a.b@student.itera.ac.id")
        assertFalse("120000001" in prompt)
        assertFalse("0800" in prompt)
        assertFalse("@student" in prompt)
        assertTrue(prompt.startsWith("<laporan>"))
        assertEquals("ruang 305", samarkan("ruang 305"))
    }
}
