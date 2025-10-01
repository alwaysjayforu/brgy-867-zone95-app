package com.your.brgyapp.data.repository

import com.your.brgyapp.data.model.Report
import kotlinx.coroutines.flow.Flow

interface ReportRepository {
    suspend fun getReports(): Flow<List<Report>>
    suspend fun getReportById(id: String): Flow<Report?>
    suspend fun getReportsByUser(userId: String): Flow<List<Report>>
    suspend fun createReport(report: Report): Result<Report>
    suspend fun updateReport(report: Report): Result<Report>
    suspend fun deleteReport(id: String): Result<Unit>
    suspend fun updateReportStatus(id: String, status: com.your.brgyapp.data.model.ReportStatus): Result<Unit>
}

