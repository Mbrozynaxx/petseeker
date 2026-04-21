package com.petseeker.streetcatlogger.ui.cats

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.repository.CatRepository
import com.petseeker.streetcatlogger.data.services.PhotoUploadService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CatFormUiState(
    val name: String = "",
    val nameError: String? = null,
    val profilePhotoId: String? = null,
    val pendingPhotoUri: Uri? = null,
    val isSaving: Boolean = false,
    val saved: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class CatFormViewModel @Inject constructor(
    private val repository: CatRepository,
    private val photoUploadService: PhotoUploadService,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatFormUiState())
    val uiState = _uiState.asStateFlow()
    private var editingCatId: String? = null

    fun loadCat(id: String) {
        editingCatId = id
        viewModelScope.launch {
            runCatching { repository.getCat(id) }.onSuccess { cat ->
                _uiState.update { it.copy(name = cat.name ?: "", profilePhotoId = cat.profilePhotoId) }
            }.onFailure {
                _uiState.update { s -> s.copy(error = it.message) }
            }
        }
    }

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, nameError = if (name.length > 100) "Max 100 chars" else null) }
    }

    fun onPhotoSelected(uri: Uri) {
        _uiState.update { it.copy(pendingPhotoUri = uri) }
    }

    fun save() {
        val state = _uiState.value
        if (state.nameError != null) return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            runCatching {
                var photoId = state.profilePhotoId
                state.pendingPhotoUri?.let { uri ->
                    val photo = photoUploadService.uploadFromUri(context, uri, catId = editingCatId)
                    photoId = photo.id
                }
                val name = state.name.trim().ifBlank { null }
                if (editingCatId == null) repository.createCat(name, photoId)
                else repository.updateCat(editingCatId!!, name, photoId)
            }.onSuccess {
                _uiState.update { it.copy(isSaving = false, saved = true) }
            }.onFailure { e ->
                _uiState.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }
}
