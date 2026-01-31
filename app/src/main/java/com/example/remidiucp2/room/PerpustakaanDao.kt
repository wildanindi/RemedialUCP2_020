package com.example.remidiucp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface PerpustakaanDao {
    @Insert
    suspend fun insertBuku(buku: Buku)

    @Query("SELECT * FROM books ORDER BY title ASC")
    suspend fun getAllBooks(): List<Buku>

    @Query("SELECT * FROM books WHERE id = :id")
    suspend fun getBuku(id: Int): Buku?

    @Insert
    suspend fun insertKategori(kategori: Kategori)

    @Query("SELECT * FROM categories ORDER BY name ASC")
    suspend fun getAllKategori(): List<Kategori>

    @Query("SELECT id FROM categories WHERE name = :name LIMIT 1")
    suspend fun getKategoriIdByName(name: String): Int?
}