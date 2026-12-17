package com.example.bukuramadan.uicontroller

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.bukuramadan.view.auth.HalamanLogin
import com.example.bukuramadan.view.auth.HalamanRegister
import com.example.bukuramadan.view.beranda.HalamanBeranda
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.bukuramadan.uicontroller.route.DestinasiAmalan
import com.example.bukuramadan.uicontroller.route.DestinasiBeranda
import com.example.bukuramadan.uicontroller.route.DestinasiCeramah
import com.example.bukuramadan.uicontroller.route.DestinasiLogin
import com.example.bukuramadan.uicontroller.route.DestinasiProfil
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalat
import com.example.bukuramadan.uicontroller.route.DestinasiRegister
import com.example.bukuramadan.uicontroller.route.DestinasiTilawah
import com.example.bukuramadan.view.komponen.BottomBarUtama
import com.example.bukuramadan.view.komponen.TopBarUtama
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.bukuramadan.uicontroller.route.DestinasiAmalanEdit
import com.example.bukuramadan.uicontroller.route.DestinasiAmalanEntry
import com.example.bukuramadan.view.amalan.HalamanAmalanEdit
import com.example.bukuramadan.view.amalan.HalamanAmalanEntry
import com.example.bukuramadan.view.amalan.HalamanAmalanHome
import com.example.bukuramadan.uicontroller.route.DestinasiTilawahEdit
import com.example.bukuramadan.uicontroller.route.DestinasiTilawahEntry
import com.example.bukuramadan.view.tilawah.HalamanTilawahEdit
import com.example.bukuramadan.view.tilawah.HalamanTilawahEntry
import com.example.bukuramadan.view.tilawah.HalamanTilawahHome
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalatDetail
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalatEdit
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalatEntry
import com.example.bukuramadan.view.puasasalat.HalamanPuasaSalatDetail
import com.example.bukuramadan.view.puasasalat.HalamanPuasaSalatEdit
import com.example.bukuramadan.view.puasasalat.HalamanPuasaSalatEntry
import com.example.bukuramadan.view.puasasalat.HalamanPuasaSalatHome
import com.example.bukuramadan.uicontroller.route.DestinasiCeramahDetail
import com.example.bukuramadan.uicontroller.route.DestinasiCeramahEdit
import com.example.bukuramadan.uicontroller.route.DestinasiCeramahEntry
import com.example.bukuramadan.view.ceramah.HalamanCeramahDetail
import com.example.bukuramadan.view.ceramah.HalamanCeramahEdit
import com.example.bukuramadan.view.ceramah.HalamanCeramahEntry
import com.example.bukuramadan.view.ceramah.HalamanCeramahHome
import com.example.bukuramadan.view.profil.HalamanProfil

@Composable
fun PetaNavigasi(
    startDestination: String,
    navController: NavHostController = rememberNavController()
) { val entriSekarang by navController.currentBackStackEntryAsState()
    val rute = entriSekarang?.destination?.route

    val tampilBar = rute != null &&
            rute != DestinasiLogin.route &&
            rute != DestinasiRegister.route
    val tampilProfil = rute != null &&
            rute != DestinasiProfil.route &&
            !rute.startsWith(DestinasiProfil.route + "/")
    val keLogin: () -> Unit = {
        navController.navigate(DestinasiLogin.route) { popUpTo(0) { inclusive = true } }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            if (tampilBar) {
                TopBarUtama(
                    tampilProfil = tampilProfil,
                    onLogo = {
                        navController.navigate(DestinasiBeranda.route) {
                            popUpTo(DestinasiBeranda.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    onProfil = {
                        navController.navigate(DestinasiProfil.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (tampilBar) {
                BottomBarUtama(
                    ruteSekarang = rute,
                    onPilih = { tujuan ->
                        navController.navigate(tujuan) {
                            popUpTo(DestinasiBeranda.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ){ padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding)
        ) {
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

            composable(DestinasiPuasaSalat.route) {
                HalamanPuasaSalatHome(
                    onTambah = { navController.navigate(DestinasiPuasaSalatEntry.route) },
                    onDetail = { id -> navController.navigate(DestinasiPuasaSalatDetail.buatRoute(id)) },
                    onEdit = { id -> navController.navigate(DestinasiPuasaSalatEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiPuasaSalatEntry.route) {
                HalamanPuasaSalatEntry(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiPuasaSalatDetail.routeWithArgs,
                arguments = listOf(navArgument(DestinasiPuasaSalatDetail.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanPuasaSalatDetail(
                    onKembali = { navController.popBackStack() },
                    onEdit = { id -> navController.navigate(DestinasiPuasaSalatEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiPuasaSalatEdit.routeWithArgs,
                arguments = listOf(navArgument(DestinasiPuasaSalatEdit.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanPuasaSalatEdit(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiCeramah.route) {
                HalamanCeramahHome(
                    onTambah = { navController.navigate(DestinasiCeramahEntry.route) },
                    onDetail = { id -> navController.navigate(DestinasiCeramahDetail.buatRoute(id)) },
                    onEdit = { id -> navController.navigate(DestinasiCeramahEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiCeramahEntry.route) {
                HalamanCeramahEntry(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiCeramahDetail.routeWithArgs,
                arguments = listOf(navArgument(DestinasiCeramahDetail.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanCeramahDetail(
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(DestinasiCeramahEntry.route) },
                    onEdit = { id -> navController.navigate(DestinasiCeramahEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiCeramahEdit.routeWithArgs,
                arguments = listOf(navArgument(DestinasiCeramahEdit.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanCeramahEdit(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiTilawah.route) {
                HalamanTilawahHome(
                    onTambah = { navController.navigate(DestinasiTilawahEntry.route) },
                    onEdit = { id -> navController.navigate(DestinasiTilawahEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiTilawahEntry.route) {
                HalamanTilawahEntry(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiTilawahEdit.routeWithArgs,
                arguments = listOf(navArgument(DestinasiTilawahEdit.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanTilawahEdit(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiAmalan.route) {
                HalamanAmalanHome(
                    onTambah = { navController.navigate(DestinasiAmalanEntry.route) },
                    onEdit = { id -> navController.navigate(DestinasiAmalanEdit.buatRoute(id)) },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiAmalanEntry.route) {
                HalamanAmalanEntry(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(
                route = DestinasiAmalanEdit.routeWithArgs,
                arguments = listOf(navArgument(DestinasiAmalanEdit.ID_ARG) { type = NavType.IntType })
            ) {
                HalamanAmalanEdit(
                    onKembali = { navController.popBackStack() },
                    onBerhasil = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }
            composable(DestinasiProfil.route) {
                HalamanProfil(
                    onKembali = { navController.popBackStack() },
                    onKeLogin = keLogin
                )
            }

        }
    }
}