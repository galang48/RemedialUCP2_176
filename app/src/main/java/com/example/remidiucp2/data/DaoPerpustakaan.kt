package com.example.remidiucp2.data

import androidx.room.*

@Dao
interface DaoPerpustakaan {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun tambahBuku(buku: Buku): Long

    @Update
    suspend fun perbaruiBuku(buku: Buku)

    @Query("SELECT * FROM buku WHERE id = :id")
    suspend fun ambilBuku(id: Long): Buku?

    @Query("SELECT * FROM kategori ORDER BY nama ASC")
    fun getAllKategori(): kotlinx.coroutines.flow.Flow<List<Kategori>>

    @Query("SELECT * FROM buku ORDER BY judul ASC")
    fun getAllBuku(): kotlinx.coroutines.flow.Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun tambahSalinanBuku(salinanBuku: SalinanBuku)

    @Query("SELECT * FROM salinan_buku WHERE idBuku = :idBuku")
    suspend fun ambilSalinanBuku(idBuku: Long): List<SalinanBuku>

    @Query("SELECT * FROM salinan_buku WHERE status = 'dipinjam' AND idBuku IN (SELECT id FROM buku WHERE idKategori = :idKategori)")
    suspend fun ambilSalinanDipinjamBerdasarkanKategori(idKategori: Long): List<SalinanBuku>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun tambahKategori(kategori: Kategori): Long

    @Update
    suspend fun perbaruiKategori(kategori: Kategori)

    @Delete
    suspend fun hapusKategori(kategori: Kategori)

    @Query("SELECT * FROM kategori WHERE id = :id")
    suspend fun ambilKategori(id: Long): Kategori?

    @Query("SELECT * FROM kategori WHERE idInduk = :idInduk")
    suspend fun ambilKategoriAnak(idInduk: Long): List<Kategori>

    @Insert
    suspend fun tambahLogAudit(logAudit: LogAudit)

    @Query("SELECT * FROM buku WHERE idKategori = :idKategori")
    suspend fun ambilBukuBerdasarkanKategori(idKategori: Long): List<Buku>

    @Query("""
        WITH RECURSIVE CategoryHierarchy AS (
            SELECT id FROM kategori WHERE id = :idKategoriInduk
            UNION ALL
            SELECT c.id FROM kategori c
            INNER JOIN CategoryHierarchy ch ON c.idInduk = ch.id
        )
        SELECT * FROM buku WHERE idKategori IN (SELECT id FROM CategoryHierarchy) AND sudahDihapus = 0
    """)
    suspend fun ambilBukuBerdasarkanKategoriRekursif(idKategoriInduk: Long): List<Buku>

    @Query("UPDATE buku SET sudahDihapus = 1, dihapusPada = :waktu WHERE idKategori = :idKategori")
    suspend fun hapusBukuSoftBerdasarkanKategori(idKategori: Long, waktu: Long)

    @Query("UPDATE buku SET idKategori = NULL WHERE idKategori = :idKategori")
    suspend fun lepasBukuDariKategori(idKategori: Long)
}
