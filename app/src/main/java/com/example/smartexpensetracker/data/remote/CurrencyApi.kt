//package com.example.smartexpensetracker.data.remote
//
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//import retrofit2.http.GET
//
//interface CurrencyApi {
//
//    @GET("latest?base=INR&symbols=USD")
//    suspend fun getInrToUsdRate(): CurrencyResponse
//
//    companion object {
//        private const val BASE_URL = "https://frankfurter.dev"
//
//        fun create(): CurrencyApi {
//            return Retrofit.Builder()
//                .baseUrl(BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build()
//                .create(CurrencyApi::class.java)
//        }
//    }
//}

package com.example.smartexpensetracker.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CurrencyApi {

    @GET("v2/rate/inr/usd")
    suspend fun getInrToUsdRate(): CurrencyResponse

    companion object {
        private const val BASE_URL = "https://api.frankfurter.dev/"

        fun create(): CurrencyApi {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CurrencyApi::class.java)
        }
    }
}

