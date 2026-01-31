package com.example.remidiucp2.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidiucp2.data.Buku
import com.example.remidiucp2.data.Kategori
import com.example.remidiucp2.ui.PenyediaViewModel
import com.example.remidiucp2.ui.navigasi.DestinasiEntryBuku
import com.example.remidiucp2.ui.navigasi.DestinasiEntryKategori
import com.example.remidiucp2.viewmodel.ViewModelPerpustakaan

@Composable
fun HomeScreen(
    navigateToItemEntry: () -> Unit,
    navigateToKategoriEntry: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ViewModelPerpustakaan = viewModel(factory = PenyediaViewModel.Factory)
) {
    val listKategori by viewModel.uiStateKategori.collectAsState()
    val listBuku by viewModel.uiStateBuku.collectAsState()
    val kategoriDipilih by viewModel.kategoriDipilih.collectAsState()

    var showDeleteDialog by remember { mutableStateOf(false) }
    var kategoriToDelete by remember { mutableStateOf<Kategori?>(null) }

    Scaffold(
        floatingActionButton = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                FloatingActionButton(onClick = navigateToKategoriEntry) {
                    Text("Kat")
                }
                FloatingActionButton(onClick = navigateToItemEntry) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah Buku")
                }
            }
        }
    ) { innerPadding ->
        BodyHome(
            listKategori = listKategori,
            listBuku = listBuku,
            kategoriDipilih = kategoriDipilih,
            onKategoriClick = { viewModel.pilihKategori(it) },
            onDeleteClick = {
                kategoriToDelete = it
                showDeleteDialog = true
            },
            modifier = modifier.padding(innerPadding)
        )

        if (showDeleteDialog && kategoriToDelete != null) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Hapus Kategori?") },
                text = { Text("Kategori '${kategoriToDelete?.nama}' mungkin memiliki buku. Pilih aksi penghapusan.") },
                confirmButton = {
                    Button(
                        onClick = {
                            kategoriToDelete?.let { viewModel.hapusKategori(it.id, hapusBuku = true) }
                            showDeleteDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Hapus + Buku")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            kategoriToDelete?.let { viewModel.hapusKategori(it.id, hapusBuku = false) }
                            showDeleteDialog = false
                        }
                    ) {
                        Text("Hanya Kategori")
                    }
                }
            )
        }
    }
}

@Composable
fun BodyHome(
    listKategori: List<Kategori>,
    listBuku: List<Buku>,
    kategoriDipilih: Kategori?,
    onKategoriClick: (Kategori?) -> Unit,
    onDeleteClick: (Kategori) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Daftar Kategori",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            if (kategoriDipilih != null) {
                TextButton(onClick = { onKategoriClick(null) }) {
                    Text("Tampilkan Semua Buku")
                }
            }
        }
        if (listKategori.isEmpty()) {
            item { Text(text = "Belum ada kategori.") }
        } else {
            items(listKategori) { kategori ->
                CardKategori(
                    kategori = kategori,
                    isDipilih = kategori.id == kategoriDipilih?.id,
                    onClick = { onKategoriClick(kategori) },
                    onDelete = { onDeleteClick(kategori) }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (kategoriDipilih == null) "Semua Buku" else "Buku di '${kategoriDipilih.nama}' (dan sub-kategori)",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        if (listBuku.isEmpty()) {
            item { Text(text = "Belum ada buku.") }
        } else {
            items(listBuku) { buku ->
                CardBuku(buku = buku)
            }
        }
    }
}

@Composable
fun CardKategori(
    kategori: Kategori,
    isDipilih: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDipilih) 8.dp else 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDipilih) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = kategori.nama, fontWeight = FontWeight.Bold)
                if (kategori.idInduk != null) {
                    Text(text = "ID Induk: ${kategori.idInduk}", style = MaterialTheme.typography.bodySmall)
                }
            }
            IconButton(onClick = onDelete) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Hapus Kategori", tint = Color.Red)
            }
        }
    }
}

@Composable
fun CardBuku(buku: Buku) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = buku.judul, fontWeight = FontWeight.Bold)
            Text(text = "Kategori ID: ${buku.idKategori ?: "Tanpa Kategori"}")
        }
    }
}
