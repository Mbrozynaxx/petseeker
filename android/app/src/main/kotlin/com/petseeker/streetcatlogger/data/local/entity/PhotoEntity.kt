package com.petseeker.streetcatlogger.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "photos")
data class PhotoEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "encounter_id") val encounterId: String?,
    @ColumnInfo(name = "cat_id") val catId: String?,
    @ColumnInfo(name = "file_path") val filePath: String,
    @ColumnInfo(name = "thumbnail_path") val thumbnailPath: String,
    @ColumnInfo(name = "created_at") val createdAt: String
)
