package com.example.voicelist.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0010J*\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0!2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000e0!J$\u0010%\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020*H\u0086@\u00a2\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lcom/example/voicelist/data/ListsRepository;", "", "db", "Lcom/example/voicelist/data/AppDatabase;", "(Lcom/example/voicelist/data/AppDatabase;)V", "itemDao", "Lcom/example/voicelist/data/ItemDao;", "listDao", "Lcom/example/voicelist/data/ListDao;", "addItems", "", "listId", "", "texts", "", "", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addList", "name", "iconRes", "", "iconUri", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteItem", "itemId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteList", "list", "Lcom/example/voicelist/data/ListEntity;", "(Lcom/example/voicelist/data/ListEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getList", "id", "observeItems", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/voicelist/data/ItemEntity;", "observeLists", "Lcom/example/voicelist/data/ListSummary;", "reorderItems", "ordered", "updateItemChecked", "item", "checked", "", "(Lcom/example/voicelist/data/ItemEntity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateList", "app_debug"})
public final class ListsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.voicelist.data.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.voicelist.data.ListDao listDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.voicelist.data.ItemDao itemDao = null;
    
    public ListsRepository(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.AppDatabase db) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.voicelist.data.ListSummary>> observeLists() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.voicelist.data.ItemEntity>> observeItems(long listId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getList(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.voicelist.data.ListEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addList(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int iconRes, @org.jetbrains.annotations.Nullable()
    java.lang.String iconUri, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateList(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ListEntity list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteList(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ListEntity list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addItems(long listId, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> texts, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateItemChecked(@org.jetbrains.annotations.NotNull()
    com.example.voicelist.data.ItemEntity item, boolean checked, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteItem(long itemId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object reorderItems(long listId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.voicelist.data.ItemEntity> ordered, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}