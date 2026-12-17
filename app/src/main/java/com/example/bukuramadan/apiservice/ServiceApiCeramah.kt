package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.CeramahResponse
import com.example.bukuramadan.modeldata.DaftarCeramahResponse
import com.example.bukuramadan.modeldata.PesanResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiCeramah {
    @GET("ceramah")
    suspend fun getAll(
        @Query("search") search: String?,
        @Query("jenis_ceramah") jenis: String?
    ): Response<DaftarCeramahResponse>

    @GET("ceramah/{id}")
    suspend fun getById(@Path("id") id: Int): Response<CeramahResponse>

    @Multipart
    @POST("ceramah")
    suspend fun create(
        @PartMap data: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part foto: MultipartBody.Part?
    ): Response<CeramahResponse>

    @Multipart
    @PUT("ceramah/{id}")
    suspend fun update(
        @Path("id") id: Int,
        @PartMap data: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part foto: MultipartBody.Part?
    ): Response<CeramahResponse>

    @DELETE("ceramah/{id}")
    suspend fun delete(@Path("id") id: Int): Response<PesanResponse>
}