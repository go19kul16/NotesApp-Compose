// In package: com.your.package.name.presentation.notes_list.components

package com.example.notesapp.presentation.note_list.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.notesapp.domain.model.Note
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.abs
import com.example.notesapp.util.NoteColors
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NoteItem(
    note: Note,
    modifier: Modifier = Modifier,

    onNoteClick: () -> Unit
) {

    val cardColor = remember(note.id) {
        NoteColors.getColorForNote(note.id)
    }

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
    Card(
        modifier = modifier.clickable { onNoteClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(
                containerColor = cardColor
                )
    ) {
        Column {

            if (note.hasImage) {
                AsyncImage(
                    model = note.image, // Can be a URL or local URI
                    contentDescription = "Note Image",
                    modifier = Modifier
                        .fillMaxWidth() // Takes full width
                        .height(120.dp), // Fixed height for grid item
                    contentScale = ContentScale.Crop
                )
            }

            // --- Title & Date ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,

                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = creationDate,
                    style = MaterialTheme.typography.bodySmall,
                   // color = MaterialTheme.colorScheme.onSurfaceVariant,
                    color = Color.DarkGray
                )
            }
        }
    }
}