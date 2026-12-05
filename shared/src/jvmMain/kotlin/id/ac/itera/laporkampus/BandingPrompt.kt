package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.ALAMAT_GEMINI
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.Bagian
import id.ac.itera.laporkampus.ai.GeminiRequest
import id.ac.itera.laporkampus.ai.GeminiResponse
import id.ac.itera.laporkampus.ai.KonfigurasiGenerasi
import id.ac.itera.laporkampus.ai.Konten
import id.ac.itera.laporkampus.ai.MODEL_GEMINI
import id.ac.itera.laporkampus.ai.buatClientAi
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import java.io.File
import java.util.Properties

fun main(args: Array<String>) = runBlocking {
    val kunci = Properties().apply { File(args[0]).inputStream().use { load(it) } }.getProperty("GEMINI_API_KEY").orEmpty().trim()
    val cerita = "ac r305 gku2 mati dr pagi panas bgt"
    val client = buatClientAi()
    val json = Json { encodeDefaults = false; explicitNulls = false }
    println("=== prompt asal-asalan: \"rapikan laporan ini: $cerita\" ===")
    repeat(3) { n ->
        val body = json.encodeToString(
            GeminiRequest.serializer(),
            GeminiRequest(
                contents = listOf(Konten(listOf(Bagian("rapikan laporan ini: $cerita")), "user")),
                generationConfig = KonfigurasiGenerasi(responseMimeType = "text/plain", temperature = 1.0)
            )
        )
        val r: GeminiResponse = client.post("$ALAMAT_GEMINI/models/$MODEL_GEMINI:generateContent") {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(body)
        }.body()
        val teks = r.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text.orEmpty()
        println("--- percobaan ${n + 1} (${teks.length} karakter) ---")
        println(teks.take(500))
    }
    println("=== prompt 4 bagian + skema ===")
    val asisten = AsistenGemini(kunci, client)
    repeat(3) { n -> println("--- percobaan ${n + 1} ---\n${asisten.sarankan(cerita)}") }
}
