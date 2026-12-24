package com.example.bukuramadan.viewmodel.amalan

import com.example.bukuramadan.modeldata.Amalan
import com.example.bukuramadan.modeldata.AmalanRequest
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.util.Tanggal

data class FormAmalanState(
    val tanggal: String = Tanggal.hariIni(),
    val jenis: String = JenisAmalan.DZIKIR,
    val nama: String = "",
    val keterangan: String = "",
    val nominal: String = ""
)

data class FormAmalanError(
    val tanggal: Int? = null,
    val nama: Int? = null,
    val nominal: Int? = null,
    val keterangan: Int? = null
) {
    val adaError: Boolean get() = tanggal != null || nama != null || nominal != null || keterangan != null

    fun bersihkan(lama: FormAmalanState, baru: FormAmalanState) = copy(
        tanggal = if (lama.tanggal != baru.tanggal) null else tanggal,
        nama = if (lama.nama != baru.nama || lama.jenis != baru.jenis) null else nama,
        nominal = if (lama.nominal != baru.nominal || lama.jenis != baru.jenis) null else nominal
    )
}

fun FormAmalanState.keRequest() = AmalanRequest(
    tanggal = tanggal,
    jenisAmalan = jenis,
    namaAmalan = if (jenis == JenisAmalan.DZIKIR || jenis == JenisAmalan.KEGIATAN_POSITIF) nama.trim() else "",
    keterangan = keterangan.trim(),
    nominal = if (jenis == JenisAmalan.INFAK) nominal.toLongOrNull() else null
)

fun Amalan.keForm() = FormAmalanState(
    tanggal = tanggal,
    jenis = jenisAmalan,
    nama = if (jenisAmalan == JenisAmalan.DZIKIR || jenisAmalan == JenisAmalan.KEGIATAN_POSITIF) namaAmalan else "",
    keterangan = keterangan.orEmpty(),
    nominal = nominalRupiah?.toString().orEmpty()
)

fun FormAmalanState.bersih() = copy(nominal = nominal.filter { it.isDigit() }.take(10))
