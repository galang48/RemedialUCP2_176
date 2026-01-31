package com.example.remidiucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidiucp2.data.Kategori
import com.example.remidiucp2.data.Buku
import com.example.remidiucp2.repository.RepositoryPerpustakaan
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.asStateFlow

class ViewModelPerpustakaan(private val repository: RepositoryPerpustakaan) : ViewModel() {

    val uiStateKategori = repository.getAllKategori()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val uiStateKategori = repository.getAllKategori()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _kategoriDipilih = kotlinx.coroutines.flow.MutableStateFlow<Kategori?>(null)
    val kategoriDipilih = _kategoriDipilih.asStateFlow()

    private val _listBuku = kotlinx.coroutines.flow.MutableStateFlow<List<Buku>>(emptyList())
    val uiStateBuku = _listBuku.asStateFlow()

    init {
        // Default: Load all books
        viewModelScope.launch {
            repository.getAllBuku().collect { _listBuku.value = it }
        }
    }

    fun pilihKategori(kategori: Kategori?) {
        _kategoriDipilih.value = kategori
        viewModelScope.launch {
            if (kategori == null) {
                repository.getAllBuku().collect { _listBuku.value = it }
            } else {
                _listBuku.value = repository.cariBukuRekursif(kategori.id)
            }
        }
    }

    fun tambahKategori(kategori: Kategori) {
        viewModelScope.launch {
            try {
                repository.tambahKategori(kategori)
            } catch (e: Exception) {
            }
        }
    }

    fun tambahBuku(buku: Buku) {
        viewModelScope.launch {
            try {
                repository.tambahBuku(buku)
            } catch (e: Exception) {
            }
        }
    }

    fun hapusKategori(idKategori: Long, hapusBuku: Boolean) {
        viewModelScope.launch {
            try {
                repository.hapusKategori(idKategori, hapusBuku)
            } catch (e: Exception) {
            }
        }
    }
}
