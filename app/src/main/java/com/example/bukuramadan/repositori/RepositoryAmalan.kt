package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiAmalan
import com.example.bukuramadan.modeldata.AmalanRequest

class RepositoryAmalan(
    private val context: Context,
    private val api: ServiceApiAmalan) {
    suspend fun getAll(search: String?, jenis: String?) =
        panggilApi(context) { api.getAll(search, jenis) }

    suspend fun getById(id: Int) = panggilApi(context) { api.getById(id) }

    suspend fun create(req: AmalanRequest) = panggilApi(context) { api.create(req) }

    suspend fun update(id: Int, req: AmalanRequest) = panggilApi(context) { api.update(id, req) }

    suspend fun delete(id: Int) = panggilApi(context) { api.delete(id) }
}