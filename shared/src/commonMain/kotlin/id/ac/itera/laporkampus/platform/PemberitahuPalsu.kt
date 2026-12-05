package id.ac.itera.laporkampus.platform

class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesan.add("$judul: $isi")
    }
}
