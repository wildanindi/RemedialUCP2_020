package com.example.remidiucp2.repositori

import android.app.Application
import com.example.remidiucp2.room.PerpustakaanDatabase

class ContainerApp : Application() {
    lateinit var repository: RepositoriPerpustakaan

    override fun onCreate() {
        super.onCreate()
        val database = PerpustakaanDatabase.getDatabase(this)
        repository = RepositoriPerpustakaan(database.perpustakaanDao())
    }
}