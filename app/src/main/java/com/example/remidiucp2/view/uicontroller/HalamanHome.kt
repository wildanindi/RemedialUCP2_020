package com.example.remidiucp2.view.uicontroller



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidiucp2.room.Buku
import com.example.remidiucp2.viewmodel.HomeViewModel
import com.example.remidiucp2.viewmodel.provider.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHome(
    modifier: Modifier = Modifier,
    onNavigateToEntry: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val listBuku by viewModel.homeUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Daftar Buku") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToEntry) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah Buku")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listBuku.listBuku) { buku ->
                KartuBuku(buku = buku)
            }
        }
    }
}

@Composable
fun KartuBuku(buku: Buku) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = buku.title, style = MaterialTheme.typography.titleMedium)
            Text(text = "ID Kategori: ${buku.categoryId ?: "Tanpa Kategori"}", style = MaterialTheme.typography.bodySmall)
        }
    }
}