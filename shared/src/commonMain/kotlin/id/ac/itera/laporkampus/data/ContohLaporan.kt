package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Kursi patah", "GKU 3 R102", "https://foto/4.jpg"),
    Laporan(5, "Lampu koridor redup", "Gedung E", null, StatusLaporan.Diproses("Bu Sari")),
    Laporan(6, "Wifi putus", "Labtek 1", null, StatusLaporan.Ditolak("Bukan wewenang sarpras"))
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}
