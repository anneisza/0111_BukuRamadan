package com.example.bukuramadan.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bukuramadan.uicontroller.route.DestinasiBeranda
import com.example.bukuramadan.uicontroller.route.DestinasiLogin
import com.example.bukuramadan.uicontroller.route.DestinasiRegister
import com.example.bukuramadan.view.auth.HalamanLogin
import com.example.bukuramadan.view.auth.HalamanRegister
import com.example.bukuramadan.view.beranda.HalamanBeranda

@Composable
fun PetaNavigasi(
    startDestination: String,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(DestinasiLogin.route) {
            HalamanLogin(
                onLoginBerhasil = {
                    navController.navigate(DestinasiBeranda.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                },
                onKeRegister = { navController.navigate(DestinasiRegister.route) }
            )
        }
        composable(DestinasiRegister.route) {
            HalamanRegister(
                onRegisterBerhasil = { navController.popBackStack() },
                onKeLogin = { navController.popBackStack() }
            )
        }
        composable(DestinasiBeranda.route) {
            HalamanBeranda(
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}