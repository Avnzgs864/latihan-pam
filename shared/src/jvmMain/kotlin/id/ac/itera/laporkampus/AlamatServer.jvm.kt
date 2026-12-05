package id.ac.itera.laporkampus

actual fun alamatServer(): String = System.getenv("LAPORKAMPUS_URL") ?: "http://localhost:8080"
