package com.your.brgyapp.data.model

import java.util.Date

data class Report(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val type: ReportType = ReportType.OTHER,
    val status: ReportStatus = ReportStatus.PENDING,
    val reporterId: String = "",
    val reporterName: String = "",
    val reporterContact: String = "",
    val location: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null,
    val createdAt: Date = Date(),
    val updatedAt: Date = Date(),
    val assignedTo: String? = null,
    val assignedToName: String? = null,
    val response: String? = null,
    val imageUrls: List<String> = emptyList(),
    val isAnonymous: Boolean = false
)

enum class ReportType {
    CRIME,
    WASTE,
    MISSING_PERSON,
    INFRASTRUCTURE,
    NOISE,
    OTHER
}

enum class ReportStatus {
    PENDING,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}

