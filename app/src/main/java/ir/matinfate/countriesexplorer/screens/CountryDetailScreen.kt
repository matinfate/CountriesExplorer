package ir.matinfate.countriesexplorer.screens

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.matinfate.countriesexplorer.ui.theme.CountriesExplorerTheme

@Composable
fun CountryDetailScreen() {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Button(onClick = {}) { Text("Back") }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("Country: Iran", color = colors.onSurface)
            Text("Capital: Tehran", color = colors.onSurfaceVariant)
            Text("Region: Asia", color = colors.onSurfaceVariant)
            Text("Population: 83992953", color = colors.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true, name = "Dark")
@Composable
fun CountryDetailScreenDarkPreview() {
    CountriesExplorerTheme(darkTheme = true) {
        CountryDetailScreen()
    }
}

@Preview(showBackground = true, name = "Light")
@Composable
fun CountryDetailScreenLightPreview() {
    CountriesExplorerTheme(darkTheme = false) {
        CountryDetailScreen()
    }
}