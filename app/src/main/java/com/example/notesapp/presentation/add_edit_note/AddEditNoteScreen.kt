package com.example.notesapp.presentation.add_edit_note

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Attachment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    viewModel: AddEditNoteViewModel = hiltViewModel(),
    onSave: () -> Unit,
    onNavigateUp: () -> Unit
) {
    val state = viewModel.state.value
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri: Uri? ->
            uri?.let {
                try {
                    val flag = Intent.FLAG_GRANT_READ_URI_PERMISSION
                    context.contentResolver.takePersistableUriPermission(it, flag)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                viewModel.onEvent(AddEditNoteEvent.OnImageSelected(it.toString()))
                Toast.makeText(context, "Image attached successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    )

    Scaffold(
        // --- UI CHANGE: Set Scaffold background to dark ---
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                // --- UI CHANGE: TopAppBar is transparent to blend with dark background ---
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                title = { /* No title text needed as per UI */ },
                navigationIcon = {
                    // --- UI CHANGE: Back Button ---
                    IconButton(
                        onClick = onNavigateUp,
                        modifier = Modifier
                            .clip(CircleShape) // Rounded shape
                            .background(Color(0xFF333333)) // Darker background
                            .size(40.dp) // Specific size
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack, // Changed to AutoMirrored
                            contentDescription = "Go Back",
                            tint = Color.White // White icon
                        )
                    }
                },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // --- UI CHANGE: Attachment Button ---
                        IconButton(
                            onClick = {
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            modifier = Modifier
                                .clip(CircleShape) // Rounded shape
                                .background(Color(0xFF333333)) // Darker background
                                .size(40.dp) // Specific size
                        ) {
                            Icon(
                                imageVector = Icons.Default.Attachment,
                                contentDescription = "Attach Image",
                                tint = Color.White // White icon
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp)) // Space between buttons

                        // --- UI CHANGE: Save Button ---
                        Button(
                            onClick = {
                                viewModel.onEvent(AddEditNoteEvent.OnSaveNote)
                                onSave()
                            },
                            modifier = Modifier
                                .height(40.dp), // Specific height
                            shape = RoundedCornerShape(20.dp), // Rounded corners
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF333333), // Darker background
                                contentColor = Color.White // White text
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp) // Adjust padding
                        ) {
                            Text("Save", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            )
        },
        // --- UI CHANGE: FloatingActionButton removed ---
        floatingActionButton = { /* No FAB */ }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp) // Adjust padding
                .verticalScroll(scrollState)
        ) {
            if (state.imageUri != null) {
                AsyncImage(
                    model = state.imageUri,
                    contentDescription = "Selected image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // --- UI CHANGE: "Title" as a distinct BasicTextField ---
            BasicTextField(
                value = state.title,
                onValueChange = { viewModel.onEvent(AddEditNoteEvent.OnTitleChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                textStyle = MaterialTheme.typography.headlineLarge.copy(color = Color.White), // Large, white text
                singleLine = false,
                cursorBrush = SolidColor(Color.White),// Allow multiple lines for title if needed, or set true
                decorationBox = { innerTextField ->
                    if (state.title.isEmpty()) {
                        Text(
                            text = "Title",
                            style = MaterialTheme.typography.headlineLarge.copy(color = Color.Gray) // Gray placeholder
                        )
                    }
                    innerTextField()
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- UI CHANGE: "Type something..." as a distinct BasicTextField ---
            BasicTextField(
                value = state.body,
                onValueChange = { viewModel.onEvent(AddEditNoteEvent.OnBodyChanged(it)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 200.dp), // Min height for scroll
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.White), // White text
                cursorBrush = SolidColor(Color.White),
                decorationBox = { innerTextField ->
                    if (state.body.isEmpty()) {
                        Text(
                            text = "Type something...",
                            style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray) // Gray placeholder
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}