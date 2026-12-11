package com.example.gamenews.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamenews.R
import com.example.gamenews.model.News
import com.example.gamenews.ui.UiState
import com.example.gamenews.ui.components.CategoryLabel
import com.example.gamenews.ui.components.CenteredMessage
import com.example.gamenews.ui.components.FavoriteButton
import com.example.gamenews.ui.components.NewsImage
import com.example.gamenews.ui.components.StateContent

@Composable
fun NewsDetailScreen(
    uiState: UiState<List<News>>,
    newsId: Int,
    favoriteIds: Set<Int>,
    onFavoriteClick: (Int) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = { GameNewsTopBar(title = stringResource(R.string.news_detail_title), onBack = onBack) },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        StateContent(uiState, onRetry, modifier) { newsList ->
            val news: News? = newsList.find { it.id == newsId }
            if (news == null) {
                CenteredMessage(stringResource(R.string.news_not_found), modifier)
            } else {
                NewsDetailContent(news, newsId in favoriteIds, { onFavoriteClick(newsId) }, modifier)
            }
        }
    }
}

@Composable
private fun NewsDetailContent(news: News, isFavorite: Boolean, onFavoriteClick: () -> Unit, modifier: Modifier) {
    val secondaryColor = colorResource(R.color.secondary_text_gray)
    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
            NewsImage(news.image, Modifier.matchParentSize())
            CategoryLabel(news.category, Modifier.align(Alignment.TopStart).padding(8.dp))
            FavoriteButton(isFavorite, onFavoriteClick, Modifier.align(Alignment.TopEnd).padding(8.dp))
        }
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(news.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(
                news.author?.let { stringResource(R.string.author_format, it) } ?: stringResource(R.string.unknown_author),
                color = secondaryColor,
            )
            Text(news.publishedAt, color = secondaryColor, fontSize = 12.sp)
            Text(news.content, fontSize = 16.sp)
        }
    }
}
