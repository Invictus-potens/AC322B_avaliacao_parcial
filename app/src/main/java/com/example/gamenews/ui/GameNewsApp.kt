package com.example.gamenews.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.gamenews.ui.screens.FavoritesScreen
import com.example.gamenews.ui.screens.GiveawaysScreen
import com.example.gamenews.ui.screens.NewsDetailScreen
import com.example.gamenews.ui.screens.NewsListScreen
import kotlinx.serialization.Serializable

@Serializable
data object NewsListKey : NavKey

@Serializable
data object FavoritesKey : NavKey

@Serializable
data object GiveawaysKey : NavKey

@Serializable
data class NewsDetailKey(val newsId: Int) : NavKey

@Composable
fun GameNewsApp(viewModel: NewsViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val backStack = rememberNavBackStack(NewsListKey)
    val goBack: () -> Unit = { backStack.removeLastOrNull() }
    val openDetail: (Int) -> Unit = { backStack.add(NewsDetailKey(it)) }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<NewsListKey> {
                NewsListScreen(
                    uiState = uiState,
                    favoriteIds = favoriteIds,
                    onNewsClick = openDetail,
                    onFavoriteClick = viewModel::toggleFavorite,
                    onFavoritesClick = { backStack.add(FavoritesKey) },
                    onFreeGamesClick = { backStack.add(GiveawaysKey) },
                    onRetry = viewModel::loadNews,
                )
            }
            entry<FavoritesKey> {
                FavoritesScreen(
                    uiState = uiState,
                    favoriteIds = favoriteIds,
                    onNewsClick = openDetail,
                    onFavoriteClick = viewModel::toggleFavorite,
                    onBack = goBack,
                    onRetry = viewModel::loadNews,
                )
            }
            entry<GiveawaysKey> {
                val giveawayViewModel: GiveawayViewModel = viewModel()
                val giveawaysState by giveawayViewModel.uiState.collectAsStateWithLifecycle()
                GiveawaysScreen(
                    uiState = giveawaysState,
                    onBack = goBack,
                    onRetry = giveawayViewModel::loadGiveaways,
                )
            }
            entry<NewsDetailKey> { key ->
                NewsDetailScreen(
                    uiState = uiState,
                    newsId = key.newsId,
                    favoriteIds = favoriteIds,
                    onFavoriteClick = viewModel::toggleFavorite,
                    onBack = goBack,
                    onRetry = viewModel::loadNews,
                )
            }
        },
    )
}
