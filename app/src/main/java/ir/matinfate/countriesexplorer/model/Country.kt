package ir.matinfate.countriesexplorer.model

data class Country(
    val name: String,
    val capital: String,
    val region: String,
    val population: Long,
    val flags: Flag
)

data class Flag(
    val png: String,
)