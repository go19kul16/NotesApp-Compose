package com.example.notesapp.presentation.note_list




import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.usecase.GetNotesUseCase
import com.example.notesapp.domain.usecase.SyncNotesUseCase
import com.example.notesapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject


@HiltViewModel
class NotesListViewModel @Inject constructor(
    private val getNotesUseCase: GetNotesUseCase,
    private val syncNotesUseCase: SyncNotesUseCase) : ViewModel() {


    private val TAG = "NotesListViewModel"
    private val _state = mutableStateOf(NotesListState())
    val state: State<NotesListState> = _state

    init {

        Log.d(TAG, "ViewModel init: Starting sync and get notes...")
        syncNotes() // Fetch from API and save to Room
        getNotes()  // Observe Room for changes
    }


    private fun getNotes() {
        getNotesUseCase()
            .onEach { notes ->
                _state.value = state.value.copy(
                    notes = notes
                )
                Log.d(TAG, "getNotes: Got ${notes.size} notes from database.")
            }
            .launchIn(viewModelScope)
    }


    private fun syncNotes() {
        syncNotesUseCase()
            .onEach { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = state.value.copy(isLoading = true)
                        Log.d(TAG, "syncNotes: Loading...")
                    }
                    is Resource.Success -> {
                        _state.value = state.value.copy(isLoading = false)
                        Log.d(TAG, "syncNotes: Success! Data synced.")
                    }
                    is Resource.Error -> {
                        _state.value = state.value.copy(
                            isLoading = false,
                            error = result.message ?: "An unexpected error occurred"
                        )
                        // 6. THIS IS THE MOST IMPORTANT LOG
                        Log.e(TAG, "syncNotes: Error! ${result.message}")
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}