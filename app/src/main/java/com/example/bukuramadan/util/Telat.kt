package com.example.bukuramadan.util

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object Telat {
    fun cek(tanggal: String, dibuatPada: String?): Boolean {
        if (dibuatPada.isNullOrBlank()) return false
        return try {
            val waktu = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }.parse(dibuatPada.take(19)) ?: return false
            val tanggalDibuat = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("Asia/Jakarta")
            }.format(waktu)
            tanggalDibuat > tanggal
        } catch (e: Exception) {
            false
        }
    }
}