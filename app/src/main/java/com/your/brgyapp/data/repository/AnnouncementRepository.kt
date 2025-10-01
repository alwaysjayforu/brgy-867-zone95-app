package com.your.brgyapp.data.repository

import com.your.brgyapp.data.model.Announcement
import kotlinx.coroutines.flow.Flow

interface AnnouncementRepository {
    suspend fun getAnnouncements(): Flow<List<Announcement>>
    suspend fun getAnnouncementById(id: String): Flow<Announcement?>
    suspend fun createAnnouncement(announcement: Announcement): Result<Announcement>
    suspend fun updateAnnouncement(announcement: Announcement): Result<Announcement>
    suspend fun deleteAnnouncement(id: String): Result<Unit>
    suspend fun getEmergencyAnnouncements(): Flow<List<Announcement>>
}

