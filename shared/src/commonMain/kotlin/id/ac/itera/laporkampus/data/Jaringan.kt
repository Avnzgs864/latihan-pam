package id.ac.itera.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun buatClient(abaikanKunciAsing: Boolean = true) = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = abaikanKunciAsing })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true
}
