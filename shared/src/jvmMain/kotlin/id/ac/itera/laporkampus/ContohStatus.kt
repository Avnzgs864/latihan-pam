package id.ac.itera.laporkampus

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "berhasil"
    in 300..399 -> "dialihkan, alamatnya pindah"
    in 400..499 -> "salah di klien"
    in 500..599 -> "salah di server"
    else -> "kode tidak dikenal"
}

fun main() {
    listOf(200, 201, 301, 304, 404, 500, 503, 99).forEach {
        println("$it -> ${artiStatus(it)}")
    }
}
