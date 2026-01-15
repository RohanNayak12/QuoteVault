package com.quote.vault.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.quote.vault.model.Collection
import com.quote.vault.viewmodel.CollectionsViewModel

@Composable
fun CollectionsScreen(
    onNavigateBack: () -> Unit = {},
    onNavigateToCollectionDetail: (Long) -> Unit,
    viewModel: CollectionsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var newCollectionName by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("My Collections", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Input for new collection
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = newCollectionName,
                onValueChange = { newCollectionName = it },
                label = { Text("New Collection Name") },
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    if (newCollectionName.isNotBlank()) {
                        viewModel.createCollection(newCollectionName)
                        newCollectionName = ""
                    }
                },
                enabled = newCollectionName.isNotBlank()
            ) {
                Text("Create")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (state.error != null) {
            Text(
                text = state.error!!,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else if (state.collections.isEmpty()) {
            Text("No collections yet.", modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.collections, key = { it.id ?: 0L }) { collection ->
                    collection.id?.let { collectionId ->
                        CollectionCard(
                            collection = collection,
                            onClick = { onNavigateToCollectionDetail(collectionId) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CollectionCard(collection: Collection, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Text(text = collection.name, modifier = Modifier.padding(16.dp))
    }
}
