package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.PesanResponse
import com.example.bukuramadan.modeldata.RekapResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ServiceApiLaporan {
    @GET("laporan-ramadan/rekap")
    suspend fun rekap(): Response<RekapResponse>

    @Multipart
    @POST("laporan-ramadan/foto")
    suspend fun unggahFoto(@Part foto: MultipartBody.Part): Response<PesanResponse>
}