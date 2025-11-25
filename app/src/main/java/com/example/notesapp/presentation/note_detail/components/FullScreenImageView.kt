// In package: com.example.notesapp.presentation.note_detail.components

package com.example.notesapp.presentation.note_detail.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.forEachGesture
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.abs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FullScreenImageView(
    imageUris: List<String>,
    startIndex: Int,
    onClose: () -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { imageUris.size }
    )
    val scope = rememberCoroutineScope()

    // --- 1. We use Animatable for smooth "snap-back" ---
    val scale = remember { Animatable(1f) }
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }
    val backgroundAlpha = remember { Animatable(1f) }

    // --- 2. Reset gestures when the page changes ---
    LaunchedEffect(pagerState.currentPage) {
        if (scale.value != 1f || offsetX.value != 0f || offsetY.value != 0f) {
            scale.animateTo(1f)
            offsetX.animateTo(0f)
            offsetY.animateTo(0f)
        }
    }

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnClickOutside = true
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {

                    alpha = backgroundAlpha.value
                },
            contentAlignment = Alignment.Center
        ) {
            HorizontalPager(
                state = pagerState,
                pageSize = PageSize.Fill,
                modifier = Modifier.fillMaxSize(),

                userScrollEnabled = scale.value == 1f && offsetY.value == 0f
            ) { page ->
                Image(
                    painter = rememberAsyncImagePainter(imageUris[page]),
                    contentDescription = "Full screen image",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            // Apply all our gesture transformations
                            scaleX = scale.value
                            scaleY = scale.value
                            translationX = offsetX.value
                            translationY = offsetY.value
                        }
                        // --- 4. THE MASTER GESTURE DETECTOR ---
                        .pointerInput(Unit) {
                            coroutineScope {
                                forEachGesture {
                                    awaitPointerEventScope {
                                        awaitFirstDown(requireUnconsumed = false)
                                        do {
                                            val event = awaitPointerEvent()

                                            val zoom = event.calculateZoom()
                                            val pan = event.calculatePan()

                                            launch {
                                                // --- If you pinch: Zoom ---
                                                scale.snapTo((scale.value * zoom).coerceIn(1f, 5f))
                                            }

                                            if (scale.value > 1f) {
                                                // --- If zoomed in: Pan ---
                                                launch {
                                                    offsetX.snapTo(offsetX.value + pan.x)
                                                    offsetY.snapTo(offsetY.value + pan.y)
                                                }
                                            } else {
                                                // --- If zoomed out: Swipe or Dismiss ---
                                                // Check if gesture is more horizontal or vertical
                                                if (abs(pan.x) > abs(pan.y)) {
                                                    // This is a SWIPE gesture
                                                    // We let the Pager handle it, so we do nothing here.
                                                } else {
                                                    // This is a DISMISS gesture
                                                    launch {
                                                        offsetY.snapTo(offsetY.value + pan.y)
                                                        // Fade out as we drag
                                                        backgroundAlpha.snapTo(1f - (abs(offsetY.value) / 1000f).coerceIn(0f, 1f))
                                                    }
                                                }
                                            }

                                        } while (event.changes.any { it.pressed })

                                        // --- 5. GESTURE END LOGIC ---
                                        launch {
                                            val dismissThreshold = 100.dp.toPx()
                                            if (abs(offsetY.value) > dismissThreshold) {
                                                // Fling to dismiss
                                                onClose()
                                            } else {
                                                // Snap back to center
                                                scale.animateTo(1f, tween(300))
                                                offsetX.animateTo(0f, tween(300))
                                                offsetY.animateTo(0f, tween(300))
                                                backgroundAlpha.animateTo(1f, tween(300))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                )
            }

            // --- Close Button ---
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close full screen image",
                    tint = Color.White
                )
            }

            // --- Page Indicator ---
            Text(
                text = "",
                //text = "${pagerState.currentPage + 1}/${imageUris.size}"
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp)
            )
        }
    }
}