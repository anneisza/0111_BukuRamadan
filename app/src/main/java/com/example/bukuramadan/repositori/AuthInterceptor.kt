package com.example.bukuramadan.repositori

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val tokenManager: TokenManager) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val token = tokenManager.ambilAccessToken()

        if (token.isNullOrBlank() || request.header("Authorization") != null) {
            return chain.proceed(request)
        }

        val denganToken = request.newBuilder()
            .header("Authorization", "Bearer $token")
            .build()
        return chain.proceed(denganToken)
    }
}