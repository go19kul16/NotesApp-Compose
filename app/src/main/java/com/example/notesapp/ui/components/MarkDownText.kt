// In package: com.example.notesapp.ui.components

package com.example.notesapp.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.mikepenz.markdown.compose.Markdown
import com.mikepenz.markdown.model.markdownColor
import com.mikepenz.markdown.model.markdownTypography

/**
 * A composable that renders Markdown using the 'com.mikepenz'
 * pure-Compose library.
 */
@Composable
fun MarkdownText(
    markdown: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyLarge
) {
    // This 'Markdown' composable comes from the new library
    Markdown(
        content = markdown,
        modifier = modifier,

        // This will correctly style links and text
        colors = markdownColor(
            text = style.color,
            linkText = MaterialTheme.colorScheme.primary
        ),

        // This will correctly style bold text
        typography = markdownTypography(
            text = style
        )
    )
}