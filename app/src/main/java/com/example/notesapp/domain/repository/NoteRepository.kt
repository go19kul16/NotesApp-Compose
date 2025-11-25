package com.example.notesapp.domain.repository

// In package: com.your.package.name.domain.repository


import com.example.notesapp.domain.model.Note
import com.example.notesapp.util.Resource
import kotlinx.coroutines.flow.Flow


interface NoteRepository {

    fun getNotes(): Flow<List<Note>>

    fun syncNotesFromApi(): Flow<Resource<Unit>>

    suspend fun getNoteById(id: String): Note?


    suspend fun addNote(title: String, body: String, localImageUri: String?)

    suspend fun deleteNote(note: Note)
}