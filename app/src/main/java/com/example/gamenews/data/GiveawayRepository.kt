package com.example.gamenews.data

import com.example.gamenews.model.Giveaway
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

object GiveawayRepository {

    private const val GIVEAWAYS_URL = "https://www.gamerpower.com/api/giveaways"
    private const val TIMEOUT_MILLIS = 15_000

    internal val json = Json { ignoreUnknownKeys = true }

    suspend fun fetchGiveaways(): List<Giveaway> = withContext(Dispatchers.IO) {
        val connection = URL(GIVEAWAYS_URL).openConnection() as HttpURLConnection
        connection.connectTimeout = TIMEOUT_MILLIS
        connection.readTimeout = TIMEOUT_MILLIS
        try {
            when (connection.responseCode) {
                HttpURLConnection.HTTP_OK ->
                    connection.inputStream.bufferedReader().use { json.decodeFromString(it.readText()) }
                HttpURLConnection.HTTP_CREATED -> emptyList()
                else -> throw IOException("HTTP ${connection.responseCode}")
            }
        } finally {
            connection.disconnect()
        }
    }
}
