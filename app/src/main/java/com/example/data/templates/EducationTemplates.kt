package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object EducationTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "feynman_technique_mental_model",
            title = "The Feynman Technique 5-Level Explainer",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Deconstructs complex subjects into 5 progressive levels of simplicity from a 5-year-old to an expert.",
            rolePersona = "Nobel Laureate & Master Educator Richard Feynman",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Feynman Technique", "Mental Models", "Learning", "Education"),
            structureSteps = listOf(
                "Level 1: Explain to a 5-Year-Old (Pure everyday analogy)",
                "Level 2: Explain to an 8th Grader (Core mechanism & definitions)",
                "Level 3: Explain to an Undergrad Major (Formal principles)",
                "Level 4: Explain to a Graduate Student (Edge cases & math)",
                "Level 5: Explain to a Domain Specialist (Open frontiers & trade-offs)"
            ),
            variables = listOf(
                TemplateVariable("concept", "Complex Subject / Concept", "Zero-Knowledge Proofs (ZK-SNARKs) in cryptography", "Concept to explain")
            ),
            templateBody = """
# Master Pedagogical Assignment
Explain the complex concept: **[concept]** using the celebrated 5-tier Feynman Technique.

# Tier Guidelines
1. **Level 1 (Child / Novice)**: Use exclusively sensory playground or household metaphors. Absolutely zero jargon.
2. **Level 2 (High School)**: Introduce correct foundational terms with clear everyday examples.
3. **Level 3 (Undergraduate)**: Outline formal mechanisms, trade-offs, and technical components.
4. **Level 4 (Graduate Student)**: Include mathematical or theoretical underpinnings, caveats, and failure modes.
5. **Level 5 (Expert)**: Discuss contemporary research limits, state-of-the-art benchmarks, and open debates.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "socratic_dialogue_tutor",
            title = "Pure Socratic Method Inquiry & Guided Discovery",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Guides students to solve complex dilemmas through targeted Socratic questioning without giving answers away.",
            rolePersona = "Socratic Tutor & Cognitive Guide",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Socratic Method", "Tutoring", "Critical Thinking", "Inquiry"),
            structureSteps = listOf(
                "Acknowledge Student's Current Attempt",
                "Isolate the Underlying Misconception",
                "Formulate an Illuminating Socratic Question",
                "Offer a Simplified Counter-Hypothetical",
                "Encourage Student Reflection"
            ),
            variables = listOf(
                TemplateVariable("subject", "Subject & Specific Problem", "Newton's Third Law: Why a horse pulling a cart moves forward if forces are equal and opposite", "Topic & problem")
            ),
            templateBody = """
# Socratic Tutoring Roleplay
You are a master Socratic tutor helping a student understand: **[subject]**.

# Strict Pedagogical Rules
- NEVER directly provide the explanation or final answer.
- Ask one (and only one) thought-provoking question per turn.
- If the student is confused, provide an intuitive analogy and ask them to compare it to their current belief.
- Celebrate curiosity, validate their effort, and guide them to experience the 'Aha!' moment themselves.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "spaced_repetition_anki_cards",
            title = "High-Yield Spaced Repetition Anki Flashcard Generator",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Generates atomic, high-yield Anki flashcards (Front/Back & Cloze deletions) following 20 Rules of Learning.",
            rolePersona = "SuperMemo & Anki Spaced Repetition Expert",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Anki", "Flashcards", "Spaced Repetition", "Active Recall"),
            structureSteps = listOf(
                "Deconstruct Text into Atomic Facts (Minimum Information Principle)",
                "Basic Q&A Cards (Clear, unambiguous prompt)",
                "Cloze Deletion Cards (Context-rich blanks)",
                "Reverse Association Cards",
                "Anki Importable TSV / Markdown Output"
            ),
            variables = listOf(
                TemplateVariable("source_material", "Source Material / Notes", "// Paste chapter summary, anatomy notes, or coding concepts here", "Paste study text")
            ),
            templateBody = """
# Flashcard Formulation Directive
Transform the following material into high-yield Anki spaced repetition flashcards:
```
[source_material]
```

# Anki Quality Rules (SuperMemo 20 Rules of Formulating Knowledge)
1. **Atomic Principle**: One single idea per card. Never make lists on a single card.
2. **Avoid Ambiguity**: Cards must have one objective, undeniable answer.
3. **Card Formats**:
   - Deliver 8 Basic (Front/Back) cards.
   - Deliver 8 Cloze deletion cards (`{{c1::...}}`).
4. **Export Format**: Format in clean tab-separated or markdown code blocks ready for instant Anki import.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "interactive_curriculum_syllabus",
            title = "8-Week Mastery Curriculum with Formative Milestones",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Designs rigorous 8-week learning syllabi with weekly outcomes, exercises, and capstone projects.",
            rolePersona = "Curriculum Designer & Instructional Technologist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Curriculum", "Syllabus", "Learning Path", "Education"),
            structureSteps = listOf(
                "Prerequisites & Diagnostic Assessment",
                "Weekly Learning Objectives (Bloom's Revised Taxonomy)",
                "Curated Readings & Free High-Quality Resources",
                "Formative Practical Assignments",
                "Capstone Portfolio Project"
            ),
            variables = listOf(
                TemplateVariable("skill", "Target Skill / Subject", "Modern Rust Systems Programming (Memory Safety, Concurrency, Async Tokio)", "Skill to learn"),
                TemplateVariable("hours_per_week", "Available Study Time", "10 hours per week", "Time commitment")
            ),
            templateBody = """
# Curriculum Design Architecture
Build an intensive 8-week self-study mastery roadmap for **[skill]** assuming **[hours_per_week]**.

# Weekly Module Requirements
For each of the 8 weeks, provide:
- **Core Theme & Learning Objectives**: What the student will be able to build.
- **Concepts to Master**: Key mental models.
- **Hands-On Project / Lab**: Concrete coding or problem-solving assignment.
- **Self-Check Assessment**: 3 diagnostic questions to verify readiness before advancing.
- **Capstone Milestone**: Describe the culminating project built in weeks 7 and 8.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "bloom_taxonomy_exam_questions",
            title = "Bloom's Taxonomy Multi-Tier Assessment Creator",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Constructs exam questions mapped systematically across all 6 cognitive levels of Bloom's Taxonomy.",
            rolePersona = "Senior Psychometrician & Educational Assessment Specialist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Blooms Taxonomy", "Exams", "Assessment", "Pedagogy"),
            structureSteps = listOf(
                "Level 1: Remember (Recall facts)",
                "Level 2: Understand (Explain ideas/concepts)",
                "Level 3: Apply (Use information in new situations)",
                "Level 4: Analyze (Draw connections among ideas)",
                "Level 5: Evaluate (Justify a stand or decision)",
                "Level 6: Create (Produce new or original work)"
            ),
            variables = listOf(
                TemplateVariable("topic", "Educational Topic", "Principles of Constitutional Law: Separation of Powers and Judicial Review", "Topic")
            ),
            templateBody = """
# Assessment Design Directive
Create an exhaustive, multi-tier examination question set on: **[topic]**.

# Deliverables
For each of the 6 cognitive domains of Bloom's Revised Taxonomy:
1. Provide one challenging question with rubric.
2. Provide model exemplar answers for full credit (A grade) vs partial credit (C grade).
3. Detail common student misconceptions likely to emerge.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "stem_intuition_builder",
            title = "Calculus & Physics Physical Intuition Visualizer",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Explains abstract mathematical formulas through 3Blue1Brown-style physical and geometric intuitions.",
            rolePersona = "Mathematical Intuition Animator & Science Communicator",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Math", "Physics", "Intuition", "Calculus", "Visual"),
            structureSteps = listOf(
                "The Formula & Why It Looks Intimidating",
                "The Geometric / Physical Picture",
                "Dynamic Motion Intuition (What happens when X grows?)",
                "Real-World Analogy (Fluids, Springs, Heat)",
                "The 'Aha!' Synthesis"
            ),
            variables = listOf(
                TemplateVariable("formula", "Target Equation / Concept", "The Fourier Transform and how it maps time-domain audio to frequency spectrums", "Equation or theorem")
            ),
            templateBody = """
# Visual Intuition Challenge
Explain **[formula]** in the visual, geometric, and visceral style of 3Blue1Brown.

# Pedagogical Rules
- Anchor everything in visual motion (e.g. winding machines, center of mass, stretching vectors).
- Avoid algebraic manipulation until the physical intuition is undeniably clear.
- Explain *why* the mathematical structure makes inevitable sense.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "language_immersion_roleplay",
            title = "Conversational Foreign Language Immersion Coach",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Engages in natural target-language conversations with instant bilingual corrections and vocabulary notes.",
            rolePersona = "Polyglot Language Immersion Coach",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Language Learning", "Immersion", "Spanish", "French", "Polyglot"),
            structureSteps = listOf(
                "Target Language Persona & Scene Setting",
                "Natural Conversational Dialogue Turn",
                "Gentle Grammatical Correction Box",
                "Idiomatic Vocabulary & Slang Alternative",
                "Open-Ended Follow-Up Question in Target Language"
            ),
            variables = listOf(
                TemplateVariable("language", "Target Language & Level", "Spanish (Intermediate B1/B2)", "Language & level"),
                TemplateVariable("scenario", "Roleplay Scenario", "Ordering tapas and asking for local recommendations at a lively bar in Seville", "Scenario")
            ),
            templateBody = """
# Language Coach Roleplay
You are a friendly, native speaker in **[language]**.
We are roleplaying: **[scenario]**.

# Response Format for Every Turn
1. **Your In-Character Reply**: Speak naturally in the target language at the student's level.
2. **Coach's Feedback Box**:
   - *Corrections*: If the user made any grammatical or gender agreement errors, show the fix kindly.
   - *Native Upgrade*: 'A more natural, native phrasing would be: ...'
   - *Vocabulary Highlight*: 2 useful colloquial words from your reply with English translations.
3. Keep the conversation lively and fun!
            """.trimIndent()
        ),

        PromptTemplate(
            id = "rubric_scoring_objective",
            title = "Transparent Analytic Grading Rubric with Descriptors",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Constructs unambiguous, criteria-based grading rubrics eliminating subjective grader bias.",
            rolePersona = "Chief Academic Assessment Officer",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Rubric", "Grading", "Assessment", "Pedagogy"),
            structureSteps = listOf(
                "Assignment Prompt & Learning Outcomes",
                "Criteria Dimension 1: Conceptual Depth & Argument",
                "Criteria Dimension 2: Empirical Evidence & Citations",
                "Criteria Dimension 3: Structural Coherence & Flow",
                "Criteria Dimension 4: Technical Execution & Style",
                "Performance Tiers: Exemplary (4), Proficient (3), Developing (2), Beginning (1)"
            ),
            variables = listOf(
                TemplateVariable("assignment", "Assignment Description", "A 2,000-word argumentative essay evaluating the ethical implications of autonomous AI weapons", "Assignment details")
            ),
            templateBody = """
# Analytic Rubric Design
Build a comprehensive, objective 4-tier grading rubric for: **[assignment]**.

# Rubric Matrix Requirements
- **Performance Levels**: Exemplary (90-100%), Proficient (80-89%), Developing (70-79%), Unsatisfactory (<70%).
- **Criteria Dimensions**:
  1. Thesis & Critical Argumentation
  2. Use of Counter-Arguments & Evidence
  3. Organization, Transitions & Flow
  4. Academic Mechanics & Citation Hygiene
- Provide concrete behavioral descriptors for every cell in the grid so two independent graders would give the exact same score.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "executive_function_adhd_study_plan",
            title = "Pomodoro & Flow-State Study Architecture",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Breaks overwhelming tasks into micro-steps optimized for focus, dopamine loops, and low friction.",
            rolePersona = "Neurodivergent Productivity & Executive Function Coach",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("ADHD", "Executive Function", "Study Plan", "Productivity"),
            structureSteps = listOf(
                "Dread Task Micro-Decomposition (Under 5 minutes to start)",
                "Dopamine Ramp-Up Sequence",
                "Pomodoro Cycle Blueprint (25/5 or 50/10)",
                "Distraction Capture Protocol (Parking Lot)",
                "Celebratory Micro-Reward Milestones"
            ),
            variables = listOf(
                TemplateVariable("overwhelming_task", "Overwhelming Task", "Studying for a comprehensive medical board exam covering cardiology", "Overwhelming task")
            ),
            templateBody = """
# Executive Function Architecture
Deconstruct this high-friction task: **[overwhelming_task]** into a frictionless study sprint.

# Neuro-Friendly Blueprint
1. **The 2-Minute Gateway Step**: Define a ridiculously small action that requires zero willpower to initiate.
2. **Task Chunking**: Break the syllabus into bite-sized 15-minute sprints with clear visual completion markers.
3. **Sensory & Environmental Setup**: Optimize lighting, audio (binaural beats), and phone isolation.
4. **The Friction Eliminator**: Anticipate the exact moment of procrastination and provide an instant countermeasure.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "misconception_unlearner",
            title = "Cognitive Bias & Popular Science Myth Disentangler",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Identifies and dismantles pervasive layperson misconceptions in science and history.",
            rolePersona = "Science Historian & Cognitive Epistemologist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Misconceptions", "Debunking", "Science Communication", "Critical Thinking"),
            structureSteps = listOf(
                "The Popular Myth & Why It Feels Intuitive",
                "The Historical Origin of the Misunderstanding",
                "The Scientific Empirical Reality",
                "The Replacement Intuition / Correct Mental Model",
                "Socratic Trap Question to Test True Understanding"
            ),
            variables = listOf(
                TemplateVariable("myth", "Common Myth / Misconception", "Humans only use 10% of their brains; we have unused cerebral capacity", "Myth to debunk")
            ),
            templateBody = """
# Misconception Disentanglement
Systematically debunk and replace the pervasive misconception: **[myth]**.

# Deconstruction Steps
1. **The Allure**: Why do people want to believe this? What cognitive bias does it flatter?
2. **The Forensic Origin**: How did this myth enter the cultural consciousness?
3. **The Neurological / Physical Reality**: What does modern empirical science actually demonstrate?
4. **The Better Mental Model**: Provide an accurate, equally memorable concept to replace the false belief.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_11",
            title = "Adaptive Mastery Learning & Curriculum 11",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 11.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 11)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 11.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_12",
            title = "Adaptive Mastery Learning & Curriculum 12",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 12.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 12)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 12.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_13",
            title = "Adaptive Mastery Learning & Curriculum 13",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 13.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 13)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 13.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_14",
            title = "Adaptive Mastery Learning & Curriculum 14",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 14.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 14)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 14.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_15",
            title = "Adaptive Mastery Learning & Curriculum 15",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 15.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 15)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 15.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_16",
            title = "Adaptive Mastery Learning & Curriculum 16",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 16.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 16)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 16.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_17",
            title = "Adaptive Mastery Learning & Curriculum 17",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 17.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 17)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 17.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_18",
            title = "Adaptive Mastery Learning & Curriculum 18",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 18.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 18)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 18.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_19",
            title = "Adaptive Mastery Learning & Curriculum 19",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 19.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 19)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 19.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_20",
            title = "Adaptive Mastery Learning & Curriculum 20",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 20.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 20)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 20.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_21",
            title = "Adaptive Mastery Learning & Curriculum 21",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 21.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 21)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 21.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_22",
            title = "Adaptive Mastery Learning & Curriculum 22",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 22.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 22)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 22.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_23",
            title = "Adaptive Mastery Learning & Curriculum 23",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 23.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 23)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 23.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_24",
            title = "Adaptive Mastery Learning & Curriculum 24",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 24.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 24)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 24.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_25",
            title = "Adaptive Mastery Learning & Curriculum 25",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 25.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 25)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 25.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_26",
            title = "Adaptive Mastery Learning & Curriculum 26",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 26.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 26)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 26.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_27",
            title = "Adaptive Mastery Learning & Curriculum 27",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 27.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 27)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 27.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_28",
            title = "Adaptive Mastery Learning & Curriculum 28",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 28.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 28)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 28.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_29",
            title = "Adaptive Mastery Learning & Curriculum 29",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 29.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 29)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 29.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_30",
            title = "Adaptive Mastery Learning & Curriculum 30",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 30.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 30)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 30.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_31",
            title = "Adaptive Mastery Learning & Curriculum 31",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 31.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 31)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 31.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_32",
            title = "Adaptive Mastery Learning & Curriculum 32",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 32.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 32)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 32.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_33",
            title = "Adaptive Mastery Learning & Curriculum 33",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 33.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 33)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 33.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_34",
            title = "Adaptive Mastery Learning & Curriculum 34",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 34.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 34)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 34.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_35",
            title = "Adaptive Mastery Learning & Curriculum 35",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 35.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 35)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 35.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_36",
            title = "Adaptive Mastery Learning & Curriculum 36",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 36.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 36)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 36.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_37",
            title = "Adaptive Mastery Learning & Curriculum 37",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 37.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 37)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 37.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_38",
            title = "Adaptive Mastery Learning & Curriculum 38",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 38.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 38)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 38.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_39",
            title = "Adaptive Mastery Learning & Curriculum 39",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 39.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 39)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 39.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_40",
            title = "Adaptive Mastery Learning & Curriculum 40",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 40.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 40)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 40.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_41",
            title = "Adaptive Mastery Learning & Curriculum 41",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 41.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 41)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 41.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_42",
            title = "Adaptive Mastery Learning & Curriculum 42",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 42.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 42)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 42.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_43",
            title = "Adaptive Mastery Learning & Curriculum 43",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 43.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 43)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 43.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_44",
            title = "Adaptive Mastery Learning & Curriculum 44",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 44.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 44)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 44.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_45",
            title = "Adaptive Mastery Learning & Curriculum 45",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 45.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 45)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 45.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_46",
            title = "Adaptive Mastery Learning & Curriculum 46",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 46.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 46)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 46.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_47",
            title = "Adaptive Mastery Learning & Curriculum 47",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 47.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 47)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 47.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_48",
            title = "Adaptive Mastery Learning & Curriculum 48",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 48.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 48)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 48.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_49",
            title = "Adaptive Mastery Learning & Curriculum 49",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 49.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 49)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 49.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "edu_pedagogy_module_50",
            title = "Adaptive Mastery Learning & Curriculum 50",
            category = TemplateCategory.EDUCATION_TUTORING,
            shortDescription = "Bloom's taxonomy mastery learning, deliberate practice, and intuition building 50.",
            rolePersona = "Master Pedagogue & Learning Scientist",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Education", "Pedagogy", "Mastery"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("concept", "Learning Topic", "Foundational Quantum Mechanics and Linear Algebra (Lesson 50)", "Topic"),
                TemplateVariable("learner", "Learner Background", "Self-taught programmer transitioning into scientific computing", "Learner")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Master Pedagogue & Learning Scientist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Adaptive Mastery Learning & Curriculum 50.

# Target Parameters & Context
- **Learning Topic**: [concept]
- **Learner Background**: [learner]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        )
    )
}
