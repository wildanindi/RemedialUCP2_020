package com.example.remidiucp2.view.uicontroller


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.remidiucp2.viewmodel.provider.PenyediaViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

enum class Destinasi(val judul: String) {
    Home("Daftar Buku"),
    Entry("Tambah Buku")
}

@Composable
fun PengelolaHalaman(
    navController: NavHostController = rememberNavController()
) {
    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destinasi.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(route = Destinasi.Home.name) {
                HalamanHome(
                    onNavigateToEntry = {
                        navController.navigate(Destinasi.Entry.name)
                    }
                )
            }

            composable(route = Destinasi.Entry.name) {
                HalamanEntry(
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}