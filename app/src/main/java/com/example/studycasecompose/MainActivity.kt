// File: MainActivity.kt
package com.example.studycasecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studycasecompose.screens.DetailScreen
import com.example.studycasecompose.screens.LoginScreen
import com.example.studycasecompose.screens.RegistrationScreen
import com.example.studycasecompose.ui.theme.StudyCaseComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyCaseComposeTheme {
                AppNavigation()
            }
        }
    }
}

// 1. Definisikan Rute Navigasi dengan Benar
sealed class Routes(val route: String) {
    data object Login : Routes("login_screen")
    data object Daftar : Routes("daftar_screen")

    // Mendefinisikan rute Detail untuk menerima argumen
    data object Detail : Routes("detail_screen/{nim}/{nama}") {
        // Fungsi pembantu untuk membuat rute dengan data yang akan dikirim
        fun createRoute(nim: String, nama: String) = "detail_screen/$nim/$nama"
    }
}

// 2. Buat Pengelola Navigasi (NavHost) dengan Benar
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {
        // Rute untuk Login
        composable(Routes.Login.route) {
            LoginScreen(navController = navController)
        }

        // Rute untuk Pendaftaran
        composable(Routes.Daftar.route) {
            RegistrationScreen(navController = navController)
        }

        // Rute untuk Detail (dengan definisi argumen)
        composable(
            route = Routes.Detail.route,
            arguments = listOf(
                navArgument("nim") { type = NavType.StringType },
                navArgument("nama") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Ambil argumen dari tumpukan navigasi
            val nim = backStackEntry.arguments?.getString("nim") ?: "Tidak ada NIM"
            val nama = backStackEntry.arguments?.getString("nama") ?: "Tidak ada Nama"

            // Kirim data yang diterima ke DetailScreen
            DetailScreen(navController = navController, nim = nim, nama = nama)
        }
    }
}
