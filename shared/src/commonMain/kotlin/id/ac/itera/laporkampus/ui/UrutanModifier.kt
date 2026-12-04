package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val Kuning = Color(0xFFF6EDCF)

@Composable
fun UrutanModifier() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Diproses",
            Modifier.border(1.dp, Color.Gray)
                .padding(16.dp)
                .background(Kuning)
                .padding(8.dp)
        )
        Text("A", Modifier.border(1.dp, Color.Gray).padding(16.dp).background(Kuning))
        Text("B", Modifier.border(1.dp, Color.Gray).background(Kuning).padding(16.dp))
    }
}

@Preview
@Composable
fun PratinjauUrutanModifier() {
    UrutanModifier()
}
