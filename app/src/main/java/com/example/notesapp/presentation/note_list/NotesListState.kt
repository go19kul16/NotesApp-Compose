package com.example.notesapp.presentation.note_list



import com.example.notesapp.domain.model.Note

data class NotesListState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)