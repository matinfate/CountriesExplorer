package ir.matinfate.countriesexplorer.network

import ir.matinfate.countriesexplorer.model.Country
import retrofit2.http.GET

interface CountriesApi{
    @GET("countries")
    suspend fun getCountries(): List<Country>
}