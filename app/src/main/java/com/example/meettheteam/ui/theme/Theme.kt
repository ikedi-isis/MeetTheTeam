package com.example.meettheteam

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val headerBrush = Brush.linearGradient(listOf(Color(0xFF4F46E5), Color(0xFF9333EA)))

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFA5B4FC),
            onPrimary = Color(0xFF1E1B4B),
            primaryContainer = Color(0xFF312E81),
            background = Color(0xFF0F0E1A),
            surface = Color(0xFF0F0E1A),
            surfaceContainerHighest = Color(0xFF1E1C30)
        ),
        shapes = Shapes(medium = RoundedCornerShape(20.dp)),
        content = content
    )
}