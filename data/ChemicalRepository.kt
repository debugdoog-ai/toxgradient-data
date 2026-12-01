package com.bilawal.toxgradient.data

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class ChemicalRepository {

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    private val dataUrl =
        "https://raw.githubusercontent.com/debugdoog-ai/toxgradient-data/main/data/chemicals.json"

    suspend fun fetchChemicals(): List<Chemical> {
        return client.get(dataUrl).body()
    }
}
