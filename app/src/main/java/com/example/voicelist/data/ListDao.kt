package com.example.voicelist.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ListDao {
    @Query("""
        SELECT l.*, 
        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id AND i.checked = 0) AS pendingCount,
        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id) AS totalCount
        FROM lists l
        ORDER BY l.createdAt DESC
    """)
    fun observeListSummaries(): Flow<List<ListSummary>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertList(list: ListEntity): Long

    @Update
    suspend fun updateList(list: ListEntity)

    @Delete
    suspend fun deleteList(list: ListEntity)

    @Query("SELECT * FROM lists WHERE id = :id LIMIT 1")
    suspend fun getList(id: Long): ListEntity?
}
