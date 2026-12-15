package com.example.bukuramadan.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bukuramadan.AplikasiBukuRamadan
import com.example.bukuramadan.viewmodel.auth.RegisterViewModel

fun CreationExtras.aplikasiBukuRamadan(): AplikasiBukuRamadan =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiBukuRamadan

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { RegisterViewModel(aplikasiBukuRamadan().container.repositoryAuth) }
    }
}