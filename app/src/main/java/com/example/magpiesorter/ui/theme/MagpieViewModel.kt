package com.example.magpiesorter.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.magpiesorter.MagpieApplication
import com.example.magpiesorter.data.MagpieRepository
import com.example.magpiesorter.model.Collection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.magpiesorter.model.Item

class MagpieViewModel(
    private val repository: MagpieRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MagpieUiState())
    val uiState: StateFlow<MagpieUiState> = _uiState.asStateFlow()

    init {
        // Collect repository updates and map to UI state
        viewModelScope.launch {
            repository.collections.collect { collectionList ->
                _uiState.value = MagpieUiState(collections = collectionList)
            }
        }
    }

    fun loadUserCollections(userName: String) {
        viewModelScope.launch {
            repository.updateUserName(userName)
            repository.loadUserCollections(userName)
        }
    }

    fun addCollection(newCollection: Collection) {
        viewModelScope.launch {
            repository.addCollection(newCollection)
        }
    }

    fun addItemToCollection(collectionId: Int, itemName: String) {
        if (itemName.isBlank()) return
        viewModelScope.launch {
            repository.addItemToCollection(collectionId, Item(name = itemName.trim()))
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as MagpieApplication)
                MagpieViewModel(repository = application.container.magpieRepository)
            }
        }
    }
}