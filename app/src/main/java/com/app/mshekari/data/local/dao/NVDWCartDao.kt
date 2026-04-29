package com.app.mshekari.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.app.mshekari.data.local.entity.NVDWCartItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items") fun getAllCartItems(): Flow<List<NVDWCartItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertItem(item: NVDWCartItemEntity)

    @Update suspend fun updateItem(item: NVDWCartItemEntity)

    @Delete suspend fun deleteItem(item: NVDWCartItemEntity)

    @Query("DELETE FROM cart_items") suspend fun clearCart()
}
