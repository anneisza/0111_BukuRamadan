package com.example.bukuramadan.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bukuramadan.AplikasiBukuRamadan
import com.example.bukuramadan.viewmodel.amalan.AmalanEditViewModel
import com.example.bukuramadan.viewmodel.amalan.AmalanEntryViewModel
import com.example.bukuramadan.viewmodel.amalan.AmalanHomeViewModel
import com.example.bukuramadan.viewmodel.auth.LoginViewModel
import com.example.bukuramadan.viewmodel.auth.RegisterViewModel
import com.example.bukuramadan.viewmodel.beranda.BerandaViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatDetailViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatEditUiState
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatEditViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatEntryViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatHomeViewModel
import com.example.bukuramadan.viewmodel.tilawah.TilawahEditViewModel
import com.example.bukuramadan.viewmodel.tilawah.TilawahEntryViewModel
import com.example.bukuramadan.viewmodel.tilawah.TilawahHomeViewModel

fun CreationExtras.aplikasiBukuRamadan(): AplikasiBukuRamadan =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiBukuRamadan

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiBukuRamadan().container.repositoryAuth) }
        initializer { RegisterViewModel(aplikasiBukuRamadan().container.repositoryAuth) }
        initializer {
            val c = aplikasiBukuRamadan().container
            BerandaViewModel(c.repositoryAuth, c.repositoryProfil)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            AmalanHomeViewModel(c.repositoryAmalan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            AmalanEntryViewModel(c.repositoryAmalan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            AmalanEditViewModel(this.createSavedStateHandle(), c.repositoryAmalan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            TilawahHomeViewModel(c.repositoryTilawah, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            TilawahEntryViewModel(c.repositoryTilawah, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            TilawahEditViewModel(this.createSavedStateHandle(), c.repositoryTilawah, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            PuasaSalatHomeViewModel(c.repositoryPuasaSalat, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            PuasaSalatDetailViewModel(
                this.createSavedStateHandle(),
                c.repositoryPuasaSalat,
                c.repositoryAuth
            )
        }

        initializer {
            val c = aplikasiBukuRamadan().container
            PuasaSalatEntryViewModel(c.repositoryPuasaSalat, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiBukuRamadan().container
            PuasaSalatEditViewModel(this.createSavedStateHandle(),c.repositoryPuasaSalat, c.repositoryAuth)
        }
    }
}