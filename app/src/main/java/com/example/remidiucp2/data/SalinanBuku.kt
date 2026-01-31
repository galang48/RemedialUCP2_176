package com.example.remidiucp2.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "salinan_buku",
    foreignKeys = [
        ForeignKey(
            entity = Buku::class,
            parentColumns = ["id"],
            childColumns = ["idBuku"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class SalinanBuku(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val idBuku: Long,
    val status: String
)
