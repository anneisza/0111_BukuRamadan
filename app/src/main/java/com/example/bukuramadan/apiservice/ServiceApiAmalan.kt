package com.example.bukuramadan.apiservice

import com.example.bukuramadan.modeldata.AmalanRequest
import com.example.bukuramadan.modeldata.AmalanResponse
import com.example.bukuramadan.modeldata.DaftarAmalanResponse
import com.example.bukuramadan.modeldata.PesanResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiAmalan {
    @GET("amalan")
    suspend fun getAll(
        @Query("search") search: String?,
        @Query("jenis_amalan") jenis: String?
    ): Response<DaftarAmalanResponse>

    @GET("amalan/{id}")
    suspend fun getById(@Path("id") id: Int): Response<AmalanResponse>

    @POST("amalan")
    suspend fun create(@Body body: AmalanRequest): Response<AmalanResponse>

    @PUT("amalan/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: AmalanRequest): Response<AmalanResponse>

    @DELETE("amalan/{id}")
    suspend fun delete(@Path("id") id: Int): Response<PesanResponse>
}