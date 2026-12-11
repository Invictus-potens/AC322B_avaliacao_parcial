package com.example.gamenews.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gamenews.R

private val newsImages = mapOf(
    "news_zombie_games" to R.drawable.news_zombie_games,
    "news_mythology_games" to R.drawable.news_mythology_games,
    "news_october_games" to R.drawable.news_october_games,
)

@Composable
fun NewsImage(image: String?, modifier: Modifier = Modifier) {
    val imageResId: Int? = image?.let { newsImages[it] }
    Image(
        painter = painterResource(imageResId ?: R.drawable.ic_controller),
        contentDescription = stringResource(R.string.news_image_description),
        contentScale = if (imageResId == null) ContentScale.Inside else ContentScale.Crop,
        modifier = modifier.background(colorResource(R.color.image_background_gray)),
    )
}
