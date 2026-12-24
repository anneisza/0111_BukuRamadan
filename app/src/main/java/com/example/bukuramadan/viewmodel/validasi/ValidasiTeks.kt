package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R

object ValidasiTeks {
    private val DIIZINKAN = Regex("^[\\p{L}\\p{M}\\p{N}\\s.,'’\"()\\-/:!?&]*$")

    fun cek(v: String): Int? =
        if (v.isBlank() || (DIIZINKAN.matches(v) && v.any { it.isLetter() })) null
        else R.string.err_teks_tidak_valid
}
