package com.example.bukuramadan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("refresh_token")
    val refreshToken: String
)

data class RefreshRequest(
    @SerializedName("refresh_token")
    val refreshToken: String
)