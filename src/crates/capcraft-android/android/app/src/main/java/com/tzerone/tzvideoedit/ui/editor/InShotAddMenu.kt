package com.tzerone.tzvideoedit.ui.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tzerone.tzvideoedit.ui.Glyph
import com.tzerone.tzvideoedit.ui.LucideIcons
import com.tzerone.tzvideoedit.ui.Palette

/**
 * InShot-style coral-red "+" button with an upward dropdown menu offering
 * "Blank" and "Video / Photo" (matching the user's reference screenshot).
 */
@Composable
fun InShotAddClipButton(
    onAddBlank: () -> Unit,
    onAddMedia: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Box(
            Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Palette.PlusRed)
                .clickable { expanded = true },
            contentAlignment = Alignment.Center,
        ) {
            Glyph(LucideIcons.Plus, Color.White, size = 24.dp, description = "Add clip")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            offset = DpOffset(0.dp, (-10).dp),
            modifier = Modifier
                .width(196.dp)
                .background(Color.White, RoundedCornerShape(12.dp)),
        ) {
            Column(Modifier.padding(vertical = 2.dp)) {
                Row(
                    Modifier
                        .clickable {
                            expanded = false
                            onAddBlank()
                        }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        "Blank",
                        color = Color(0xFF111318),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f),
                    )
                    Glyph(LucideIcons.SquareDashed, Color(0xFF111318), size = 22.dp, description = "Blank clip")
                }
                HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 1.dp)
                Row(
                    Modifier
                        .clickable {
                            expanded = false
                            onAddMedia()
                        }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        "Video / Photo",
                        color = Color(0xFF111318),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f),
                    )
                    Glyph(LucideIcons.ImagePlus, Color(0xFF111318), size = 22.dp, description = "Video or Photo")
                }
            }
        }
    }
}

/**
 * InShot-style "Mute Clip" / "Unmute" compact toggle beside the "+" button.
 */
@Composable
fun InShotMuteToggle(
    muted: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onToggle)
            .padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Glyph(
            if (muted) LucideIcons.VolumeX else LucideIcons.Volume2,
            if (muted) Palette.Accent else Palette.TextSecondary,
            size = 20.dp,
            description = if (muted) "Unmute clip" else "Mute clip",
        )
        Spacer(Modifier.height(2.dp))
        Text(
            if (muted) "Unmute" else "Mute Clip",
            color = if (muted) Palette.Accent else Palette.TextSecondary,
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium,
        )
    }
}
