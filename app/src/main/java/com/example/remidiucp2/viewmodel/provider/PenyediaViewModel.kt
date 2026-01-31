package com.example.remidiucp2.viewmodel.provider


import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remidiucp2.repositori.ContainerApp
import com.example.remidiucp2.viewmodel.EntryViewModel
import com.example.remidiucp2.viewmodel.HomeViewModel

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(aplikasiPerpus().repository)
        }
        initializer {
            EntryViewModel(aplikasiPerpus().repository)
        }
    }
}

fun CreationExtras.aplikasiPerpus(): ContainerApp =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ContainerApp)