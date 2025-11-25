// In package: com.example.notesapp.data.remote.dto

package com.example.notesapp.data.remote.dto

import com.squareup.moshi.Json


data class NoteDto(

    @Json(name = "id")
    val id: String?,

    @Json(name = "title")
    val title: String?,

    @Json(name = "body")
    val body: String?,


    @Json(name = "created_time")
    val createdAt: String?,

    @Json(name ="image")
    val image: String?
)