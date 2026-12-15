package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiAuth
import com.example.bukuramadan.modeldata.RegisterRequest
import com.example.bukuramadan.modeldata.RegisterResponse


class RepositoryAuth(
    private val context: Context,
    private val api: ServiceApiAuth) {
    suspend fun register(req: RegisterRequest): HasilApi<RegisterResponse> =
        panggilApi(context) { api.register(req) }
}