package com.example.bukuramadan.viewmodel.ceramah

import android.net.Uri
import com.example.bukuramadan.modeldata.Ceramah
import com.example.bukuramadan.modeldata.CeramahRequest
import com.example.bukuramadan.modeldata.JenisCeramah
import com.example.bukuramadan.util.Tanggal

data class FormCeramahState(
    val jenis: String = JenisCeramah.TARAWIH,
    val tanggal: String = Tanggal.hariIni(),
    val masjid: String = "",
    val imam: String = "",
    val penceramah: String = "",
    val judul: String = "",
    val ringkasan: String = "",
    val fotoBaru: Uri? = null
)

data class FormCeramahError(
    val tanggal: Int? = null,
    val judul: Int? = null,
    val ringkasan: Int? = null,
    val masjid: Int? = null,
    val imam: Int? = null,
    val penceramah: Int? = null
) {
    val adaError: Boolean
        get() = tanggal != null || judul != null || ringkasan != null ||
                masjid != null || imam != null || penceramah != null

    fun bersihkan(lama: FormCeramahState, baru: FormCeramahState) = copy(
        tanggal = if (lama.tanggal != baru.tanggal) null else tanggal,
        judul = if (lama.judul != baru.judul) null else judul,
        ringkasan = if (lama.ringkasan != baru.ringkasan) null else ringkasan,
        masjid = if (lama.masjid != baru.masjid) null else masjid,
        imam = if (lama.imam != baru.imam) null else imam,
        penceramah = if (lama.penceramah != baru.penceramah) null else penceramah
    )
}


fun FormCeramahState.keRequest() = CeramahRequest(
    tanggal = tanggal,
    jenis = jenis,
    masjid = masjid.trim(),
    imam = imam.trim(),
    penceramah = penceramah.trim(),
    judul = judul.trim(),
    ringkasan = ringkasan.trim()
)

fun Ceramah.keForm() = FormCeramahState(
    jenis = jenisCeramah,
    tanggal = tanggal,
    masjid = namaMasjid.orEmpty(),
    imam = namaImam.orEmpty(),
    penceramah = namaPenceramah.orEmpty(),
    judul = judul,
    ringkasan = ringkasan.orEmpty()
)