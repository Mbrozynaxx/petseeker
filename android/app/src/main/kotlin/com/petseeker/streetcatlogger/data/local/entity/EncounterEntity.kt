package com.petseeker.streetcatlogger.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "encounters",
    foreignKeys = [ForeignKey(
        entity = CatEntity::class,
        parentColumns = ["id"],
        childColumns = ["cat_id"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("cat_id")]
)
data class EncounterEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "cat_id") val catId: String,
    @ColumnInfo(name = "location_lat") val locationLat: Double?,
    @ColumnInfo(name = "location_lng") val locationLng: Double?,
    @ColumnInfo(name = "location_accuracy_meters") val locationAccuracyMeters: Double?,
    val timestamp: String,
    val notes: String?,
    @ColumnInfo(name = "created_at") val createdAt: String
)
