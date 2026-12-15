package com.example.bukuramadan.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bukuramadan.uicontroller.route.DestinasiRegister
import com.example.bukuramadan.view.auth.HalamanRegister

@Composable
fun PetaNavigasi(
    startDestination: String,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(DestinasiRegister.route) {
            HalamanRegister(
                // TODO fitur Login: arahkan ke DestinasiLogin
                onRegisterBerhasil = { },
                onKeLogin = { }
            )
        }
    }
}