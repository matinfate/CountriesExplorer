package ir.matinfate.countriesexplorer.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import ir.matinfate.countriesexplorer.ui.theme.CountriesExplorerTheme

@Composable
fun CountryDetailScreen(
    onBack: () -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Button(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "back icon"
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            SubcomposeAsyncImage(
                modifier = Modifier.size(40.dp),
                model = "https://flagcdn.com/w320/ir.png",
                contentDescription = "flag of Iran",
                loading = {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp)
                        )
                    }
                },
                error = {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Error,
                            contentDescription = "Error flag",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            )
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