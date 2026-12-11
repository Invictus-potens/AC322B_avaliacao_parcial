package com.example.gamenews.data

import android.content.res.AssetManager
import com.example.gamenews.model.News
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

object NewsRepository {

    suspend fun fetchNews(assets: AssetManager): List<News> = withContext(Dispatchers.IO) {
        assets.open("news.json").bufferedReader().use { Json.decodeFromString(it.readText()) }
    }
}
