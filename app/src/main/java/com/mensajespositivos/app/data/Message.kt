package com.mensajespositivos.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val text: String,
    val category: String,
    val author: String? = null,
    val isFavorite: Boolean = false
)
