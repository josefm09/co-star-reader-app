package com.costar.reader.logic

import com.google.mlkit.vision.text.Text

data class CoStarReading(
    val date: String,
    val headline: String,
    val doList: List<String>,
    val dontList: List<String>
)

object CoStarParser {
    fun parse(visionText: Text): CoStarReading {
        // Ejemplo muy simple. Mejora esto para producción.
        val blocks = visionText.textBlocks.map { it.text }
        val date = blocks.firstOrNull { it.matches(Regex("\\w+ \\d{1,2}, \\d{4}")) } ?: ""
        val headline = blocks.getOrNull(1) ?: ""
        val doIdx = blocks.indexOfFirst { it.contains("Do", ignoreCase = true) }
        val dontIdx = blocks.indexOfFirst { it.contains("Don't", ignoreCase = true) }
        val doList = if (doIdx != -1 && dontIdx != -1) blocks.subList(doIdx + 1, dontIdx) else emptyList()
        val dontList = if (dontIdx != -1) blocks.drop(dontIdx + 1) else emptyList()
        return CoStarReading(date, headline, doList, dontList)
    }
}