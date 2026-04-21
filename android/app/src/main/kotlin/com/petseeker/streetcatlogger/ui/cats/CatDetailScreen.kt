package com.petseeker.streetcatlogger.ui.cats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.petseeker.streetcatlogger.ui.encounters.EncounterCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatDetailScreen(
    catId: String,
    onNavigateBack: () -> Unit,
    onEditCat: (String) -> Unit,
    onAddEncounter: (String) -> Unit,
    onEncounterClick: (String) -> Unit,
    viewModel: CatDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(catId) { viewModel.load(catId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.catName ?: "Cat Profile") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onEditCat(catId) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onAddEncounter(catId) }) {
                Icon(Icons.Default.Add, contentDescription = "Log encounter")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CatAvatar(catId = catId, profilePhotoId = uiState.profilePhotoId, size = 120)
                }
            }
            item {
                Text(
                    "ID: $catId",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Text("Encounters", style = MaterialTheme.typography.titleMedium)
            }
            if (uiState.encounters.isEmpty() && !uiState.isLoading) {
                item {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("No encounters yet — tap + to log one",
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            items(uiState.encounters, key = { it.id }) { encounter ->
                EncounterCard(encounter = encounter, onClick = { onEncounterClick(encounter.id) })
            }
        }
    }
}
