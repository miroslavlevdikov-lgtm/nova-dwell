package com.app.mshekari.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.mshekari.data.local.entity.NVDWOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY dateMillis DESC")
    fun getAllOrders(): Flow<List<NVDWOrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertOrder(order: NVDWOrderEntity)

    @androidx.room.Delete suspend fun deleteOrder(order: NVDWOrderEntity)
}
