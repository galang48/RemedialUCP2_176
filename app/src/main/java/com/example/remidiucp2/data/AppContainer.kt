package com.example.remidiucp2.data

import android.content.Context
import com.example.remidiucp2.repository.RepositoryPerpustakaan

interface AppContainer {
    val repository: RepositoryPerpustakaan
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val repository: RepositoryPerpustakaan by lazy {
        RepositoryPerpustakaan(DatabasePerpustakaan.dapatkanDatabase(context))
    }
}
