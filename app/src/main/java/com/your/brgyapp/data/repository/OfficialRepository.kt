package com.your.brgyapp.data.repository

import com.your.brgyapp.data.model.Official
import com.your.brgyapp.data.model.Service
import kotlinx.coroutines.flow.Flow

interface OfficialRepository {
    suspend fun getOfficials(): Flow<List<Official>>
    suspend fun getOfficialById(id: String): Flow<Official?>
    suspend fun getServices(): Flow<List<Service>>
    suspend fun getServiceById(id: String): Flow<Service?>
    suspend fun createOfficial(official: Official): Result<Official>
    suspend fun updateOfficial(official: Official): Result<Official>
    suspend fun deleteOfficial(id: String): Result<Unit>
    suspend fun createService(service: Service): Result<Service>
    suspend fun updateService(service: Service): Result<Service>
    suspend fun deleteService(id: String): Result<Unit>
}

