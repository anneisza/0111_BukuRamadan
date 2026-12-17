package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiAuth
import com.example.bukuramadan.modeldata.LoginRequest
import com.example.bukuramadan.modeldata.LoginResponse
import com.example.bukuramadan.modeldata.RegisterRequest
import com.example.bukuramadan.modeldata.RegisterResponse
import com.example.bukuramadan.modeldata.UserData

class RepositoryAuth(
    private val context: Context,
    private val api: ServiceApiAuth,
    private val tokenManager: TokenManager) {
    suspend fun register(req: RegisterRequest): HasilApi<RegisterResponse> =
        panggilApi(context) { api.register(req) }

    suspend fun login(req: LoginRequest): HasilApi<LoginResponse> {
        val hasil = panggilApi(context) { api.login(req) }
        if (hasil is HasilApi.Sukses) {
            val akses = hasil.data.accessToken
            val refresh = hasil.data.refreshToken
            if (akses.isNullOrBlank() || refresh.isNullOrBlank()) {
                return HasilApi.Gagal("Token tidak diterima dari server")
            }
            tokenManager.simpanSesi(akses, refresh, hasil.data.data)
        }
        return hasil
    }

    fun logout() = tokenManager.hapusSesi()

    fun sudahLogin(): Boolean = tokenManager.sudahLogin()

    fun namaUser(): String? = tokenManager.ambilNama()

    fun idUser(): Int = tokenManager.ambilIdUser()

    fun dataUser() = UserData(
        idUser = tokenManager.ambilIdUser(),
        nama = tokenManager.ambilNama().orEmpty(),
        username = tokenManager.ambilUsername().orEmpty(),
        email = tokenManager.ambilEmail().orEmpty()
    )
}