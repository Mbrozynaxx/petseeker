package com.petseeker.streetcatlogger.ui.photos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.model.Photo
import com.petseeker.streetcatlogger.data.remote.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PhotoUiState(
    val photos: List<Photo> = emptyList(),
    val isLoading: Boolean = false,
    val deleted: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class PhotoViewModel @Inject constructor(
    private val api: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(PhotoUiState())
    val uiState = _uiState.asStateFlow()

    fun loadPhotos(encounterId: String) {
        loadPhotosFromEncounter(encounterId)
    }

    fun loadPhotosFromEncounter(encounterId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching { api.getEncounter(encounterId) }
                .onSuccess { enc ->
                    _uiState.update { it.copy(photos = enc.photos ?: emptyList(), isLoading = false) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(error = e.message, isLoading = false) }
                }
        }
    }

    fun deletePhoto(photoId: String) {
        viewModelScope.launch {
            runCatching { api.deletePhoto(photoId) }
                .onSuccess { _uiState.update { it.copy(deleted = true) } }
                .onFailure { e -> _uiState.update { it.copy(error = e.message) } }
        }
    }
}
