package com.example.bukuramadan.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object Tanggal {
    private val UTC = TimeZone.getTimeZone("UTC")
    private val WIB = TimeZone.getTimeZone("Asia/Jakarta")
    private val LOKAL_ID = Locale.forLanguageTag("id-ID")

    private fun buat(pola: String, zona: TimeZone, locale: Locale = Locale.US) =
        SimpleDateFormat(pola, locale).apply {
            timeZone = zona
            isLenient = false
        }

    fun hariIni(): String = buat("yyyy-MM-dd", WIB).format(Date())


    fun keMillisPicker(tanggal: String): Long? =
        runCatching { buat("yyyy-MM-dd", UTC).parse(tanggal)?.time }.getOrNull()

    fun dariMillisPicker(millis: Long): String = buat("yyyy-MM-dd", UTC).format(Date(millis))


    fun lengkap(tanggal: String): String = format(tanggal, "EEEE, d MMMM yyyy")

    fun singkat(tanggal: String): String = format(tanggal, "d MMM yyyy")

    private fun format(tanggal: String, pola: String): String {
        val millis = keMillisPicker(tanggal) ?: return tanggal
        return buat(pola, UTC, LOKAL_ID).format(Date(millis))
    }
}