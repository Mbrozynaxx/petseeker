package com.petseeker.streetcatlogger.data.services

import android.content.Context
import android.net.Uri
import com.petseeker.streetcatlogger.data.model.Photo
import com.petseeker.streetcatlogger.data.remote.ApiService
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PhotoUploadService @Inject constructor(
    private val api: ApiService
) {
    suspend fun uploadFromUri(
        context: Context,
        uri: Uri,
        encounterId: String? = null,
        catId: String? = null
    ): Photo {
        val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: error("Could not read photo from URI: $uri")
        val mimeType = context.contentResolver.getType(uri) ?: "image/jpeg"
        val photoPart = MultipartBody.Part.createFormData(
            name = "photo",
            filename = "photo.jpg",
            body = bytes.toRequestBody(mimeType.toMediaTypeOrNull())
        )
        val encounterIdBody = encounterId?.toRequestBody("text/plain".toMediaTypeOrNull())
        val catIdBody = catId?.toRequestBody("text/plain".toMediaTypeOrNull())
        return api.uploadPhoto(photoPart, encounterIdBody, catIdBody)
    }
}
