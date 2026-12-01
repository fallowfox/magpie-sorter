package com.example.magpiesorter.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import network.MagpieApiService

/**
 * Dependency Injection container at the application level.
 */
interface AppContainer {
    val magpieRepository: MagpieRepository
}

/**
 * Default implementation of [AppContainer] that connects to Firebase Realtime Database.
 */
class DefaultAppContainer : AppContainer {

    // Your Firebase Realtime Database URL
    private val baseUrl = "https://magpiesorter-default-rtdb.europe-west1.firebasedatabase.app/"

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory(MediaType.get("application/json")))
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: MagpieApiService by lazy {
        retrofit.create(MagpieApiService::class.java)
    }

    override val magpieRepository: MagpieRepository by lazy {
        // Network repository connected to Firebase Realtime Database
        NetworkMagpieRepository(
            apiService = retrofitService
        )
    }
}