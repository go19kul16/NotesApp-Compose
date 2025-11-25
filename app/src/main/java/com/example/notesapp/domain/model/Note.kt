package com.example.notesapp.domain.model



data class Note(
    val id: String,
    val title: String,
    val body: String,
    val createdAt: Long,
    val image: String?
) {

    val hasImage: Boolean
        get() = image != null
}