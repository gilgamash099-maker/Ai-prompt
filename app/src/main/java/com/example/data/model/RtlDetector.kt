package com.example.data.model

object RtlDetector {

    // Matches Arabic, Persian, Urdu, Hebrew and related RTL unicode blocks
    private val RTL_CHAR_REGEX = Regex("[\\u0600-\\u06FF\\u0750-\\u077F\\u08A0-\\u08FF\\uFB50-\\uFDFF\\uFE70-\\uFEFF]")
    
    // Specifically Persian specific characters (گ چ پ ژ ک ی)
    private val PERSIAN_SPECIFIC_REGEX = Regex("[\\u06AF\\u0686\\u067E\\u0698\\u06A9\\u06CC]")

    /**
     * Checks if the text has significant RTL content or starts with RTL characters.
     */
    fun isRtl(text: String): Boolean {
        if (text.isBlank()) return false

        // Look at the first strong directional character
        for (char in text) {
            if (char.isWhitespace() || char.isDigit() || !char.isLetter()) continue
            val charStr = char.toString()
            if (RTL_CHAR_REGEX.containsMatchIn(charStr)) return true
            // If the first alphabetical character is LTR (e.g. English), check overall proportion
            break
        }

        // Count RTL chars vs total letters
        val rtlCount = RTL_CHAR_REGEX.findAll(text).count()
        val letterCount = text.count { it.isLetter() }

        return letterCount > 0 && (rtlCount.toDouble() / letterCount.toDouble() > 0.3)
    }

    /**
     * Provides a localized descriptive badge for the detected script
     */
    fun getScriptDetails(text: String): ScriptInfo {
        if (!isRtl(text)) {
            return ScriptInfo(isRtl = false, label = "LTR (Left-to-Right)")
        }

        val isPersian = PERSIAN_SPECIFIC_REGEX.containsMatchIn(text)
        return ScriptInfo(
            isRtl = true,
            label = if (isPersian) "RTL: فارسی (Persian)" else "RTL: العربية / فارسی"
        )
    }
}

data class ScriptInfo(
    val isRtl: Boolean,
    val label: String
)
