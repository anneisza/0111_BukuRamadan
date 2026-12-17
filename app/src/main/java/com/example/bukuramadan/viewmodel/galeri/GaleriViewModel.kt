package com.example.bukuramadan.viewmodel.galeri

import androidx.lifecycle.ViewModel
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.util.Konfig
import com.example.bukuramadan.util.Tanggal

class GaleriViewModel(repoAuth: RepositoryAuth) : ViewModel() {
    val url: String = Konfig.urlGaleri(
        idUser = repoAuth.idUser(),
        tahun = Tanggal.hariIni().take(4).toInt()
    )
}