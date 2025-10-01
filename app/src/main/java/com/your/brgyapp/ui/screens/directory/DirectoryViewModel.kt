package com.your.brgyapp.ui.screens.directory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.your.brgyapp.data.model.Official
import com.your.brgyapp.data.model.Service
import com.your.brgyapp.data.repository.OfficialRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DirectoryUiState(
    val officials: List<Official> = emptyList(),
    val services: List<Service> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class DirectoryViewModel @Inject constructor(
    private val officialRepository: OfficialRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DirectoryUiState())
    val uiState: StateFlow<DirectoryUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            // Load officials
            officialRepository.getOfficials()
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        error = e.message,
                        isLoading = false
                    )
                }
                .collect { officials ->
                    _uiState.value = _uiState.value.copy(officials = officials)
                }

            // Load services
            officialRepository.getServices()
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        error = e.message,
                        isLoading = false
                    )
                }
                .collect { services ->
                    _uiState.value = _uiState.value.copy(
                        services = services,
                        isLoading = false,
                        error = null
                    )
                }
        }
    }

    fun refreshData() {
        loadData()
    }
}

