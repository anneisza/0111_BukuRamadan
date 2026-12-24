package com.example.bukuramadan.viewmodel.puasasalat

import com.example.bukuramadan.modeldata.CaraSalat
import com.example.bukuramadan.modeldata.JenisSalat
import com.example.bukuramadan.modeldata.NamaSalat
import com.example.bukuramadan.modeldata.Puasa
import com.example.bukuramadan.modeldata.PuasaRequest
import com.example.bukuramadan.modeldata.SalatRequest
import com.example.bukuramadan.util.Tanggal

data class SalatWajibForm(
    val nama: String,
    val pelaksanaan: String = "",
    val alasan: String = "",
    val sebelum: Boolean = false,
    val sesudah: Boolean = false
)

data class SunahForm(
    val nama: String,
    val dikerjakan: Boolean = false,
    val cara: String = CaraSalat.JAMAAH
)

data class FormPuasaSalatState(
    val tanggal: String = Tanggal.hariIni(),
    val puasa: Boolean = true,
    val alasanTidakPuasa: String = "",
    val wajib: List<SalatWajibForm> = NamaSalat.wajib.map { SalatWajibForm(it) },
    val sunah: List<SunahForm> = NamaSalat.sunah.map { SunahForm(it) },
    val sunahLain: String = ""
)

data class FormPuasaSalatError(
    val tanggal: Int? = null,
    val alasanPuasa: Int? = null,
    val alasanSalat: Map<String, Int> = emptyMap(),
    val sunahLain: Int? = null
) {
    val adaError: Boolean
        get() = tanggal != null || alasanPuasa != null || alasanSalat.isNotEmpty() || sunahLain != null

    fun bersihkan(lama: FormPuasaSalatState, baru: FormPuasaSalatState) = copy(
        tanggal = if (lama.tanggal != baru.tanggal) null else tanggal,
        alasanPuasa = if (lama.puasa != baru.puasa || lama.alasanTidakPuasa != baru.alasanTidakPuasa) {
            null
        } else alasanPuasa,
        alasanSalat = alasanSalat.filterKeys { nama ->
            val l = lama.wajib.first { it.nama == nama }
            val b = baru.wajib.first { it.nama == nama }
            l.pelaksanaan == b.pelaksanaan && l.alasan == b.alasan
        },
        sunahLain = if (lama.sunahLain != baru.sunahLain) null else sunahLain
    )
}

fun FormPuasaSalatState.keRequest(): PuasaRequest {
    val baris = mutableListOf<SalatRequest>()

    wajib.forEach { w ->
        when (w.pelaksanaan) {
            "" -> {}
            CaraSalat.TIDAK -> baris.add(
                SalatRequest(JenisSalat.WAJIB, w.nama, false, null, w.alasan.trim())
            )
            else -> baris.add(
                SalatRequest(JenisSalat.WAJIB, w.nama, true, w.pelaksanaan, null)
            )
        }
        if (w.sebelum) {
            baris.add(SalatRequest(JenisSalat.RAWATIB, NamaSalat.qabliyah(w.nama), true))
        }
        if (w.sesudah && w.nama in NamaSalat.adaBadiyah) {
            baris.add(SalatRequest(JenisSalat.RAWATIB, NamaSalat.badiyah(w.nama), true))
        }
    }

    sunah.filter { it.dikerjakan }.forEach {
        baris.add(SalatRequest(JenisSalat.SUNAH, it.nama, true, it.cara))
    }

    if (sunahLain.isNotBlank()) {
        baris.add(SalatRequest(JenisSalat.SUNAH_LAIN, sunahLain.trim().take(30), true))
    }

    return PuasaRequest(
        tanggal = tanggal,
        statusPuasa = puasa,
        alasanTidakPuasa = if (puasa) null else alasanTidakPuasa.trim(),
        salat = baris
    )
}

fun Puasa.keForm(): FormPuasaSalatState {
    fun cari(jenis: String, nama: String) =
        salat.firstOrNull { it.jenisSalat == jenis && it.namaSalat == nama }

    return FormPuasaSalatState(
        tanggal = tanggal,
        puasa = statusPuasa,
        alasanTidakPuasa = alasanTidakPuasa.orEmpty(),
        wajib = NamaSalat.wajib.map { nama ->
            val w = cari(JenisSalat.WAJIB, nama)
            SalatWajibForm(
                nama = nama,
                pelaksanaan = when {
                    w == null -> ""
                    !w.terlaksana -> CaraSalat.TIDAK
                    else -> w.caraPelaksanaan.orEmpty()
                },
                alasan = w?.alasanTidakSalat.orEmpty(),
                sebelum = cari(JenisSalat.RAWATIB, NamaSalat.qabliyah(nama)) != null,
                sesudah = cari(JenisSalat.RAWATIB, NamaSalat.badiyah(nama)) != null
            )
        },
        sunah = NamaSalat.sunah.map { nama ->
            val s = cari(JenisSalat.SUNAH, nama)
            SunahForm(
                nama = nama,
                dikerjakan = s != null && s.terlaksana,
                cara = s?.caraPelaksanaan ?: CaraSalat.JAMAAH
            )
        },
        sunahLain = salat.firstOrNull { it.jenisSalat == JenisSalat.SUNAH_LAIN }
            ?.namaSalat.orEmpty()
    )
}