package com.example.bukuramadan.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

object KameraGaleri {
    fun buatUriKamera(context: Context): Uri {
        val folder = File(context.cacheDir, "kamera").apply { mkdirs() }
        val file = File(folder, "kamera_${System.currentTimeMillis()}.jpg").apply { createNewFile() }
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }
}