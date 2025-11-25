// In package: com.example.notesapp.presentation.navigation
package com.example.notesapp.presentation.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notesapp.presentation.add_edit_note.AddEditNoteScreen
import com.example.notesapp.presentation.note_detail.NoteDetailScreen
import com.example.notesapp.presentation.note_list.NotesListScreen
import com.example.notesapp.presentation.note_list.NotesListViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // SharedTransitionLayout can stay if you want future animation support,
    // or you can remove it entirely if not using shared transitions.
    SharedTransitionLayout {
        NavHost(
            navController = navController,
            startDestination = Screen.NotesListScreen.route
        ) {

            // --- Notes List Screen (Home) ---
            composable(route = Screen.NotesListScreen.route) {
                val notesListViewModel: NotesListViewModel = hiltViewModel()

                NotesListScreen(
                    viewModel = notesListViewModel,
                    onNavigateToAddNote = {
                        navController.navigate(Screen.AddEditNoteScreen.route)
                    },
                    onNavigateToNoteDetail = { noteId ->
                        navController.navigate(Screen.NoteDetailScreen.withArgs(noteId))
                    }
                )
            }

            // --- Add/Edit Note Screen ---
            composable(route = Screen.AddEditNoteScreen.route) {
                AddEditNoteScreen(
                    onSave = {
                        navController.navigateUp()
                    },
                    onNavigateUp = {
                        navController.navigateUp()
                    }
                )
            }

            // --- Note Detail Screen ---
            composable(
                route = Screen.NoteDetailScreen.route + "/{noteId}",
                arguments = listOf(
                    navArgument("noteId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val listBackStackEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Screen.NotesListScreen.route)
                }
                val notesListViewModel: NotesListViewModel = hiltViewModel(listBackStackEntry)

                NoteDetailScreen(
                    notesListViewModel = notesListViewModel,
                    onNavigateUp = { navController.navigateUp() }
                )
            }
        }
    }
}
