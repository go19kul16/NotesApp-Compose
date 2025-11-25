package com.example.notesapp.presentation.note_detail


import com.example.notesapp.domain.model.Note

data class NoteDetailState(
    val note: Note? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)