package id.ac.itera.laporkampus

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("== Urutan modul ==")
    val state = MutableStateFlow("")
    val ui = launch { state.collect { println("UI menggambar: '$it'") } }
    delay(100); state.value = "AC"
    delay(100); state.value = "AC"
    delay(100); state.value = "AC mati"
    delay(100); ui.cancel()

    println("== Urutan diganti ==")
    val state2 = MutableStateFlow("")
    val ui2 = launch { state2.collect { println("UI menggambar: '$it'") } }
    delay(100); state2.value = "AC mati"
    delay(100); state2.value = "AC"
    delay(100); state2.value = "AC"
    delay(100); state2.value = ""
    delay(100); ui2.cancel()

    println("== Tanpa delay ==")
    val state3 = MutableStateFlow("")
    val ui3 = launch { state3.collect { println("UI menggambar: '$it'") } }
    delay(100)
    state3.value = "A"
    state3.value = "AC"
    state3.value = "AC mati"
    delay(100); ui3.cancel()
}
