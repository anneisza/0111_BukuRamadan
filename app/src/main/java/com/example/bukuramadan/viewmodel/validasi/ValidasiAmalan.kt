package com.example.bukuramadan.viewmodel.validasi

import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.viewmodel.amalan.FormAmalanError
import com.example.bukuramadan.viewmodel.amalan.FormAmalanState

// Pola disamakan dengan validations/amalanValidation.js di backend
object ValidasiAmalan {
    const val NOMINAL_MAKS_DIGIT = 10

    private val POLA_DZIKIR = Regex(
        "\\b(d?zikir|wirid|tasbih|tahmid|tahlil|istighfar|shalawat|sholawat|takbir|subhanallah|alhamdulillah|allahu\\s*akbar|astaghfirullah|laa?\\s*ilaaha\\s*illallah|hasbunallah|hauqalah)\\b",
        RegexOption.IGNORE_CASE
    )
    private val POLA_INFAK = Regex(
        "\\b(infak|infaq|sedekah|shadaqah|zakat|donasi|sumbangan|kotak\\s*amal)\\b",
        RegexOption.IGNORE_CASE
    )
    private val POLA_KEGIATAN = Regex(
        "\\b(menyapu|sapu|membersihkan|bersih|mengepel|pel|memasak|masak|mencuci|cuci|merapikan|rapi|membantu|bantu|menolong|gotong\\s*royong|takjil|mengajar|berbagi)\\b",
        RegexOption.IGNORE_CASE
    )
    // tambahan di aplikasi untuk bug "dzikir diisi makan malam"
    private val POLA_MAKAN = Regex("\\b(makan|minum)\\b", RegexOption.IGNORE_CASE)

    fun tanggal(v: String): Int? = ValidasiUmum.tanggal(v)

    fun nama(jenis: String, v: String, keterangan: String = ""): Int? {
        // backend mengabaikan nama untuk Infak, sesuai keRequest()
        val gabungan = if (jenis == JenisAmalan.INFAK) keterangan else "$v $keterangan"
        return when (jenis) {
            JenisAmalan.DZIKIR -> when {
                v.isBlank() -> R.string.err_dzikir_kosong
                listOf(POLA_INFAK, POLA_KEGIATAN, POLA_MAKAN).any { it.containsMatchIn(gabungan) } ->
                    R.string.err_dzikir_tidak_sesuai
                else -> null
            }
            JenisAmalan.KEGIATAN_POSITIF -> when {
                v.isBlank() -> R.string.err_nama_amalan_kosong
                v.trim().length > 150 -> R.string.err_nama_amalan_panjang
                ValidasiTeks.cek(v) != null -> R.string.err_teks_tidak_valid
                POLA_DZIKIR.containsMatchIn(gabungan) || POLA_INFAK.containsMatchIn(gabungan) ->
                    R.string.err_kegiatan_tidak_sesuai
                else -> null
            }
            JenisAmalan.INFAK ->
                if (POLA_DZIKIR.containsMatchIn(gabungan) || POLA_KEGIATAN.containsMatchIn(gabungan))
                    R.string.err_infak_tidak_sesuai
                else null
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
        nama = nama(f.jenis, f.nama, f.keterangan),
        nominal = nominal(f.jenis, f.nominal),
        keterangan = ValidasiTeks.cek(f.keterangan)
    )
}
