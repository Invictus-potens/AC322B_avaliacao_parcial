package com.example.gamenews.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.gamenews.R
import com.example.gamenews.model.News
import com.example.gamenews.ui.UiState
import com.example.gamenews.ui.components.CenteredMessage
import com.example.gamenews.ui.components.NewsList
import com.example.gamenews.ui.components.StateContent

@Composable
fun FavoritesScreen(
    uiState: UiState<List<News>>,
    favoriteIds: Set<Int>,
    onNewsClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = { GameNewsTopBar(title = stringResource(R.string.favorites_title), onBack = onBack) },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        StateContent(uiState, onRetry, modifier) { news ->
            val favorites = news.filter { it.id in favoriteIds }
            if (favorites.isEmpty()) {
                CenteredMessage(stringResource(R.string.empty_favorites), modifier)
            } else {
                NewsList(favorites, favoriteIds, onNewsClick, onFavoriteClick, modifier)
            }
        }
    }
}
