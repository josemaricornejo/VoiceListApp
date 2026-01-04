package com.example.voicelist

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.voicelist.data.AppDatabase
import com.example.voicelist.data.ListEntity
import com.example.voicelist.data.ListSummary
import com.example.voicelist.data.ListsRepository
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

/**
 * Pantalla principal que muestra todas las listas y permite crear, renombrar o eliminar.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var repo: ListsRepository
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ListsAdapter
    private lateinit var emptyState: TextView
    private val icons = listOf(
        android.R.drawable.ic_menu_agenda,
        android.R.drawable.ic_menu_crop,
        android.R.drawable.btn_star_big_on
    )
    private var iconPickerCallback: ((Uri?) -> Unit)? = null
    private val pickImage = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        iconPickerCallback?.invoke(uri)
        if (uri != null) {
            runCatching {
                contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
        }
        iconPickerCallback = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lists)

        repo = ListsRepository(AppDatabase.get(this))
        recycler = findViewById(R.id.listsRecycler)
        emptyState = findViewById(R.id.emptyState)
        val fab: FloatingActionButton = findViewById(R.id.addListFab)

        adapter = ListsAdapter(
            onClick = { summary -> ListDetailActivity.start(this, summary.list.id) },
            onMenuClick = { view, summary -> showListMenu(view, summary) },
            loadIcon = { view, list -> bindListIcon(view, list) }
        )
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        fab.setOnClickListener { showListDialog() }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                repo.observeLists().collect { lists ->
                    adapter.submitLists(lists)
                    emptyState.visibility = if (lists.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        }
    }

    private fun bindListIcon(target: ImageView, list: ListEntity) {
        val uri = list.iconUri?.let { runCatching { Uri.parse(it) }.getOrNull() }
        if (uri != null) {
            target.setImageURI(uri)
            if (target.drawable == null && list.iconRes != 0) {
                target.setImageResource(list.iconRes)
            }
        } else if (list.iconRes != 0) {
            target.setImageResource(list.iconRes)
        } else {
            target.setImageResource(icons.first())
        }
    }

    private fun showListDialog(existing: ListEntity? = null) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_list, null)
        val nameInput: TextInputEditText = dialogView.findViewById(R.id.listNameInput)
        val iconGroup = dialogView.findViewById<android.widget.RadioGroup>(R.id.iconGroup)
        val customIconButton: Button = dialogView.findViewById(R.id.customIconButton)
        val customIconPreview: ImageView = dialogView.findViewById(R.id.customIconPreview)

        var selectedIconUri = existing?.iconUri?.let { Uri.parse(it) }
        var selectedIconRes = existing?.iconRes ?: icons.first()
        nameInput.setText(existing?.name ?: "")

        if (selectedIconUri == null) {
            val selectedIndex = existing?.let { icons.indexOf(it.iconRes).takeIf { idx -> idx >= 0 } } ?: 0
            iconGroup.check(iconGroup.getChildAt(selectedIndex).id)
        } else {
            iconGroup.clearCheck()
            customIconPreview.setImageURI(selectedIconUri)
            customIconPreview.visibility = View.VISIBLE
        }

        iconGroup.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId != -1) {
                val index = group.indexOfChild(dialogView.findViewById(checkedId)).coerceIn(0, icons.lastIndex)
                selectedIconRes = icons[index]
                selectedIconUri = null
                customIconPreview.setImageDrawable(null)
                customIconPreview.visibility = View.GONE
            }
        }

        customIconButton.setOnClickListener {
            iconPickerCallback = { uri ->
                if (uri != null) {
                    selectedIconUri = uri
                    customIconPreview.setImageURI(uri)
                    customIconPreview.visibility = View.VISIBLE
                    iconGroup.clearCheck()
                }
            }
            pickImage.launch(arrayOf("image/*"))
        }

        AlertDialog.Builder(this)
            .setTitle(existing?.name ?: getString(R.string.add_list))
            .setView(dialogView)
            .setPositiveButton(R.string.confirm) { d, _ ->
                val name = nameInput.text?.toString()?.trim().orEmpty()
                if (name.isEmpty()) return@setPositiveButton
                val checkedId = iconGroup.checkedRadioButtonId
                if (checkedId != -1) {
                    val index = iconGroup.indexOfChild(dialogView.findViewById(checkedId)).coerceIn(0, icons.lastIndex)
                    selectedIconRes = icons[index]
                }
                val iconUriString = selectedIconUri?.toString()
                lifecycleScope.launch {
                    if (existing == null) {
                        repo.addList(name, selectedIconRes, iconUriString)
                    } else {
                        repo.updateList(existing.copy(name = name, iconRes = selectedIconRes, iconUri = iconUriString))
                    }
                }
                d.dismiss()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun showListMenu(anchor: View, summary: ListSummary) {
        val popup = android.widget.PopupMenu(this, anchor)
        popup.menu.add(getString(R.string.list_options)).isEnabled = false
        popup.menu.add("Renombrar / icono").setOnMenuItemClickListener {
            showListDialog(summary.list)
            true
        }
        popup.menu.add("Eliminar").setOnMenuItemClickListener {
            confirmDelete(summary.list)
            true
        }
        popup.show()
    }

    private fun confirmDelete(list: ListEntity) {
        AlertDialog.Builder(this)
            .setMessage(R.string.confirm_delete_list)
            .setPositiveButton(R.string.confirm) { d, _ ->
                lifecycleScope.launch { repo.deleteList(list) }
                d.dismiss()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}

private class ListsAdapter(
    private val onClick: (ListSummary) -> Unit,
    private val onMenuClick: (View, ListSummary) -> Unit,
    private val loadIcon: (ImageView, ListEntity) -> Unit
) : RecyclerView.Adapter<ListsAdapter.ListVH>() {

    private val items = mutableListOf<ListSummary>()

    fun submitLists(newItems: List<ListSummary>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_list, parent, false)
        return ListVH(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ListVH, position: Int) {
        val item = items[position]
        holder.title.text = item.list.name
        loadIcon(holder.icon, item.list)
        holder.count.text = " / "
        holder.itemView.setOnClickListener { onClick(item) }
        holder.menu.setOnClickListener { onMenuClick(it, item) }
    }

    class ListVH(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.listIcon)
        val title: TextView = view.findViewById(R.id.listTitle)
        val count: TextView = view.findViewById(R.id.listCount)
        val menu: ImageButton = view.findViewById(R.id.listMenu)
    }
}
