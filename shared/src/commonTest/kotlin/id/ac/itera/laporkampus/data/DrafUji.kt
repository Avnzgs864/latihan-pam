package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.Draf

class DrafUji(var isi: Draf? = null) : PenyimpanDraf {
    override fun ambil() = isi

    override fun simpan(judul: String, lokasi: String, deskripsi: String) {
        isi = if (judul.isBlank() && lokasi.isBlank() && deskripsi.isBlank()) null
        else Draf(1, judul, lokasi, deskripsi)
    }

    override fun hapus() {
        isi = null
    }
}
