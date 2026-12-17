package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.CaraSalat
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatError
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatState
import com.example.bukuramadan.viewmodel.puasasalat.SalatWajibForm

object ValidasiPuasaSalat {
    fun alasanPuasa(puasa: Boolean, v: String): Int? =
        if (!puasa && v.isBlank()) R.string.ps_err_alasan_puasa_kosong else null

    fun alasanSalat(w: SalatWajibForm): Int? =
        if (w.pelaksanaan == CaraSalat.TIDAK && w.alasan.isBlank()) {
            R.string.ps_err_alasan_salat_kosong
        } else null

    fun form(f: FormPuasaSalatState) = FormPuasaSalatError(
        tanggal = ValidasiUmum.tanggal(f.tanggal),
        alasanPuasa = alasanPuasa(f.puasa, f.alasanTidakPuasa),
        alasanSalat = f.wajib
            .mapNotNull { w -> alasanSalat(w)?.let { w.nama to it } }
            .toMap()
    )
}