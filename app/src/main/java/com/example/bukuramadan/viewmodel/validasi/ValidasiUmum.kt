package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.util.Tanggal

object ValidasiUmum {
    fun tanggal(v: String): Int? = when {
        v.isBlank() -> R.string.err_tanggal_kosong
        v > Tanggal.hariIni() -> R.string.err_tanggal_masa_depan
        else -> null
    }
}