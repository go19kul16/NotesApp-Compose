package com.example.notesapp.presentation.add_edit_note


data class AddEditNoteState(
    val title: String = "",
    val body: String = "",
    val imageUri: String? = null
)