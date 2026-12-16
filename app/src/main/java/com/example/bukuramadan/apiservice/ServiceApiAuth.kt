package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.LoginRequest
import com.example.bukuramadan.modeldata.LoginResponse
import com.example.bukuramadan.modeldata.RefreshRequest
import com.example.bukuramadan.modeldata.RefreshResponse
import com.example.bukuramadan.modeldata.RegisterRequest
import com.example.bukuramadan.modeldata.RegisterResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiAuth {
    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): Response<LoginResponse>

    @POST("auth/refresh")
    fun refresh(@Body body: RefreshRequest): Call<RefreshResponse>
}