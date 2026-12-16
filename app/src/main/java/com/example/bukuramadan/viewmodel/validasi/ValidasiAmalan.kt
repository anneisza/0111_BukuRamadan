package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.viewmodel.amalan.FormAmalanError
import com.example.bukuramadan.viewmodel.amalan.FormAmalanState

// Aturan disamakan dengan validations/amalanValidation.js
object ValidasiAmalan {
    const val NOMINAL_MAKS_DIGIT = 10

    fun tanggal(v: String): Int? = when {
        v.isBlank() -> R.string.err_tanggal_kosong
        v > Tanggal.hariIni() -> R.string.err_tanggal_masa_depan
        else -> null
    }

    // Nama hanya wajib untuk Kegiatan Positif
    fun nama(jenis: String, v: String): Int? {
        if (jenis != JenisAmalan.KEGIATAN_POSITIF) return null
        return when {
            v.isBlank() -> R.string.err_nama_amalan_kosong
            v.trim().length > 150 -> R.string.err_nama_amalan_panjang
            else -> null
        }
    }

    // Nominal opsional dan hanya untuk Infak
    fun nominal(jenis: String, v: String): Int? = when {
        jenis != JenisAmalan.INFAK -> null
        v.length > NOMINAL_MAKS_DIGIT -> R.string.err_nominal_besar
        else -> null
    }

    fun form(f: FormAmalanState) = FormAmalanError(
        tanggal = tanggal(f.tanggal),
        nama = nama(f.jenis, f.nama),
        nominal = nominal(f.jenis, f.nominal)
    )
}