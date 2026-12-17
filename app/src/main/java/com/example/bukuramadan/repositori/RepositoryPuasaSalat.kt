package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiPuasaSalat
import com.example.bukuramadan.modeldata.PuasaRequest

class RepositoryPuasaSalat(
    private  val context: Context,
    private val api: ServiceApiPuasaSalat) {
    suspend fun getAll(dari: String?, sampai: String?, statusPuasa: Boolean?) =
        panggilApi(context) { api.getAll(dari, sampai, statusPuasa) }

    suspend fun getById(id: Int) = panggilApi(context) { api.getById(id) }

    suspend fun create(req: PuasaRequest) = panggilApi(context) { api.create(req) }

    suspend fun update(id: Int, req: PuasaRequest) = panggilApi(context) { api.update(id, req) }

    suspend fun delete(id: Int) = panggilApi(context) { api.delete(id) }
}