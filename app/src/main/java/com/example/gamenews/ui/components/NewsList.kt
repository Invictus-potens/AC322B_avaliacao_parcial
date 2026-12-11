package com.example.gamenews.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamenews.R
import com.example.gamenews.model.News

@Composable
fun NewsList(
    news: List<News>,
    favoriteIds: Set<Int>,
    onNewsClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(news, key = { it.id }) { item ->
            NewsCard(
                news = item,
                isFavorite = item.id in favoriteIds,
                onClick = { onNewsClick(item.id) },
                onFavoriteClick = { onFavoriteClick(item.id) },
            )
        }
    }
}

@Composable
private fun NewsCard(news: News, isFavorite: Boolean, onClick: () -> Unit, onFavoriteClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
            NewsImage(news.image, Modifier.matchParentSize())
            CategoryLabel(news.category, Modifier.align(Alignment.TopStart).padding(8.dp))
            FavoriteButton(isFavorite, onFavoriteClick, Modifier.align(Alignment.TopEnd).padding(8.dp))
        }
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(news.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(
                news.summary,
                color = colorResource(R.color.secondary_text_gray),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(news.publishedAt, color = colorResource(R.color.secondary_text_gray), fontSize = 12.sp)
        }
    }
}

@Composable
fun CategoryLabel(category: String, modifier: Modifier = Modifier) {
    Text(
        category,
        color = colorResource(R.color.white),
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 8.dp, vertical = 4.dp),
    )
}
