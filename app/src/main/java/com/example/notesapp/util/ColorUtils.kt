// In package: com.example.notesapp.presentation.util

package com.example.notesapp.util

import androidx.compose.ui.graphics.Color
import kotlin.math.abs

// We'll use an 'object' (a singleton) to hold our colors
// so we can access them from anywhere.
object NoteColors {

    val niceColors = listOf(
//        Color(0xFFFFF176),
//        Color(0xFF81C784),
//        Color(0xFF64B5F6),
//        Color(0xFFBA68C8),
//        Color(0xFFFF8A65),
//        Color(0xFFFFA726),
//        Color(0xFFA1887F),
//        Color(0xFF4DD0E1),
        Color(0xFFFFF59D), // warm soft yellow
        Color(0xFF81C784), // muted green
        Color(0xFF64B5F6), // soft blue
        Color(0xFF9575CD), // calm purple
        Color(0xFFFFAB91), // peach
        Color(0xFFFFCC80), // orange
        Color(0xFFBCAAA4), // taupe
        Color(0xFF80DEEA)  //
        )

    /**
     * Gets a stable, deterministic color for any note ID.
     */
    fun getColorForNote(noteId: String): Color {
        val colorIndex = abs(noteId.hashCode()) % niceColors.size
        return niceColors[colorIndex]
    }
}