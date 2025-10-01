package com.your.brgyapp.data.repository.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.your.brgyapp.data.model.Report
import com.your.brgyapp.data.model.ReportStatus
import com.your.brgyapp.data.repository.ReportRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseReportRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : ReportRepository {

    private val reportsCollection = firestore.collection("reports")

    override suspend fun getReports(): Flow<List<Report>> = callbackFlow {
        val listener = reportsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val reports = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Report::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(reports)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getReportById(id: String): Flow<Report?> = callbackFlow {
        val listener = reportsCollection.document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val report = snapshot?.toObject(Report::class.java)?.copy(id = snapshot.id)
                trySend(report)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getReportsByUser(userId: String): Flow<List<Report>> = callbackFlow {
        val listener = reportsCollection
            .whereEqualTo("reporterId", userId)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val reports = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Report::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(reports)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun createReport(report: Report): Result<Report> {
        return try {
            val docRef = reportsCollection.add(report).await()
            val createdReport = report.copy(id = docRef.id)
            Result.success(createdReport)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateReport(report: Report): Result<Report> {
        return try {
            reportsCollection.document(report.id).set(report).await()
            Result.success(report)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteReport(id: String): Result<Unit> {
        return try {
            reportsCollection.document(id).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateReportStatus(id: String, status: ReportStatus): Result<Unit> {
        return try {
            reportsCollection.document(id).update("status", status.name).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

