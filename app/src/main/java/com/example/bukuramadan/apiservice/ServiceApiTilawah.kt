package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.DaftarTilawahResponse
import com.example.bukuramadan.modeldata.PesanResponse
import com.example.bukuramadan.modeldata.TilawahRequest
import com.example.bukuramadan.modeldata.TilawahResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiTilawah {
    @GET("tilawah")
    suspend fun getAll(@Query("search") search: String?): Response<DaftarTilawahResponse>

    @GET("tilawah/{id}")
    suspend fun getById(@Path("id") id: Int): Response<TilawahResponse>

    @POST("tilawah")
    suspend fun create(@Body body: TilawahRequest): Response<TilawahResponse>

    @PUT("tilawah/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: TilawahRequest): Response<TilawahResponse>

    @DELETE("tilawah/{id}")
    suspend fun delete(@Path("id") id: Int): Response<PesanResponse>
}