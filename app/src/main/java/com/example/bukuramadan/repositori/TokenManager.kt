package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.modeldata.UserData

class TokenManager(context: Context) {
    private val prefs = context.getSharedPreferences("bukuramadan_prefs", Context.MODE_PRIVATE)

    fun simpanSesi(accessToken: String, refreshToken: String, user: UserData?) {
        prefs.edit()
            .putString(KEY_ACCESS, accessToken)
            .putString(KEY_REFRESH, refreshToken)
            .putInt(KEY_ID, user?.idUser ?: 0)
            .putString(KEY_NAMA, user?.nama)
            .putString(KEY_USERNAME, user?.username)
            .putString(KEY_EMAIL, user?.email)
            .apply()
    }

    fun simpanAccessToken(accessToken: String) {
        prefs.edit().putString(KEY_ACCESS, accessToken).apply()
    }

    fun ambilAccessToken(): String? = prefs.getString(KEY_ACCESS, null)
    fun ambilRefreshToken(): String? = prefs.getString(KEY_REFRESH, null)
    fun ambilNama(): String? = prefs.getString(KEY_NAMA, null)
    fun ambilUsername(): String? = prefs.getString(KEY_USERNAME, null)
    fun ambilEmail(): String? = prefs.getString(KEY_EMAIL, null)

    fun sudahLogin(): Boolean = !ambilRefreshToken().isNullOrBlank()

    fun hapusSesi() {
        prefs.edit().clear().apply()
    }

    private companion object {
        const val KEY_ACCESS = "access_token"
        const val KEY_REFRESH = "refresh_token"
        const val KEY_ID = "id_user"
        const val KEY_NAMA = "nama"
        const val KEY_USERNAME = "username"
        const val KEY_EMAIL = "email"
    }

    fun ambilIdUser(): Int = prefs.getInt(KEY_ID, 0)
}