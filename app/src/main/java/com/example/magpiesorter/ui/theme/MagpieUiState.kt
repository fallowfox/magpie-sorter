package com.example.magpiesorter.ui.theme

import com.example.magpiesorter.model.Collection

data class MagpieUiState(
    val collections: List<Collection> = emptyList()
)