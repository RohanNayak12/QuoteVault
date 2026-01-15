package com.quote.vault.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quote.vault.model.Quote

enum class QuoteCardStyle {
    GRADIENT,
    MINIMAL,
    ELEGANT
}

@Composable
fun ShareableQuoteCard(
    quote: Quote,
    style: QuoteCardStyle = QuoteCardStyle.GRADIENT
) {
    when (style) {
        QuoteCardStyle.GRADIENT -> GradientQuoteCard(quote)
        QuoteCardStyle.MINIMAL -> MinimalQuoteCard(quote)
        QuoteCardStyle.ELEGANT -> ElegantQuoteCard(quote)
    }
}

@Composable
private fun GradientQuoteCard(quote: Quote) {
    Box(
        modifier = Modifier
            .width(400.dp)
            .height(500.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF667eea),
                        Color(0xFF764ba2)
                    )
                )
            )
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "\"",
                fontSize = 72.sp,
                color = Color.White.copy(alpha = 0.3f),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = quote.text,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "— ${quote.author ?: "Unknown"}",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.9f),
                fontStyle = FontStyle.Italic
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "QuoteVault",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.6f),
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Composable
private fun MinimalQuoteCard(quote: Quote) {
    Box(
        modifier = Modifier
            .width(400.dp)
            .height(500.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Category badge
            quote.category?.let { category ->
                Surface(
                    color = Color(0xFFf3f4f6),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    Text(
                        text = category.name.uppercase(),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontSize = 10.sp,
                        color = Color(0xFF6b7280),
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Text(
                text = quote.text,
                fontSize = 22.sp,
                color = Color(0xFF111827),
                lineHeight = 32.sp,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = quote.author ?: "Unknown",
                fontSize = 14.sp,
                color = Color(0xFF6b7280),
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(40.dp))

            Divider(
                modifier = Modifier.width(60.dp),
                thickness = 2.dp,
                color = Color(0xFF111827)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "QuoteVault",
                fontSize = 10.sp,
                color = Color(0xFF9ca3af),
                fontWeight = FontWeight.Light,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
private fun ElegantQuoteCard(quote: Quote) {
    Box(
        modifier = Modifier
            .width(400.dp)
            .height(500.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF1e293b),
                        Color(0xFF0f172a)
                    )
                )
            )
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Decorative top line
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(3.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFfbbf24),
                                Color(0xFFf59e0b)
                            )
                        )
                    )
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = quote.text,
                fontSize = 22.sp,
                color = Color(0xFFf8fafc),
                textAlign = TextAlign.Center,
                lineHeight = 34.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Divider(
                modifier = Modifier.width(40.dp),
                thickness = 1.dp,
                color = Color(0xFFfbbf24).copy(alpha = 0.5f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = quote.author ?: "Unknown",
                fontSize = 14.sp,
                color = Color(0xFFfbbf24),
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.sp
            )

            quote.category?.let { category ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = category.name,
                    fontSize = 11.sp,
                    color = Color(0xFF94a3b8),
                    fontWeight = FontWeight.Light
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "QUOTEVAULT",
                fontSize = 10.sp,
                color = Color(0xFF64748b),
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }
    }
}
