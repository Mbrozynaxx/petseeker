package com.petseeker.streetcatlogger.data.local.dao

import androidx.room.*
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EncounterDao {
    @Query("SELECT * FROM encounters WHERE cat_id = :catId ORDER BY timestamp DESC")
    fun getEncountersByCat(catId: String): Flow<List<EncounterEntity>>

    @Query("SELECT * FROM encounters WHERE id = :id")
    suspend fun getEncounterById(id: String): EncounterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEncounter(encounter: EncounterEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEncounters(encounters: List<EncounterEntity>)

    @Update
    suspend fun updateEncounter(encounter: EncounterEntity)

    @Query("DELETE FROM encounters WHERE id = :id")
    suspend fun deleteEncounter(id: String)

    @Query("DELETE FROM encounters WHERE cat_id = :catId")
    suspend fun deleteEncountersByCat(catId: String)
}
