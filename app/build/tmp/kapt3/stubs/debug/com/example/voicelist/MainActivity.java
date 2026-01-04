package com.example.voicelist;

/**
 * Pantalla principal que muestra todas las listas y permite crear, renombrar o eliminar.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0014\u0010\u001f\u001a\u00020\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/example/voicelist/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/example/voicelist/ListsAdapter;", "emptyState", "Landroid/widget/TextView;", "iconPickerCallback", "Lkotlin/Function1;", "Landroid/net/Uri;", "", "icons", "", "", "pickImage", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "recycler", "Landroidx/recyclerview/widget/RecyclerView;", "repo", "Lcom/example/voicelist/data/ListsRepository;", "bindListIcon", "target", "Landroid/widget/ImageView;", "list", "Lcom/example/voicelist/data/ListEntity;", "confirmDelete", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showListDialog", "existing", "showListMenu", "anchor", "Landroid/view/View;", "summary", "Lcom/example/voicelist/data/ListSummary;", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.example.voicelist.data.ListsRepository repo;
    private androidx.recyclerview.widget.RecyclerView recycler;
    private com.example.voicelist.ListsAdapter adapter;
    private android.widget.TextView emptyState;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> icons = null;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super android.net.Uri, kotlin.Unit> iconPickerCallback;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> pickImage = null;
    
    public MainActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void bindListIcon(android.widget.ImageView target, com.example.voicelist.data.ListEntity list) {
    }
    
    private final void showListDialog(com.example.voicelist.data.ListEntity existing) {
    }
    
    private final void showListMenu(android.view.View anchor, com.example.voicelist.data.ListSummary summary) {
    }
    
    private final void confirmDelete(com.example.voicelist.data.ListEntity list) {
    }
}