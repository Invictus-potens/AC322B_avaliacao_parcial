package com.example.gamenews.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamenews.data.NewsRepository
import com.example.gamenews.model.News
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import java.io.IOException

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow<UiState<List<News>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _favoriteIds = MutableStateFlow(emptySet<Int>())
    val favoriteIds = _favoriteIds.asStateFlow()

    init {
        loadNews()
    }

    fun loadNews() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                UiState.Success(NewsRepository.fetchNews(getApplication<Application>().assets))
            } catch (e: IOException) {
                UiState.Error
            } catch (e: SerializationException) {
                UiState.Error
            }
        }
    }

    fun toggleFavorite(newsId: Int) {
        _favoriteIds.update { if (newsId in it) it - newsId else it + newsId }
    }
}
