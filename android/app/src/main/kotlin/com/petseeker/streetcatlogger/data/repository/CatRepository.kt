package com.petseeker.streetcatlogger.data.repository

import com.petseeker.streetcatlogger.data.local.dao.CatDao
import com.petseeker.streetcatlogger.data.local.entity.CatEntity
import com.petseeker.streetcatlogger.data.model.Cat
import com.petseeker.streetcatlogger.data.model.CreateCatRequest
import com.petseeker.streetcatlogger.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatRepository @Inject constructor(
    private val api: ApiService,
    private val dao: CatDao
) {
    fun getCats(): Flow<List<CatEntity>> = dao.getAllCats()

    fun searchCats(query: String): Flow<List<CatEntity>> = dao.searchCats(query)

    suspend fun refreshCats() {
        val response = api.getCats(limit = 100)
        dao.deleteAll()
        dao.insertCats(response.cats.map { it.toEntity() })
    }

    suspend fun getCat(id: String): Cat = api.getCat(id)

    suspend fun createCat(name: String?, profilePhotoId: String?): Cat {
        val cat = api.createCat(CreateCatRequest(name, profilePhotoId))
        dao.insertCat(cat.toEntity())
        return cat
    }

    suspend fun updateCat(id: String, name: String?, profilePhotoId: String?): Cat {
        val cat = api.updateCat(id, CreateCatRequest(name, profilePhotoId))
        dao.insertCat(cat.toEntity())
        return cat
    }

    suspend fun deleteCat(id: String) {
        api.deleteCat(id)
        dao.deleteCat(id)
    }

    private fun Cat.toEntity() = CatEntity(id, name, profilePhotoId, createdAt, updatedAt)
}
