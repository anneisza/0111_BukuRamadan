package com.example.bukuramadan.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class BerkasHelper(context: Context) {
    private val appContext = context.applicationContext
    private val folder = File(appContext.cacheDir, "unggah").apply { mkdirs() }

    suspend fun buatPartFoto(uri: Uri, namaField: String): MultipartBody.Part? =
        withContext(Dispatchers.IO) {
            val file = siapkanFile(uri) ?: return@withContext null
            val mime = when (file.extension) {
                "png" -> "image/png"
                "webp" -> "image/webp"
                else -> "image/jpeg"
            }
            MultipartBody.Part.createFormData(
                namaField,
                file.name,
                file.asRequestBody(mime.toMediaType())
            )
        }

    private fun siapkanFile(uri: Uri): File? {
        return try {
            bersihkanFileLama()
            val stempel = System.currentTimeMillis()
            val asli = File(folder, "asli_$stempel")

            val input = appContext.contentResolver.openInputStream(uri) ?: return null
            input.use { masuk -> asli.outputStream().use { keluar -> masuk.copyTo(keluar) } }

            val ekstensi = when (appContext.contentResolver.getType(uri)) {
                "image/jpeg" -> "jpg"
                "image/png" -> "png"
                "image/webp" -> "webp"
                else -> null
            }

            if (ekstensi != null && asli.length() <= BATAS_BYTE) {
                val hasil = File(folder, "foto_$stempel.$ekstensi")
                asli.copyTo(hasil, overwrite = true)
                asli.delete()
                hasil
            } else {
                kompres(asli, stempel)
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun kompres(asli: File, stempel: Long): File? {
        val ukuran = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(asli.absolutePath, ukuran)
        if (ukuran.outWidth <= 0 || ukuran.outHeight <= 0) return null

        var skala = 1
        while (maxOf(ukuran.outWidth, ukuran.outHeight) / skala > SISI_MAKS) skala *= 2

        var bitmap = BitmapFactory.decodeFile(
            asli.absolutePath,
            BitmapFactory.Options().apply { inSampleSize = skala }
        ) ?: return null

        val derajat = try {
            when (
                ExifInterface(asli.absolutePath)
                    .getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
            ) {
                ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                else -> 0f
            }
        } catch (e: Exception) {
            0f
        }
        if (derajat != 0f) {
            val matriks = Matrix().apply { postRotate(derajat) }
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matriks, true)
        }

        val hasil = File(folder, "foto_$stempel.jpg")
        for (kualitas in listOf(85, 70, 55)) {
            hasil.outputStream().use { bitmap.compress(Bitmap.CompressFormat.JPEG, kualitas, it) }
            if (hasil.length() <= BATAS_BYTE) {
                asli.delete()
                return hasil
            }
        }
        return null
    }

    private fun bersihkanFileLama() {
        val batas = System.currentTimeMillis() - 60 * 60 * 1000
        folder.listFiles()?.filter { it.lastModified() < batas }?.forEach { it.delete() }
    }

    private companion object {
        const val BATAS_BYTE = 4L * 1024 * 1024
        const val SISI_MAKS = 1920
    }
}