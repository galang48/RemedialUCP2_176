package com.example.remidiucp2.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remidiucp2.PerpustakaanApplication
import com.example.remidiucp2.viewmodel.ViewModelPerpustakaan

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            ViewModelPerpustakaan(aplikasiPerpustakaan().container.repository)
        }
    }
}

fun CreationExtras.aplikasiPerpustakaan(): PerpustakaanApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PerpustakaanApplication)
