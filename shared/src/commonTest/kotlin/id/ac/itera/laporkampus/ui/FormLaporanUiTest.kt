package id.ac.itera.laporkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import id.ac.itera.laporkampus.data.DrafUji
import id.ac.itera.laporkampus.data.SumberUji
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {
    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(selesai = {}, vm = FormLaporanViewModel(SumberUji(), DrafUji()))
        }
        onNodeWithText("Kirim").assertIsNotEnabled()
        onNodeWithText("Judul").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1 R201")
        onNodeWithText("Kirim").assertIsEnabled()
    }
}
