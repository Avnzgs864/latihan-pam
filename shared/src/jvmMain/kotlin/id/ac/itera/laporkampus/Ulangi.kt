package id.ac.itera.laporkampus

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

fun ulangiMundur(kali: Int, aksi: (Int) -> Unit) {
    for (i in kali downTo 1) aksi(i)
}

fun ulangiGenap(sampai: Int, aksi: (Int) -> Unit) {
    for (i in 2..sampai step 2) aksi(i)
}

fun main() {
    ulangi(3) { println("Laporan ke-$it") }
    ulangiMundur(3) { println("Hitung mundur $it") }
    ulangiGenap(6) { println("Lantai genap: $it") }
}
