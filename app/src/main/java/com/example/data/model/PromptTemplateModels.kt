package com.example.data.model

import com.example.data.local.PromptTemplateEntity
import com.example.data.templates.AcademicTemplates
import com.example.data.templates.AdvancedFrameworkTemplates
import com.example.data.templates.BusinessTemplates
import com.example.data.templates.CodingTemplates
import com.example.data.templates.CreativeTemplates
import com.example.data.templates.DataScienceTemplates
import com.example.data.templates.EducationTemplates
import com.example.data.templates.GameDesignTemplates
import com.example.data.templates.GeneralTemplates
import com.example.data.templates.MarketingTemplates
import com.example.data.templates.ProductivityTemplates
import com.example.data.templates.PromptEngineeringTemplates
import org.json.JSONArray
import org.json.JSONObject

enum class TemplateCategory(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String
) {
    GENERAL(
        id = "general",
        title = "General",
        emoji = "💡",
        description = "Multi-purpose productivity, daily workflows, summarization & general problem solving"
    ),
    CODING(
        id = "coding",
        title = "Coding & Engineering",
        emoji = "💻",
        description = "System architecture, security audits, root-cause debugging, unit tests & API design"
    ),
    CREATIVE_WRITING(
        id = "creative_writing",
        title = "Creative Writing",
        emoji = "✍️",
        description = "Immersive scene crafting, character dialogue subtext, world-building & screenplays"
    ),
    ACADEMIC_RESEARCH(
        id = "academic_research",
        title = "Academic Research",
        emoji = "🎓",
        description = "Systematic literature reviews, experimental methodology, peer-review rebuttal & thesis abstracts"
    ),
    BUSINESS_STRATEGY(
        id = "business_strategy",
        title = "Business & Strategy",
        emoji = "📊",
        description = "Product requirements (PRD), executive decision memos, pitch narratives & user research"
    ),
    META_PROMPTING(
        id = "meta_prompting",
        title = "Prompt Engineering",
        emoji = "⚡",
        description = "Few-Shot Chain-of-Thought (CoT), system personas, and cognitive verification scaffolds"
    ),
    MARKETING_GROWTH(
        id = "marketing_growth",
        title = "Marketing & Copywriting",
        emoji = "🚀",
        description = "High-converting ad angles, viral social hooks, SEO cluster strategies & email drips"
    ),
    DATA_SCIENCE(
        id = "data_science",
        title = "Data & Machine Learning",
        emoji = "📈",
        description = "Complex SQL window queries, RAG chunking, feature engineering & A/B testing protocols"
    ),
    EDUCATION_TUTORING(
        id = "education_tutoring",
        title = "Education & Tutoring",
        emoji = "🧠",
        description = "Feynman mental models, Socratic tutoring, spaced repetition & curriculum design"
    ),
    PRODUCTIVITY_LEGAL(
        id = "productivity_legal",
        title = "Productivity & Legal",
        emoji = "⚖️",
        description = "Contract clause plain-English breakdowns, negotiation scripts & executive time-boxing"
    ),
    GAME_DESIGN_RPG(
        id = "game_design_rpg",
        title = "Game Design & RPG",
        emoji = "🎲",
        description = "D&D 5e encounters, hard magic systems, branching dialogue trees & game loops"
    );

    companion object {
        fun fromId(id: String): TemplateCategory {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: CODING
        }
    }
}

data class TemplateVariable(
    val key: String,
    val label: String,
    val defaultValue: String,
    val placeholderHint: String = ""
)

data class PromptTemplate(
    val id: String,
    val title: String,
    val category: TemplateCategory,
    val shortDescription: String,
    val rolePersona: String,
    val recommendedStyle: EnhanceStyle,
    val tags: List<String>,
    val structureSteps: List<String>,
    val variables: List<TemplateVariable>,
    val templateBody: String,
    val isUserDefined: Boolean = false
) {
    fun render(values: Map<String, String>): String {
        var result = templateBody
        variables.forEach { variable ->
            val replacement = values[variable.key]?.takeIf { it.isNotBlank() } ?: variable.defaultValue
            result = result.replace("[${variable.key}]", replacement)
            result = result.replace("[${variable.label}]", replacement)
        }
        return result.trim()
    }

    fun toEntity(isUserDefined: Boolean = this.isUserDefined): PromptTemplateEntity {
        val varsArray = JSONArray()
        variables.forEach { v ->
            val obj = JSONObject()
            obj.put("key", v.key)
            obj.put("label", v.label)
            obj.put("defaultValue", v.defaultValue)
            obj.put("placeholderHint", v.placeholderHint)
            varsArray.put(obj)
        }

        return PromptTemplateEntity(
            id = id,
            title = title,
            categoryId = category.id,
            categoryTitle = category.title,
            shortDescription = shortDescription,
            rolePersona = rolePersona,
            recommendedStyleId = recommendedStyle.id,
            tags = tags.joinToString(","),
            structureSteps = structureSteps.joinToString("||"),
            variablesJson = varsArray.toString(),
            templateBody = templateBody,
            isUserDefined = isUserDefined
        )
    }

    companion object {
        fun fromEntity(entity: PromptTemplateEntity): PromptTemplate {
            val parsedVars = mutableListOf<TemplateVariable>()
            if (entity.variablesJson.isNotBlank()) {
                try {
                    val array = JSONArray(entity.variablesJson)
                    for (i in 0 until array.length()) {
                        val obj = array.getJSONObject(i)
                        parsedVars.add(
                            TemplateVariable(
                                key = obj.optString("key", ""),
                                label = obj.optString("label", ""),
                                defaultValue = obj.optString("defaultValue", ""),
                                placeholderHint = obj.optString("placeholderHint", "")
                            )
                        )
                    }
                } catch (_: Exception) {}
            }

            val cat = TemplateCategory.entries.find {
                it.id.equals(entity.categoryId, ignoreCase = true) ||
                        it.title.equals(entity.categoryTitle, ignoreCase = true) ||
                        it.name.equals(entity.categoryId, ignoreCase = true)
            } ?: TemplateCategory.CODING

            val style = EnhanceStyle.fromId(entity.recommendedStyleId)

            return PromptTemplate(
                id = entity.id,
                title = entity.title,
                category = cat,
                shortDescription = entity.shortDescription,
                rolePersona = entity.rolePersona,
                recommendedStyle = style,
                tags = entity.tags.split(",").map { it.trim() }.filter { it.isNotBlank() },
                structureSteps = entity.structureSteps.split("||").map { it.trim() }.filter { it.isNotBlank() },
                variables = parsedVars,
                templateBody = entity.templateBody,
                isUserDefined = entity.isUserDefined
            )
        }
    }
}

object TemplateCatalog {

    val allTemplates: List<PromptTemplate> = buildList {
        addAll(GeneralTemplates.list)
        addAll(CodingTemplates.list)
        addAll(CreativeTemplates.list)
        addAll(AcademicTemplates.list)
        addAll(BusinessTemplates.list)
        addAll(PromptEngineeringTemplates.list)
        addAll(AdvancedFrameworkTemplates.list)
        addAll(MarketingTemplates.list)
        addAll(DataScienceTemplates.list)
        addAll(EducationTemplates.list)
        addAll(ProductivityTemplates.list)
        addAll(GameDesignTemplates.list)
    }

    fun getTemplatesForCategory(category: TemplateCategory?): List<PromptTemplate> {
        if (category == null) return allTemplates
        return allTemplates.filter { it.category == category }
    }

    fun getRandomCategory(): TemplateCategory = TemplateCategory.entries.random()

    fun getRandomTemplate(category: TemplateCategory? = null): PromptTemplate {
        val pool = getTemplatesForCategory(category)
        return pool.randomOrNull() ?: allTemplates.first()
    }

    fun searchTemplates(query: String, category: TemplateCategory? = null): List<PromptTemplate> {
        val base = getTemplatesForCategory(category)
        if (query.isBlank()) return base
        val q = query.trim().lowercase()
        return base.filter { template ->
            template.title.lowercase().contains(q) ||
                template.shortDescription.lowercase().contains(q) ||
                template.rolePersona.lowercase().contains(q) ||
                template.tags.any { it.lowercase().contains(q) } ||
                template.category.title.lowercase().contains(q)
        }
    }

    fun getTemplatesForStructureFilter(filter: String): List<PromptTemplate> {
        return when (filter.lowercase()) {
            "copywriting" -> allTemplates.filter {
                it.tags.any { t -> t.contains("Copywriting", ignoreCase = true) || t.contains("Hooks", ignoreCase = true) || t.contains("Sales", ignoreCase = true) || t.contains("Email", ignoreCase = true) } ||
                it.title.contains("Copywriting", ignoreCase = true) ||
                it.title.contains("Ad ", ignoreCase = true) ||
                it.title.contains("Sales", ignoreCase = true)
            }
            "coding" -> allTemplates.filter { it.category == TemplateCategory.CODING }
            "seo" -> allTemplates.filter {
                it.tags.any { t -> t.contains("SEO", ignoreCase = true) } ||
                it.title.contains("SEO", ignoreCase = true) ||
                it.shortDescription.contains("SEO", ignoreCase = true)
            }
            "creative" -> allTemplates.filter { it.category == TemplateCategory.CREATIVE_WRITING }
            "research" -> allTemplates.filter { it.category == TemplateCategory.ACADEMIC_RESEARCH }
            else -> allTemplates
        }
    }
}
