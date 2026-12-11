package com.example.gamenews.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamenews.data.GiveawayRepository
import com.example.gamenews.model.Giveaway
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import java.io.IOException

class GiveawayViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Giveaway>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadGiveaways()
    }

    fun loadGiveaways() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                UiState.Success(GiveawayRepository.fetchGiveaways())
            } catch (e: IOException) {
                UiState.Error
            } catch (e: SerializationException) {
                UiState.Error
            }
        }
    }
}
