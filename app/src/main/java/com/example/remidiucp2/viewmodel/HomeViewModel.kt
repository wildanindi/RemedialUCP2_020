package com.example.remidiucp2.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidiucp2.repositori.RepositoriPerpustakaan
import com.example.remidiucp2.room.Buku
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val listBuku: List<Buku> = listOf(),
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMessage: String = ""
)

class HomeViewModel(private val repositori: RepositoriPerpustakaan) : ViewModel() {

    private val _homeUiState = MutableStateFlow(HomeUiState())
    val homeUiState: StateFlow<HomeUiState> = _homeUiState.asStateFlow()

    init {
        fetchBuku()
    }

    fun fetchBuku() {
        viewModelScope.launch {
            _homeUiState.value = HomeUiState(isLoading = true)

            try {
                val dataBuku = repositori.getAllBooks()

                _homeUiState.value = HomeUiState(
                    listBuku = dataBuku,
                    isLoading = false
                )
            } catch (e: Exception) {
                _homeUiState.value = HomeUiState(
                    isLoading = false,
                    isError = true,
                    errorMessage = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}