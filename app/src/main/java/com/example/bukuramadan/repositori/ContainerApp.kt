package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.apiservice.ServiceApiAuth
import com.example.bukuramadan.apiservice.ServiceApiProfil
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import com.example.bukuramadan.apiservice.ServiceApiAmalan
import com.example.bukuramadan.apiservice.ServiceApiTilawah
import com.example.bukuramadan.apiservice.ServiceApiPuasaSalat

interface ContainerApp {
    val tokenManager: TokenManager
    val repositoryAuth: RepositoryAuth
    val repositoryProfil: RepositoryProfil
    val repositoryAmalan: RepositoryAmalan
    val repositoryTilawah: RepositoryTilawah
    val repositoryPuasaSalat: RepositoryPuasaSalat
}

class DefaultContainerApp(private  val context: Context) : ContainerApp {
    // HP fisik: ganti dengan IP laptop (contoh 192.168.1.5). Emulator: 10.0.2.2
    private val baseUrl = "http://10.112.33.220:1709/"

    override val tokenManager = TokenManager(context)

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
    }

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private fun buatRetrofit(klien: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(klien)
            .build()

    private val klienPolos = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .addInterceptor(logging)
        .build()

    private val retrofitPolos = buatRetrofit(klienPolos)

    private val serviceAuth: ServiceApiAuth by lazy {
        retrofitPolos.create(ServiceApiAuth::class.java)
    }

    private val klien = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .addInterceptor(AuthInterceptor(tokenManager))
        .authenticator(TokenAuthenticator(tokenManager, serviceAuth))
        .addNetworkInterceptor(logging)
        .build()

    private val retrofit= buatRetrofit(klien)

    private val serviceProfil: ServiceApiProfil by lazy {
        retrofit.create(ServiceApiProfil::class.java)
    }

    private val serviceAmalan: ServiceApiAmalan by lazy {
        retrofit.create(ServiceApiAmalan::class.java)
    }

    private val serviceTilawah: ServiceApiTilawah by lazy {
        retrofit.create(ServiceApiTilawah::class.java)
    }

    private val servicePuasaSalat: ServiceApiPuasaSalat by lazy {
        retrofit.create(ServiceApiPuasaSalat::class.java)
    }

    override val repositoryAuth: RepositoryAuth by lazy {
        RepositoryAuth(context,serviceAuth, tokenManager)
    }

    override val repositoryProfil: RepositoryProfil by lazy {
        RepositoryProfil(context, serviceProfil)
    }

    override val repositoryAmalan: RepositoryAmalan by lazy {
        RepositoryAmalan(context,serviceAmalan)
    }

    override val repositoryTilawah: RepositoryTilawah by lazy {
        RepositoryTilawah(context, serviceTilawah)
    }

    override val repositoryPuasaSalat: RepositoryPuasaSalat by lazy {
        RepositoryPuasaSalat(context,servicePuasaSalat)
    }
}