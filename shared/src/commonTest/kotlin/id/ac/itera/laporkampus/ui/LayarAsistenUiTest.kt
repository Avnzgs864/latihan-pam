package id.ac.itera.laporkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.test.waitUntilAtLeastOneExists
import id.ac.itera.laporkampus.ai.AsistenGagal
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class LayarAsistenUiTest {
    @Test
    fun asistenGagalMenampilkanPesanDiLayar() = runComposeUiTest {
        setContent {
            LayarAsisten(pakaiSaran = {}, vm = AsistenViewModel(AsistenGagal("Kuota AI sedang habis")))
        }
        onNodeWithText("Cerita kerusakan").performTextInput("AC di GKU 1 R201 netes ke meja")
        onNodeWithText("Minta saran").performClick()
        waitUntilAtLeastOneExists(hasText("Kuota AI sedang habis"))
        onNodeWithText("Kuota AI sedang habis").assertIsDisplayed()
        onNodeWithText("Coba lagi").assertIsDisplayed()
    }
}
