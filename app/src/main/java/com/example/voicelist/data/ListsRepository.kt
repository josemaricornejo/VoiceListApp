package com.example.voicelist.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ListsRepository(private val db: AppDatabase) {

    private val listDao = db.listDao()
    private val itemDao = db.itemDao()

    fun observeLists(): Flow<List<ListSummary>> = listDao.observeListSummaries()

    fun observeItems(listId: Long): Flow<List<ItemEntity>> = itemDao.observeItems(listId)

    suspend fun getList(id: Long): ListEntity? = listDao.getList(id)

    suspend fun addList(name: String, iconRes: Int, iconUri: String? = null): Long = withContext(Dispatchers.IO) {
        listDao.insertList(ListEntity(name = name, iconRes = iconRes, iconUri = iconUri))
    }

    suspend fun updateList(list: ListEntity) = withContext(Dispatchers.IO) {
        listDao.updateList(list)
    }

    suspend fun deleteList(list: ListEntity) = withContext(Dispatchers.IO) {
        listDao.deleteList(list)
    }

    suspend fun addItems(listId: Long, texts: List<String>) = withContext(Dispatchers.IO) {
        if (texts.isEmpty()) return@withContext
        val start = itemDao.getMaxPosition(listId) + 1
        val entities = texts.mapIndexed { idx, text ->
            ItemEntity(listId = listId, text = text, position = start + idx)
        }
        itemDao.insertItems(entities)
    }

    suspend fun updateItemChecked(item: ItemEntity, checked: Boolean) = withContext(Dispatchers.IO) {
        itemDao.updateItem(item.copy(checked = checked))
    }

    suspend fun deleteItem(itemId: Long) = withContext(Dispatchers.IO) {
        itemDao.deleteItem(itemId)
    }

    suspend fun reorderItems(listId: Long, ordered: List<ItemEntity>) = withContext(Dispatchers.IO) {
        val updated = ordered.mapIndexed { index, item -> item.copy(position = index) }
        itemDao.updateItems(updated)
    }
}
