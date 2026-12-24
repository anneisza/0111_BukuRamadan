package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.util.DaftarSurah
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahError
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahState

object ValidasiTilawah {
    const val HALAMAN_MAKS = 604

    fun surah(f: FormTilawahState): Int? = when {
        f.surahTerpilih.isEmpty() -> R.string.err_surah_kosong
        f.surahTerpilih.any { DaftarSurah.cari(it) == null } -> R.string.err_surah_kosong
        f.jenis == JenisRange.HALAMAN && f.isMultiSurah -> R.string.err_halaman_satu_surah
        else -> null
    }

    fun awal(f: FormTilawahState): Int? {
        if (f.jenis == JenisRange.AYAT && (f.satuSuratPenuh || f.isMultiSurah)) return null
        val n = f.awal.toIntOrNull()
        return if (f.jenis == JenisRange.AYAT) {
            when {
                f.awal.isBlank() -> R.string.err_ayat_awal_kosong
                n == null || n < 1 -> R.string.err_ayat_min
                else -> null
            }
        } else {
            when {
                f.awal.isBlank() -> R.string.err_halaman_awal_kosong
                n == null || n !in 1..HALAMAN_MAKS -> R.string.err_halaman_rentang
                else -> null
            }
        }
    }

    fun akhir(f: FormTilawahState): Int? {
        if (f.jenis == JenisRange.AYAT && (f.satuSuratPenuh || f.isMultiSurah)) return null
        val n = f.akhir.toIntOrNull()
        val a = f.awal.toIntOrNull()
        return if (f.jenis == JenisRange.AYAT) {
            val maksAyat = f.surahTerpilih.firstOrNull()
                ?.let { DaftarSurah.cari(it)?.jumlahAyat } ?: Int.MAX_VALUE
            when {
                f.akhir.isBlank() -> R.string.err_ayat_akhir_kosong
                n == null || n < 1 -> R.string.err_ayat_min
                n > maksAyat -> R.string.err_ayat_maks
                a != null && n < a -> R.string.err_ayat_akhir_kurang
                else -> null
            }
        } else {
            when {
                f.akhir.isBlank() -> R.string.err_halaman_akhir_kosong
                n == null || n !in 1..HALAMAN_MAKS -> R.string.err_halaman_rentang
                a != null && n < a -> R.string.err_halaman_akhir_kurang
                else -> null
            }
        }
    }

    fun form(f: FormTilawahState) = FormTilawahError(
        tanggal = ValidasiUmum.tanggal(f.tanggal),
        surah = surah(f),
        awal = awal(f),
        akhir = akhir(f),
        catatan = ValidasiTeks.cek(f.catatan)
    )
}
