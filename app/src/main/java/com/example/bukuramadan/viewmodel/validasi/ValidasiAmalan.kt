package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.viewmodel.amalan.FormAmalanError
import com.example.bukuramadan.viewmodel.amalan.FormAmalanState

object ValidasiAmalan {
    const val NOMINAL_MAKS_DIGIT = 10

    fun tanggal(v: String): Int? = ValidasiUmum.tanggal(v)


    fun nama(jenis: String, v: String): Int? {
        if (jenis != JenisAmalan.KEGIATAN_POSITIF) return null
        return when {
            v.isBlank() -> R.string.err_nama_amalan_kosong
            v.trim().length > 150 -> R.string.err_nama_amalan_panjang
            else -> null
        }
    }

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