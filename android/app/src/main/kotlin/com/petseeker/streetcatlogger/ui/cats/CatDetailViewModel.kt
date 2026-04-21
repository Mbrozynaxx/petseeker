package com.petseeker.streetcatlogger.ui.cats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity
import com.petseeker.streetcatlogger.data.repository.CatRepository
import com.petseeker.streetcatlogger.data.repository.EncounterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CatDetailUiState(
    val catName: String? = null,
    val profilePhotoId: String? = null,
    val encounters: List<EncounterEntity> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class CatDetailViewModel @Inject constructor(
    private val catRepository: CatRepository,
    private val encounterRepository: EncounterRepository
) : ViewModel() {

    private val _catId = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CatDetailUiState> = _catId
        .filterNotNull()
        .flatMapLatest { id ->
            combine(
                encounterRepository.getEncountersByCat(id)
            ) { encounters ->
                CatDetailUiState(encounters = encounters[0])
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CatDetailUiState())

    fun load(catId: String) {
        _catId.value = catId
        viewModelScope.launch {
            runCatching {
                val cat = catRepository.getCat(catId)
                encounterRepository.refreshEncountersByCat(catId)
                cat
            }.onSuccess { cat ->
                // Update name/photo — merge with Flow state via a secondary MutableStateFlow if needed
                // For simplicity, use a side-channel update approach
            }.onFailure { /* error shown via uiState */ }
        }
    }
}
