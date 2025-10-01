package com.your.brgyapp.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.your.brgyapp.data.model.Announcement
import com.your.brgyapp.data.repository.AnnouncementRepository
import com.your.brgyapp.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val emergencyAnnouncements: List<Announcement> = emptyList(),
    val recentAnnouncements: List<Announcement> = emptyList(),
    val totalReports: Int = 0,
    val pendingReports: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val announcementRepository: AnnouncementRepository,
    private val reportRepository: ReportRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Load emergency announcements
                announcementRepository.getEmergencyAnnouncements()
                    .catch { e -> _uiState.value = _uiState.value.copy(error = e.message) }
                    .collect { announcements ->
                        _uiState.value = _uiState.value.copy(emergencyAnnouncements = announcements)
                    }

                // Load recent announcements
                announcementRepository.getAnnouncements()
                    .catch { e -> _uiState.value = _uiState.value.copy(error = e.message) }
                    .collect { announcements ->
                        _uiState.value = _uiState.value.copy(recentAnnouncements = announcements.take(5))
                    }

                // Load reports statistics
                reportRepository.getReports()
                    .catch { e -> _uiState.value = _uiState.value.copy(error = e.message) }
                    .collect { reports ->
                        val totalReports = reports.size
                        val pendingReports = reports.count { it.status.name == "PENDING" }
                        _uiState.value = _uiState.value.copy(
                            totalReports = totalReports,
                            pendingReports = pendingReports
                        )
                    }

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
            
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun refreshData() {
        loadData()
    }
}

