package com.your.brgyapp.data.repository.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.your.brgyapp.data.model.Official
import com.your.brgyapp.data.model.Service
import com.your.brgyapp.data.repository.OfficialRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseOfficialRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : OfficialRepository {

    private val officialsCollection = firestore.collection("officials")
    private val servicesCollection = firestore.collection("services")

    override suspend fun getOfficials(): Flow<List<Official>> = callbackFlow {
        val listener = officialsCollection
            .whereEqualTo("isActive", true)
            .orderBy("name", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val officials = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Official::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(officials)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getOfficialById(id: String): Flow<Official?> = callbackFlow {
        val listener = officialsCollection.document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val official = snapshot?.toObject(Official::class.java)?.copy(id = snapshot.id)
                trySend(official)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getServices(): Flow<List<Service>> = callbackFlow {
        val listener = servicesCollection
            .whereEqualTo("isAvailable", true)
            .orderBy("name", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val services = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Service::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                
                trySend(services)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun getServiceById(id: String): Flow<Service?> = callbackFlow {
        val listener = servicesCollection.document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val service = snapshot?.toObject(Service::class.java)?.copy(id = snapshot.id)
                trySend(service)
            }
        
        awaitClose { listener.remove() }
    }

    override suspend fun createOfficial(official: Official): Result<Official> {
        return try {
            val docRef = officialsCollection.add(official).await()
            val createdOfficial = official.copy(id = docRef.id)
            Result.success(createdOfficial)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateOfficial(official: Official): Result<Official> {
        return try {
            officialsCollection.document(official.id).set(official).await()
            Result.success(official)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteOfficial(id: String): Result<Unit> {
        return try {
            officialsCollection.document(id).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createService(service: Service): Result<Service> {
        return try {
            val docRef = servicesCollection.add(service).await()
            val createdService = service.copy(id = docRef.id)
            Result.success(createdService)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateService(service: Service): Result<Service> {
        return try {
            servicesCollection.document(service.id).set(service).await()
            Result.success(service)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteService(id: String): Result<Unit> {
        return try {
            servicesCollection.document(id).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

