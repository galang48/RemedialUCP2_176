package com.example.remidiucp2.ui.navigasi

interface AlamatNavigasi {
    val route: String
    val titleRes: String
}

object DestinasiHome : AlamatNavigasi {
    override val route = "home"
    override val titleRes = "Beranda"
}

object DestinasiEntryKategori : AlamatNavigasi {
    override val route = "entry_kategori"
    override val titleRes = "Tambah Kategori"
}

object DestinasiEntryBuku : AlamatNavigasi {
    override val route = "entry_buku"
    override val titleRes = "Tambah Buku"
}
