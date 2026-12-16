package com.example.bukuramadan.repositori

import android.content.Context
import com.example.bukuramadan.R
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.Response
import java.io.IOException

sealed class HasilApi<out T> {
    data class Sukses<T>(val data: T) : HasilApi<T>()

    data class Gagal(
        val pesan: String,
        val kode: Int = 0,
        val galatField: Map<String, List<String>> = emptyMap()
    ) : HasilApi<Nothing>() {
        val tokenTidakValid: Boolean get() = kode == 401

        val pesanLengkap: String
            get() = galatField.values.flatten().distinct().joinToString("\n").ifBlank { pesan }
    }
}

@Serializable
private data class GalatField(val field: String = "", val message: String = "")

@Serializable
private data class BodyGalat(
    val message: String? = null,
    val errors: List<GalatField> = emptyList()
)

private val jsonGalat = Json { ignoreUnknownKeys = true }

suspend fun <T> panggilApi(
    context: Context,
    block: suspend () -> Response<T>)
: HasilApi<T> {
    return try {
        val res = block()
        if (res.isSuccessful) {
            val body = res.body()
            if (body != null) HasilApi.Sukses(body)
            else HasilApi.Gagal(context.getString(R.string.hasil_api_gagal), res.code())
        } else {
            val galat = res.errorBody()?.string()?.let {
                runCatching { jsonGalat.decodeFromString<BodyGalat>(it) }.getOrNull()
            }
            HasilApi.Gagal(
                pesan = galat?.message ?: context.getString(R.string.galat_tidak_diketahui),
                kode = res.code(),
                galatField = galat?.errors.orEmpty()
                    .groupBy({ it.field.ifBlank { context.getString(R.string.umum) } }, { it.message })
            )
        }
    } catch (e: CancellationException){
        throw e
    } catch (e: IOException) {
        HasilApi.Gagal(context.getString(R.string.gagal_terhubung_server))
    } catch (e: Exception) {
        HasilApi.Gagal(e.message ?: context.getString(R.string.kesalahan_sistem))
    }
}