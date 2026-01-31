package com.example.remidiucp2.repository

import androidx.room.withTransaction
import com.example.remidiucp2.data.DatabasePerpustakaan
import com.example.remidiucp2.data.LogAudit
import com.example.remidiucp2.data.Buku
import com.example.remidiucp2.data.Kategori

class RepositoryPerpustakaan(private val db: DatabasePerpustakaan) {
    private val dao = db.daoPerpustakaan()

    suspend fun tambahKategori(kategori: Kategori) {
        if (kategori.nama.isBlank()) {
            throw IllegalArgumentException("Nama kategori tidak boleh kosong")
        }
        if (kategori.idInduk != null) {
            var idIndukSaatIni = kategori.idInduk
            while (idIndukSaatIni != null) {
                if (idIndukSaatIni == kategori.id) {
                    throw IllegalArgumentException("Referensi siklik terdeteksi")
                }
                val induk = dao.ambilKategori(idIndukSaatIni)
                idIndukSaatIni = induk?.idInduk
            }
        }
        dao.tambahKategori(kategori)
    }

    suspend fun tambahBuku(buku: Buku) {
        if (buku.judul.isBlank()) {
            throw IllegalArgumentException("Judul buku tidak boleh kosong")
        }
        dao.tambahBuku(buku)
    }

    suspend fun perbaruiBuku(buku: Buku) {
        if (buku.judul.isBlank()) {
            throw IllegalArgumentException("Judul buku tidak boleh kosong")
        }
        db.withTransaction {
            val bukuLama = dao.ambilBuku(buku.id)
            if (bukuLama != null) {
                dao.tambahLogAudit(
                    LogAudit(
                        namaTabel = "buku",
                        idRekaman = buku.id,
                        dataSebelum = bukuLama.toString(),
                        dataSesudah = buku.toString(),
                        waktu = System.currentTimeMillis()
                    )
                )
                dao.perbaruiBuku(buku)
            }
        }
    }

    suspend fun hapusKategori(idKategori: Long, hapusBuku: Boolean) {
        db.withTransaction {
            val kategori = dao.ambilKategori(idKategori) ?: return@withTransaction
            val salinanDipinjam = dao.ambilSalinanDipinjamBerdasarkanKategori(idKategori)

            if (salinanDipinjam.isNotEmpty()) {
                throw IllegalStateException("Tidak dapat menghapus kategori dengan buku yang sedang dipinjam")
            }

            val waktu = System.currentTimeMillis()

            dao.tambahLogAudit(
                LogAudit(
                    namaTabel = "kategori",
                    idRekaman = idKategori,
                    dataSebelum = kategori.toString(),
                    dataSesudah = null,
                    waktu = waktu
                )
            )

            if (hapusBuku) {
                val daftarBuku = dao.ambilBukuBerdasarkanKategori(idKategori)
                daftarBuku.forEach { buku ->
                    dao.tambahLogAudit(
                        LogAudit(
                            namaTabel = "buku",
                            idRekaman = buku.id,
                            dataSebelum = buku.toString(),
                            dataSesudah = buku.copy(sudahDihapus = true, dihapusPada = waktu).toString(),
                            waktu = waktu
                        )
                    )
                }
                dao.hapusBukuSoftBerdasarkanKategori(idKategori, waktu)
            } else {
                val daftarBuku = dao.ambilBukuBerdasarkanKategori(idKategori)
                daftarBuku.forEach { buku ->
                    dao.tambahLogAudit(
                        LogAudit(
                            namaTabel = "buku",
                            idRekaman = buku.id,
                            dataSebelum = buku.toString(),
                            dataSesudah = buku.copy(idKategori = null).toString(),
                            waktu = waktu
                        )
                    )
                }
                dao.lepasBukuDariKategori(idKategori)
            }

            dao.hapusKategori(kategori)
        }
    }

    suspend fun cariBukuRekursif(idKategori: Long): List<Buku> {
        return dao.ambilBukuBerdasarkanKategoriRekursif(idKategori)
    }

    fun getAllKategori() = dao.getAllKategori()
    fun getAllBuku() = dao.getAllBuku()
}
