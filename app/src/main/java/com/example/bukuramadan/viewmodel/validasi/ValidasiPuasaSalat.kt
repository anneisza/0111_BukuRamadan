package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.CaraSalat
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatError
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatState
import com.example.bukuramadan.viewmodel.puasasalat.SalatWajibForm

object ValidasiPuasaSalat {
    fun alasanPuasa(puasa: Boolean, v: String): Int? = when {
        puasa -> null
        v.isBlank() -> R.string.ps_err_alasan_puasa_kosong
        else -> ValidasiTeks.cek(v)
    }

    fun alasanSalat(w: SalatWajibForm): Int? = when {
        w.pelaksanaan != CaraSalat.TIDAK -> null
        w.alasan.isBlank() -> R.string.ps_err_alasan_salat_kosong
        else -> ValidasiTeks.cek(w.alasan)
    }

    fun form(f: FormPuasaSalatState) = FormPuasaSalatError(
        tanggal = ValidasiUmum.tanggal(f.tanggal),
        alasanPuasa = alasanPuasa(f.puasa, f.alasanTidakPuasa),
        alasanSalat = f.wajib
            .mapNotNull { w -> alasanSalat(w)?.let { w.nama to it } }
            .toMap(),
        // sesuaikan "sunahLain" dengan nama field di FormPuasaSalatState
        sunahLain = ValidasiTeks.cek(f.sunahLain)
    )
}
