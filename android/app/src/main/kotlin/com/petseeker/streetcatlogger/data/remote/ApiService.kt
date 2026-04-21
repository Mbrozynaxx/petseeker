package com.petseeker.streetcatlogger.data.remote

import com.petseeker.streetcatlogger.data.model.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @GET("api/cats")
    suspend fun getCats(@Query("page") page: Int = 1, @Query("limit") limit: Int = 20): CatsResponse

    @GET("api/cats/search")
    suspend fun searchCats(@Query("q") query: String): List<Cat>

    @GET("api/cats/{id}")
    suspend fun getCat(@Path("id") id: String): Cat

    @POST("api/cats")
    suspend fun createCat(@Body request: CreateCatRequest): Cat

    @PUT("api/cats/{id}")
    suspend fun updateCat(@Path("id") id: String, @Body request: CreateCatRequest): Cat

    @DELETE("api/cats/{id}")
    suspend fun deleteCat(@Path("id") id: String): Response<Unit>

    @GET("api/cats/{catId}/encounters")
    suspend fun getEncountersByCat(@Path("catId") catId: String): List<Encounter>

    @GET("api/encounters/{id}")
    suspend fun getEncounter(@Path("id") id: String): Encounter

    @POST("api/encounters")
    suspend fun createEncounter(@Body request: CreateEncounterRequest): Encounter

    @PUT("api/encounters/{id}")
    suspend fun updateEncounter(@Path("id") id: String, @Body request: CreateEncounterRequest): Encounter

    @DELETE("api/encounters/{id}")
    suspend fun deleteEncounter(@Path("id") id: String): Response<Unit>

    @Multipart
    @POST("api/photos")
    suspend fun uploadPhoto(
        @Part photo: MultipartBody.Part,
        @Part("encounter_id") encounterId: okhttp3.RequestBody? = null,
        @Part("cat_id") catId: okhttp3.RequestBody? = null
    ): Photo

    @DELETE("api/photos/{id}")
    suspend fun deletePhoto(@Path("id") id: String): Response<Unit>
}
