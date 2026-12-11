package com.example.gamenews.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gamenews.R
import com.example.gamenews.model.News
import com.example.gamenews.ui.UiState
import com.example.gamenews.ui.components.CenteredMessage
import com.example.gamenews.ui.components.NewsList
import com.example.gamenews.ui.components.StateContent

@Composable
fun NewsListScreen(
    uiState: UiState<List<News>>,
    favoriteIds: Set<Int>,
    onNewsClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit,
    onFreeGamesClick: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            GameNewsTopBar(title = stringResource(R.string.app_name)) {
                IconButton(onClick = onFreeGamesClick) {
                    Icon(
                        painterResource(R.drawable.ic_controller),
                        stringResource(R.string.open_free_games),
                        tint = Color.Unspecified,
                    )
                }
                IconButton(onClick = onFavoritesClick) {
                    Icon(
                        painterResource(R.drawable.ic_star_filled),
                        stringResource(R.string.open_favorites),
                        tint = Color.Unspecified,
                    )
                }
            }
        },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        StateContent(uiState, onRetry, modifier) { news ->
            if (news.isEmpty()) {
                CenteredMessage(stringResource(R.string.empty_news), modifier)
            } else {
                NewsList(news, favoriteIds, onNewsClick, onFavoriteClick, modifier)
            }
        }
    }
}
