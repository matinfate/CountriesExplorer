package ir.matinfate.countriesexplorer.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import ir.matinfate.countriesexplorer.R
import ir.matinfate.countriesexplorer.ui.theme.CountriesExplorerTheme

@Composable
fun CountriesScreen() {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Countries", color = colors.onBackground)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {}) { Text("All") }
            Button(onClick = {}) { Text("Asia") }
            Button(onClick = {}) { Text("Europe") }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AsyncImage(
                model = "https://flagcdn.com/w320/ir.png",
                contentDescription = "flag of Iran",
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                error = painterResource(R.drawable.ic_launcher_background),
                modifier = Modifier.size(40.dp)
            )
            Column {
                Text("Iran", color = colors.onSurface)
                Text("Tehran", color = colors.onSurfaceVariant)
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AsyncImage(
                model = "https://flagcdn.com/w320/de.png",
                contentDescription = "flag of Germany",
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                error = painterResource(R.drawable.ic_launcher_background),
                modifier = Modifier.size(40.dp)
            )
            Column {
                Text("Germany", color = colors.onSurface)
                Text("Berlin", color = colors.onSurfaceVariant)
            }
        }
    }
}


@Preview(showBackground = true, name = "Dark")
@Composable
fun CountriesScreenDarkPreview() {
    CountriesExplorerTheme(darkTheme = true) {
        CountriesScreen()
    }
}

@Preview(showBackground = true, name = "Light")
@Composable
fun CountriesScreenLightPreview() {
    CountriesExplorerTheme(darkTheme = false) {
        CountriesScreen()
    }
}