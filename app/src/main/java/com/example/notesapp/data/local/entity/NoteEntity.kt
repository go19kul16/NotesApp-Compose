// In package: com.example.notesapp.data.local.entity

package com.example.notesapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(

    @PrimaryKey
    val id: String,
    val title: String,
    val body: String,
    val createdAt: Long,
    val image: String?
)