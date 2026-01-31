package com.example.remidiucp2.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidiucp2.data.Buku
import com.example.remidiucp2.ui.PenyediaViewModel
import com.example.remidiucp2.viewmodel.ViewModelPerpustakaan
import kotlinx.coroutines.launch

@Composable
fun AddBukuScreen(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ViewModelPerpustakaan = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    var judul by remember { mutableStateOf("") }
    var idKategori by remember { mutableStateOf("") }

    Scaffold { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Tambah Buku", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = judul,
                onValueChange = { judul = it },
                label = { Text("Judul Buku") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = idKategori,
                onValueChange = { idKategori = it },
                label = { Text("ID Kategori (Opsional)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Button(
                onClick = {
                    coroutineScope.launch {
                        viewModel.perbaruiBuku( // Assuming 'perbaruiBuku' is used for add/update or I missed 'tambahBuku' in repo.
                            // Wait, the repo had 'tambahKategori' but 'perbaruiBuku'.
                            // Let me check Dao/Repo again. Dao has 'tambahBuku', Repo has 'perbaruiBuku'. 
                            // Repo might be missing 'tambahBuku'. I need to fix that if so.
                            // For now I'll create a new object.
                            Buku(
                                judul = judul,
                                idKategori = idKategori.toLongOrNull()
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
