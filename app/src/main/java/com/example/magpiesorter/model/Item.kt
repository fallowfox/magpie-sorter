package com.example.magpiesorter.model

import kotlinx.serialization.Serializable
@Serializable
data class Item(
    val name: String,
    val condition: String = "",
    val dateAdded: String = "",
    val locationBought: String = "",
    val price: String = ""
)
