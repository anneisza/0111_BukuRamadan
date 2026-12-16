package com.example.bukuramadan.util

import java.text.NumberFormat
import java.util.Locale

object FormatAngka {
    private val LOKAL_ID = Locale.forLanguageTag("id-ID")

    fun rupiah(nilai: Long): String =
        "Rp " + NumberFormat.getIntegerInstance(LOKAL_ID).format(nilai)
}