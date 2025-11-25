package com.example.notesapp.data.remote.api


import com.example.notesapp.data.remote.dto.NoteDto
import retrofit2.http.GET

interface ApiService {


    @GET("RishabhRaghunath/JustATest/master/notes")
    suspend fun getNotes(): List<NoteDto>
}