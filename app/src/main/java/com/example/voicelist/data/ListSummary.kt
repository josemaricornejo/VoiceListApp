package com.example.voicelist.data

import androidx.room.ColumnInfo
import androidx.room.Embedded

// Proyeccion para mostrar listas con contadores
// (acentos eliminados para ASCII simple)
data class ListSummary(
    @Embedded val list: ListEntity,
    @ColumnInfo(name = "pendingCount") val pendingCount: Int,
    @ColumnInfo(name = "totalCount") val totalCount: Int
)
