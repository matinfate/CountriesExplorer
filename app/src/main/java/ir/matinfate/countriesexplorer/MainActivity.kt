package ir.matinfate.countriesexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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
                    val navController = rememberNavController()

                    var name by remember { mutableStateOf("") }
                    var capital by remember { mutableStateOf("") }
                    var region by remember { mutableStateOf("") }
                    var population by remember { mutableLongStateOf(0L) }
                    var flag by remember { mutableStateOf("") }

                    NavHost(
                        navController = navController,
                        startDestination = "list",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("list") {
                            CountriesScreen(
                                onClick = { country ->
                                    name = country.name
                                    capital = country.capital.orEmpty()
                                    region = country.region
                                    population = country.population
                                    flag = country.flags.png
                                    navController.navigate("detail") }
                            )
                        }
                        composable("detail") {
                            CountryDetailScreen(
                                name = name,
                                capital = capital,
                                region = region,
                                population = population,
                                flag = flag,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}



