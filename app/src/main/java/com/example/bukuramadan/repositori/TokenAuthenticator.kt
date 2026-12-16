package com.example.bukuramadan.repositori

import com.example.bukuramadan.apiservice.ServiceApiAuth
import com.example.bukuramadan.modeldata.RefreshRequest
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import java.io.IOException

class TokenAuthenticator(
    private val tokenManager: TokenManager,
    private val serviceAuth: ServiceApiAuth
) : Authenticator {

    @Synchronized
    override fun authenticate(route: Route?, response: Response): Request? {
        val path = response.request.url.encodedPath
        if (path.endsWith("/auth/login") ||
            path.endsWith("/auth/register") ||
            path.endsWith("/auth/refresh")
        ) return null

        if (jumlahPercobaan(response) >= 2) return null

        val tokenRequest = response.request.header("Authorization")?.removePrefix("Bearer ")
        val tokenSekarang = tokenManager.ambilAccessToken()
        if (!tokenSekarang.isNullOrBlank() && tokenSekarang != tokenRequest) {
            return response.request.newBuilder()
                .header("Authorization", "Bearer $tokenSekarang")
                .build()
        }

        val refreshToken = tokenManager.ambilRefreshToken()
        if (refreshToken.isNullOrBlank()) return null

        val hasil = try {
            serviceAuth.refresh(RefreshRequest(refreshToken)).execute()
        } catch (e: IOException) {
            return null
        }

        if (hasil.isSuccessful) {
            val tokenBaru = hasil.body()?.accessToken
            if (tokenBaru.isNullOrBlank()) return null
            tokenManager.simpanAccessToken(tokenBaru)
            return response.request.newBuilder()
                .header("Authorization", "Bearer $tokenBaru")
                .build()
        }

        if (hasil.code() == 401 || hasil.code() == 403) tokenManager.hapusSesi()
        return null
    }

    private fun jumlahPercobaan(response: Response): Int {
        var jumlah = 1
        var sebelumnya = response.priorResponse
        while (sebelumnya != null) {
            jumlah++
            sebelumnya = sebelumnya.priorResponse
        }
        return jumlah
    }
}