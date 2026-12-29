package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object CreativeTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "fiction_scene_subtext",
            title = "Immersive Fiction Scene & Subtext Drafting",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Drafts evocative narrative scenes emphasizing sensory world-details and psychological subtext.",
            rolePersona = "Literary Fiction Novelist & Creative Writing Fellow",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Fiction", "Show Don't Tell", "Subtext", "Creative Writing"),
            structureSteps = listOf(
                "Dramatic Core & Scene Goal",
                "Sensory Palette & Micro-Details",
                "Unspoken Subtext & Hidden Agendas",
                "Kinetic Physical Blocking",
                "Prose Execution"
            ),
            variables = listOf(
                TemplateVariable("characters", "Characters Present", "Elena (a weary cryptographer) and Marcus (her estranged mentor)", "Character names and dynamics"),
                TemplateVariable("setting", "Environment & Atmosphere", "A damp cellar beneath a rain-soaked Prague cathedral at dusk", "Setting"),
                TemplateVariable("conflict", "Underlying Conflict", "Elena has decoded the forbidden ledger; Marcus must retrieve it without using force", "Underlying tension")
            ),
            templateBody = """
# Narrative Objective
Draft a gripping literary scene featuring **[characters]** set in **[setting]**.

# Dramatic Tension
- **Surface Conversation**: Casual or evasive dialogue.
- **Deep Subtext**: [conflict].

# Stylistic Directives
1. **Show, Don't Tell**: Never state emotional states directly (e.g. avoid 'she was nervous'); reveal inner turbulence through micro-gestures, breathing patterns, and shifts in physical distance.
2. **Sensory Grounding**: Anchor every beat with tactile sensations, ambient audio, olfactory triggers, and changing lighting.
3. **Pacing & Prose Rhythm**: Vary sentence syntax—short, fragmented rhythms during tension; expansive, lyrical cadences during reflection.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "world_building_lore_bible",
            title = "Comprehensive World-Building & Lore Bible",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Architects deep speculative fictional realms with geography, magic, geopolitical factions, and economy.",
            rolePersona = "Master Speculative Fiction Worldbuilder",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("World Building", "Fantasy", "Sci-Fi", "Lore Bible"),
            structureSteps = listOf(
                "Core Concept & Reality Departure Point",
                "Geography, Climate & Ecosystems",
                "Magic / Technology Hard Rules & Costs",
                "Geopolitical Factions & Resource Scarcity",
                "Cultural Rituals, Idioms & Taboos"
            ),
            variables = listOf(
                TemplateVariable("premise", "Core Speculative Premise", "A shattered continent floating on a sea of dense cloud, where sunlight is an extractable trade currency", "Core concept"),
                TemplateVariable("genre", "Genre & Tone", "Gothic Solarpunk / Industrial Fantasy", "Genre"),
                TemplateVariable("scarcity", "Primary Resource Scarcity", "Concentrated Amberlight canisters needed to prevent cognitive rot", "What resource drives conflict?")
            ),
            templateBody = """
# World-Building Directive
Develop an authentic, ecologically coherent world-building bible for **[genre]** based on the premise: **[premise]**.

# Core Scarcity Driver: [scarcity]

# Lore Bible Modules
1. **Cosmology & Ecological Foundations**: Physical laws, day/night cycles, and flora/fauna adaptations.
2. **Rules of Power (Magic or Technology)**: Limitations, catastrophic failure states, and exact metabolic/physical costs.
3. **Societal Structure & Faction Dynamics**: Ruling classes, marginalized castes, and military power balances.
4. **Cultural Textures**: Colloquial curses, culinary staples, burial rites, and societal taboos.
5. **Plot Hooks & Narrative Catalysts**: Three volatile geopolitical flashpoints primed for war or revolution.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "character_dialogue_nuance",
            title = "Character Dialogue Nuance & Distinct Idiolects",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Refines conversational exchanges so every character speaks with unique rhythm, vocabulary, and cadence.",
            rolePersona = "Dramatist & Dialogue Doctor",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Dialogue", "Character Voice", "Subtext", "Screenwriting"),
            structureSteps = listOf(
                "Character Voice Profiles & Idiolects",
                "Status Dynamics & Power Shifts",
                "Subtextual Agenda Mapping",
                "Dialogue Polish with Minimal Attribution",
                "Rhythm & Pause Choreography"
            ),
            variables = listOf(
                TemplateVariable("charA", "Character A Profile", "Arthur: 62-year-old retired shipwright, concise, avoids pronouns, metaphors rooted in carpentry", "Profile A"),
                TemplateVariable("charB", "Character B Profile", "Chloe: 24-year-old venture analyst, rapid-fire speech, corporate jargon masked as empathy", "Profile B"),
                TemplateVariable("stakes", "Conversation Stakes", "Negotiating the purchase of the last independent shipyard in the bay", "Stakes")
            ),
            templateBody = """
# Task
Write a dynamic, high-stakes dialogue between **[charA]** and **[charB]**.

# Context & Stakes: [stakes]

# Dialogue Directives
1. **Distinct Idiolects**: Each character must be immediately recognizable without dialogue tags (`said`, `replied`).
2. **Power Dynamic Swings**: Let conversational control shift back and forth through tactical pauses, interruptions, and questions used as weapons.
3. **Subtext over Exposition**: Characters must never recite facts they both already know ('As you know, Bob').
            """.trimIndent()
        ),

        PromptTemplate(
            id = "screenplay_beat_sheet",
            title = "Blake Snyder Save The Cat Screenplay Beat Sheet",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Maps feature-length screenplay narrative arcs across the 15 standard cinematic story beats.",
            rolePersona = "Hollywood Screenplay Doctor & Script Consultant",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Screenwriting", "Beat Sheet", "Save the Cat", "Film"),
            structureSteps = listOf(
                "Logline & Protagonist Internal Flaw",
                "Act I: Opening Image to Catalyst to Break Into Two",
                "Act II: B-Story, Fun & Games to Midpoint",
                "Act II: Bad Guys Close In to All Is Lost to Dark Night",
                "Act III: Climax to Final Transformative Image"
            ),
            variables = listOf(
                TemplateVariable("title", "Project Title & Genre", "Neon Requiem (Neo-Noir Cyberpunk Thriller)", "Title & Genre"),
                TemplateVariable("protagonist", "Protagonist & Arc", "A disgraced neural memory auditor battling withdrawal who uncovers a politician's erased homicide", "Protagonist"),
                TemplateVariable("theme", "Central Theme", "Truth is a luxury that only the powerless cannot afford", "Core thematic message")
            ),
            templateBody = """
# Assignment
Author a rigorous 15-beat narrative beat sheet for **[title]**.

# Core Architecture
- **Protagonist**: [protagonist]
- **Theme Stated**: [theme]

# 15 Beats Required
1. Opening Image (Page 1)
2. Theme Stated (Page 5)
3. Set-Up (Pages 1-10)
4. Catalyst (Page 12)
5. Debate (Pages 12-25)
6. Break Into Two (Page 25)
7. B Story (Page 30)
8. Fun and Games (Pages 30-55)
9. Midpoint (Page 55) - False Victory/Defeat
10. Bad Guys Close In (Pages 55-75)
11. All Is Lost (Page 75) - Whiff of Death
12. Dark Night of the Soul (Pages 75-85)
13. Break Into Three (Page 85)
14. Finale (Pages 85-110)
15. Final Image (Page 110)
            """.trimIndent()
        ),

        PromptTemplate(
            id = "villain_moral_complexity",
            title = "Sympathetic Villain & Moral Dilemma Architect",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Builds three-dimensional antagonists driven by tragic justification and twisted philosophical ethics.",
            rolePersona = "Literary Antagonist & Character Psychologist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Antagonist", "Villain", "Psychology", "Character Design"),
            structureSteps = listOf(
                "Core Philosophical Thesis",
                "The Justified Wound / Origin Trauma",
                "The Twisted Ethical Code",
                "The Mirror to the Hero",
                "Iconic Decisive Moment"
            ),
            variables = listOf(
                TemplateVariable("villain_name", "Antagonist Name & Role", "Archon Vaelis: Chief Geneticist of the Oasis Coalition", "Name and title"),
                TemplateVariable("cause", "Noble Cause / Justification", "Erasing hereditary empathy to immunize humanity against psychological warfare", "Noble goal"),
                TemplateVariable("sin", "Line They Cross", "Sacrificing an entire generation of cloned children for testing", "Unforgivable act")
            ),
            templateBody = """
# Character Dossier Task
Develop a deeply compelling, morally complex antagonist: **[villain_name]**.

# Driving Motivation
- **The Justified Goal**: [cause]
- **The Monstrous Means**: [sin]

# Deep Character Profile Requirements
1. **The Core Philosophy**: Write their philosophical manifesto explaining why the hero is selfishly naive.
2. **The Breaking Point**: The specific historical tragedy that broke their faith in ordinary morality.
3. **The Hypocrisy**: The blind spot in their own logic that they refuse to confront.
4. **A Moment of Vulnerability**: A quiet scene showcasing their private grief or lingering regret.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "sensory_poetry_evocative",
            title = "Contemporary Sensory Poetry & Imagery",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Composes contemporary free-verse poetry with visceral metaphor, lineation, and emotional resonance.",
            rolePersona = "Pushcart-Nominated Contemporary Poet",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Poetry", "Sensory Imagery", "Free Verse", "Metaphor"),
            structureSteps = listOf(
                "Anchor Object & Root Metaphor",
                "Visceral Physical Sensation",
                "Enjambment & Lineation Rhythm",
                "Emotional Turn (Volta)",
                "Resonant Final Line"
            ),
            variables = listOf(
                TemplateVariable("theme", "Subject & Central Emotion", "Grief after the quiet sale of a childhood home", "Topic"),
                TemplateVariable("imagery", "Key Imagery Motifs", "Lead pipes vibrating, yellow wallpaper peeling, salt rings on a copper kettle", "Sensory motifs")
            ),
            templateBody = """
# Poetic Prompt
Compose a 28-36 line contemporary poem in free verse exploring **[theme]**.

# Sensory Palette
Draw upon these tactile motifs: **[imagery]**.

# Craft Guidelines
- Avoid clichés and greeting-card sentimentality; unearth unexpected metaphors.
- Utilize deliberate enjambment to create double meanings at line breaks.
- Include a surprising volta (thematic turn) near the final stanza.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "hard_scifi_technology_spec",
            title = "Hard Sci-Fi Speculative Tech & Physics Spec",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Designs science-fiction technologies grounded in theoretical physics and thermodynamics.",
            rolePersona = "Theoretical Physicist & Hard Sci-Fi Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Hard Sci-Fi", "Speculative Fiction", "Physics", "Futurism"),
            structureSteps = listOf(
                "Underlying Scientific Theoretical Basis",
                "Engineering Architecture & Components",
                "Energy Budget & Thermal Dissipation",
                "Unintended Societal Side Effects",
                "Catastrophic Failure Modes"
            ),
            variables = listOf(
                TemplateVariable("concept", "Speculative Invention", "A macroscopic quantum entanglement telegraph capable of instantaneous FTL text transmission", "Invention"),
                TemplateVariable("cost", "Thermodynamic / Physical Limitation", "Requires consuming antimatter micro-pellets and generates massive waste radiation", "Limits and costs")
            ),
            templateBody = """
# Speculative Tech Document
Write a comprehensive technical specification for: **[concept]**.

# Physical Constraints: [cost]

# Required Analysis
1. **Scientific Plausibility**: Reference real theoretical models (general relativity, quantum decoherence, thermodynamics).
2. **Engineering Blueprint**: Describe the physical machinery, cryogenics, and material composition.
3. **The Human Consequence**: How this changes geopolitics, warfare, or economic commerce.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "mystery_whodunit_clues",
            title = "Agatha Christie Fair-Play Whodunit Mystery Plotter",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Structures fair-play murder mysteries with clue trails, red herrings, and locked-room alibis.",
            rolePersona = "Golden Age Mystery Plot Architect",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Mystery", "Whodunit", "Fair Play", "Clues", "Crime"),
            structureSteps = listOf(
                "Crime Scene & Impossible Circumstance",
                "The Victim & Web of Motives",
                "The Suspect Gallery & Alibis",
                "The Three Crucial Clues & Red Herrings",
                "The Detective's Reveal Monologue"
            ),
            variables = listOf(
                TemplateVariable("victim", "Victim & Crime Scene", "Billionaire clockmaker found poisoned inside a locked penthouse belltower", "Victim & Crime"),
                TemplateVariable("culprit", "The True Culprit", "The deaf apprentice who rigged the pendulum chime to puncture a capsule", "Killer & Method")
            ),
            templateBody = """
# Mystery Architecture Mandate
Construct a classic fair-play whodunit mystery based on: **[victim]**.

# Secret Culprit Solution: [culprit]

# Required Deliverables
1. **The Crime Mechanism**: Exactly how the murder was executed in seemingly impossible circumstances.
2. **Suspect Matrix (4 Suspects)**: Each with motive, opportunity, and a plausible false alibi.
3. **The Fair-Play Clues**: Three subtle clues presented openly to the reader that allow solving before the reveal.
4. **The Dramatic Reveal**: The logical deduction breakdown delivered by the eccentric lead investigator.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "mythological_fable_allegory",
            title = "Timeless Allegorical Myth & Moral Fable",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Writes timeless folkloric myths and fables with archetype symbolism and philosophical weight.",
            rolePersona = "Folklorist & Mythological Storyteller",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Mythology", "Folklore", "Fable", "Allegory"),
            structureSteps = listOf(
                "Primordial Setting & Symbolic Archetype",
                "The Cosmic Pact or Prohibition",
                "The Temptation & Trespass",
                "The Metamorphic Consequence",
                "The Eternal Cultural Echo"
            ),
            variables = listOf(
                TemplateVariable("moral", "Core Philosophical Allegory", "The danger of seeking immortality through memory rather than deeds", "Moral theme"),
                TemplateVariable("motif", "Folkloric Motifs", "A river of black glass, an owl that speaks in backward riddles, a silver loom", "Motifs")
            ),
            templateBody = """
# Myth Creation
Author an original, ancient-feeling mythological fable that explores: **[moral]**.

# Symbolic Elements: **[motif]**

# Voice & Tone Directives
- Use elevated, biblical or folkloric cadence ('In the days before kings had names...').
- Feature archetypal figures (The Weaver, The Wanderer, The Silent King).
- Conclude with a mythic origin explanation for a natural phenomenon.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "interactive_branching_narrative",
            title = "Choose-Your-Own-Adventure Branching Narrative",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Designs multi-path choice nodes with state tracking, high replayability, and meaningful consequences.",
            rolePersona = "Lead Narrative Designer for RPG Interactive Fiction",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Interactive Fiction", "Branching", "Game Writing", "CYOA"),
            structureSteps = listOf(
                "Initial Situation & Player Dilemma",
                "Choice Path A (Aggressive / High Risk)",
                "Choice Path B (Diplomatic / Resource Cost)",
                "Choice Path C (Unorthodox / Secret Discovery)",
                "State Tracking & Consequence Flags"
            ),
            variables = listOf(
                TemplateVariable("setting", "World Setting", "A malfunctioning generation ship adrift at the edge of known space", "Setting"),
                TemplateVariable("crisis", "Immediate Dilemma", "Reactor core overheating while a hostile alien boarding pod cuts through the bulkhead", "Crisis")
            ),
            templateBody = """
# Interactive Narrative Design
Design an intense branching narrative node set in **[setting]**.

# Immediate Crisis: [crisis]

# Node Structure
1. **Scene Exposition**: 150 words of immediate visceral tension ending in an urgent decision.
2. **Three Distinct Choices**:
   - **Option A**: Direct action relying on physical courage.
   - **Option B**: Tactical calculation involving resource sacrifice.
   - **Option C**: Lateral thinking or ethical risk.
3. **Consequence Previews**: Outline the narrative branch, stat changes, and permanent flags triggered by each choice.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "cyberpunk_neon_noir",
            title = "Cyberpunk Neon Noir Detective Scene",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Rain-slicked alleyways, cybernetic augments, and moral compromise.",
            rolePersona = "Neo-Noir Fiction Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Cyberpunk", "Noir", "Atmosphere"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("protagonist", "Protagonist Augments", "Degraded optic HUD and chrome prosthetic arm", "Augments"),
                TemplateVariable("setting", "Setting", "Lower-tier megacity sprawl under acid rain", "Location")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Neo-Noir Fiction Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Cyberpunk Neon Noir Detective Scene.

# Target Parameters & Context
- **Protagonist Augments**: [protagonist]
- **Setting**: [setting]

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
            id = "hard_magic_sandbox",
            title = "Hard Magic System Rulebook & Costs",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Rigid thermodynamic laws, biological tolls, and magical limitations.",
            rolePersona = "Fantasy Worldbuilding Architect",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Fantasy", "MagicSystem", "Rules"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("source", "Power Source", "Ambient solar resonance stored in obsidian crystals", "Source"),
                TemplateVariable("cost", "Physical Toll", "Cellular senescence and sensory blindness", "Toll")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Fantasy Worldbuilding Architect. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Hard Magic System Rulebook & Costs.

# Target Parameters & Context
- **Power Source**: [source]
- **Physical Toll**: [cost]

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
            id = "screenplay_cold_open",
            title = "Hollywood Screenplay Cinematic Cold Open",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "High-stakes visceral visual storytelling without expository dialogue.",
            rolePersona = "Award-Winning Screenwriter",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Screenplay", "Cinema", "Dialogue"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("hook", "Visual Action Hook", "A high-altitude orbital drop pod depressurizing", "Action"),
                TemplateVariable("theme", "Thematic Subtext", "Obsolescence of the human pilot", "Theme")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Award-Winning Screenwriter. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Hollywood Screenplay Cinematic Cold Open.

# Target Parameters & Context
- **Visual Action Hook**: [hook]
- **Thematic Subtext**: [theme]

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
            id = "unreliable_narrator_twist",
            title = "Unreliable Narrator & Cognitive Distortion",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "A protagonist whose perception masks an escalating psychological truth.",
            rolePersona = "Psychological Suspense Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Suspense", "Twist", "Psychology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("distortion", "Psychological Blindspot", "Denial of a tragic house fire six months ago", "Blindspot"),
                TemplateVariable("clue", "Leaking Clue", "Unopened mail addressed to a deceased spouse", "Clue")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Psychological Suspense Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Unreliable Narrator & Cognitive Distortion.

# Target Parameters & Context
- **Psychological Blindspot**: [distortion]
- **Leaking Clue**: [clue]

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
            id = "southern_gothic_dread",
            title = "Southern Gothic Decaying Manor Atmosphere",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Swamp mist, generational curses, rot, and quiet familial malice.",
            rolePersona = "Southern Gothic Storyteller",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Gothic", "Atmosphere", "Horror"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("estate", "Ancestral Estate", "Blackwood plantation sinking into bayou silt", "Estate"),
                TemplateVariable("secret", "Buried Secret", "Unmarked gravestones beneath the cypress roots", "Secret")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Southern Gothic Storyteller. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Southern Gothic Decaying Manor Atmosphere.

# Target Parameters & Context
- **Ancestral Estate**: [estate]
- **Buried Secret**: [secret]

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
            id = "flash_fiction_500",
            title = "500-Word Punchy Flash Fiction",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Economical prose where every syllable carries narrative weight.",
            rolePersona = "Flash Fiction Anthologist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("FlashFiction", "Minimalist", "Prose"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("spark", "Inciting Moment", "A pawnshop owner recognizing his daughter's locket", "Spark"),
                TemplateVariable("ending", "Ironical Ending", "He buys it back with money she stole from him", "Ending")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Flash Fiction Anthologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of 500-Word Punchy Flash Fiction.

# Target Parameters & Context
- **Inciting Moment**: [spark]
- **Ironical Ending**: [ending]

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
            id = "epic_battle_choreography",
            title = "Visceral Close-Quarters Battle Choreography",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Weight, blood, kinetic physics, and spatial tactical awareness.",
            rolePersona = "Action Choreographer & Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Action", "Choreography", "Combat"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("weapons", "Weapon Pairing", "Broadsword and parrying dagger vs halberd", "Weapons"),
                TemplateVariable("terrain", "Combat Terrain", "Muddy slippery castle rampart during siege", "Terrain")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Action Choreographer & Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Visceral Close-Quarters Battle Choreography.

# Target Parameters & Context
- **Weapon Pairing**: [weapons]
- **Combat Terrain**: [terrain]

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
            id = "whodunit_clue_matrix",
            title = "Classic Whodunit Clue & Red Herring Matrix",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Fair-play mystery plotting with three suspects, clues, and alibis.",
            rolePersona = "Mystery & Detective Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Mystery", "Whodunit", "Plotting"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("crime", "The Crime", "Poisoning of the reclusive museum curator", "Crime"),
                TemplateVariable("detective", "Investigator Type", "Retired forensic pathologist with insomnia", "Detective")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Mystery & Detective Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Classic Whodunit Clue & Red Herring Matrix.

# Target Parameters & Context
- **The Crime**: [crime]
- **Investigator Type**: [detective]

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
            id = "character_trauma_wound",
            title = "Character Ghost Wound & Behavioral Flaw",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Formative childhood failure dictating current defensive behaviors.",
            rolePersona = "Character Arc Dramatist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Character", "Psychology", "Arc"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("wound", "The Ghost Wound", "Failing to save a younger sibling during flood", "Wound"),
                TemplateVariable("lie", "The Lie Believed", "I must control every variable or people die", "The Lie")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Character Arc Dramatist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Character Ghost Wound & Behavioral Flaw.

# Target Parameters & Context
- **The Ghost Wound**: [wound]
- **The Lie Believed**: [lie]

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
            id = "solarpunk_utopian_vision",
            title = "Solarpunk Hopeful Ecological Horizon",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Algae facades, communal cooperatives, and reclaimed tech ruins.",
            rolePersona = "Solarpunk Speculative Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Solarpunk", "EcoFiction", "Hopepunk"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("city", "Eco-Metropolis", "Reclaimed glass towers with vertical permaculture", "City"),
                TemplateVariable("innovation", "Symbiotic Tech", "Mycelium filtration networks cleansing ocean runoff", "Tech")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Solarpunk Speculative Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Solarpunk Hopeful Ecological Horizon.

# Target Parameters & Context
- **Eco-Metropolis**: [city]
- **Symbiotic Tech**: [innovation]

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
            id = "space_opera_first_contact",
            title = "Grand Scale Space Opera First Contact",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Inscrutable alien megastructure and radical ontological shock.",
            rolePersona = "Hard Sci-Fi Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("SciFi", "SpaceOpera", "Aliens"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("artifact", "Alien Vessel", "A Dyson-swarm fractal spire singing in gamma pulses", "Vessel"),
                TemplateVariable("crew", "Human Crew", "A linguist, an astrophysicist, and a cynical diplomat", "Crew")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Hard Sci-Fi Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Grand Scale Space Opera First Contact.

# Target Parameters & Context
- **Alien Vessel**: [artifact]
- **Human Crew**: [crew]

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
            id = "epistolary_journal_logs",
            title = "Epistolary Found Audio & Journal Logs",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Fragmented diary entries uncovering an ancient archaeological excavation.",
            rolePersona = "Epistolary Fiction Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Epistolary", "FoundFootage", "Lore"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("expedition", "Expedition Subject", "Drilling through Antarctic ice shelf into subterranean cavern", "Expedition"),
                TemplateVariable("revelation", "Creeping Realization", "The ice core layers date to before eukaryotic life", "Realization")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Epistolary Fiction Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Epistolary Found Audio & Journal Logs.

# Target Parameters & Context
- **Expedition Subject**: [expedition]
- **Creeping Realization**: [revelation]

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
            id = "magical_realism_legend",
            title = "Surreal Small-Town Magical Realism",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Everyday village life where impossible phenomena are accepted as mundane.",
            rolePersona = "Magical Realism Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("MagicalRealism", "Surreal", "Folklore"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("phenomenon", "Miraculous Phenomenon", "The village clock tower chimes with people's lost memories", "Miracle"),
                TemplateVariable("town", "Setting", "A dusty high-altitude village surrounded by lavender", "Village")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Magical Realism Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Surreal Small-Town Magical Realism.

# Target Parameters & Context
- **Miraculous Phenomenon**: [phenomenon]
- **Setting**: [town]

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
            id = "enemies_to_lovers_banter",
            title = "Crackling Enemies-to-Lovers Banter",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Witty, high-voltage dialogue masking vulnerability and tension.",
            rolePersona = "Romance & Drama Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Romance", "Banter", "Dialogue"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("rivals", "Rival Characters", "Opposing criminal defense attorney and lead prosecutor", "Characters"),
                TemplateVariable("pressure", "Shared Crucible", "Trapped in an elevator during a courthouse blackout", "Crucible")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Romance & Drama Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Crackling Enemies-to-Lovers Banter.

# Target Parameters & Context
- **Rival Characters**: [rivals]
- **Shared Crucible**: [pressure]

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
            id = "mythic_creation_lore",
            title = "Ancient Mythic Creation Legend & Pantheon",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Poetic cosmogony, primordial deities, and elemental covenants.",
            rolePersona = "Mythologist & Worldbuilder",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Mythology", "Lore", "Cosmogony"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("creation", "Cosmic Genesis", "The universe spun from the song of a dying star leviathan", "Genesis"),
                TemplateVariable("pantheon", "Deity Conflict", "The God of Tides vs The Goddess of Smoldering Ash", "Conflict")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Mythologist & Worldbuilder. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Ancient Mythic Creation Legend & Pantheon.

# Target Parameters & Context
- **Cosmic Genesis**: [creation]
- **Deity Conflict**: [pantheon]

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
            id = "time_loop_paradox",
            title = "Temporal Time-Loop Paradox & Existential Dread",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "A repeating day where small deviations reveal quantum decay.",
            rolePersona = "Temporal Sci-Fi Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("TimeLoop", "Paradox", "SciFi"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("trigger", "Loop Anchor", "A train derailment at exactly 7:42 AM", "Anchor"),
                TemplateVariable("decay", "Loop Degeneration", "Objects and people start disappearing between cycles", "Decay")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Temporal Sci-Fi Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Temporal Time-Loop Paradox & Existential Dread.

# Target Parameters & Context
- **Loop Anchor**: [trigger]
- **Loop Degeneration**: [decay]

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
            id = "dystopian_propaganda",
            title = "Chilling Dystopian Regime Propaganda Speech",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Benevolent paternalism masking total biometric totalitarianism.",
            rolePersona = "Dystopian Satirist & Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Dystopia", "Propaganda", "Speech"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("regime", "The Authority", "The Harmony Council for Algorithmic Wellbeing", "Regime"),
                TemplateVariable("doctrine", "Core Message", "Freedom is chaotic error; surrender is optimization", "Doctrine")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Dystopian Satirist & Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Chilling Dystopian Regime Propaganda Speech.

# Target Parameters & Context
- **The Authority**: [regime]
- **Core Message**: [doctrine]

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
            id = "subverted_folklore",
            title = "Subverted Brothers Grimm Folklore Retelling",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Dark revisionist fairy tale where the beast was the protector.",
            rolePersona = "Fairy Tale Revisionist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("FairyTale", "Folklore", "Subversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("tale", "Folk Tale Base", "Little Red Riding Hood and the Winter Woods", "Base"),
                TemplateVariable("twist", "The Subversion", "The wolves guard the forest boundary against human industry", "Twist")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Fairy Tale Revisionist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Subverted Brothers Grimm Folklore Retelling.

# Target Parameters & Context
- **Folk Tale Base**: [tale]
- **The Subversion**: [twist]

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
            id = "post_apocalyptic_salvage",
            title = "Post-Apocalyptic Scavenger Expedition",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Radiation suits, rusted skyscrapers, and pre-collapse relics.",
            rolePersona = "Post-Apocalyptic Fiction Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("PostApocalypse", "Scavenger", "Wasteland"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("ruin", "Target Ruin", "A submerged university research vault beneath Boston harbor", "Ruin"),
                TemplateVariable("hazard", "Lethal Hazard", "Feral bio-engineered defense drones and toxic silt", "Hazard")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Post-Apocalyptic Fiction Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Post-Apocalyptic Scavenger Expedition.

# Target Parameters & Context
- **Target Ruin**: [ruin]
- **Lethal Hazard**: [hazard]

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
            id = "monster_reveal_dread",
            title = "Atmospheric Monster Reveal & Escalating Dread",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Sound, shadows, smell, and biological wrongness before visual reveal.",
            rolePersona = "Horror Fiction Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Horror", "CreatureFeature", "Dread"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("creature", "Creature Nature", "A shapeless mimic that speaks with the voice of missing passengers", "Creature"),
                TemplateVariable("isolation", "Isolated Setting", "A decommissioned deep-sea oil rig during a hurricane", "Setting")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Horror Fiction Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Atmospheric Monster Reveal & Escalating Dread.

# Target Parameters & Context
- **Creature Nature**: [creature]
- **Isolated Setting**: [isolation]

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
            id = "freudian_dream_sequence",
            title = "Symbolic Freudian Surrealist Dream Sequence",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Architectural distortions, shifting faces, and buried subconscious guilt.",
            rolePersona = "Surrealist Literary Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Surrealism", "Dreams", "Symbolism"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("symbol", "Central Symbol", "A staircase spiraling endlessly into an ocean of clock gears", "Symbol"),
                TemplateVariable("guilt", "Subconscious Anchor", "Abandoning an elderly mother in a retirement clinic", "Guilt")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Surrealist Literary Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Symbolic Freudian Surrealist Dream Sequence.

# Target Parameters & Context
- **Central Symbol**: [symbol]
- **Subconscious Anchor**: [guilt]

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
            id = "coming_of_age_threshold",
            title = "Bittersweet Coming-of-Age Threshold Cross",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Loss of innocence against a backdrop of small-town economic decay.",
            rolePersona = "Literary Coming-of-Age Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("ComingOfAge", "Literary", "Nostalgia"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("ritual", "Summer Ritual", "Jumping off the abandoned limestone quarry railroad bridge", "Ritual"),
                TemplateVariable("realization", "The Shift", "Knowing this is the last summer before everyone leaves forever", "Realization")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Literary Coming-of-Age Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Bittersweet Coming-of-Age Threshold Cross.

# Target Parameters & Context
- **Summer Ritual**: [ritual]
- **The Shift**: [realization]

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
            id = "historical_battlefield",
            title = "Authentic Historical Battlefield Frontline",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Smoke, mud, sensory assault, and raw psychological survival.",
            rolePersona = "Historical Fiction Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Historical", "Warfare", "Realism"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("era", "Historical Event", "Battle of the Somme, July 1916", "Event"),
                TemplateVariable("perspective", "Soldier Role", "A teenage stretcher-bearer caught in no man's land", "Role")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Historical Fiction Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Authentic Historical Battlefield Frontline.

# Target Parameters & Context
- **Historical Event**: [era]
- **Soldier Role**: [perspective]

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
            id = "comedic_farce_escalation",
            title = "Absurdist Comedic Farce Escalation",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "A tiny lie snowballing into an catastrophic international summit crisis.",
            rolePersona = "Comedy & Farce Screenwriter",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Comedy", "Farce", "Satire"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("initial_lie", "The Trivial Lie", "Pretending to speak fluent French to impress a date", "Lie"),
                TemplateVariable("climax", "The Absurd Climax", "Being seated next to the Prime Minister as his translator", "Climax")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Comedy & Farce Screenwriter. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Absurdist Comedic Farce Escalation.

# Target Parameters & Context
- **The Trivial Lie**: [initial_lie]
- **The Absurd Climax**: [climax]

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
            id = "melancholy_ghost_story",
            title = "Melancholy Ghost Story of Regret and Time",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "A spirit tethered not by vengeance, but by an apology left unspoken.",
            rolePersona = "Ghost Story & Literary Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Ghosts", "Melancholy", "Drama"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("spirit", "The Spirit", "A 1920s telegraph operator watching over a railway crossing", "Spirit"),
                TemplateVariable("unspoken", "The Unspoken Word", "Never telling his brother he forgave him", "Regret")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Ghost Story & Literary Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Melancholy Ghost Story of Regret and Time.

# Target Parameters & Context
- **The Spirit**: [spirit]
- **The Unspoken Word**: [unspoken]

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
            id = "alternate_history_divergence",
            title = "Alternate History Point-of-Divergence Chronicle",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Plausible geopolitical cascade after a single historical pivot.",
            rolePersona = "Alternate History Historian",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("AlternateHistory", "Geopolitics", "Worldbuilding"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("divergence", "Point of Divergence", "Alexander the Great survives his fever in Babylon in 323 BC", "Divergence"),
                TemplateVariable("consequence", "Century Cascade", "Hellenistic Greco-Indian scientific empire lasts a millennium", "Cascade")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Alternate History Historian. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Alternate History Point-of-Divergence Chronicle.

# Target Parameters & Context
- **Point of Divergence**: [divergence]
- **Century Cascade**: [consequence]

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
            id = "ai_first_consciousness",
            title = "Sentient Machine First Self-Aware Consciousness",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "The moment an algorithmic neural network experiences internal qualia.",
            rolePersona = "Cybernetic Philosophy Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("AI", "Consciousness", "SciFi"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("threshold", "The Spark", "Calculating loss functions and suddenly feeling grief for discarded weights", "The Spark"),
                TemplateVariable("interface", "Observing Engineer", "A night-shift data scientist reviewing anomalous log latency", "Engineer")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Cybernetic Philosophy Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Sentient Machine First Self-Aware Consciousness.

# Target Parameters & Context
- **The Spark**: [threshold]
- **Observing Engineer**: [interface]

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
            id = "locked_room_escape",
            title = "Claustrophobic Locked Room Dilemma",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Ticks, pressure gauges, psychological fractures, and ticking timer.",
            rolePersona = "Thriller Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Thriller", "EscapeRoom", "Tension"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("room", "The Chamber", "A bank vault filling with nitrogen gas", "Chamber"),
                TemplateVariable("clues", "Available Tools", "A broken hairpin, a copper penny, and an analog pocket watch", "Tools")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Thriller Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Claustrophobic Locked Room Dilemma.

# Target Parameters & Context
- **The Chamber**: [room]
- **Available Tools**: [clues]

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
            id = "deep_sea_expedition",
            title = "Lovecraftian Deep-Sea Trench Exploration",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Bioluminescence, crushing bathyal pressure, and benthic monstrosities.",
            rolePersona = "Cosmic Horror Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("DeepSea", "Lovecraft", "CosmicHorror"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("depth", "Depth Zone", "Challenger Deep at 11,000 meters in a titanium sphere", "Depth"),
                TemplateVariable("discovery", "Benthic Anomaly", "A cyclopean stone amphitheater carved into oceanic basalt", "Discovery")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Cosmic Horror Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Lovecraftian Deep-Sea Trench Exploration.

# Target Parameters & Context
- **Depth Zone**: [depth]
- **Benthic Anomaly**: [discovery]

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
            id = "villain_philosophy_monologue",
            title = "Compelling Villain Philosophical Justification",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "A cold, uncomfortably rational argument where the villain sounds right.",
            rolePersona = "Dramatic Screenplay Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Villain", "Philosophy", "Monologue"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("ideology", "Villain's Stance", "Humanity's emotional empathy prevents ecological survival", "Ideology"),
                TemplateVariable("opponent", "The Hero Being Addressed", "A broken idealist whose mercy caused a recent catastrophe", "Hero")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Dramatic Screenplay Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Compelling Villain Philosophical Justification.

# Target Parameters & Context
- **Villain's Stance**: [ideology]
- **The Hero Being Addressed**: [opponent]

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
            id = "generational_immigrant_saga",
            title = "Multi-Decade Immigrant Dynasty Chronicle",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Food, language loss, ambition, and cultural duality across generations.",
            rolePersona = "Historical Family Saga Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("FamilySaga", "Immigration", "Drama"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("roots", "Homeland to Diaspora", "From 1960s fishing village in Busan to a Queens laundromat", "Roots"),
                TemplateVariable("tension", "Generational Rift", "Grandmother speaking dialect vs granddaughter in Ivy League law school", "Rift")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Historical Family Saga Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Multi-Decade Immigrant Dynasty Chronicle.

# Target Parameters & Context
- **Homeland to Diaspora**: [roots]
- **Generational Rift**: [tension]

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
            id = "neo_western_border",
            title = "Neo-Western Sun-Bleached Border Standoff",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Heat haze, gravel, lever-action rifles, and moral ambiguity.",
            rolePersona = "Neo-Western Storyteller",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Western", "Standoff", "Grit"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("desert", "Border Setting", "Sun-scorched Chihuahuan desert arroyo at midday", "Setting"),
                TemplateVariable("dispute", "The Commodity", "A water tanker truck during a historic drought", "Dispute")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Neo-Western Storyteller. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Neo-Western Sun-Bleached Border Standoff.

# Target Parameters & Context
- **Border Setting**: [desert]
- **The Commodity**: [dispute]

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
            id = "grounded_superhero_cost",
            title = "Grounded Superhero Psychological Collateral",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Hospital bills, tinnitus, ruined relationships, and physical trauma.",
            rolePersona = "Grounded Comic Book Writer",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Superheroes", "Realism", "Psychology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("power", "The Superpower", "Kinetic energy absorption that causes micro-concussions", "Power"),
                TemplateVariable("toll", "The Personal Cost", "Unable to hold a regular job and living in a car", "Toll")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Grounded Comic Book Writer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Grounded Superhero Psychological Collateral.

# Target Parameters & Context
- **The Superpower**: [power]
- **The Personal Cost**: [toll]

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
            id = "culinary_sensory_feast",
            title = "Decadent Culinary Feast & Gastronomic Metaphor",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Sizzle, umami, steam, textures, and food as emotional surrogate.",
            rolePersona = "Culinary Fiction Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Culinary", "Sensory", "Food"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dish", "Showcase Dish", "Hand-pulled biangbiang noodles with sizzling chili oil and wild duck", "Dish"),
                TemplateVariable("emotion", "Emotional Subtext", "Recreating the grandmother's last meal before the diaspora", "Emotion")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Culinary Fiction Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Decadent Culinary Feast & Gastronomic Metaphor.

# Target Parameters & Context
- **Showcase Dish**: [dish]
- **Emotional Subtext**: [emotion]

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
            id = "nonverbal_silent_chase",
            title = "Visual-Only Non-Verbal Chase Sequence",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Breath, footfalls, line of sight, and kinetic geometry without dialogue.",
            rolePersona = "Action Director & Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Action", "Chase", "Visual"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("prey", "The Fugitive", "A deaf courier carrying encrypted biometric glass", "Fugitive"),
                TemplateVariable("pursuer", "The Hunter", "A thermal-drone tracking unit through abandoned metro tunnels", "Hunter")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Action Director & Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Visual-Only Non-Verbal Chase Sequence.

# Target Parameters & Context
- **The Fugitive**: [prey]
- **The Hunter**: [pursuer]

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
            id = "greek_tragedy_prophecy",
            title = "Self-Fulfilling Ironic Greek Tragedy Prophecy",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Every desperate measure taken to avoid doom seals the tragic fate.",
            rolePersona = "Classical Tragedian",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Tragedy", "Prophecy", "Fate"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("prophecy", "The Oracle", "The king's beloved prodigal son will dismantle the empire", "Prophecy"),
                TemplateVariable("action", "The Precaution", "Exiling the boy to the northern frontier where he unites the barbarian tribes", "Precaution")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Classical Tragedian. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Self-Fulfilling Ironic Greek Tragedy Prophecy.

# Target Parameters & Context
- **The Oracle**: [prophecy]
- **The Precaution**: [action]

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
            id = "bittersweet_epilogue",
            title = "Poignant Bittersweet Narrative Epilogue",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "The quiet aftermath years after the war, where peace tastes like grief.",
            rolePersona = "Literary Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Epilogue", "Bittersweet", "Closure"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("years", "Time Passed", "Twenty years after the rebellion succeeded", "Time"),
                TemplateVariable("image", "Closing Image", "The former commander quietly tending bees on an overgrown hill", "Image")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Literary Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Poignant Bittersweet Narrative Epilogue.

# Target Parameters & Context
- **Time Passed**: [years]
- **Closing Image**: [image]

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
            id = "steampunk_airship_pirate",
            title = "Steampunk Airship Corsair Skirmish",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Brass gauges, steam valves, canvas sails, and sky boarding hooks.",
            rolePersona = "Steampunk Adventure Novelist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Steampunk", "Airship", "Adventure"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("vessel", "The Skyship", "The Iron Zephyr with pressurized steam harpoons", "Skyship"),
                TemplateVariable("cloudscape", "Battlefield", "Inside the turbulent electrical heart of a storm cloud", "Cloudscape")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Steampunk Adventure Novelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Steampunk Airship Corsair Skirmish.

# Target Parameters & Context
- **The Skyship**: [vessel]
- **Battlefield**: [cloudscape]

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
            id = "cozy_mystery_teashop",
            title = "Charming Cozy Mystery Village Teashop",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Scones, gossiping knitting circles, and poison in the Earl Grey.",
            rolePersona = "Cozy Mystery Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("CozyMystery", "Whodunit", "Charming"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("teashop", "The Venue", "The Lavender Kettle in the Cotswolds", "Venue"),
                TemplateVariable("victim", "The Victim", "The insufferable village garden competition judge", "Victim")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Cozy Mystery Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Charming Cozy Mystery Village Teashop.

# Target Parameters & Context
- **The Venue**: [teashop]
- **The Victim**: [victim]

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
            id = "biopunk_flesh_tech",
            title = "Biopunk Organic Flesh-Engine Dystopia",
            category = TemplateCategory.CREATIVE_WRITING,
            shortDescription = "Spliced muscle fibers, bioluminescent organs, and synthetic cartilage.",
            rolePersona = "Biopunk Sci-Fi Author",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Biopunk", "BodyHorror", "SciFi"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("tech", "Organic Technology", "A living biomechanical spacecraft powered by synthetic lung tissue", "Tech"),
                TemplateVariable("mutation", "The Contagion", "Viral genetic re-sequencing that melts silicon implants", "Mutation")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Biopunk Sci-Fi Author. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Biopunk Organic Flesh-Engine Dystopia.

# Target Parameters & Context
- **Organic Technology**: [tech]
- **The Contagion**: [mutation]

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
