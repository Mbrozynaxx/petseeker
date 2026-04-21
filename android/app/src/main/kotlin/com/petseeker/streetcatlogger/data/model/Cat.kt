package com.petseeker.streetcatlogger.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Cat(
    val id: String,
    val name: String?,
    @Json(name = "profile_photo_id") val profilePhotoId: String?,
    @Json(name = "created_at") val createdAt: String,
    @Json(name = "updated_at") val updatedAt: String
)

@JsonClass(generateAdapter = true)
data class CreateCatRequest(
    val name: String? = null,
    @Json(name = "profile_photo_id") val profilePhotoId: String? = null
)

@JsonClass(generateAdapter = true)
data class CatsResponse(
    val cats: List<Cat>,
    val total: Int,
    val page: Int,
    val limit: Int
)
