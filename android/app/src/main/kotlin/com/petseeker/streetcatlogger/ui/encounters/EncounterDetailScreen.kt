package com.petseeker.streetcatlogger.ui.encounters

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.petseeker.streetcatlogger.data.remote.NetworkConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EncounterDetailScreen(
    encounterId: String,
    onNavigateBack: () -> Unit,
    viewModel: EncounterDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(encounterId) { viewModel.load(encounterId) }
    LaunchedEffect(uiState.deleted) { if (uiState.deleted) onNavigateBack() }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete encounter?") },
            text = { Text("This will permanently delete this encounter and all its photos.") },
            confirmButton = {
                TextButton(onClick = { showDeleteDialog = false; viewModel.delete() }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Encounter") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, "Delete", tint = MaterialTheme.colorScheme.error)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            uiState.encounter?.let { enc ->
                Text(enc.timestamp.take(19).replace("T", " "), style = MaterialTheme.typography.titleMedium)
                if (!enc.notes.isNullOrBlank()) {
                    Text(enc.notes, style = MaterialTheme.typography.bodyMedium)
                }
                if (enc.locationLat != null) {
                    Text("Location: %.5f, %.5f".format(enc.locationLat, enc.locationLng),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (enc.photos?.isNotEmpty() == true) {
                    Text("Photos", style = MaterialTheme.typography.titleSmall)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(enc.photos) { photo ->
                            AsyncImage(
                                model = "${NetworkConfig.BASE_URL}api/photos/${photo.id}",
                                contentDescription = "Encounter photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(120.dp)
                            )
                        }
                    }
                }
            } ?: if (uiState.isLoading) CircularProgressIndicator() else Unit

            uiState.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
    }
}
