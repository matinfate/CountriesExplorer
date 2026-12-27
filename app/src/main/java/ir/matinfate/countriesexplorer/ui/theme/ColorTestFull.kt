package ir.matinfate.countriesexplorer.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ColorTestSimple(modifier: Modifier) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .background(colors.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Color Test", color = colors.onBackground)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {}) { Text("Primary") }
            OutlinedButton(onClick = {}) { Text("Outlined") }
        }

        ColorBox("primary", colors.primary, colors.onPrimary)
        ColorBox("primaryContainer", colors.primaryContainer, colors.onPrimaryContainer)
        ColorBox("secondary", colors.secondary, colors.onSecondary)
        ColorBox("surface", colors.surface, colors.onSurface)
        ColorBox("surfaceVariant", colors.surfaceVariant, colors.onSurfaceVariant)
    }
}

@Composable
fun ColorBox(name: String, bg: Color, textColor: Color) {
    val outline = MaterialTheme.colorScheme.outline

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg, RoundedCornerShape(8.dp))
            .border(1.dp, outline, RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text(text = name, color = textColor)
    }
}

@Preview(showBackground = true, name = "Light")
@Composable
fun LightPreview() {
    CountriesExplorerTheme(darkTheme = false) {
        ColorTestSimple(modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true, name = "Dark")
@Composable
fun DarkPreview() {
    CountriesExplorerTheme(darkTheme = true) {
        ColorTestSimple(modifier = Modifier.padding(16.dp))
    }
}