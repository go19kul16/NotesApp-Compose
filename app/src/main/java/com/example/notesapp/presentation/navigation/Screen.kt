package com.example.notesapp.presentation.navigation


sealed class Screen(val route: String) {
    object NotesListScreen : Screen("notes_list_screen")
    object AddEditNoteScreen : Screen("add_edit_note_screen")
    object NoteDetailScreen : Screen("note_detail_screen")

    // Helper function to build routes with arguments
    fun withArgs(vararg args: String): String {
        return buildString {
            append(route)
            args.forEach { arg ->
                append("/$arg")
            }
        }
    }
}