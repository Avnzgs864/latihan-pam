package id.ac.itera.laporkampus

import kotlin.math.sqrt

data class Gedung(val nama: String, val lat: Double, val lon: Double)

data class Titik(val lat: Double, val lon: Double)

fun jarak(a: Titik, g: Gedung): Double {
    val dLat = a.lat - g.lat
    val dLon = a.lon - g.lon
    return sqrt(dLat * dLat + dLon * dLon)
}

fun gedungTerdekat(posisi: Titik, daftar: List<Gedung>): Gedung? =
    daftar.minByOrNull { jarak(posisi, it) }

fun main() {
    val gedung = listOf(
        Gedung("GKU 1", -5.3582, 105.3145),
        Gedung("GKU 2", -5.3571, 105.3152),
        Gedung("Gedung E", -5.3597, 105.3128),
        Gedung("Labtek 1", -5.3563, 105.3138),
    )
    val posisi = Titik(-5.3565, 105.3140)
    gedung.forEach { println("${it.nama}: ${"%.5f".format(jarak(posisi, it))}") }
    println("Terdekat: ${gedungTerdekat(posisi, gedung)?.nama}")
    println("Daftar kosong: ${gedungTerdekat(posisi, emptyList())}")
}
