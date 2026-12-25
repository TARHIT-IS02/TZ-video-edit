package com.tzerone.tzvideoedit.ui.common

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

/**
 * Local, 100% offline preset & template storage for TZ Video Edit.
 *
 * Stores user-saved presets inside app-private filesDir as clean JSON files:
 *  - adjustment_presets.json
 *  - text_style_presets.json
 *  - project_templates.json
 */
data class SavedPreset(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val category: String,
    val payloadJson: String,
    val createdAt: Long = System.currentTimeMillis(),
)

object PresetStore {
    const val CATEGORY_ADJUST = "adjustment_presets"
    const val CATEGORY_TEXT = "text_style_presets"
    const val CATEGORY_TEMPLATE = "project_templates"

    private fun fileFor(context: Context, category: String): File {
        val dir = File(context.filesDir, "tz_presets").apply { mkdirs() }
        return File(dir, "$category.json")
    }

    fun list(context: Context, category: String): List<SavedPreset> {
        val file = fileFor(context, category)
        if (!file.isFile) return emptyList()
        return runCatching {
            val arr = JSONArray(file.readText())
            List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                SavedPreset(
                    id = obj.optString("id", UUID.randomUUID().toString()),
                    name = obj.optString("name", "Preset ${i + 1}"),
                    category = category,
                    payloadJson = obj.optString("payload", "{}"),
                    createdAt = obj.optLong("createdAt", 0L),
                )
            }.sortedByDescending { it.createdAt }
        }.getOrDefault(emptyList())
    }

    fun save(context: Context, category: String, name: String, payload: Map<String, Any?>): SavedPreset {
        val cleanName = name.trim().ifEmpty { "Preset" }
        val payloadObj = JSONObject()
        payload.forEach { (k, v) -> payloadObj.put(k, v) }
        val preset = SavedPreset(
            name = cleanName,
            category = category,
            payloadJson = payloadObj.toString(),
        )
        val updated = listOf(preset) + list(context, category)
        writeAll(context, category, updated)
        return preset
    }

    fun delete(context: Context, category: String, id: String) {
        val updated = list(context, category).filterNot { it.id == id }
        writeAll(context, category, updated)
    }

    fun rename(context: Context, category: String, id: String, newName: String) {
        val clean = newName.trim()
        if (clean.isEmpty()) return
        val updated = list(context, category).map {
            if (it.id == id) it.copy(name = clean) else it
        }
        writeAll(context, category, updated)
    }

    fun readPayload(preset: SavedPreset): JSONObject =
        runCatching { JSONObject(preset.payloadJson) }.getOrDefault(JSONObject())

    private fun writeAll(context: Context, category: String, presets: List<SavedPreset>) {
        val arr = JSONArray()
        for (p in presets) {
            arr.put(
                JSONObject().apply {
                    put("id", p.id)
                    put("name", p.name)
                    put("payload", p.payloadJson)
                    put("createdAt", p.createdAt)
                },
            )
        }
        fileFor(context, category).writeText(arr.toString())
    }
}
