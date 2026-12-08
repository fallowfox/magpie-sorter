package com.example.magpiesorter.data

import android.util.Log
import com.example.magpiesorter.model.Collection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import network.MagpieApiService
import com.example.magpiesorter.model.Item

/**
 * Interface defining operations for managing user collections.
 */
interface MagpieRepository {
    val userName: StateFlow<String>
    val collections: StateFlow<List<Collection>>

    fun updateUserName(name: String)
    suspend fun loadUserCollections(name: String)
    suspend fun addCollection(collection: Collection)

    suspend fun addItemToCollection(collectionId: Int, item: Item)

    suspend fun saveCollections(userName: String, collections: List<Collection>)
    fun reset()
}

/**
 * In-memory repository implementation (useful for testing or local offline mode).
 */
class DefaultMagpieRepository : MagpieRepository {

    private val _userName = MutableStateFlow("")
    override val userName: StateFlow<String> = _userName.asStateFlow()

    private val _collections = MutableStateFlow<List<Collection>>(emptyList())
    override val collections: StateFlow<List<Collection>> = _collections.asStateFlow()

    override fun updateUserName(name: String) {
        _userName.value = name
    }

    override suspend fun loadUserCollections(name: String) {
        // In-memory stub
    }

    override suspend fun addCollection(collection: Collection) {
        _collections.update { currentList -> currentList + collection }
    }

    override suspend fun saveCollections(userName: String, collections: List<Collection>) {
        _collections.value = collections
    }

    override suspend fun addItemToCollection(collectionId: Int, item: Item) {
        val updatedList = _collections.value.map { col ->
            if (col.id == collectionId) {
                col.copy(items = col.items + item)
            } else {
                col
            }
        }
        _collections.value = updatedList

    }

    override fun reset() {
        _userName.value = ""
        _collections.value = emptyList()
    }
}

/**
 * Network repository implementation using Retrofit and Firebase Realtime Database.
 */
class NetworkMagpieRepository(
    private val apiService: MagpieApiService
) : MagpieRepository {

    private val _userName = MutableStateFlow("")
    override val userName: StateFlow<String> = _userName.asStateFlow()

    private val _collections = MutableStateFlow<List<Collection>>(emptyList())
    override val collections: StateFlow<List<Collection>> = _collections.asStateFlow()

    override fun updateUserName(name: String) {
        _userName.value = name
    }

    override suspend fun loadUserCollections(name: String) {
        val key = sanitizeFirebaseKey(name)
        if (key.isEmpty()) return

        try {
            val remoteCollections = apiService.getUserCollections(key) ?: emptyList()
            _collections.value = remoteCollections
        } catch (e: Exception) {
            Log.e("MagpieRepo", "Failed to load collections for $key", e)
            _collections.value = emptyList()
        }
    }

    override suspend fun addCollection(collection: Collection) {
        val key = sanitizeFirebaseKey(_userName.value)
        val updatedList = _collections.value + collection

        // Optimistically update local state so UI updates immediately
        _collections.value = updatedList

        if (key.isNotEmpty()) {
            try {
                apiService.saveUserCollections(userName = key, collections = updatedList)
            } catch (e: Exception) {
                Log.e("MagpieRepo", "Failed to save collection for $key", e)
            }
        }
    }

    override suspend fun saveCollections(userName: String, collections: List<Collection>) {
        val key = sanitizeFirebaseKey(userName)
        _collections.value = collections

        if (key.isNotEmpty()) {
            try {
                apiService.saveUserCollections(userName = key, collections = collections)
            } catch (e: Exception) {
                Log.e("MagpieRepo", "Failed to save collections for $key", e)
            }
        }
    }

    override suspend fun addItemToCollection(collectionId: Int, item: Item) {
        val updatedList = _collections.value.map { col ->
            if (col.id == collectionId) {
                col.copy(items = col.items + item)
            } else {
                col
            }
        }
        _collections.value = updatedList

        val key = sanitizeFirebaseKey(_userName.value)
        if (key.isNotEmpty()) {
            try {
                apiService.saveUserCollections(userName = key, collections = updatedList)
            } catch (e: Exception) {
                Log.e("MagpieRepo", "Failed to save collection items for $key", e)
            }
        }
    }

    override fun reset() {
        _userName.value = ""
        _collections.value = emptyList()
    }

    /**
     * Firebase Realtime Database keys cannot contain '.', '#', '$', '[', ']', or '/'.
     */
    private fun sanitizeFirebaseKey(rawName: String): String {
        return rawName.trim().replace(Regex("[.#$\\[\\]/]"), "_")
    }
}