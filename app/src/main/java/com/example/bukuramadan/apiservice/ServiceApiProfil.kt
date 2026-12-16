package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.MeResponse
import retrofit2.Response
import retrofit2.http.GET

interface ServiceApiProfil {
    @GET("auth/me")
    suspend fun me(): Response<MeResponse>
}