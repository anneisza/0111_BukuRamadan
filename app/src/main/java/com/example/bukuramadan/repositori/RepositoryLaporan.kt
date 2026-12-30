package com.example.bukuramadan.repositori

import android.content.Context
import android.net.Uri
import com.example.bukuramadan.apiservice.ServiceApiLaporan
import com.example.bukuramadan.modeldata.PesanResponse
import com.example.bukuramadan.util.BerkasHelper
import com.example.bukuramadan.util.Tanggal
class RepositoryLaporan(
    private val context: Context,
    private val api: ServiceApiLaporan,
    private val berkas: BerkasHelper
) {
    suspend fun getRekap() = panggilApi(context) { api.rekap() }

    suspend fun unggahFotoOrangtua(foto: Uri): HasilApi<PesanResponse> {
        val part = berkas.buatPartFoto(foto, NAMA_FIELD_FOTO)
            ?: return HasilApi.Gagal("Foto tidak dapat diproses. Coba pilih foto lain (JPG, PNG, atau WEBP).")
        return panggilApi(context) { api.unggahFoto(part) }
    }
    suspend fun hapusFotoOrangtua() =
        panggilApi(context) { api.hapusFoto(Tanggal.hariIni().take(4)) }

    private companion object {
        const val NAMA_FIELD_FOTO = "foto_bersama_orangtua"
    }
    suspend fun getRekapMentah() = panggilApi(context) { api.rekapMentah() }

}