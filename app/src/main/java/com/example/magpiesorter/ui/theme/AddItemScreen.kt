package com.example.magpiesorter.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.magpiesorter.model.Collection
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.magpiesorter.model.Item

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    collections: List<Collection>,
    onAddItem: (collectionId: Int, item: Item) -> Unit,
    initialCollectionId: Int? = null,
    modifier: Modifier = Modifier
) {
    var selectedCollectionId by remember(collections, initialCollectionId) {
        mutableStateOf(
            initialCollectionId ?: collections.firstOrNull()?.id ?: -1
            )
        }
    var expanded by remember { mutableStateOf(false) }
    var itemName by rememberSaveable{ mutableStateOf("") }
    var condition by rememberSaveable { mutableStateOf("") }
    var dateAdded by rememberSaveable { mutableStateOf("") }
    var locationBought by rememberSaveable { mutableStateOf("") }
    var price by rememberSaveable { mutableStateOf("") }


    val selectedCollection = collections.find { it.id == selectedCollectionId }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Add Item to Collection",
            style = MaterialTheme.typography.headlineMedium
        )

        if (collections.isEmpty()) {
            Text(
                text = "No collections available. Create a collection first!",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error
            )
        } else {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedCollection?.name ?: "Select Collection",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Collection") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    collections.forEach { collection ->
                        DropdownMenuItem(
                            text = { Text(collection.name) },
                            onClick = {
                                selectedCollectionId = collection.id
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = itemName,
                onValueChange = { itemName = it },
                label = { Text("Item Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = condition,
                onValueChange = { condition = it },
                label = { Text("Condition") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = locationBought,
                onValueChange = { locationBought = it },
                label = { Text("Location bought") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = dateAdded,
                onValueChange = { dateAdded = it },
                label = { Text("Date collected") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (selectedCollectionId != -1 && itemName.isNotBlank()) {
                        val newItem = Item(
                            name = itemName.trim(),
                            condition = condition.trim(),
                            dateAdded = dateAdded.trim(),
                            locationBought = locationBought.trim(),
                            price = price.trim()
                        )
                        onAddItem(selectedCollectionId, newItem)
                        itemName = ""
                        condition = ""
                        dateAdded = ""
                        locationBought = ""
                        price = ""
                    }
                },
                enabled = selectedCollectionId != -1 && itemName.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Item")
            }

            selectedCollection?.let { col ->
                Text(
                    text = "Items in ${col.name} (${col.items.size}):",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(top = 8.dp)
                )

                if (col.items.isEmpty()) {
                    Text(
                        text = "No items in this collection yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.Start)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(col.items) { item ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text(
                                    text = item.name,
                                    modifier = Modifier.padding(12.dp),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

