package com.petseeker.streetcatlogger.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Photo(
    val id: String,
    @Json(name = "encounter_id") val encounterId: String?,
    @Json(name = "cat_id") val catId: String?,
    @Json(name = "file_path") val filePath: String,
    @Json(name = "thumbnail_path") val thumbnailPath: String,
    @Json(name = "created_at") val createdAt: String
)
