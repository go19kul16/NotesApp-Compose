package com.example.notesapp.presentation.add_edit_note


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.usecase.AddNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
    private val addNoteUseCase: AddNoteUseCase
) : ViewModel() {

    private val _state = mutableStateOf(AddEditNoteState())
    val state: State<AddEditNoteState> = _state

    fun onEvent(event: AddEditNoteEvent) {
        when (event) {
            is AddEditNoteEvent.OnTitleChanged -> {
                _state.value = state.value.copy(title = event.title)
            }
            is AddEditNoteEvent.OnBodyChanged -> {
                _state.value = state.value.copy(body = event.body)
            }
            is AddEditNoteEvent.OnImageSelected -> {
                _state.value = state.value.copy(imageUri = event.uri)
            }
            is AddEditNoteEvent.OnSaveNote -> {
                viewModelScope.launch {
                    addNoteUseCase(
                        title = state.value.title,
                        body = state.value.body,
                        localImageUri = state.value.imageUri
                    )
                }
            }
        }
    }
}

// Helper sealed class for UI events
sealed class AddEditNoteEvent {
    data class OnTitleChanged(val title: String) : AddEditNoteEvent()
    data class OnBodyChanged(val body: String) : AddEditNoteEvent()
    data class OnImageSelected(val uri: String) : AddEditNoteEvent()
    object OnSaveNote : AddEditNoteEvent()
}

