package com.petseeker.streetcatlogger.ui.encounters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity
import com.petseeker.streetcatlogger.data.model.CreateEncounterRequest
import com.petseeker.streetcatlogger.data.repository.EncounterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EncounterListUiState(
    val encounters: List<EncounterEntity> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class EncounterViewModel @Inject constructor(
    private val repository: EncounterRepository
) : ViewModel() {

    private val _catId = MutableStateFlow<String?>(null)
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<EncounterListUiState> = _catId
        .filterNotNull()
        .flatMapLatest { id -> repository.getEncountersByCat(id) }
        .combine(_isLoading) { encounters, loading ->
            EncounterListUiState(encounters, loading, _error.value)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), EncounterListUiState())

    fun setCatId(catId: String) {
        _catId.value = catId
        viewModelScope.launch {
            _isLoading.value = true
            runCatching { repository.refreshEncountersByCat(catId) }
                .onFailure { _error.value = it.message }
            _isLoading.value = false
        }
    }

    fun deleteEncounter(id: String) {
        viewModelScope.launch {
            runCatching { repository.deleteEncounter(id) }
                .onFailure { _error.value = it.message }
        }
    }
}
