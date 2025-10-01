package com.your.brgyapp.data.model

data class Official(
    val id: String = "",
    val name: String = "",
    val position: String = "",
    val department: String = "",
    val contactNumber: String = "",
    val email: String = "",
    val officeHours: String = "",
    val officeLocation: String = "",
    val profileImageUrl: String? = null,
    val isActive: Boolean = true
)

data class Service(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val requirements: List<String> = emptyList(),
    val process: List<String> = emptyList(),
    val fees: String = "",
    val processingTime: String = "",
    val responsibleOfficial: String = "",
    val officeLocation: String = "",
    val isAvailable: Boolean = true
)

