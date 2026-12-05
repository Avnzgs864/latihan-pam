package id.ac.itera.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.platform.PemberitahuDesktop

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
    ) {
        App(modulPlatform(DriverFactory(), PemberitahuDesktop(), System.getenv("GEMINI_API_KEY").orEmpty()))
    }
}
