package com.petseeker.streetcatlogger.ui.cats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petseeker.streetcatlogger.data.local.entity.CatEntity
import com.petseeker.streetcatlogger.data.repository.CatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CatListUiState(
    val cats: List<CatEntity> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = ""
)

@HiltViewModel
class CatViewModel @Inject constructor(
    private val repository: CatRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CatListUiState> = combine(
        _searchQuery.debounce(300).flatMapLatest { q ->
            if (q.isBlank()) repository.getCats() else repository.searchCats(q)
        },
        _isLoading,
        _error
    ) { cats, loading, error ->
        CatListUiState(cats, loading, error, _searchQuery.value)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CatListUiState())

    fun onSearchQueryChange(q: String) { _searchQuery.value = q }

    fun refresh() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            runCatching { repository.refreshCats() }
                .onFailure { _error.value = it.message }
            _isLoading.value = false
        }
    }

    fun deleteCat(id: String) {
        viewModelScope.launch {
            runCatching { repository.deleteCat(id) }
                .onFailure { _error.value = it.message }
        }
    }
}
