package com.tzerone.tzvideoedit.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tzerone.tzvideoedit.ui.Glyph
import com.tzerone.tzvideoedit.ui.LucideIcons
import com.tzerone.tzvideoedit.ui.Palette

/**
 * Reusable offline preset bar for Adjustment presets, Text Style presets,
 * and Canvas/Project Templates.
 */
@Composable
fun PresetBar(
    category: String,
    label: String = "My Presets",
    onSavePayload: () -> Map<String, Any?>,
    onApplyPreset: (SavedPreset) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var presets by remember(category) { mutableStateOf(PresetStore.list(context, category)) }
    var showSaveDialog by remember { mutableStateOf(false) }
    var draftName by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, color = Palette.TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Row(
                Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Palette.Card)
                    .border(1.dp, Palette.Accent.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .clickable {
                        draftName = "Preset ${presets.size + 1}"
                        showSaveDialog = true
                    }
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Glyph(LucideIcons.Bookmark, Palette.Accent, size = 13.dp, description = "Save preset")
                Spacer(Modifier.width(4.dp))
                Text("Save Preset", color = Palette.Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        if (presets.isNotEmpty()) {
            LazyRow(
                Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(presets, key = { it.id }) { preset ->
                    Row(
                        Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Palette.Card)
                            .border(1.dp, Palette.Divider, RoundedCornerShape(10.dp))
                            .clickable { onApplyPreset(preset) }
                            .padding(start = 10.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(preset.name, color = Palette.Text, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.width(6.dp))
                        Box(
                            Modifier
                                .size(18.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .clickable {
                                    PresetStore.delete(context, category, preset.id)
                                    presets = PresetStore.list(context, category)
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Glyph(LucideIcons.X, Palette.TextTertiary, size = 12.dp, description = "Delete preset")
                        }
                    }
                }
            }
        }
    }

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            containerColor = Palette.Panel,
            title = { Text("Save Preset", color = Palette.Text, fontWeight = FontWeight.SemiBold) },
            text = {
                OutlinedTextField(
                    value = draftName,
                    onValueChange = { draftName = it },
                    singleLine = true,
                    placeholder = { Text("Preset name", color = Palette.TextTertiary) },
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        PresetStore.save(context, category, draftName, onSavePayload())
                        presets = PresetStore.list(context, category)
                        showSaveDialog = false
                    },
                ) {
                    Text("Save", color = Palette.Accent, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel", color = Palette.TextSecondary)
                }
            },
        )
    }
}
