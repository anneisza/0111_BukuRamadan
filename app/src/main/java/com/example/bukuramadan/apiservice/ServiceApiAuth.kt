package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.RegisterRequest
import com.example.bukuramadan.modeldata.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiAuth {
    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): Response<RegisterResponse>
}