package com.petseeker.streetcatlogger.data.local.dao

import androidx.room.*
import com.petseeker.streetcatlogger.data.local.entity.CatEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatDao {
    @Query("SELECT * FROM cats ORDER BY updated_at DESC")
    fun getAllCats(): Flow<List<CatEntity>>

    @Query("SELECT * FROM cats WHERE id = :id")
    suspend fun getCatById(id: String): CatEntity?

    @Query("SELECT * FROM cats WHERE name LIKE '%' || :query || '%'")
    fun searchCats(query: String): Flow<List<CatEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCat(cat: CatEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCats(cats: List<CatEntity>)

    @Update
    suspend fun updateCat(cat: CatEntity)

    @Query("DELETE FROM cats WHERE id = :id")
    suspend fun deleteCat(id: String)

    @Query("DELETE FROM cats")
    suspend fun deleteAll()
}
