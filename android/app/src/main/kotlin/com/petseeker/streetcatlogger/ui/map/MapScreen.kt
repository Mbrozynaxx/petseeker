package com.petseeker.streetcatlogger.ui.map

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    catId: String,
    onNavigateBack: () -> Unit,
    onEncounterClick: (String) -> Unit,
    viewModel: MapViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(catId) { viewModel.loadEncounters(catId) }

    val encountersWithLocation = uiState.encounters.filter {
        it.locationLat != null && it.locationLng != null
    }

    val cameraPositionState = rememberCameraPositionState {
        encountersWithLocation.firstOrNull()?.let { enc ->
            position = CameraPosition.fromLatLngZoom(
                LatLng(enc.locationLat!!, enc.locationLng!!), 14f
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Encounter Map") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        GoogleMap(
            modifier = Modifier.fillMaxSize().padding(padding),
            cameraPositionState = cameraPositionState
        ) {
            encountersWithLocation.forEach { enc ->
                Marker(
                    state = MarkerState(position = LatLng(enc.locationLat!!, enc.locationLng!!)),
                    title = enc.timestamp.take(10),
                    snippet = enc.notes?.take(50),
                    onClick = {
                        onEncounterClick(enc.id)
                        false
                    }
                )
            }
        }
    }
}
