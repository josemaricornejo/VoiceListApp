package com.example.voicelist;

/**
 * Pantalla detalle: checklist con drag & drop, borrado y entrada por voz/manual.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \'2\u00020\u00012\u00020\u0002:\u0001\'B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0012H\u0002J\b\u0010&\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/example/voicelist/ListDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/example/voicelist/ItemMoveCallback$ItemTouchHelperAdapter;", "()V", "dragging", "", "fallbackIconRes", "", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemsAdapter", "Lcom/example/voicelist/ItemsAdapter;", "listId", "", "repo", "Lcom/example/voicelist/data/ListsRepository;", "requestAudioPermission", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "speechRecognizer", "Landroid/speech/SpeechRecognizer;", "checkPermissionAndListen", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDragFinished", "onItemMove", "from", "to", "resolveToolbarIcon", "Landroid/graphics/drawable/Drawable;", "list", "Lcom/example/voicelist/data/ListEntity;", "showToast", "msg", "startListening", "Companion", "app_debug"})
public final class ListDetailActivity extends androidx.appcompat.app.AppCompatActivity implements com.example.voicelist.ItemMoveCallback.ItemTouchHelperAdapter {
    private com.example.voicelist.data.ListsRepository repo;
    private com.example.voicelist.ItemsAdapter itemsAdapter;
    private androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper;
    @org.jetbrains.annotations.Nullable()
    private android.speech.SpeechRecognizer speechRecognizer;
    private long listId = -1L;
    private boolean dragging = false;
    private final int fallbackIconRes = android.R.drawable.ic_menu_agenda;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> requestAudioPermission = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String EXTRA_LIST_ID = "extra_list_id";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.voicelist.ListDetailActivity.Companion Companion = null;
    
    public ListDetailActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final void checkPermissionAndListen() {
    }
    
    private final void startListening() {
    }
    
    private final android.graphics.drawable.Drawable resolveToolbarIcon(com.example.voicelist.data.ListEntity list) {
        return null;
    }
    
    private final void showToast(java.lang.String msg) {
    }
    
    @java.lang.Override()
    public void onItemMove(int from, int to) {
    }
    
    @java.lang.Override()
    public void onDragFinished() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/example/voicelist/ListDetailActivity$Companion;", "", "()V", "EXTRA_LIST_ID", "", "start", "", "context", "Landroid/content/Context;", "listId", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final void start(@org.jetbrains.annotations.NotNull()
        android.content.Context context, long listId) {
        }
    }
}