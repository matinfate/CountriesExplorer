package ir.matinfate.countriesexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import ir.matinfate.countriesexplorer.screens.CountriesScreen
import ir.matinfate.countriesexplorer.screens.CountryDetailScreen
import ir.matinfate.countriesexplorer.ui.theme.CountriesExplorerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CountriesExplorerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CountriesScreen()
//                    CountryDetailScreen()
                }
            }
        }
    }
}



