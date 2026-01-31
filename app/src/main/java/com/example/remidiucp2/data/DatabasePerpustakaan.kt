package com.example.remidiucp2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Buku::class, SalinanBuku::class, Penulis::class, Kategori::class, LogAudit::class, BukuPenulisCrossRef::class],
    version = 1,
    exportSchema = false
)
abstract class DatabasePerpustakaan : RoomDatabase() {
    abstract fun daoPerpustakaan(): DaoPerpustakaan

    companion object {
        @Volatile
        private var INSTANCE: DatabasePerpustakaan? = null

        fun dapatkanDatabase(context: Context): DatabasePerpustakaan {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabasePerpustakaan::class.java,
                    "database_perpustakaan"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
