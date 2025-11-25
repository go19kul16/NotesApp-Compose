package com.example.notesapp.domain.usecase

// In package: com.your.package.name.domain.usecase

import com.example.notesapp.domain.repository.NoteRepository
import com.example.notesapp.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class SyncNotesUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    operator fun invoke(): Flow<Resource<Unit>> {
        return repository.syncNotesFromApi()
    }
}