package com.example.remidiucp2.room


import androidx.room.*

@Dao
interface PerpustakaanDao {
    @Query("""
        WITH RECURSIVE CategoryTree AS (
            SELECT id FROM categories WHERE id = :rootId AND isDeleted = 0
            UNION ALL
            SELECT c.id FROM categories c
            INNER JOIN CategoryTree ct ON c.parentId = ct.id
            WHERE c.isDeleted = 0
        )
        SELECT * FROM books WHERE categoryId IN (SELECT id FROM CategoryTree)
    """)
    suspend fun getBooksRecursive(rootId: Long): List<Buku>

    @Insert
    suspend fun insertBuku(buku: Buku)

    @Insert
    suspend fun insertAudit(log: AuditLog)

    @Query("SELECT COUNT(*) FROM books WHERE categoryId = :catId")
    suspend fun countBooksByCategory(catId: Long): Int
}