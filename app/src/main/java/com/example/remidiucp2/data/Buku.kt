package com.example.remidiucp2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "buku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val judul: String,
    val idKategori: Long?,
    val sudahDihapus: Boolean = false,
    val dihapusPada: Long? = null
)
