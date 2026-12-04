package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""
    Column {
        TextField(
            value = judul,
            onValueChange = {
                println(it)
                judul = it
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (remember)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Suppress("UnrememberedMutableState")
@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")
    Column {
        TextField(
            value = judul,
            onValueChange = {
                println("tanpa remember: $it")
                judul = it
            },
            label = { Text("Judul (tanpa remember)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun FormLaporanSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (rememberSaveable)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun UjiRotasi() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FormLaporanRemember()
        FormLaporanSaveable()
    }
}

@Composable
fun TigaGayaState() {
    var judulA by remember { mutableStateOf("") }
    val judulB = remember { mutableStateOf("") }
    val (judulC, setJudulC) = remember { mutableStateOf("") }
    val daftar = remember { mutableStateListOf<String>() }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(value = judulA, onValueChange = { judulA = it }, label = { Text("Gaya 1: by") })
        TextField(value = judulB.value, onValueChange = { judulB.value = it }, label = { Text("Gaya 2: .value") })
        TextField(value = judulC, onValueChange = setJudulC, label = { Text("Gaya 3: (nilai, set)") })
        HorizontalDivider()
        Button(onClick = { daftar.add(judulA.ifBlank { "Laporan ${daftar.size + 1}" }) }) {
            Text("Tambah ke mutableStateListOf")
        }
        daftar.forEach { Text("- $it") }
    }
}

@Composable
fun KolomJudul() {
    var teks by remember { mutableStateOf("") }
    TextField(
        value = teks,
        onValueChange = { teks = it },
        label = { Text("Judul (stateful)") }
    )
}

@Composable
fun FormLaporanSalah() {
    var lokasi by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KolomJudul()
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        Button(onClick = { lokasi = "" }) { Text("Kosongkan") }
        Text("Pratinjau: ??? di $lokasi")
    }
}
