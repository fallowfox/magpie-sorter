package com.example.magpiesorter.ui.theme

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.magpiesorter.model.Collection
import androidx.lifecycle.ViewModel


class MagpieViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MagpieUiState())

    // Public immutable state observed by UI
    val uiState: StateFlow<MagpieUiState> = _uiState.asStateFlow()

    fun addCollection(newCollection: Collection) {
        _uiState.update { currentState ->
            currentState.copy(
                collections = currentState.collections + newCollection
            )
        }
    }
}