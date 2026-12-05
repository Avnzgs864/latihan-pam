package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.Draf

interface PenyimpanDraf {
    fun ambil(): Draf?
    fun simpan(judul: String, lokasi: String, deskripsi: String)
    fun hapus()
}
