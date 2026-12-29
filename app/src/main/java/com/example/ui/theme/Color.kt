package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Neon & Core Brand Colors
val VioletPrimary = Color(0xFF8B5CF6)
val VioletLight = Color(0xFFA78BFA)
val VioletDark = Color(0xFF6D28D9)

val CyanAccent = Color(0xFF06B6D4)
val CyanLight = Color(0xFF38BDF8)

val FuchsiaAccent = Color(0xFFD946EF)
val AmberAccent = Color(0xFFF59E0B)
val EmeraldSuccess = Color(0xFF10B981)
val RoseError = Color(0xFFF43F5E)

// Dark Theme Surfaces
val DarkBg = Color(0xFF0C0A17)
val DarkSurface = Color(0xFF151226)
val DarkSurfaceElevated = Color(0xFF1F1A38)
val DarkSurfaceHighlight = Color(0xFF2B244D)
val DarkBorder = Color(0xFF382F5F)
val DarkCard = DarkSurfaceElevated

val TextPrimaryDark = Color(0xFFF8FAFC)
val TextSecondaryDark = Color(0xFF94A3B8)
val TextMutedDark = Color(0xFF64748B)

// Light Theme Surfaces
val LightBg = Color(0xFFF8FAFC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceElevated = Color(0xFFF1F5F9)
val LightBorder = Color(0xFFE2E8F0)

val TextPrimaryLight = Color(0xFF0F172A)
val TextSecondaryLight = Color(0xFF475569)

// Brushes
val EnhanceGradient = Brush.horizontalGradient(
    listOf(Color(0xFF8B5CF6), Color(0xFF06B6D4))
)

val GlowGradient = Brush.radialGradient(
    colors = listOf(Color(0x4D8B5CF6), Color(0x0006B6D4))
)

