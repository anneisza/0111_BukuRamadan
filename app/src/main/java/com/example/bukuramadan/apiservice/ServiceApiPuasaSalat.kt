package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.DaftarPuasaResponse
import com.example.bukuramadan.modeldata.PesanResponse
import com.example.bukuramadan.modeldata.PuasaRequest
import com.example.bukuramadan.modeldata.PuasaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiPuasaSalat {
    @GET("puasa-salat")
    suspend fun getAll(
        @Query("dari") dari: String?,
        @Query("sampai") sampai: String?,
        @Query("status_puasa") statusPuasa: Boolean?
    ): Response<DaftarPuasaResponse>

    @GET("puasa-salat/{id}")
    suspend fun getById(@Path("id") id: Int): Response<PuasaResponse>

    @POST("puasa-salat")
    suspend fun create(@Body body: PuasaRequest): Response<PuasaResponse>

    @PUT("puasa-salat/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: PuasaRequest): Response<PuasaResponse>

    @DELETE("puasa-salat/{id}")
    suspend fun delete(@Path("id") id: Int): Response<PesanResponse>
}