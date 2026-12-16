package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiTilawah
import com.example.bukuramadan.modeldata.TilawahRequest

class RepositoryTilawah(
    private val context: Context,
    private val api: ServiceApiTilawah) {
    suspend fun getAll(search: String?) = panggilApi(context) { api.getAll(search) }

    suspend fun getById(id: Int) = panggilApi(context) { api.getById(id) }

    suspend fun create(req: TilawahRequest) = panggilApi(context) { api.create(req) }

    suspend fun update(id: Int, req: TilawahRequest) = panggilApi(context) { api.update(id, req) }

    suspend fun delete(id: Int) = panggilApi(context) { api.delete(id) }
}