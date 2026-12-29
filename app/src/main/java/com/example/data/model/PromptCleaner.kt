package com.example.data.model

object PromptCleaner {

    private val PREAMBLE_PATTERNS = listOf(
        Regex("^(?:here(?:'s|\\s+is)\\s+(?:the|your|an)?\\s*(?:enhanced|refined|improved|structured)?\\s*prompt:?)\\s*", RegexOption.IGNORE_CASE),
        Regex("^(?:sure!?|certainly!?|of\\s+course!?)[^\\n]*\\n+", RegexOption.IGNORE_CASE),
        Regex("^(?:enhanced|refined|improved|structured)\\s*prompt:?\\s*", RegexOption.IGNORE_CASE),
        Regex("^(?:prompt:?)\\s*", RegexOption.IGNORE_CASE),
        Regex("^(?:here\\s+is\\s+the\\s+result:?)\\s*", RegexOption.IGNORE_CASE)
    )

    fun clean(rawOutput: String): String {
        var text = rawOutput.trim()

        // 1. Strip wrapping markdown code blocks (e.g. ```markdown ... ``` or ``` ... ```)
        val codeFenceMatch = Regex("""^```(?:markdown|text|prompt)?\s*\n?([\s\S]*?)\n?```$""", RegexOption.IGNORE_CASE).find(text)
        if (codeFenceMatch != null) {
            text = codeFenceMatch.groupValues[1].trim()
        } else if (text.startsWith("```") && text.endsWith("```") && text.length >= 6) {
            text = text.substring(3, text.length - 3).trim()
        }

        // 2. Strip leading conversational preambles
        for (pattern in PREAMBLE_PATTERNS) {
            text = text.replace(pattern, "").trim()
        }

        // 3. Strip wrapping double quotes if they wrap the entire output
        if ((text.startsWith("\"") && text.endsWith("\"") && text.length > 2) ||
            (text.startsWith("“") && text.endsWith("”") && text.length > 2)) {
            text = text.substring(1, text.length - 1).trim()
        }

        // 4. Strip single wrapping backticks if present
        if (text.startsWith("`") && text.endsWith("`") && text.length > 2) {
            text = text.substring(1, text.length - 1).trim()
        }

        return text
    }
}
