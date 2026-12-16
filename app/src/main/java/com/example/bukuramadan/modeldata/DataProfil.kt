package com.example.bukuramadan.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class MeResponse(
    val data: UserData? = null
)