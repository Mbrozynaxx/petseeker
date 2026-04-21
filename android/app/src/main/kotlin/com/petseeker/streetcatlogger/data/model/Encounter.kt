package com.petseeker.streetcatlogger.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Encounter(
    val id: String,
    @Json(name = "cat_id") val catId: String,
    @Json(name = "location_lat") val locationLat: Double?,
    @Json(name = "location_lng") val locationLng: Double?,
    @Json(name = "location_accuracy_meters") val locationAccuracyMeters: Double?,
    val timestamp: String,
    val notes: String?,
    @Json(name = "created_at") val createdAt: String,
    val photos: List<Photo>? = null
)

@JsonClass(generateAdapter = true)
data class CreateEncounterRequest(
    @Json(name = "cat_id") val catId: String,
    @Json(name = "location_lat") val locationLat: Double? = null,
    @Json(name = "location_lng") val locationLng: Double? = null,
    @Json(name = "location_accuracy_meters") val locationAccuracyMeters: Double? = null,
    val timestamp: String? = null,
    val notes: String? = null
)
