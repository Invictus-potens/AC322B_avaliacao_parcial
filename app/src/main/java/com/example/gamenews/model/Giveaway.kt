package com.example.gamenews.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Giveaway(
    val id: Int,
    val title: String,
    val worth: String? = null,
    val thumbnail: String? = null,
    val image: String? = null,
    val description: String? = null,
    val instructions: String? = null,
    @SerialName("open_giveaway_url") val openGiveawayUrl: String? = null,
    @SerialName("published_date") val publishedDate: String? = null,
    val type: String? = null,
    val platforms: String? = null,
    @SerialName("end_date") val endDate: String? = null,
    val users: Int? = null,
    val status: String? = null,
    @SerialName("gamerpower_url") val gamerpowerUrl: String? = null,
)

fun String?.orNullIfNotAvailable(): String? = takeUnless { it.isNullOrBlank() || it == "N/A" }
