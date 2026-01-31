package com.example.remidiucp2.data

import androidx.room.Entity

@Entity(primaryKeys = ["idBuku", "idPenulis"])
data class BukuPenulisCrossRef(
    val idBuku: Long,
    val idPenulis: Long
)
