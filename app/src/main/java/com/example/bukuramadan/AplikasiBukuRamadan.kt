package com.example.bukuramadan

import android.app.Application
import com.example.bukuramadan.repositori.ContainerApp
import com.example.bukuramadan.repositori.DefaultContainerApp

class AplikasiBukuRamadan : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp(this)
    }
}