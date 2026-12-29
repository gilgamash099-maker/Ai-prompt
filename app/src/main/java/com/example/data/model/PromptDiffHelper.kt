package com.example.data.model

sealed class DiffToken {
    data class Unchanged(val text: String) : DiffToken()
    data class Added(val text: String) : DiffToken()
    data class Removed(val text: String) : DiffToken()
}

data class VersionComparisonMetrics(
    val originalWordCount: Int,
    val targetWordCount: Int,
    val wordDelta: Int,
    val originalCharCount: Int,
    val targetCharCount: Int,
    val charDelta: Int,
    val additionsCount: Int,
    val removalsCount: Int
)

object PromptDiffHelper {

    fun computeWordDiff(oldText: String, newText: String): List<DiffToken> {
        val oldWords = oldText.split(Regex("(?<=\\s)|(?=\\s)"))
        val newWords = newText.split(Regex("(?<=\\s)|(?=\\s)"))

        val dp = Array(oldWords.size + 1) { IntArray(newWords.size + 1) }

        for (i in 1..oldWords.size) {
            for (j in 1..newWords.size) {
                if (oldWords[i - 1] == newWords[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1
                } else {
                    dp[i][j] = maxOf(dp[i - 1][j], dp[i][j - 1])
                }
            }
        }

        var i = oldWords.size
        var j = newWords.size
        val tokens = mutableListOf<DiffToken>()

        while (i > 0 || j > 0) {
            if (i > 0 && j > 0 && oldWords[i - 1] == newWords[j - 1]) {
                tokens.add(DiffToken.Unchanged(oldWords[i - 1]))
                i--
                j--
            } else if (j > 0 && (i == 0 || dp[i][j - 1] >= dp[i - 1][j])) {
                tokens.add(DiffToken.Added(newWords[j - 1]))
                j--
            } else if (i > 0 && (j == 0 || dp[i][j - 1] < dp[i - 1][j])) {
                tokens.add(DiffToken.Removed(oldWords[i - 1]))
                i--
            }
        }

        return tokens.reversed()
    }

    fun computeMetrics(oldText: String, newText: String): VersionComparisonMetrics {
        val oldWords = oldText.trim().split("\\s+".toRegex()).count { it.isNotBlank() }
        val newWords = newText.trim().split("\\s+".toRegex()).count { it.isNotBlank() }
        val diff = computeWordDiff(oldText, newText)
        var adds = 0
        var rems = 0
        for (token in diff) {
            when (token) {
                is DiffToken.Added -> if (token.text.isNotBlank()) adds++
                is DiffToken.Removed -> if (token.text.isNotBlank()) rems++
                is DiffToken.Unchanged -> {}
            }
        }
        return VersionComparisonMetrics(
            originalWordCount = oldWords,
            targetWordCount = newWords,
            wordDelta = newWords - oldWords,
            originalCharCount = oldText.length,
            targetCharCount = newText.length,
            charDelta = newText.length - oldText.length,
            additionsCount = adds,
            removalsCount = rems
        )
    }
}
