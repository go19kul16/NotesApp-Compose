package com.example.notesapp.di

import android.app.Application
import androidx.room.Room
import com.example.notesapp.data.repository.NoteRepositoryImpl
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import com.example.notesapp.data.local.NoteDatabase
import com.example.notesapp.data.local.dao.NoteDao
import com.example.notesapp.data.remote.api.ApiService
import com.example.notesapp.domain.repository.NoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // --- API / Retrofit Setup ---

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(moshi: Moshi): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(ApiService::class.java)
    }

    // --- DB / Room Setup ---

    @Provides
    @Singleton
    fun provideNoteDatabase(app: Application): NoteDatabase {
        return Room.databaseBuilder(
            app,
            NoteDatabase::class.java,
            NoteDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideNoteDao(db: NoteDatabase): NoteDao {
        return db.noteDao // Get the DAO from the database
    }

    // --- Repository Setup ---

    @Provides
    @Singleton
    fun provideNoteRepository(api: ApiService, dao: NoteDao): NoteRepository {
        return NoteRepositoryImpl(api, dao)
    }
}