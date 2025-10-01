package com.your.brgyapp.data.repository.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.your.brgyapp.data.model.Announcement
import com.your.brgyapp.data.model.AnnouncementType
import com.your.brgyapp.data.repository.AnnouncementRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAnnouncementRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : AnnouncementRepository {

    private val announcementsCollection = firestore.collection("announcements")

    override suspend fun getAnnouncements(): Flow<List<Announcement>> = callbackFlow {
        val listener = announcementsCollection
            .whereEqualTo("isActive", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val announcements = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Announcement::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(announcements)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getAnnouncementById(id: String): Flow<Announcement?> = callbackFlow {
        val listener = announcementsCollection.document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val announcement = snapshot?.toObject(Announcement::class.java)?.copy(id = snapshot.id)
                trySend(announcement)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun createAnnouncement(announcement: Announcement): Result<Announcement> {
        return try {
            val docRef = announcementsCollection.add(announcement).await()
            val createdAnnouncement = announcement.copy(id = docRef.id)
            Result.success(createdAnnouncement)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateAnnouncement(announcement: Announcement): Result<Announcement> {
        return try {
            announcementsCollection.document(announcement.id).set(announcement).await()
            Result.success(announcement)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteAnnouncement(id: String): Result<Unit> {
        return try {
            announcementsCollection.document(id).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getEmergencyAnnouncements(): Flow<List<Announcement>> = callbackFlow {
        val listener = announcementsCollection
            .whereEqualTo("type", AnnouncementType.EMERGENCY.name)
            .whereEqualTo("isActive", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val announcements = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Announcement::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(announcements)
            }
        
        awaitClose { listener.remove() }
    }
}

