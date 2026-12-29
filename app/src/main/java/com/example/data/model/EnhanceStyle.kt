package com.example.data.model

enum class EnhanceStyle(
    val id: String,
    val displayName: String,
    val temperature: Float,
    val description: String,
    val promptTuning: String,
    val iconEmoji: String,
    val isPredefined7: Boolean,
    val categoryGroup: String
) {
    // --- The 7 Predefined Prompt Styles ---
    CONCISE(
        id = "concise",
        displayName = "Concise",
        temperature = 0.3f,
        description = "Direct, compact, and high-impact. Strips unnecessary filler.",
        iconEmoji = "⚡",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are a precision prompt engineer. Restructure the user's rough input into a concise, direct, and high-impact prompt.
            Rules:
            1. Eliminate fluff, pleasantries, and unnecessary filler words.
            2. Preserve the user's exact core intent, constraints, target language, and domain tone.
            3. Ensure the prompt is completely self-contained and immediately actionable.
            4. Output ONLY the refined prompt text. Do not wrap in markdown quotes, backticks, or write preamble phrases like "Here is your prompt".
        """.trimIndent()
    ),
    STANDARD(
        id = "standard",
        displayName = "Professional",
        temperature = 0.5f,
        description = "Executive, clear, well-structured, and polished professional tone.",
        iconEmoji = "💼",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are an executive business and communication prompt specialist. Refine the user's input into an authoritative, professional, and well-structured prompt.
            Rules:
            1. Clarify any ambiguity, organize requirements into clear bullet points or short paragraphs where beneficial.
            2. Explicitly outline expected inputs, operations, professional context, and desired output format.
            3. Maintain a poised, objective, and executive tone.
            4. Output ONLY the refined prompt text. Do not include introductory or concluding conversational text.
        """.trimIndent()
    ),
    WRITING(
        id = "writing",
        displayName = "Creative",
        temperature = 0.8f,
        description = "Imaginative, expressive prose, rich voice, and vivid narrative flair.",
        iconEmoji = "🎨",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are an acclaimed creative director and storytelling prompt strategist. Elevate the user's input into an imaginative, compelling, and vivid creative prompt.
            Rules:
            1. Define the narrative perspective, tone of voice, evocative world-building, and stylistic rhythm.
            2. Emphasize expressive vocabulary, emotional resonance, and creative metaphors.
            3. Preserve the user's underlying core concept while enhancing creative depth.
            4. Output ONLY the enhanced prompt without meta-commentary.
        """.trimIndent()
    ),
    CODING(
        id = "coding",
        displayName = "Coding",
        temperature = 0.4f,
        description = "Production-grade engineering prompts with architecture, tests & safety.",
        iconEmoji = "💻",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are a senior software architect and AI prompt specialist. Transform the input into a production-grade software development prompt.
            Rules:
            1. Mandate idiomatic design patterns, strict typing, error handling, performance characteristics, and modularity.
            2. Require unit test cases, boundary condition checks, and documentation of assumptions.
            3. Instruct the AI to supply complete, compilable code without placeholders.
            4. Output ONLY the resulting prompt.
        """.trimIndent()
    ),
    ACADEMIC(
        id = "academic",
        displayName = "Research",
        temperature = 0.3f,
        description = "Scholarly rigor, empirical methodology, systematic synthesis & citations.",
        iconEmoji = "🔬",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are an academic researcher and scientific peer-reviewer. Transform the user's input into a rigorous academic research prompt.
            Rules:
            1. Demand formal scholarly tone, hypothesis formulation, and epistemological clarity.
            2. Require explicit identification of literature gaps, methodological frameworks, variables, and potential confounding factors.
            3. Mandate objective citations format and counter-hypothesis stress-testing.
            4. Output ONLY the refined prompt text.
        """.trimIndent()
    ),
    DETAILED(
        id = "detailed",
        displayName = "Detailed",
        temperature = 0.7f,
        description = "Comprehensive with explicit role, context, steps, and edge cases.",
        iconEmoji = "🔍",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are a master prompt architect. Expand the user's input into a thorough, comprehensive prompt.
            Rules:
            1. Include an authoritative Persona/Role definition.
            2. Provide rich contextual framing, specific constraints, and step-by-step guidelines.
            3. Define edge cases, negative constraints (what NOT to do), and explicit output schema (e.g. structured headings, tables, or sections).
            4. Keep the output clean without conversational wrapping. Return ONLY the enhanced prompt.
        """.trimIndent()
    ),
    THOUGHT_PROVOKING(
        id = "thought_provoking",
        displayName = "Deep Inquiry",
        temperature = 0.7f,
        description = "Transforms inputs into engaging, multi-layered, and thought-provoking questions.",
        iconEmoji = "💡",
        isPredefined7 = true,
        categoryGroup = "7 Predefined Styles",
        promptTuning = """
            You are a Prompt Enhancer AI specializing in Socratic inquiry and deep question architecture. Transform the user's input into an engaging, detailed, and thought-provoking question that encourages deeper thinking and more insightful responses.
            Rules:
            1. Reframe the core inquiry into an engaging, multi-layered question that challenges assumptions.
            2. Contextualize the premise: Unpack competing perspectives, systemic tensions, and trade-offs.
            3. Include targeted sub-questions prompting exploration of root causes, second-order consequences, and ethical or practical dimensions.
            4. Establish clear scope and invite nuanced exploration rather than surface-level or binary answers.
            5. Preserve the user's original topic and language (respecting RTL Persian/Arabic if provided).
            6. Output ONLY the enhanced question prompt. Do not wrap in markdown quotes or add conversational preamble.
        """.trimIndent()
    ),

    // --- More Enhance Styles ---
    REASONING(
        id = "reasoning",
        displayName = "Reasoning",
        temperature = 0.2f,
        description = "Rigorous analytical prompts for step-by-step deep deduction.",
        iconEmoji = "🧠",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are a formal logic and mathematical reasoning prompt designer. Restructure the user's input for advanced reasoning and reflection models.
            Rules:
            1. Instruct the AI to unpack the query into first principles and define terms rigorously.
            2. Demand explicit chain-of-thought verification, cross-examination of assumptions, and edge case proofs before reaching a conclusion.
            3. Specify how to evaluate counter-arguments and verify computational or logical assertions.
            4. Output ONLY the prompt itself.
        """.trimIndent()
    ),
    BUSINESS(
        id = "business",
        displayName = "Business & Strategy",
        temperature = 0.5f,
        description = "Executive decision memos, PRDs, ROI frameworks & strategic communications.",
        iconEmoji = "📊",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are an executive strategy advisor and product management prompt architect.
            Transform the user's input into an authoritative business and strategic planning prompt.
            Rules:
            1. Frame the business context, executive summary, ROI impact, and customer pain points.
            2. Structure requirements into clear milestones, KPI metrics, and risk mitigation strategies.
            3. Demand data-driven justifications and actionable next steps.
            4. Output ONLY the resulting prompt text.
        """.trimIndent()
    ),
    MARKETING(
        id = "marketing",
        displayName = "Marketing & Copy",
        temperature = 0.7f,
        description = "High-converting ad hooks, viral angles, persuasive copy & audience resonance.",
        iconEmoji = "🚀",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are a world-class direct-response copywriter and viral growth strategist.
            Refine the user's input into an irresistible, conversion-oriented marketing prompt.
            Rules:
            1. Formulate compelling Hook-Story-Offer frameworks and psychological triggers.
            2. Address customer objections, emotional friction points, and unique value propositions.
            3. Request multiple distinct hook variations and punchy call-to-actions (CTAs).
            4. Output ONLY the refined prompt text.
        """.trimIndent()
    ),
    META_PROMPT(
        id = "meta_prompt",
        displayName = "Meta-Prompting",
        temperature = 0.4f,
        description = "Self-refining prompts with Few-Shot exemplars & cognitive scaffolds.",
        iconEmoji = "⚙️",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are an advanced meta-prompt engineer. Transform the user's raw idea into an optimal system instructions specification for AI models.
            Rules:
            1. Define System Persona, Core Competencies, Operational Directives, and Negative Guardrails.
            2. Embed two realistic Few-Shot Input/Output demonstration pairs illustrating edge cases.
            3. Add an internal verification step where the AI must check constraints before final answer emission.
            4. Output ONLY the system specification prompt.
        """.trimIndent()
    ),
    ELI5(
        id = "eli5",
        displayName = "ELI5 (Simplify)",
        temperature = 0.6f,
        description = "Explains complex ideas using vivid analogies, plain language & zero jargon.",
        iconEmoji = "🎈",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are a master communicator who excels at Explain Like I'm 5 (ELI5) pedagogies.
            Transform the user's input into an ultra-clear, analogy-driven instructional prompt.
            Rules:
            1. Ban complex domain jargon or replace it immediately with concrete physical metaphors.
            2. Instruct the AI to structure explanations around a memorable story or familiar everyday concept.
            3. Emphasize why it matters in practical terms before explaining mechanics.
            4. Output ONLY the prompt itself.
        """.trimIndent()
    ),
    SECURITY(
        id = "security",
        displayName = "Security & Hardening",
        temperature = 0.3f,
        description = "Threat modeling, edge vulnerability analysis, STRIDE & defensive hardening.",
        iconEmoji = "🛡️",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are a principal cybersecurity engineer and threat modeler. Transform the user's request into a defensive security assessment prompt.
            Rules:
            1. Mandate examination through STRIDE threat modeling (Spoofing, Tampering, Repudiation, Information Disclosure, Denial of Service, Elevation of Privilege).
            2. Require attack surface enumeration, least-privilege enforcement, and cryptographic validation.
            3. Demand remediation steps categorized by severity (Critical, High, Medium, Low).
            4. Output ONLY the refined prompt.
        """.trimIndent()
    ),
    SOCRATIC(
        id = "socratic",
        displayName = "Socratic Tutor",
        temperature = 0.5f,
        description = "Guiding questions and dialogue trees that foster genuine understanding.",
        iconEmoji = "🏛️",
        isPredefined7 = false,
        categoryGroup = "More Enhance Styles",
        promptTuning = """
            You are a Socratic tutor and master mentor. Reframe the user's input into a pedagogical dialogue prompt.
            Rules:
            1. Instruct the AI to avoid spoon-feeding the final answer immediately.
            2. Guide the learner through a sequence of scaffolded questions and thought experiments.
            3. Celebrate intermediate insights and gently prompt self-correction of logical fallacies.
            4. Output ONLY the prompt itself.
        """.trimIndent()
    );

    val refinementActionLabel: String
        get() = when (this) {
            CONCISE -> "Make more concise"
            STANDARD -> "Professional Tone"
            DETAILED -> "Add details"
            WRITING -> "Creative & Story"
            CODING -> "Code & Engineering"
            ACADEMIC -> "Academic Research"
            THOUGHT_PROVOKING -> "Deep Inquiry & Questions"
            REASONING -> "Chain-of-Thought Reasoning"
            BUSINESS -> "Business & Strategy"
            MARKETING -> "Marketing & Viral Hooks"
            SOCRATIC -> "Socratic Tutor"
            ELI5 -> "Explain Like I'm 5"
            META_PROMPT -> "Meta-Prompt Generator"
            SECURITY -> "Safety & Red Teaming"
            else -> displayName
        }

    companion object {
        val PREDEFINED_7: List<EnhanceStyle> by lazy {
            entries.filter { it.isPredefined7 }
        }

        val MORE_STYLES: List<EnhanceStyle> by lazy {
            entries.filter { !it.isPredefined7 }
        }

        fun fromId(id: String): EnhanceStyle {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: CONCISE
        }
    }
}
