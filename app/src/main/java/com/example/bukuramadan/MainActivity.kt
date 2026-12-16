package com.example.bukuramadan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.bukuramadan.ui.theme.BukuRamadanTheme
import com.example.bukuramadan.uicontroller.PetaNavigasi
import com.example.bukuramadan.uicontroller.route.DestinasiBeranda
import com.example.bukuramadan.uicontroller.route.DestinasiLogin
import com.example.bukuramadan.uicontroller.route.DestinasiRegister

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as AplikasiBukuRamadan
        val start = if (app.container.repositoryAuth.sudahLogin())
            DestinasiBeranda.route else DestinasiLogin.route
        setContent {
            BukuRamadanTheme {
                Surface(Modifier.fillMaxSize()) {
                    PetaNavigasi(startDestination = start)
                }
            }
        }
    }
}