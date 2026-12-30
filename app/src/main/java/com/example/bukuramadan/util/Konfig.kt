package com.example.bukuramadan.util

object Konfig {
    // HP fisik: IP laptop. Emulator: 10.0.2.2. PORT sama dengan .env backend. Akhiri dengan "/"
    const val BASE_URL = "http://192.168.101.11:1709/"

    // "/uploads/abc.jpg" -> "http://IP:1709/uploads/abc.jpg"
    fun urlFile(path: String?): String? =
        path?.takeIf { it.isNotBlank() }?.let { BASE_URL.trimEnd('/') + "/" + it.trimStart('/') }

    fun urlGaleri(idUser: Int, tahun: Int): String =
        BASE_URL.trimEnd('/') + "/laporan-ramadan/bukti/$idUser/$tahun"
}