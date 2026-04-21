package com.petseeker.streetcatlogger.data.local.dao

import androidx.room.*
import com.petseeker.streetcatlogger.data.local.entity.PhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoDao {
    @Query("SELECT * FROM photos WHERE encounter_id = :encounterId ORDER BY created_at ASC")
    fun getPhotosByEncounter(encounterId: String): Flow<List<PhotoEntity>>

    @Query("SELECT * FROM photos WHERE cat_id = :catId AND encounter_id IS NULL LIMIT 1")
    suspend fun getProfilePhoto(catId: String): PhotoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: PhotoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhotos(photos: List<PhotoEntity>)

    @Query("DELETE FROM photos WHERE id = :id")
    suspend fun deletePhoto(id: String)
}
