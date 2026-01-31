package com.example.remidiucp2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "log_audit")
data class LogAudit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val namaTabel: String,
    val idRekaman: Long,
    val dataSebelum: String?,
    val dataSesudah: String?,
    val waktu: Long
)
