package com.example.billetera

import android.app.Application
import com.example.billetera.data.local.AppDatabase

class ZooApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
}