package com.example.magpiesorter.model
import kotlinx.serialization.Serializable

@Serializable
data class Collection(
    val name: String,
    val id: Int,
    val items: MutableList<Item> = mutableListOf()
)
