package com.example.notesapp.presentation.note_detail


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.usecase.GetNoteByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx
.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteDetailViewModel @Inject constructor(
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    savedStateHandle: SavedStateHandle // Hilt provides this
) : ViewModel() {

    private val _state = mutableStateOf(NoteDetailState())
    val state: State<NoteDetailState> = _state

    init {
        // 1. Get the "noteId" from the navigation arguments
        savedStateHandle.get<String>("noteId")?.let { noteId ->
            if (noteId.isNotBlank()) {
                // 2. Launch a coroutine to fetch that specific note
                viewModelScope.launch {
                    _state.value = state.value.copy(isLoading = true)
                    val note = getNoteByIdUseCase(noteId)
                    _state.value = state.value.copy(
                        isLoading = false,
                        note = note
                    )
                }
            }
        }
    }
}