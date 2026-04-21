package com.petseeker.streetcatlogger.ui.encounters

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.model.CreateEncounterRequest
import com.petseeker.streetcatlogger.data.repository.EncounterRepository
import com.petseeker.streetcatlogger.data.services.PhotoUploadService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class EncounterFormUiState(
    val catId: String = "",
    val notes: String = "",
    val timestamp: String = Instant.now().let { DateTimeFormatter.ISO_INSTANT.format(it) },
    val locationLat: Double? = null,
    val locationLng: Double? = null,
    val locationAccuracy: Double? = null,
    val isCapturingLocation: Boolean = false,
    val pendingPhotoUris: List<Uri> = emptyList(),
    val isSaving: Boolean = false,
    val saved: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class EncounterFormViewModel @Inject constructor(
    private val repository: EncounterRepository,
    private val photoUploadService: PhotoUploadService,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(EncounterFormUiState())
    val uiState = _uiState.asStateFlow()

    fun setCatId(catId: String) { _uiState.update { it.copy(catId = catId) } }
    fun onNotesChange(notes: String) { _uiState.update { it.copy(notes = notes) } }
    fun onTimestampChange(ts: String) { _uiState.update { it.copy(timestamp = ts) } }

    fun onLocationCaptured(lat: Double, lng: Double, accuracy: Double) {
        _uiState.update { it.copy(locationLat = lat, locationLng = lng, locationAccuracy = accuracy, isCapturingLocation = false) }
    }

    fun onLocationCaptureFailed() {
        _uiState.update { it.copy(isCapturingLocation = false) }
    }

    fun startCapturingLocation() {
        _uiState.update { it.copy(isCapturingLocation = true) }
    }

    fun addPhotoUris(uris: List<Uri>) {
        _uiState.update { it.copy(pendingPhotoUris = it.pendingPhotoUris + uris) }
    }

    fun removePhotoUri(uri: Uri) {
        _uiState.update { it.copy(pendingPhotoUris = it.pendingPhotoUris - uri) }
    }

    fun save() {
        val state = _uiState.value
        if (state.catId.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            runCatching {
                val encounter = repository.createEncounter(
                    CreateEncounterRequest(
                        catId = state.catId,
                        locationLat = state.locationLat,
                        locationLng = state.locationLng,
                        locationAccuracyMeters = state.locationAccuracy,
                        timestamp = state.timestamp,
                        notes = state.notes.trim().ifBlank { null }
                    )
                )
                // Upload photos after encounter created
                state.pendingPhotoUris.forEach { uri ->
                    photoUploadService.uploadFromUri(context, uri, encounterId = encounter.id)
                }
            }.onSuccess {
                _uiState.update { it.copy(isSaving = false, saved = true) }
            }.onFailure { e ->
                _uiState.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }
}
