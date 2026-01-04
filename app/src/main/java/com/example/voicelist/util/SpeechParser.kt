package com.example.voicelist.util

import java.text.Normalizer

object SpeechParser {

    // Normaliza frase a múltiples items y reemplaza números en palabras por dígitos.
    fun parse(raw: String): List<String> {
        if (raw.isBlank()) return emptyList()
        val normalizedNumbers = normalizeNumbers(raw)
        val separated = splitItems(normalizedNumbers)
        return separated.mapNotNull { it.trim().trim(',',';','.') }
            .filter { it.isNotEmpty() }
    }

    private fun splitItems(text: String): List<String> {
        val cleaned = text
            .replace(";", ",")
            .replace(Regex("\\s+y\\s+", RegexOption.IGNORE_CASE), ", ")
            .replace(Regex("\\s+e\\s+", RegexOption.IGNORE_CASE), ", ")
        return cleaned.split(Regex(","))
    }

    // Convierte números españoles básicos a dígitos.
    fun normalizeNumbers(text: String): String {
        val tokens = text.split(Regex("(\\s+)")).map { it }
        val builder = StringBuilder()
        tokens.forEachIndexed { index, token ->
            val cleaned = token.trim()
            if (cleaned.isEmpty()) return@forEachIndexed
            val normalizedToken = numberWordToDigit(cleaned, index == 0)
            if (builder.isNotEmpty()) builder.append(' ')
            builder.append(normalizedToken)
        }
        return builder.toString()
    }

    private fun numberWordToDigit(token: String, isFirst: Boolean): String {
        val normalized = stripAccents(token.lowercase())
        val map = baseNumberMap()
        map[normalized]?.let { return it }

        // Manejo simple de veinti + uno/dos...
        if (normalized.startsWith("veinti")) {
            val suffix = normalized.removePrefix("veinti")
            map[suffix]?.let { return "2" }
        }

        // Caso "un"/"una" como 1 al inicio o seguido de unidad común
        if ((normalized == "un" || normalized == "una" || normalized == "uno") && isFirst) {
            return "1"
        }

        return token
    }

    private fun baseNumberMap(): MutableMap<String, String> = mutableMapOf(
        "cero" to "0",
        "uno" to "1",
        "una" to "1",
        "un" to "1",
        "dos" to "2",
        "tres" to "3",
        "cuatro" to "4",
        "cinco" to "5",
        "seis" to "6",
        "siete" to "7",
        "ocho" to "8",
        "nueve" to "9",
        "diez" to "10",
        "once" to "11",
        "doce" to "12",
        "trece" to "13",
        "catorce" to "14",
        "quince" to "15",
        "dieciseis" to "16",
        "diecisiete" to "17",
        "dieciocho" to "18",
        "diecinueve" to "19",
        "veinte" to "20",
        "veintiuno" to "21",
        "veintidos" to "22",
        "veintitres" to "23",
        "veinticuatro" to "24",
        "veinticinco" to "25",
        "veintiseis" to "26",
        "veintisiete" to "27",
        "veintiocho" to "28",
        "veintinueve" to "29",
        "treinta" to "30"
    )

    private fun stripAccents(input: String): String {
        val normalized = Normalizer.normalize(input, Normalizer.Form.NFD)
        return Regex("\\p{InCombiningDiacriticalMarks}+").replace(normalized, "")
    }
}
