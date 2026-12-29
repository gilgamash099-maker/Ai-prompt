package com.example.data.model

import android.content.Context
import android.content.Intent
import com.example.data.local.PromptHistoryEntity
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ExportFormat(val displayName: String, val extension: String, val mimeType: String) {
    MARKDOWN("Markdown (.md)", "md", "text/markdown"),
    JSON("JSON (.json)", "json", "application/json"),
    PLAIN_TEXT("Plain Text (.txt)", "txt", "text/plain"),
    CSV("CSV Spreadsheet (.csv)", "csv", "text/csv")
}

object PromptExportHelper {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())

    fun generateMarkdown(items: List<PromptHistoryEntity>): String {
        return buildString {
            append("# Exported Prompts (${items.size} items)\n\n")
            append("Exported on ${dateFormat.format(Date())} via Prompt Studio\n\n---\n\n")
            items.forEachIndexed { index, item ->
                val title = item.customName.ifBlank { "Prompt #${index + 1}" }
                append("## $title\n\n")
                append("- **Category:** ${item.category.ifBlank { "General" }}\n")
                if (item.tags.isNotBlank()) {
                    append("- **Tags:** ${item.tags}\n")
                }
                append("- **Style:** ${item.styleId} | **Provider:** ${item.providerId} (${item.modelId})\n")
                append("- **Date:** ${dateFormat.format(Date(item.timestamp))}\n\n")
                append("### Original Input\n```text\n${item.originalText}\n```\n\n")
                append("### Enhanced Prompt\n```text\n${item.enhancedText}\n```\n\n")
                if (item.notes.isNotBlank()) {
                    append("> **Notes:** ${item.notes}\n\n")
                }
                append("---\n\n")
            }
        }
    }

    fun generateJson(items: List<PromptHistoryEntity>): String {
        val root = JSONObject()
        root.put("exportDate", dateFormat.format(Date()))
        root.put("itemCount", items.size)
        val array = JSONArray()
        items.forEach { item ->
            val obj = JSONObject().apply {
                put("id", item.id)
                put("customName", item.customName)
                put("category", item.category)
                put("tags", item.tags)
                put("originalText", item.originalText)
                put("enhancedText", item.enhancedText)
                put("styleId", item.styleId)
                put("providerId", item.providerId)
                put("modelId", item.modelId)
                put("timestamp", item.timestamp)
                put("formattedDate", dateFormat.format(Date(item.timestamp)))
                put("isFavorite", item.isFavorite)
                put("notes", item.notes)
            }
            array.put(obj)
        }
        root.put("prompts", array)
        return root.toString(2)
    }

    fun generatePlainText(items: List<PromptHistoryEntity>): String {
        return buildString {
            append("EXPORTED PROMPTS BATCH (${items.size} items)\n")
            append("Date: ${dateFormat.format(Date())}\n\n")
            append("=".repeat(40) + "\n\n")
            items.forEachIndexed { index, item ->
                val title = item.customName.ifBlank { "Prompt #${index + 1}" }
                append("[$title] - ${item.category}\n")
                if (item.tags.isNotBlank()) append("Tags: ${item.tags}\n")
                append("Date: ${dateFormat.format(Date(item.timestamp))}\n")
                append("ORIGINAL:\n${item.originalText}\n\n")
                append("ENHANCED:\n${item.enhancedText}\n\n")
                append("-".repeat(30) + "\n\n")
            }
        }
    }

    fun generateCsv(items: List<PromptHistoryEntity>): String {
        return buildString {
            append("ID,Custom Name,Category,Tags,Original Text,Enhanced Text,Style,Provider,Model,Timestamp,Is Favorite\n")
            items.forEach { item ->
                val escapedOrig = "\"" + item.originalText.replace("\"", "\"\"") + "\""
                val escapedEnh = "\"" + item.enhancedText.replace("\"", "\"\"") + "\""
                val escapedName = "\"" + item.customName.replace("\"", "\"\"") + "\""
                val escapedCat = "\"" + item.category.replace("\"", "\"\"") + "\""
                val escapedTags = "\"" + item.tags.replace("\"", "\"\"") + "\""
                append("${item.id},$escapedName,$escapedCat,$escapedTags,$escapedOrig,$escapedEnh,${item.styleId},${item.providerId},${item.modelId},${item.timestamp},${item.isFavorite}\n")
            }
        }
    }

    fun shareExport(context: Context, items: List<PromptHistoryEntity>, format: ExportFormat) {
        val content = when (format) {
            ExportFormat.MARKDOWN -> generateMarkdown(items)
            ExportFormat.JSON -> generateJson(items)
            ExportFormat.PLAIN_TEXT -> generatePlainText(items)
            ExportFormat.CSV -> generateCsv(items)
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = format.mimeType
            putExtra(Intent.EXTRA_SUBJECT, "Exported Prompts Batch (${items.size} items)")
            putExtra(Intent.EXTRA_TEXT, content)
        }
        val chooser = Intent.createChooser(intent, "Export ${items.size} prompts via...")
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(chooser)
    }

    fun generateBatchMarkdown(items: List<BatchPromptItem>): String {
        return buildString {
            append("# Batch Processed Prompts (${items.size} items)\n\n")
            append("Generated on ${dateFormat.format(Date())} via Prompt Studio Batch Mode\n\n---\n\n")
            items.forEachIndexed { index, item ->
                append("## Item #${index + 1} [${item.status.name}]\n\n")
                if (item.styleUsed.isNotBlank()) append("- **Style/Template:** ${item.styleUsed}\n")
                append("- **Duration:** ${item.durationMs}ms\n\n")
                append("### Raw Input\n```text\n${item.rawPrompt}\n```\n\n")
                if (item.enhancedPrompt.isNotBlank()) {
                    append("### Enhanced Output\n```text\n${item.enhancedPrompt}\n```\n\n")
                }
                if (item.errorMessage != null) {
                    append("> **Error:** ${item.errorMessage}\n\n")
                }
                append("---\n\n")
            }
        }
    }

    fun generateBatchJson(items: List<BatchPromptItem>): String {
        val root = JSONObject()
        root.put("batchDate", dateFormat.format(Date()))
        root.put("itemCount", items.size)
        val array = JSONArray()
        items.forEachIndexed { index, item ->
            val obj = JSONObject().apply {
                put("index", index + 1)
                put("rawPrompt", item.rawPrompt)
                put("enhancedPrompt", item.enhancedPrompt)
                put("status", item.status.name)
                put("durationMs", item.durationMs)
                put("styleUsed", item.styleUsed)
                item.errorMessage?.let { put("errorMessage", it) }
            }
            array.put(obj)
        }
        root.put("items", array)
        return root.toString(2)
    }

    fun generateBatchPlainText(items: List<BatchPromptItem>): String {
        return buildString {
            append("BATCH PROCESSED PROMPTS (${items.size} items)\n")
            append("Date: ${dateFormat.format(Date())}\n\n")
            append("=".repeat(40) + "\n\n")
            items.forEachIndexed { index, item ->
                append("ITEM #${index + 1} (${item.styleUsed})\n")
                append("RAW:\n${item.rawPrompt}\n\n")
                append("ENHANCED:\n${item.enhancedPrompt.ifBlank { "[No output / Failed]" }}\n\n")
                append("-".repeat(30) + "\n\n")
            }
        }
    }

    fun generateBatchCsv(items: List<BatchPromptItem>): String {
        return buildString {
            append("Item Number,Status,Style Used,Raw Input,Enhanced Output,Duration (ms)\n")
            items.forEachIndexed { index, item ->
                val escapedRaw = "\"" + item.rawPrompt.replace("\"", "\"\"") + "\""
                val escapedEnh = "\"" + item.enhancedPrompt.replace("\"", "\"\"") + "\""
                val escapedStyle = "\"" + item.styleUsed.replace("\"", "\"\"") + "\""
                append("${index + 1},${item.status.name},$escapedStyle,$escapedRaw,$escapedEnh,${item.durationMs}\n")
            }
        }
    }

    fun shareBatchExport(context: Context, items: List<BatchPromptItem>, format: ExportFormat) {
        val content = when (format) {
            ExportFormat.MARKDOWN -> generateBatchMarkdown(items)
            ExportFormat.JSON -> generateBatchJson(items)
            ExportFormat.PLAIN_TEXT -> generateBatchPlainText(items)
            ExportFormat.CSV -> generateBatchCsv(items)
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = format.mimeType
            putExtra(Intent.EXTRA_SUBJECT, "Batch Processed Prompts (${items.size} items)")
            putExtra(Intent.EXTRA_TEXT, content)
        }
        val chooser = Intent.createChooser(intent, "Export ${items.size} batch prompts via...")
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(chooser)
    }
}
