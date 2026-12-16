package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahError
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahState

object ValidasiTilawah {
    const val HALAMAN_MAKS = 604

    fun surah(v: String): Int? = when {
        v.isBlank() -> R.string.err_surah_kosong
        v.trim().length > 100 -> R.string.err_surah_panjang
        else -> null
    }

    fun awal(jenis: String, v: String): Int? {
        val n = v.toIntOrNull()
        return if (jenis == JenisRange.AYAT) {
            when {
                v.isBlank() -> R.string.err_ayat_awal_kosong
                n == null || n < 1 -> R.string.err_ayat_min
                else -> null
            }
        } else {
            when {
                v.isBlank() -> R.string.err_halaman_awal_kosong
                n == null || n !in 1..HALAMAN_MAKS -> R.string.err_halaman_rentang
                else -> null
            }
        }
    }

    fun akhir(jenis: String, awal: String, v: String): Int? {
        val n = v.toIntOrNull()
        val a = awal.toIntOrNull()
        return if (jenis == JenisRange.AYAT) {
            when {
                v.isBlank() -> R.string.err_ayat_akhir_kosong
                n == null || n < 1 -> R.string.err_ayat_min
                a != null && n < a -> R.string.err_ayat_akhir_kurang
                else -> null
            }
        } else {
            when {
                v.isBlank() -> R.string.err_halaman_akhir_kosong
                n == null || n !in 1..HALAMAN_MAKS -> R.string.err_halaman_rentang
                a != null && n < a -> R.string.err_halaman_akhir_kurang
                else -> null
            }
        }
    }

    fun form(f: FormTilawahState) = FormTilawahError(
        tanggal = ValidasiUmum.tanggal(f.tanggal),
        surah = surah(f.surah),
        awal = awal(f.jenis, f.awal),
        akhir = akhir(f.jenis, f.awal, f.akhir)
    )
}