package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.PesanResponse
import com.example.bukuramadan.modeldata.RekapResponse
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.panggilApi
import com.example.bukuramadan.util.Tanggal
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.DELETE
import retrofit2.http.Path

interface ServiceApiLaporan {
    @GET("laporan-ramadan/rekap")
    suspend fun rekap(): Response<RekapResponse>

    @Multipart
    @POST("laporan-ramadan/foto")
    suspend fun unggahFoto(@Part foto: MultipartBody.Part): Response<PesanResponse>

    @DELETE("laporan-ramadan/foto/{tahun}")
    suspend fun hapusFoto(@Path("tahun") tahun: String): Response<PesanResponse>

    @GET("laporan-ramadan/rekap")
    suspend fun rekapMentah(): Response<ResponseBody>

}