package com.example.bukuramadan.viewmodel.validasi

import android.util.Patterns
import com.example.bukuramadan.R

object ValidasiAuth {
    fun email(v: String): Int? = when {
        v.isBlank() -> R.string.err_email_kosong
        v.trim().length > 150 -> R.string.err_email_panjang
        !Patterns.EMAIL_ADDRESS.matcher(v.trim()).matches() -> R.string.err_email_format
        else -> null
    }

    fun passwordRegister(v: String): Int? = when {
        v.isEmpty() -> R.string.err_password_kosong
        v.length < 6 -> R.string.err_password_pendek
        else -> null
    }

    fun nama(v: String): Int? = when {
        v.isBlank() -> R.string.err_nama_kosong
        v.trim().length < 2 -> R.string.err_nama_pendek
        v.trim().length > 100 -> R.string.err_nama_panjang
        else -> ValidasiTeks.cek(v)
    }

    fun username(v: String): Int? = when {
        v.isBlank() -> R.string.err_username_kosong
        v.trim().length < 3 -> R.string.err_username_pendek
        v.trim().length > 50 -> R.string.err_username_panjang
        v.trim().any { it.isWhitespace() } -> R.string.err_username_spasi
        else -> null
    }

    fun identifier(v: String): Int? =
        if (v.isBlank()) R.string.err_identifier_kosong else null

    fun passwordLogin(v: String): Int? =
        if (v.isEmpty()) R.string.err_password_kosong else null
}