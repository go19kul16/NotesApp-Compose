package com.example.notesapp.domain.usecase

// In package: com.your.package.name.domain.usecase


import com.example.notesapp.domain.repository.NoteRepository
import javax.inject.Inject


class AddNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(title: String, body: String, localImageUri: String?) {

        if (title.isBlank() && body.isBlank() && localImageUri == null) {
            return
        }

        repository.addNote(title, body, localImageUri)
    }
}