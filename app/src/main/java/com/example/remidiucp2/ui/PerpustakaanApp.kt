package com.example.remidiucp2.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.remidiucp2.ui.navigasi.DestinasiEntryBuku
import com.example.remidiucp2.ui.navigasi.DestinasiEntryKategori
import com.example.remidiucp2.ui.navigasi.DestinasiHome
import com.example.remidiucp2.ui.view.AddBukuScreen
import com.example.remidiucp2.ui.view.AddKategoriScreen
import com.example.remidiucp2.ui.view.HomeScreen

@Composable
fun PerpustakaanApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntryBuku.route) },
                navigateToKategoriEntry = { navController.navigate(DestinasiEntryKategori.route) }
            )
        }
        composable(DestinasiEntryKategori.route) {
            AddKategoriScreen(
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(DestinasiEntryBuku.route) {
            AddBukuScreen(
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}
