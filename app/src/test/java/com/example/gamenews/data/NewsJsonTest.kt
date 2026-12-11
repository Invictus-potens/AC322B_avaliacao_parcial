package com.example.gamenews.data

import com.example.gamenews.model.News
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.File

class NewsJsonTest {

    @Test
    fun newsAssetDecodesWithOptionalFields() {
        val news = Json.decodeFromString<List<News>>(File("src/main/assets/news.json").readText())

        assertEquals(8, news.size)
        assertEquals(news.size, news.map { it.id }.toSet().size)
        assertNull(news.first { it.id == 3 }.author)
        assertNull(news.first { it.id == 1 }.image)
        assertEquals("news_zombie_games", news.first { it.id == 6 }.image)
    }
}
