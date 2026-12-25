package com.tzerone.tzvideoedit.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * TZ Video Edit's pure dark palette (zero light theme).
 * Tuned to match the obsidian/midnight TZ icon with cyan-to-violet brand accents
 * and InShot's crisp coral-red timeline "+" action button.
 */
object Palette {
    val Black = Color(0xFF0A0A0E)
    /** The editor's chrome: top bar, timeline, and dock. */
    val Chrome = Color(0xFF101116)
    /** Panels and sheets over the editor. */
    val Panel = Color(0xFF1A1B22)
    /** Cards and raised rows. */
    val Card = Color(0xFF23252F)
    val CardPressed = Color(0xFF2D303D)
    val Divider = Color(0xFF2A2D38)

    /** TZ Brand gradient colors (matching the TZ Video Edit launcher icon). */
    val Accent = Color(0xFF38BDF8)
    val AccentSecondary = Color(0xFF8B5CF6)
    val AccentGradient = Brush.linearGradient(listOf(Color(0xFF38BDF8), Color(0xFF6366F1), Color(0xFFA855F7)))
    /** InShot-style coral-red "+" button on the timeline. */
    val PlusRed = Color(0xFFFF2E54)
    /** Words on the accent. */
    val OnAccent = Color(0xFF0B1020)

    /** The editor's top part: top bar, preview surround, and play bar. */
    val EditorTop = Color(0xFF14151A)
    /** The timeline and the bottom bar under it. */
    val Timeline = Color(0xFF181920)
    /** The bottom bar while a clip is selected, and the panels. */
    val DockSelected = Color(0xFF23252F)
    /** The back button of a bottom bar level. */
    val DockBack = Color(0xFF343746)
    /** Labels and icons in the bottom bar. */
    val DockText = Color(0xFFE4E6EE)
    /** The resolution chip in the top bar. */
    val Chip = Color(0xFF252732)
    /** The "add audio" / "add text" rows and their tiles. */
    val HintRow = Color(0xFF20222B)
    val HintIcon = Color(0xFF727688)

    val Text = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFA0A5B8)
    val TextTertiary = Color(0xFF686D80)
    val Disabled = Color(0xFF454959)

    /** Timeline clip colors by row (InShot-inspired vibrant pills). */
    val TextClip = Color(0xFF5DBE6E)
    /** Captions, amber-gold pill. */
    val CaptionClip = Color(0xFFE5A00D)
    val EffectClip = Color(0xFF8B5CF6)
    val FilterClip = Color(0xFFEC4899)
    val StickerClip = Color(0xFFF59E0B)
    val AudioClip = Color(0xFF1E4F5E)
    /** Beat marks on sound clips. */
    val Beat = Color(0xFFFFD60A)
    val AudioWave = Color(0xFF38BDF8)
    val OverlayClip = Color(0xFF2B2E3B)
    val Danger = Color(0xFFFF455B)
    val Success = Color(0xFF22C55E)
}

object Type {
    val Title = TextStyle(color = Palette.Text, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
    val Body = TextStyle(color = Palette.Text, fontSize = 14.sp)
    val BodyStrong = TextStyle(color = Palette.Text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    val Small = TextStyle(color = Palette.TextSecondary, fontSize = 12.sp)
    val Tiny = TextStyle(color = Palette.TextSecondary, fontSize = 10.sp)
    val DockLabel = TextStyle(color = Palette.DockText, fontSize = 10.5.sp, fontWeight = FontWeight.Medium)
}

@Composable
fun TzVideoEditTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Palette.Accent,
            secondary = Palette.AccentSecondary,
            onPrimary = Palette.OnAccent,
            background = Palette.Black,
            surface = Palette.Panel,
            surfaceVariant = Palette.Card,
            onSurface = Palette.Text,
            onBackground = Palette.Text,
            error = Palette.Danger,
        ),
        content = content,
    )
}
