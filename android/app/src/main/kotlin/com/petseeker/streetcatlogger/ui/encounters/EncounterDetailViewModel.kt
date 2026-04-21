package com.petseeker.streetcatlogger.ui.encounters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.model.Encounter
import com.petseeker.streetcatlogger.data.repository.EncounterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EncounterDetailUiState(
    val encounter: Encounter? = null,
    val isLoading: Boolean = false,
    val deleted: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class EncounterDetailViewModel @Inject constructor(
    private val repository: EncounterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EncounterDetailUiState())
    val uiState = _uiState.asStateFlow()
    private var currentId: String? = null

    fun load(id: String) {
        currentId = id
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching { repository.getEncounter(id) }
                .onSuccess { enc -> _uiState.update { it.copy(encounter = enc, isLoading = false) } }
                .onFailure { e -> _uiState.update { it.copy(error = e.message, isLoading = false) } }
        }
    }

    fun delete() {
        viewModelScope.launch {
            currentId?.let { id ->
                runCatching { repository.deleteEncounter(id) }
                    .onSuccess { _uiState.update { it.copy(deleted = true) } }
                    .onFailure { e -> _uiState.update { it.copy(error = e.message) } }
            }
        }
    }
}
