package ir.matinfate.countriesexplorer.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
    name: String = "",
    capital: String = "",
    region: String = "",
    population: Long = 0,
    flag: String = "",
    onBack: () -> Unit = {},
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "back icon"
                )
            }
            Text("Details", color = colors.onBackground)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SubcomposeAsyncImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                model = flag,
                contentDescription = name,
                loading = {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp)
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
            Text("Country: $name", color = colors.onSurface)
            Text("Capital: $capital", color = colors.onSurfaceVariant)
            Text("Region: $region", color = colors.onSurfaceVariant)
            Text("Population: $population", color = colors.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true, name = "Dark")
@Composable
fun CountryDetailScreenDarkPreview() {
    CountriesExplorerTheme(darkTheme = true) {
        CountryDetailScreen(
            name = "Iran",
            capital = "Tehran",
            region = "Asia",
            population = 83992953,
            flag = "https://flagcdn.com/w320/ir.png"
        )
    }
}

@Preview(showBackground = true, name = "Light")
@Composable
fun CountryDetailScreenLightPreview() {
    CountriesExplorerTheme(darkTheme = false) {
        CountryDetailScreen(
            name = "Iran",
            capital = "Tehran",
            region = "Asia",
            population = 83992953,
            flag = "https://flagcdn.com/w320/ir.png"
        )
    }
}