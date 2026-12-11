package com.example.gamenews.model

import kotlinx.serialization.Serializable

@Serializable
data class News(
    val id: Int,
    val title: String,
    val summary: String,
    val content: String,
    val category: String,
    val publishedAt: String,
    val author: String? = null,
    val image: String? = null,
)
