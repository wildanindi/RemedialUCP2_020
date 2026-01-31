package com.example.remidiucp2.repositori

import com.example.remidiucp2.room.Buku
import com.example.remidiucp2.room.Kategori
import com.example.remidiucp2.room.PerpustakaanDao

class RepositoriPerpustakaan(private val dao: PerpustakaanDao) {

    suspend fun insertBuku(buku: Buku) = dao.insertBuku(buku)

    suspend fun getAllBooks() = dao.getAllBooks()

    suspend fun insertKategori(kategori: Kategori) = dao.insertKategori(kategori)

    suspend fun getAllKategori() = dao.getAllKategori()
}