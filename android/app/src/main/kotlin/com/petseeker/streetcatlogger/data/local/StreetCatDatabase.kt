package com.petseeker.streetcatlogger.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.petseeker.streetcatlogger.data.local.dao.CatDao
import com.petseeker.streetcatlogger.data.local.dao.EncounterDao
import com.petseeker.streetcatlogger.data.local.dao.PhotoDao
import com.petseeker.streetcatlogger.data.local.entity.CatEntity
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity
import com.petseeker.streetcatlogger.data.local.entity.PhotoEntity

@Database(
    entities = [CatEntity::class, EncounterEntity::class, PhotoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class StreetCatDatabase : RoomDatabase() {
    abstract fun catDao(): CatDao
    abstract fun encounterDao(): EncounterDao
    abstract fun photoDao(): PhotoDao
}
