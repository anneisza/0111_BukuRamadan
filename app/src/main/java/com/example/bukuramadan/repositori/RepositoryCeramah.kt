package com.example.bukuramadan.repositori

import android.content.Context
import android.net.Uri
import com.example.bukuramadan.R
import com.example.bukuramadan.apiservice.ServiceApiCeramah
import com.example.bukuramadan.modeldata.CeramahRequest
import com.example.bukuramadan.modeldata.CeramahResponse
import com.example.bukuramadan.util.BerkasHelper
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody

class RepositoryCeramah(
    private val context: Context,
    private val api: ServiceApiCeramah,
    private val berkas: BerkasHelper
) {
    suspend fun getAll(search: String?, jenis: String?) =
        panggilApi(context) { api.getAll(search, jenis) }

    suspend fun getById(id: Int) = panggilApi(context) { api.getById(id) }

    suspend fun create(req: CeramahRequest, foto: Uri?): HasilApi<CeramahResponse> {
        var part: MultipartBody.Part? = null
        if (foto != null) {
            part = berkas.buatPartFoto(foto, NAMA_FIELD_FOTO) ?: return gagalFoto()
        }
        return panggilApi(context) { api.create(req.keBagian(), part) }
    }

    suspend fun update(id: Int, req: CeramahRequest, foto: Uri?): HasilApi<CeramahResponse> {
        var part: MultipartBody.Part? = null
        if (foto != null) {
            part = berkas.buatPartFoto(foto, NAMA_FIELD_FOTO) ?: return gagalFoto()
        }
        return panggilApi(context) { api.update(id, req.keBagian(), part) }
    }

    suspend fun delete(id: Int) = panggilApi(context) { api.delete(id) }

    private fun gagalFoto() =
        HasilApi.Gagal(context.getString(R.string.foto_noproses))

    private companion object {
        const val NAMA_FIELD_FOTO = "foto_bukti"
    }
}

private fun String.bagianTeks(): RequestBody =
    toRequestBody("text/plain; charset=utf-8".toMediaType())

private fun CeramahRequest.keBagian(): Map<String, RequestBody> = mapOf(
    "tanggal" to tanggal.bagianTeks(),
    "jenis_ceramah" to jenis.bagianTeks(),
    "nama_masjid" to masjid.bagianTeks(),
    "nama_imam" to imam.bagianTeks(),
    "nama_penceramah" to penceramah.bagianTeks(),
    "judul" to judul.bagianTeks(),
    "ringkasan" to ringkasan.bagianTeks()
)