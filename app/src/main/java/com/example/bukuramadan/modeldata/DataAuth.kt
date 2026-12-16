package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val nama: String,
    val username: String,
    val email: String,
    val password: String
)

@Serializable
data class UserData(
    @SerialName("id_user") val idUser: Int = 0,
    val nama: String = "",
    val username: String = "",
    val email: String = ""
)

@Serializable
data class RegisterResponse(
    val message: String? = null,
    val data: UserData? = null
)

@Serializable
data class LoginRequest(
    val identifier: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val message: String? = null,
    val accessToken: String? = null,
    val refreshToken: String? = null,
    val data: UserData? = null
)

@Serializable
data class RefreshRequest(
    val refreshToken: String
)

@Serializable
data class RefreshResponse(
    val message: String? = null,
    val accessToken: String? = null
)