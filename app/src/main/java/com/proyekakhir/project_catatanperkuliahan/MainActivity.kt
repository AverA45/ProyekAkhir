package com.proyekakhir.project_catatanperkuliahan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.proyekakhir.project_catatanperkuliahan.data.Catatan
import com.proyekakhir.project_catatanperkuliahan.data.dataContohCatatan
import com.proyekakhir.project_catatanperkuliahan.ui.BerandaScreen
import com.proyekakhir.project_catatanperkuliahan.ui.DaftarCatatanScreen
import com.proyekakhir.project_catatanperkuliahan.ui.DetailCatatanScreen
import com.proyekakhir.project_catatanperkuliahan.ui.FormCatatanScreen
import com.proyekakhir.project_catatanperkuliahan.ui.ReferensiScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                AplikasiCatatan()
            }
        }
    }
}

@Composable
fun AplikasiCatatan() {
    val navController = rememberNavController()

    val catatan = remember {
        mutableStateListOf<Catatan>().apply {
            addAll(dataContohCatatan())
        }
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val routeSekarang = backStackEntry?.destination?.route

    fun bukaMenu(route: String) {
        navController.navigate(route) {
            popUpTo("beranda")
            launchSingleTop = true
        }
    }

    Scaffold(
        bottomBar = {
            if (routeSekarang in listOf("beranda", "daftar", "referensi")) {
                NavigationBar {
                    NavigationBarItem(
                        selected = routeSekarang == "beranda",
                        onClick = { bukaMenu("beranda") },
                        icon = {},
                        label = { Text("Beranda") }
                    )

                    NavigationBarItem(
                        selected = routeSekarang == "daftar",
                        onClick = { bukaMenu("daftar") },
                        icon = {},
                        label = { Text("Catatan") }
                    )

                    NavigationBarItem(
                        selected = routeSekarang == "referensi",
                        onClick = { bukaMenu("referensi") },
                        icon = {},
                        label = { Text("Referensi") }
                    )
                }
            }
        }
    ) { paddingDalam ->
        NavHost(
            navController = navController,
            startDestination = "beranda",
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingDalam)
        ) {
            composable("beranda") {
                BerandaScreen(
                    daftarCatatan = catatan,
                    onBukaCatatan = { bukaMenu("daftar") },
                    onBukaReferensi = { bukaMenu("referensi") },
                    onTambah = { navController.navigate("form/0") }
                )
            }

            composable("daftar") {
                DaftarCatatanScreen(
                    daftarCatatan = catatan,
                    onBukaDetail = { id ->
                        navController.navigate("detail/$id")
                    },
                    onTambah = {
                        navController.navigate("form/0")
                    }
                )
            }

            composable("referensi") {
                ReferensiScreen()
            }

            composable(
                route = "detail/{id}",
                arguments = listOf(
                    navArgument("id") { type = NavType.IntType }
                )
            ) { entry ->
                val id = entry.arguments?.getInt("id") ?: 0
                val dipilih = catatan.find { it.id == id }

                DetailCatatanScreen(
                    catatan = dipilih,
                    onKembali = { navController.popBackStack() },
                    onEdit = { navController.navigate("form/$id") },
                    onTandaiDipelajari = {
                        val index = catatan.indexOfFirst { it.id == id }
                        if (index >= 0) {
                            catatan[index] =
                                catatan[index].copy(sudahDipelajari = true)
                        }
                    }
                )
            }

            composable(
                route = "form/{id}",
                arguments = listOf(
                    navArgument("id") { type = NavType.IntType }
                )
            ) { entry ->
                val id = entry.arguments?.getInt("id") ?: 0
                val catatanAwal = catatan.find { it.id == id }

                FormCatatanScreen(
                    catatanAwal = catatanAwal,
                    onKembali = { navController.popBackStack() },
                    onSimpan = { hasil ->
                        if (id == 0) {
                            val idBaru =
                                (catatan.maxOfOrNull { it.id } ?: 0) + 1
                            catatan.add(hasil.copy(id = idBaru))
                        } else {
                            val index = catatan.indexOfFirst { it.id == id }
                            if (index >= 0) {
                                catatan[index] = hasil.copy(id = id)
                            }
                        }

                        navController.popBackStack()
                    }
                )
            }
        }
    }
}