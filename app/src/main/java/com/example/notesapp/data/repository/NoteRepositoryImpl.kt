// In package: com.example.notesapp.data.repository

package com.example.notesapp.data.repository // <-- 1. Corrected this package name

import android.util.Log // <-- 2. Added this import
import com.example.notesapp.data.local.dao.NoteDao
import com.example.notesapp.data.mapper.toDomain
import com.example.notesapp.data.mapper.toEntity
import com.example.notesapp.data.remote.api.ApiService
import com.example.notesapp.domain.model.Note
import com.example.notesapp.domain.repository.NoteRepository
import com.example.notesapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: NoteDao
) : NoteRepository {


    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes().map { noteEntities ->
            noteEntities.map { it.toDomain() }
        }
    }


    override fun syncNotesFromApi(): Flow<Resource<Unit>> = flow {
        // 1. Emit Loading state
        emit(Resource.Loading())

        try {

            val noteDtos = api.getNotes()

            Log.d("NoteRepository", "syncNotesFromApi: Fetched ${noteDtos.size} notes from API.")


            val noteEntities = noteDtos.mapNotNull { it.toDomain()?.toEntity() }

            dao.insertNotes(noteEntities)

            Log.d("NoteRepository", "syncNotesFromApi: Inserted ${noteEntities.size} notes into DB.") // <-- I added another log

            emit(Resource.Success(Unit))

        } catch (e: HttpException) {

            emit(Resource.Error("API Error: ${e.message()}"))
            Log.e("NoteRepository", "syncNotesFromApi: API Error", e)

        } catch (e: IOException) {

            emit(Resource.Error("Network Error: Could not reach server."))

            Log.e("NoteRepository", "syncNotesFromApi: Network Error", e)
        }
    }


    override suspend fun getNoteById(id: String): Note? {
        return dao.getNoteById(id)?.toDomain()
    }


    override suspend fun addNote(title: String, body: String, localImageUri: String?) {

        val newNote = Note(
            id = UUID.randomUUID().toString(),
            title = title,
            body = body,
            createdAt = System.currentTimeMillis(),
            image = localImageUri

        )
        // Map Domain -> Entity and insert into DB
        dao.insertNote(newNote.toEntity())
    }


    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note.toEntity())
    }
}