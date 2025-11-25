// In package: com.example.notesapp.presentation.notes_list

package com.example.notesapp.presentation.note_list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.staggeredgrid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.notesapp.presentation.note_list.components.NoteItem
import androidx.compose.ui.text.font.FontWeight


private const val LONG_TITLE_THRESHOLD = 60
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesListScreen(
    viewModel: NotesListViewModel = hiltViewModel(),
    onNavigateToAddNote: () -> Unit,
    onNavigateToNoteDetail: (String) -> Unit
) {
    val state = viewModel.state.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notes" ,fontWeight = FontWeight.Bold )},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onNavigateToAddNote()
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        }

    )
    { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(8.dp) // Gutter padding for the grid
        ) {

            // The Staggered Grid
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                verticalItemSpacing = 8.dp, // Keep 8.dp spacing
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Keep 8.dp spacing
            ) {

                items(
                    items = state.notes,
                    key = { it.id },
                    span = { note ->
                        // Apply our rules
                        val isLongTitle = note.title.length > LONG_TITLE_THRESHOLD


                        StaggeredGridItemSpan.SingleLane

                    }
                )

                { note ->
//                    val isLongTitle = note.title.length > LONG_TITLE_THRESHOLD
//                    val itemModifier = if (note.hasImage || isLongTitle) {
//                        Modifier.fillMaxWidth()
//                    } else {
//                        Modifier
//                    }

                    NoteItem(
                        note = note,
                        modifier = Modifier,
                        onNoteClick = {
                            onNavigateToNoteDetail(note.id)
                        }
                    )
                }
            }
            // --- Loading State ---
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            // --- Error State ---
            if (state.error != null) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .align(Alignment.Center)
                )
            }
        }
    }
}