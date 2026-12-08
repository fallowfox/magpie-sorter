package com.example.magpiesorter.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.compose.foundation.layout.Spacer
import com.example.magpiesorter.model.Collection
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

// displays individual item
@Composable
fun CollectionCard(
    collection: Collection,
    onCollectionClick: (Collection) -> Unit = {},
    onAddItemClick: (Collection) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onCollectionClick(collection) },
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
                        ) {
                Text(
                    text = collection.name,
                    style = MaterialTheme.typography.headlineSmall
                )
                IconButton(onClick = { onAddItemClick(collection) }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Item"
                    )
                    }
                }

            if (collection.items.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Items (${collection.items.size}):",
                    style = MaterialTheme.typography.titleSmall
                )
                collection.items.forEach { item ->
                    Text(
                        text = "• ${item.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                    )
                }
            } else {
                Text(
                    text = "No items yet (click to add item)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

// creates list of collections
@Composable
fun CollectionsList(
    collectionList: List<Collection>,
    onCollectionClick: (Collection) -> Unit = {},
    onAddItemClick: (Collection) -> Unit = {},
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(collectionList) { collection ->
            CollectionCard(
                collection = collection,
                onCollectionClick = onCollectionClick,
                onAddItemClick = onAddItemClick,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
//displays collection list
@Composable
fun displayList(
    collectionList: List<Collection>,
    onCollectionClick: (Collection) -> Unit = {},
    onAddItemClick: (Collection) -> Unit = {}
) {
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection),
            ),
    ) {
        CollectionsList(
            collectionList = collectionList,
            onCollectionClick = onCollectionClick,
            onAddItemClick = onAddItemClick
        )
    }
}
//random collection just for my preview/testing
@Preview
@Composable
fun CollectionCardPreview() {
    displayList(collectionList = testCollections)
}

val testCollections = listOf(
    Collection(name = "Coins", id = 1),
    Collection(name = "Medals", id = 2),
    Collection(name = "Stamps", id = 3)
)

@Composable
fun Collections(
    collectionList: List<Collection> = testCollections,
    onCollectionClick: (Collection) -> Unit = {},
    onAddItemClick: (Collection) -> Unit = {},
    modifier: Modifier = Modifier
) {
    displayList(
        collectionList = collectionList,
        onCollectionClick = onCollectionClick,
        onAddItemClick = onAddItemClick
    )
}