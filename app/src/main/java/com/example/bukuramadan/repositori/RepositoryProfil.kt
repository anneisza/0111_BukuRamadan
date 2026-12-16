package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiProfil
import com.example.bukuramadan.modeldata.MeResponse

class RepositoryProfil(
    private  val context: Context,
    private val api: ServiceApiProfil) {
    suspend fun ambilProfil(): HasilApi<MeResponse> = panggilApi(context ) { api.me() }
}