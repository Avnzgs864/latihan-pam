package id.ac.itera.laporkampus

expect fun namaPlatform(): String

fun buatSapaan(nama: String, nim: String): String =
    "Halo, $nama!\nNIM: $nim\nBerjalan di ${namaPlatform()}"