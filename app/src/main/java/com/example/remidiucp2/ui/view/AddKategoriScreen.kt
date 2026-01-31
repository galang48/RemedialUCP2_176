package com.example.remidiucp2.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidiucp2.data.Kategori
import com.example.remidiucp2.ui.PenyediaViewModel
import com.example.remidiucp2.viewmodel.ViewModelPerpustakaan
import kotlinx.coroutines.launch

@Composable
fun AddKategoriScreen(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ViewModelPerpustakaan = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    var nama by remember { mutableStateOf("") }
    var idInduk by remember { mutableStateOf("") }

    Scaffold { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Tambah Kategori", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama Kategori") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = idInduk,
                onValueChange = { idInduk = it },
                label = { Text("ID Induk (Opsional)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Button(
                onClick = {
                    coroutineScope.launch {
                        viewModel.tambahKategori(
                            Kategori(
                                nama = nama,
                                idInduk = idInduk.toLongOrNull()
                            )
                        )
                        navigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Simpan")
            }
        }
    }
}
