package ir.matinfate.countriesexplorer.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val api: CountriesApi = Retrofit.Builder()
        .baseUrl("https://countries.dev/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(CountriesApi::class.java)
}