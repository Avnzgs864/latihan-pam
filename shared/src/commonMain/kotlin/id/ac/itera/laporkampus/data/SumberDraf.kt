package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.Draf
import id.ac.itera.laporkampus.db.DrafQueries

class SumberDraf(private val q: DrafQueries) : PenyimpanDraf {
    override fun ambil(): Draf? = q.ambilDraf().executeAsOneOrNull()

    override fun simpan(judul: String, lokasi: String, deskripsi: String) {
        if (judul.isBlank() && lokasi.isBlank() && deskripsi.isBlank()) q.hapusDraf()
        else q.simpanDraf(judul, lokasi, deskripsi)
    }

    override fun hapus() {
        q.hapusDraf()
    }
}
