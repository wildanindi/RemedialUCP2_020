package com.example.remidiucp2.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "categories",
    foreignKeys = [
        ForeignKey(
            entity = Kategori::class,
            parentColumns = ["id"],
            childColumns = ["parentId"]
        )
    ],
    indices = [Index(value = ["parentId"])]
)
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val parentId: Int? = null,
    val isDeleted: Boolean = false
)