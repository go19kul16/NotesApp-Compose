// In package: com.example.notesapp.presentation.note_detail

package com.example.notesapp.presentation.note_detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.notesapp.presentation.note_detail.components.FullScreenImageView
import com.example.notesapp.presentation.note_list.NotesListViewModel
import com.example.notesapp.ui.components.MarkdownText
import com.example.notesapp.util.NoteColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreen(
    detailViewModel: NoteDetailViewModel = hiltViewModel(),
    notesListViewModel: NotesListViewModel,
    onNavigateUp: () -> Unit
) {
    val detailState = detailViewModel.state.value
    val listState = notesListViewModel.state.value
    val scrollState = rememberScrollState()
    var isFullScreenImageVisible by remember { mutableStateOf(false) }

    val defaultBackgroundColor = MaterialTheme.colorScheme.background
    val noteColor = remember(detailState.note) {
        detailState.note?.let { NoteColors.getColorForNote(it.id) }
            ?: defaultBackgroundColor // Use the variable here
    }

    Scaffold(
        containerColor = noteColor,
        topBar = {
            TopAppBar(
                title = { /* Empty title */ },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go Back",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (detailState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            detailState.note?.let { note ->

                // Make sure this is inside the composable scope!
                val creationDate = remember(note.createdAt) {
                    if (note.createdAt == 0L) {
                        "Date not available"
                    } else {
                        val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                        val timestamp = note.createdAt
                        val timestampInMillis = if (timestamp < 10_000_000_000L) {
                            timestamp * 1000
                        } else {
                            timestamp
                        }
                        val date = Date(timestampInMillis)
                        sdf.format(date)
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                    if (note.hasImage) {
                        AsyncImage(
                            model = note.image,
                            contentDescription = "Note Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                                .clickable {
                                    isFullScreenImageVisible = true
                                },
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = creationDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        MarkdownText(
                            markdown = note.body,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = Color.Black
                            )
                        )
                    }
                }
            }
        }

        if (isFullScreenImageVisible && detailState.note?.image != null) {
            val allImages = listState.notes
                .filter { it.hasImage }
                .mapNotNull { it.image }

            val startIndex = allImages.indexOf(detailState.note.image)

            FullScreenImageView(
                imageUris = allImages,
                startIndex = if (startIndex == -1) 0 else startIndex,
                onClose = {
                    isFullScreenImageVisible = false
                }
            )
        }
    }
}
