package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.platform.PemberitahuDesktop
import id.ac.itera.laporkampus.platform.PemberitahuPalsu

fun kabariStatus(pemberitahu: Pemberitahu, id: Int, status: String) =
    pemberitahu.tampilkan("Laporan #$id", "Status berubah menjadi $status")

fun main() {
    val palsu = PemberitahuPalsu()
    kabariStatus(palsu, 7, "Diproses")
    kabariStatus(palsu, 7, "Selesai")
    kabariStatus(palsu, 8, "Ditolak")
    println("Isi PemberitahuPalsu (${palsu.pesan.size} pesan):")
    palsu.pesan.forEach { println("- $it") }
    println("Pesan pertama benar? ${palsu.pesan.first() == "Laporan #7: Status berubah menjadi Diproses"}")
    kabariStatus(PemberitahuDesktop(), 7, "Diproses")
}
