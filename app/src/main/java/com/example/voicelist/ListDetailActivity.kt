package com.example.voicelist

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.voicelist.data.AppDatabase
import com.example.voicelist.data.ItemEntity
import com.example.voicelist.data.ListEntity
import com.example.voicelist.data.ListsRepository
import com.example.voicelist.util.SpeechParser
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

/**
 * Pantalla detalle: checklist con drag & drop, borrado y entrada por voz/manual.
 */
class ListDetailActivity : AppCompatActivity(), ItemMoveCallback.ItemTouchHelperAdapter {

    private lateinit var repo: ListsRepository
    private lateinit var itemsAdapter: ItemsAdapter
    private lateinit var itemTouchHelper: ItemTouchHelper
    private var speechRecognizer: SpeechRecognizer? = null
    private var listId: Long = -1L
    private var dragging = false
    private val fallbackIconRes = android.R.drawable.ic_menu_agenda

    private val requestAudioPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> if (granted) startListening() else showToast("Permiso de micrófono denegado") }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_detail)

        listId = intent.getLongExtra(EXTRA_LIST_ID, -1)
        if (listId == -1L) { finish(); return }

        repo = ListsRepository(AppDatabase.get(this))

        val toolbar: MaterialToolbar = findViewById(R.id.detailToolbar)
        val recycler: RecyclerView = findViewById(R.id.itemsRecycler)
        val voiceFab: FloatingActionButton = findViewById(R.id.voiceFab)
        val manualInput: TextInputEditText = findViewById(R.id.manualInput)

        itemsAdapter = ItemsAdapter(
            onChecked = { item, checked -> lifecycleScope.launch { repo.updateItemChecked(item, checked) } },
            onDelete = { item -> lifecycleScope.launch { repo.deleteItem(item.id) } },
            onStartDrag = { viewHolder -> itemTouchHelper.startDrag(viewHolder) }
        ) { ordered ->
            lifecycleScope.launch { repo.reorderItems(listId, ordered) }
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = itemsAdapter

        itemTouchHelper = ItemTouchHelper(ItemMoveCallback(this))
        itemTouchHelper.attachToRecyclerView(recycler)

        manualInput.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val text = v.text?.toString()?.trim().orEmpty()
                if (text.isNotEmpty()) {
                    lifecycleScope.launch { repo.addItems(listId, listOf(text)) }
                    v.text = null
                }
                true
            } else false
        }

        voiceFab.setOnClickListener { checkPermissionAndListen() }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    repo.observeItems(listId).collect { items -> itemsAdapter.submit(items) }
                }
                launch {
                    val list = repo.getList(listId)
                    if (list != null) {
                        toolbar.title = list.name
                        toolbar.navigationIcon = resolveToolbarIcon(list)
                        toolbar.setNavigationOnClickListener { finish() }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        speechRecognizer?.destroy()
    }

    private fun checkPermissionAndListen() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            startListening()
        } else {
            requestAudioPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun startListening() {
        speechRecognizer?.destroy()
        val recognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer = recognizer
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) = showToast("Escuchando...")
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
            override fun onError(error: Int) = showToast("Error de reconocimiento: ")
            override fun onResults(results: Bundle) {
                showToast("Procesando...")
                val matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val text = matches?.firstOrNull()?.trim().orEmpty()
                val items = SpeechParser.parse(text)
                if (items.isNotEmpty()) {
                    lifecycleScope.launch { repo.addItems(listId, items) }
                } else showToast("No se obtuvo texto")
            }
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-ES")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
        }
        recognizer.startListening(intent)
    }

    private fun resolveToolbarIcon(list: ListEntity): Drawable? {
        val uri = list.iconUri?.let { runCatching { Uri.parse(it) }.getOrNull() }
        val fromUri = uri?.let {
            runCatching {
                contentResolver.openInputStream(it)?.use { stream ->
                    Drawable.createFromStream(stream, it.toString())
                }
            }.getOrNull()
        }
        val iconRes = when {
            list.iconRes != 0 -> list.iconRes
            else -> fallbackIconRes
        }
        return fromUri ?: ContextCompat.getDrawable(this, iconRes)
    }

    private fun showToast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    override fun onItemMove(from: Int, to: Int) {
        itemsAdapter.onItemMove(from, to)
        dragging = true
    }

    override fun onDragFinished() {
        if (dragging) {
            itemsAdapter.persistOrder()
            dragging = false
        }
    }

    companion object {
        private const val EXTRA_LIST_ID = "extra_list_id"

        fun start(context: Context, listId: Long) {
            val intent = Intent(context, ListDetailActivity::class.java)
            intent.putExtra(EXTRA_LIST_ID, listId)
            context.startActivity(intent)
        }
    }
}

private class ItemsAdapter(
    private val onChecked: (ItemEntity, Boolean) -> Unit,
    private val onDelete: (ItemEntity) -> Unit,
    private val onStartDrag: (RecyclerView.ViewHolder) -> Unit,
    private val onOrderChanged: (List<ItemEntity>) -> Unit
) : RecyclerView.Adapter<ItemsAdapter.ItemVH>() {

    private val items = mutableListOf<ItemEntity>()

    fun submit(newItems: List<ItemEntity>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_checklist, parent, false)
        return ItemVH(view)
    }

    override fun onBindViewHolder(holder: ItemVH, position: Int) {
        val item = items[position]
        holder.text.text = item.text
        val baseFlags = holder.text.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        holder.text.paintFlags = if (item.checked) baseFlags or Paint.STRIKE_THRU_TEXT_FLAG else baseFlags
        holder.check.setOnCheckedChangeListener(null)
        holder.check.isChecked = item.checked
        holder.check.setOnCheckedChangeListener { _, checked -> onChecked(item, checked) }
        holder.delete.setOnClickListener { onDelete(item) }
        holder.dragHandle.setOnTouchListener { _, event ->
            if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                onStartDrag(holder)
            }
            false
        }
    }

    override fun getItemCount(): Int = items.size

    fun onItemMove(from: Int, to: Int) {
        if (from in items.indices && to in items.indices) {
            java.util.Collections.swap(items, from, to)
            notifyItemMoved(from, to)
        }
    }

    fun persistOrder() {
        onOrderChanged(items.toList())
    }

    class ItemVH(view: View) : RecyclerView.ViewHolder(view) {
        val dragHandle: ImageView = view.findViewById(R.id.dragHandle)
        val check: CheckBox = view.findViewById(R.id.itemCheck)
        val text: TextView = view.findViewById(R.id.itemText)
        val delete: ImageButton = view.findViewById(R.id.deleteBtn)
    }
}

private class ItemMoveCallback(private val adapter: ItemTouchHelperAdapter) : ItemTouchHelper.Callback() {
    interface ItemTouchHelperAdapter {
        fun onItemMove(from: Int, to: Int)
        fun onDragFinished()
    }

    override fun getMovementFlags(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder): Int {
        val dragFlags = ItemTouchHelper.UP or ItemTouchHelper.DOWN
        val swipeFlags = 0
        return makeMovementFlags(dragFlags, swipeFlags)
    }

    override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder): Boolean {
        adapter.onItemMove(viewHolder.bindingAdapterPosition, target.bindingAdapterPosition)
        return true
    }

    override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
        // swipe deshabilitado
    }

    override fun isLongPressDragEnabled(): Boolean = false

    override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
        super.clearView(recyclerView, viewHolder)
        adapter.onDragFinished()
    }
}
