package com.petseeker.streetcatlogger.data.repository

import com.petseeker.streetcatlogger.data.local.dao.EncounterDao
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity
import com.petseeker.streetcatlogger.data.model.CreateEncounterRequest
import com.petseeker.streetcatlogger.data.model.Encounter
import com.petseeker.streetcatlogger.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EncounterRepository @Inject constructor(
    private val api: ApiService,
    private val dao: EncounterDao
) {
    fun getEncountersByCat(catId: String): Flow<List<EncounterEntity>> =
        dao.getEncountersByCat(catId)

    suspend fun refreshEncountersByCat(catId: String) {
        val encounters = api.getEncountersByCat(catId)
        dao.deleteEncountersByCat(catId)
        dao.insertEncounters(encounters.map { it.toEntity() })
    }

    suspend fun getEncounter(id: String): Encounter = api.getEncounter(id)

    suspend fun createEncounter(request: CreateEncounterRequest): Encounter {
        val encounter = api.createEncounter(request)
        dao.insertEncounter(encounter.toEntity())
        return encounter
    }

    suspend fun updateEncounter(id: String, request: CreateEncounterRequest): Encounter {
        val encounter = api.updateEncounter(id, request)
        dao.insertEncounter(encounter.toEntity())
        return encounter
    }

    suspend fun deleteEncounter(id: String) {
        api.deleteEncounter(id)
        dao.deleteEncounter(id)
    }

    private fun Encounter.toEntity() = EncounterEntity(
        id, catId, locationLat, locationLng, locationAccuracyMeters,
        timestamp, notes, createdAt
    )
}
