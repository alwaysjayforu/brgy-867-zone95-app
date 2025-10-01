package com.your.brgyapp.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.your.brgyapp.data.model.User
import com.your.brgyapp.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val user: User = User(),
    val totalReports: Int = 0,
    val pendingReports: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val reportRepository: ReportRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            // For now, create a mock user
            val mockUser = User(
                id = "1",
                email = "user@example.com",
                name = "John Doe",
                contactNumber = "+63 912 345 6789",
                address = "123 Main St, Brgy. Forevermore",
                userType = UserType.RESIDENT,
                isVerified = true
            )
            
            _uiState.value = _uiState.value.copy(user = mockUser)

            // Load reports statistics
            reportRepository.getReports()
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        error = e.message,
                        isLoading = false
                    )
                }
                .collect { reports ->
                    val totalReports = reports.size
                    val pendingReports = reports.count { it.status.name == "PENDING" }
                    _uiState.value = _uiState.value.copy(
                        totalReports = totalReports,
                        pendingReports = pendingReports,
                        isLoading = false,
                        error = null
                    )
                }
        }
    }

    fun logout() {
        // TODO: Implement logout logic
        viewModelScope.launch {
            // Clear user data and navigate to login
        }
    }

    fun refreshData() {
        loadData()
    }
}

