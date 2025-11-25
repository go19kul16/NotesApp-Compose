// In package: com.example.notesapp.data.mapper

package com.example.notesapp.data.mapper

import com.example.notesapp.data.local.entity.NoteEntity
import com.example.notesapp.data.remote.dto.NoteDto
import com.example.notesapp.domain.model.Note


fun NoteDto.toDomain(): Note? {
    val safeId = this.id ?: return null

    return Note(
        id = safeId,
        title = this.title ?: "No Title",
        body = this.body ?: "No Body",
        createdAt = this.createdAt?.toLongOrNull() ?: 0L,
        image = this.image
    )
}


fun NoteEntity.toDomain(): Note {
    return Note(
        id = this.id,
        title = this.title,
        body = this.body,
        createdAt = this.createdAt,
        image = this.image
    )
}


fun Note.toEntity(): NoteEntity {
    return NoteEntity(
        id = this.id,
        title = this.title,
        body = this.body,
        createdAt = this.createdAt,
        image = this.image
    )
}

