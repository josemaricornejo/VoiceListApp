package com.example.voicelist.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\'J\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/example/voicelist/data/ListDao;", "", "deleteList", "", "list", "Lcom/example/voicelist/data/ListEntity;", "(Lcom/example/voicelist/data/ListEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getList", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertList", "observeListSummaries", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/voicelist/data/ListSummary;", "updateList", "app_debug"})
@androidx.room.Dao()
public abstract interface ListDao {
    
    @androidx.room.Query(value = "\n        SELECT l.*, \n        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id AND i.checked = 0) AS pendingCount,\n        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id) AS totalCount\n        FROM lists l\n        ORDER BY l.createdAt DESC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.voicelist.data.ListSummary>> observeListSummaries();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertList(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ListEntity list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateList(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ListEntity list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteList(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ListEntity list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM lists WHERE id = :id LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getList(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.voicelist.data.ListEntity> $completion);
}