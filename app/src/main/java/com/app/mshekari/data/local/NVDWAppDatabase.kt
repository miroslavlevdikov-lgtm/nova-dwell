package com.app.mshekari.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.mshekari.data.local.dao.CartDao
import com.app.mshekari.data.local.dao.OrderDao
import com.app.mshekari.data.local.entity.NVDWCartItemEntity
import com.app.mshekari.data.local.entity.NVDWOrderEntity

@Database(entities = [NVDWCartItemEntity::class, NVDWOrderEntity::class], version = 1, exportSchema = false)
abstract class NVDWAppDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
}
