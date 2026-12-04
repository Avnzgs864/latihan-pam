package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import id.ac.itera.laporkampus.data.muatAman
import id.ac.itera.laporkampus.data.muatDetail
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.adaFoto
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    println("== adaFoto ==")
    println(Laporan(1, "Proyektor mati", "GKU 1 R201", null).adaFoto())
    println(Laporan(2, "AC mati", "GKU 2 R305", "").adaFoto())
    println(Laporan(3, "Keran bocor", "Perpus", "https://foto/3.jpg").adaFoto())

    println("== async ==")
    val bersamaan = measureTimeMillis {
        val a = async { ambilLaporan(7) }
        val b = async { ambilRiwayat(7) }
        a.await(); b.await()
    }
    val berurutan = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    println("Bersamaan: $bersamaan ms")
    println("Berurutan: $berurutan ms")

    val salah = measureTimeMillis {
        val a = async { ambilLaporan(7) }.await()
        val b = async { ambilRiwayat(7) }.await()
    }
    println("Versi satu baris: $salah ms")

    println("muatDetail: ${muatDetail(7).judul}")
    println("muatAman(7): ${muatAman(7)}")
    println("muatAman(0): ${muatAman(0)}")

    println("== collect dua kali ==")
    val aliran = pantauStatus(7)
    val waktuDuaKali = measureTimeMillis {
        aliran.collect { println("Pertama: ${it.label()}") }
        aliran.collect { println("Kedua: ${it.label()}") }
    }
    println("Dua kali collect: $waktuDuaKali ms")

    println("== filter lalu map ==")
    pantauStatus(7)
        .filter { it !is StatusLaporan.Baru }
        .map { it.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }

    println("== map lalu filter (diperbaiki) ==")
    pantauStatus(7)
        .map { it.label() }
        .filter { it != StatusLaporan.Baru.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }

    pantauStatus(7)
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
        .collect { }

    println("== SumberLaporanPalsu.pantau ==")
    SumberLaporanPalsu().pantau(7).collect { println("${it.judul}: ${it.status.label()}") }
}
