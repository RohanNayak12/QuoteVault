package com.quote.vault.ui.screens

import android.graphics.Bitmap
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.unit.dp
import com.quote.vault.model.Quote
import dev.shreyaspatil.capturable.Capturable
import dev.shreyaspatil.capturable.controller.rememberCaptureController

@Composable
fun ShareQuoteDialog(
    quote: Quote,
    onDismiss: () -> Unit,
    onShareAsImage: (Bitmap) -> Unit,
    onSaveAsImage: (Bitmap) -> Unit
) {
    val captureController = rememberCaptureController()
    var capturedBitmap by remember { mutableStateOf<ImageBitmap?>(null) }
    var selectedStyle by remember { mutableStateOf(QuoteCardStyle.GRADIENT) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Share Quote") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Style Selection
                Text(
                    "Choose a style:",
                    style = MaterialTheme.typography.labelLarge
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedStyle == QuoteCardStyle.GRADIENT,
                        onClick = {
                            selectedStyle = QuoteCardStyle.GRADIENT
                            capturedBitmap = null
                        },
                        label = { Text("Gradient") },
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = selectedStyle == QuoteCardStyle.MINIMAL,
                        onClick = {
                            selectedStyle = QuoteCardStyle.MINIMAL
                            capturedBitmap = null
                        },
                        label = { Text("Minimal") },
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = selectedStyle == QuoteCardStyle.ELEGANT,
                        onClick = {
                            selectedStyle = QuoteCardStyle.ELEGANT
                            capturedBitmap = null
                        },
                        label = { Text("Elegant") },
                        modifier = Modifier.weight(1f)
                    )
                }

                HorizontalDivider()

                // Preview
                Capturable(
                    controller = captureController,
                    onCaptured = { bitmap, error ->
                        if (bitmap != null) {
                            capturedBitmap = bitmap
                        }
                    }
                ) {
                    ShareableQuoteCard(quote = quote, style = selectedStyle)
                }
            }
        },
        confirmButton = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (capturedBitmap == null) {
                    Button(
                        onClick = { captureController.capture() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Generate Image")
                    }
                } else {
                    Button(
                        onClick = { onShareAsImage(capturedBitmap!!.asAndroidBitmap()) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Share")
                    }
                    OutlinedButton(
                        onClick = { onSaveAsImage(capturedBitmap!!.asAndroidBitmap()) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save to Gallery")
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancel")
                }
            }
        },
        dismissButton = {}
    )
}