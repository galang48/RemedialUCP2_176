package com.example.remidiucp2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nama: String,
    val idInduk: Long?
)
