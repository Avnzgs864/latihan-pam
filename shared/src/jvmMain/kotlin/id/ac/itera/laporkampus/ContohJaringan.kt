package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.model.ringkas
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    val sumber = SumberLaporanJaringan(LaporanApi(buatClient()))
    println("== GET semua ==")
    sumber.semua().forEach { println(it.ringkas() + " | " + it.status) }
    println("== GET satu ==")
    println(sumber.ambil(7))
    println("== GET id yang tidak ada ==")
    try {
        sumber.ambil(999)
    } catch (e: Exception) {
        println("${e::class.simpleName} -> ${pesanUntuk(e)}")
    }
    println("== ignoreUnknownKeys = false ==")
    val ketat = LaporanApi(buatClient(abaikanKunciAsing = false))
    try {
        ketat.semua()
    } catch (e: Exception) {
        println("${e::class.qualifiedName}")
        println(e.message)
        println("pesan untuk pengguna: ${pesanUntuk(e)}")
    }
    println("== server mati ==")
    try {
        LaporanApi(buatClient(), "http://localhost:9").semua()
    } catch (e: Exception) {
        println("${e::class.simpleName} -> ${pesanUntuk(e)}")
    }
}
