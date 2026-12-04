package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Kursi patah", "GKU 3 R102", "https://foto/4.jpg"),
    Laporan(5, "Lampu koridor redup", "Gedung E", null, StatusLaporan.Diproses("Bu Sari")),
    Laporan(6, "Wifi putus", "Labtek 1", null, StatusLaporan.Ditolak("Bukan wewenang sarpras")),
    Laporan(7, "Pintu toilet macet", "GKU 2 Lantai 1", null),
    Laporan(8, "Papan tulis rusak", "GKU 1 R105", null, StatusLaporan.Diproses("Pak Andi")),
    Laporan(9, "Stopkontak gosong", "Labtek 3", "https://foto/9.jpg"),
    Laporan(10, "Atap bocor", "Masjid Kampus", null),
    Laporan(11, "Lift berhenti", "Gedung F", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(12, "Wastafel mampet", "Kantin", null)
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}
