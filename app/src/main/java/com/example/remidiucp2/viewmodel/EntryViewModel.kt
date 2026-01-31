package com.example.remidiucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidiucp2.repositori.RepositoriPerpustakaan
import com.example.remidiucp2.room.Buku
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EntryViewModel(private val repositori: RepositoriPerpustakaan) : ViewModel() {

    private val _uiState = MutableStateFlow<String>("")
    val uiState = _uiState.asStateFlow()

    fun validateAndSave(title: String, author: String, categoryId: Int?) {
        if (title.isBlank()) {
            _uiState.value = "Error: Judul tidak boleh kosong"
            return
        }
        if (author.isBlank()) {
            _uiState.value = "Error: Nama Penulis tidak boleh kosong"
            return
        }

        viewModelScope.launch {
            try {
                repositori.insertBuku(
                    Buku(
                        title = title,
                        author = author,
                        categoryId = categoryId
                    )
                )
                _uiState.value = "Sukses: Buku disimpan"
            } catch (e: Exception) {
                _uiState.value = "Gagal: ${e.message}"
            }
        }
    }
}