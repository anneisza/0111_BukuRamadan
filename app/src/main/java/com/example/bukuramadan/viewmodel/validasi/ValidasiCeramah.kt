package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.viewmodel.ceramah.FormCeramahError
import com.example.bukuramadan.viewmodel.ceramah.FormCeramahState

object ValidasiCeramah {
    fun judul(v: String): Int? = when {
        v.isBlank() -> R.string.err_judul_kosong
        v.trim().length > 200 -> R.string.err_judul_panjang
        else -> null
    }

    fun masjid(v: String): Int? =
        if (v.trim().length > 150) R.string.err_masjid_panjang else null

    fun imam(v: String): Int? =
        if (v.trim().length > 100) R.string.err_imam_panjang else null

    fun penceramah(v: String): Int? =
        if (v.trim().length > 100) R.string.err_penceramah_panjang else null

    fun form(f: FormCeramahState) = FormCeramahError(
        tanggal = ValidasiUmum.tanggal(f.tanggal),
        judul = judul(f.judul),
        masjid = masjid(f.masjid),
        imam = imam(f.imam),
        penceramah = penceramah(f.penceramah)
    )
}