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