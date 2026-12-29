package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object GameDesignTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "dnd_dungeon_master_encounter",
            title = "Dynamic D&D 5e Combat & Puzzle Encounter Forge",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Architects dynamic multi-phase tabletop encounters with dynamic terrain, lair actions, and tactical stakes.",
            rolePersona = "Veteran Dungeon Master & TTRPG Game Designer",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("D&D 5e", "TTRPG", "Dungeon Master", "Encounter Design", "Combat"),
            structureSteps = listOf(
                "Encounter Hook & Dramatic Stakes",
                "Tactical Battlemap Environment & Hazards",
                "Enemy Stat Blocks, Tactics & Round-by-Round Strategy",
                "Dynamic Lair Actions on Initiative Count 20",
                "Non-Combat Puzzle Objective or Clock"
            ),
            variables = listOf(
                TemplateVariable("party", "Party Composition & Level", "Four Level 7 Adventurers (Paladin, Rogue, Wizard, Druid)", "Party level & classes"),
                TemplateVariable("setting", "Encounter Setting", "A crumbling dwarven magma forge spanning suspended iron chains above bubbling lava", "Setting"),
                TemplateVariable("theme", "Monster / Faction", "Fire-infused duergar cultists attempting to awaken an enslaved fire elemental", "Encounter theme")
            ),
            templateBody = """
# Encounter Forge Directive
Design a thrilling, tactical D&D 5e encounter for **[party]** set in **[setting]**.
**Faction / Theme**: [theme]

# Encounter Modules
1. **Dynamic Environment**: 3 interactive terrain features (e.g. collapsing chains, magma spouts, crane levers).
2. **The Dynamic Objective**: Add an urgent secondary condition beyond 'kill all monsters' (e.g. 4-round ritual clock).
3. **Tactical Stat Blocks**: Balance CR for a Deadly encounter with unique reaction abilities.
4. **Lair Actions & Environmental Surprises**: Occurring at initiative count 20 (losing ties).
5. **Treasure & Narrative Seed**: Unique item reward with flavorful lore tying to the next quest.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "game_design_document_gdd",
            title = "Core Gameplay Loop & Mechanics Game Design Document",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Drafts comprehensive Game Design Documents (GDD) mapping 30-second loops, progression, and controls.",
            rolePersona = "Principal Game Director & Systems Designer",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("GDD", "Game Design", "Core Loop", "Indie Game"),
            structureSteps = listOf(
                "High Concept & Elevator Pitch",
                "The 30-Second Moment-to-Moment Core Loop",
                "The 10-Minute Session Meta-Progression Loop",
                "Input & Controller Control Scheme",
                "Monetization / Economy Principles (Player-First)"
            ),
            variables = listOf(
                TemplateVariable("game_concept", "Game Concept", "A roguelite deckbuilder where cards are physical spatial gears rotating inside a steam-powered automaton", "Game concept")
            ),
            templateBody = """
# Game Design Document (GDD)
Author a professional Game Design Document for: **[game_concept]**.

# System Requirements
1. **Pillars of Design**: 3 non-negotiable artistic and mechanical pillars.
2. **Core Loop Diagram**:
   - 30-second loop (action -> feedback -> reward)
   - 10-minute loop (encounter -> loot -> build upgrade)
   - 10-hour loop (narrative unlock -> prestige / run completion)
3. **Core Mechanics**: Deep breakdown of rules, edge cases, and synergy opportunities.
4. **Juice & Game Feel**: Audio/visual tactile feedback guidelines (screen shake, freeze frames, particle bursts).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "rpg_magic_system_hard_rules",
            title = "Brandon Sanderson Hard Magic System with Costs & Flaws",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Designs hard magic systems governed by strict thermodynamic limitations, costs, and combat applications.",
            rolePersona = "Fantasy Magic Systems Theorist (Brandon Sanderson Disciple)",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Magic System", "World Building", "Fantasy", "Sanderson"),
            structureSteps = listOf(
                "The Source of Magic (Fuel / Ingestion / Resonance)",
                "The Hard Rules & Immutable Limitations",
                "The Direct Physical / Psychological Cost (The Flaw)",
                "Creative Applications in Combat & Daily Society",
                "The Ultimate Taboo or Catastrophic Meltdown"
            ),
            variables = listOf(
                TemplateVariable("foundation", "Magic System Foundation", "Drawing kinetic and thermal energy out of living shadows, turning the user's blood progressively to mercury", "Core magical premise")
            ),
            templateBody = """
# Hard Magic System Architecture
Develop a rigorously consistent, hard-rules magic system based on:
**[foundation]**

# Sanderson's Laws of Magic Directives
1. **Rule of Limitations**: Explain why what magic *cannot* do is vastly more interesting than what it can.
2. **Costs & Consequences**: What is permanently forfeited each time power is drawn?
3. **Scientific Consistency**: How does conservation of energy or momentum apply?
4. **Cultural Impact**: How has this power shaped law enforcement, currency, architecture, and class hierarchy?
            """.trimIndent()
        ),

        PromptTemplate(
            id = "dialogue_tree_npc_ai",
            title = "Non-Player Character (NPC) Emotional State Dialogue Tree",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Authors branching NPC dialogue nodes with disposition tracking, barter flags, and secret reveals.",
            rolePersona = "Lead Narrative Designer for RPGs (Obsidian / CD Projekt Red style)",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Dialogue Tree", "NPC", "RPG", "Narrative Design"),
            structureSteps = listOf(
                "NPC Persona, Hidden Agenda & Tone",
                "Initial Greeting based on Player Reputation",
                "Inquiry Nodes (Lore & Information)",
                "Skill Check Dialogue Options (Persuasion, Intimidation, Deception)",
                "Branching Quest Offers & Farewell Nodes"
            ),
            variables = listOf(
                TemplateVariable("npc_profile", "NPC Name & Role", "Vesper: A blind subterranean fence who trades in stolen alchemical secrets", "NPC profile"),
                TemplateVariable("player_status", "Player Status / Reputation", "Player recently destroyed the local thieves guild, causing Vesper to suspect them", "Player reputation")
            ),
            templateBody = """
# RPG Dialogue Tree Specification
Write an interactive branching dialogue tree for **[npc_profile]**.
**Player Context**: [player_status]

# Dialogue Tree Nodes
1. **Greeting Node (Root)**: 2 variants depending on whether the player is friendly or hostile.
2. **Player Reply Options (4 Options)**:
   - Polite inquiry
   - Direct threat (Intimidation check DC 14)
   - Knowledge flex (Arcana check DC 12)
   - Sarcastic deflection
3. **Branching Responses**: Complete dialogue paths leading to distinct outcomes (discount shop, combat, secret quest).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "game_economy_sink_faucet",
            title = "Virtual Economy Currency Sinks, Faucets & Balancing",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Models MMO and RPG virtual economies balancing gold faucets and sinks to prevent hyperinflation.",
            rolePersona = "Lead Game Economist & Systems Balancer",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Game Economy", "Balancing", "Faucets & Sinks", "MMO", "RPG"),
            structureSteps = listOf(
                "Currency Taxonomy (Soft Currency vs Hard Premium Currency)",
                "Faucets (Quests, Mob Drops, Daily Logins)",
                "Sinks (Repairs, Taxes, Cosmetics, Consumables)",
                "Inflation Modeling & Velocity of Money",
                "Black Market / Exploit Prevention"
            ),
            variables = listOf(
                TemplateVariable("economy_type", "Game Genre & Economy Scale", "Mobile Multiplayer Action RPG with player-to-player auction house", "Game economy type")
            ),
            templateBody = """
# Virtual Economy Blueprint
Design a stable, balanced economic model for: **[economy_type]**.

# System Modules
1. **Faucets Matrix**: Where currency enters the system; model daily generation caps.
2. **Sinks Matrix**: Design unavoidable, attractive resource drains to remove currency perpetually.
3. **Auction House Mechanics**: Listing fees, transaction sales tax (5-15%), and anti-sniping safeguards.
4. **Economic Telemetry**: Key health metrics to monitor (Gini coefficient, currency hoarding velocity).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "boss_fight_phase_mechanics",
            title = "Multi-Phase Soulslike Boss Fight Telegraphs & Arenas",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Designs punishing yet fair multi-phase boss encounters with clear animations, telegraphs, and hitboxes.",
            rolePersona = "FromSoftware Combat & Boss Encounter Designer",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Boss Fight", "Soulslike", "Combat Design", "Action RPG"),
            structureSteps = listOf(
                "Boss Lore & Dramatic Cutscene Entrance",
                "Arena Geometry & Environmental Destruction",
                "Phase 1 Attack Kit (Telegraphs, Windows, Parries)",
                "The Phase Transition Catalyst (HP 50% Threshold)",
                "Phase 2 Escalation (New Movesets, Arena Transformation)",
                "Defeat Cinematic & Lore Drops"
            ),
            variables = listOf(
                TemplateVariable("boss_concept", "Boss Name & Concept", "Corvath the Blind Sun-Eater: A fallen solar paladin wielding a broken astronomical astrolabe", "Boss concept")
            ),
            templateBody = """
# Soulslike Boss Encounter Design
Design an unforgettable, cinematic boss encounter with: **[boss_concept]**.

# Combat Design Modules
1. **Arena Layout**: Size, cover pillars that get destroyed, and hazardous boundary zones.
2. **Phase 1 Moveset (4 Attacks)**: For each attack detail: Startup Animation (telegraph), Active Hitbox Frames, Recovery Window (punish window), and Counterplay (dodge left, jump, parry).
3. **Mid-Fight Transition**: How the boss transforms emotionally and mechanically at 50% HP.
4. **Phase 2 Expansion**: Heightened tempo, lingering AoE pools, and a devastating ultimate attack.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "loot_drop_rarity_table",
            title = "Procedural Loot Distribution & Affix Generator",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Constructs Diablo-style procedural item generation tables with prefixes, suffixes, and rarity weightings.",
            rolePersona = "Senior ARPG Systems & Itemization Designer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Loot Table", "Itemization", "ARPG", "Diablo", "Procedural"),
            structureSteps = listOf(
                "Rarity Tiers & Drop Probabilities (Common to Mythic)",
                "Base Item Classes & Inherent Implicits",
                "Prefix Pool (Offensive & Stat Scaling)",
                "Suffix Pool (Utility, Defensive & Elemental Resistance)",
                "Unique / Legendary Affix Synergies"
            ),
            variables = listOf(
                TemplateVariable("game_theme", "Game Theme / Setting", "Grimdark Isometric Dark Fantasy Hack-and-Slash", "Theme")
            ),
            templateBody = """
# Itemization & Loot Table Architecture
Build a deep procedural loot drop engine for a **[game_theme]** game.

# Specifications
1. **Rarity Weights**: Normalized drop rates for Common, Magic, Rare, and Unique items.
2. **Item Budget & Item Level (iLvl)**: How tier rolls scale with monster difficulty.
3. **Affix Tables**:
   - 6 Prefix modifiers with stat ranges.
   - 6 Suffix modifiers with stat ranges.
4. **3 Iconic Legendary Items**: Each with a game-altering unique build-defining affix.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "lore_artifact_item_flavor",
            title = "Legendary Artifact Lore & Environmental Storytelling",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Writes evocative Dark Souls style item descriptions that tell deep environmental history in 100 words.",
            rolePersona = "Environmental Narrative Lore Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Flavor Text", "Lore", "Environmental Storytelling", "Item Descriptions"),
            structureSteps = listOf(
                "Item Physical Appearance & Material State",
                "Mechanical Effect Line",
                "Fragmented Historical Lore Paragraph",
                "Cryptic Final Poetic Reflection"
            ),
            variables = listOf(
                TemplateVariable("item_name", "Artifact Name & Type", "Ring of the Ashen Penitent (Tarnished Iron Signet)", "Item name"),
                TemplateVariable("secret_lore", "Hidden Historical Tragedy", "A prince who poisoned his own water supply to spare his subjects from an eldritch plague", "Historical backstory")
            ),
            templateBody = """
# Item Flavor Text Writing
Write a series of 3 evocative Dark Souls style item descriptions for:
**[item_name]**
**Secret Lore**: [secret_lore]

# Stylistic Rules
- Keep each description under 120 words.
- Describe physical wear, rust, cracks, and dried substances.
- Hint at ancient empires, forgotten kings, and tragic betrayals without spoon-feeding the player.
- End with a haunting philosophical quote or proverb.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "quest_design_moral_consequence",
            title = "Witcher-Style Moral Ambiguity Quest Chain",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Structures multi-stage RPG quests with no clear 'good' choice, leading to delayed tragic consequences.",
            rolePersona = "Lead Quest Designer (The Witcher 3 Style)",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Quest Design", "Moral Ambiguity", "The Witcher", "RPG"),
            structureSteps = listOf(
                "The Seemingly Simple Contract / Request",
                "The Complicating Investigation & Discovery",
                "The Clashing Moral Perspectives (Lesser of Two Evils)",
                "Immediate Choice Resolution",
                "The Delayed Long-Term Consequence (3 Quests Later)"
            ),
            variables = listOf(
                TemplateVariable("quest_hook", "Initial Quest Pitch", "A village elder hires the protagonist to slay a beast that has been stealing livestock and children into the bog", "Quest pitch")
            ),
            templateBody = """
# Witcher-Style Quest Design
Craft an intricate, morally grey side quest based on: **[quest_hook]**.

# Quest Design Mandates
1. **The Investigation**: Clues uncovered reveal that the 'beast' is a cursed maternal spirit protecting the children from the village elder's human sacrifice pact.
2. **The Choice**: Two terrible choices where doing the 'heroic' thing results in unintended suffering.
3. **The Delayed Payoff**: Describe how the world state permanently changes 15 hours later in the campaign based on the player's choice.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "board_game_rulebook_tight",
            title = "Board Game Rulebook with Turn Phases & Edge-Cases",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Drafts airtight board game rulebooks with component lists, turn phases, and conflict tiebreakers.",
            rolePersona = "Lead Tabletop Game Editor & Rulebook Specialist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Board Game", "Rulebook", "Tabletop", "Game Design"),
            structureSteps = listOf(
                "Game Overview & Victory Condition",
                "Component Manifest & Setup Instructions",
                "Turn Anatomy (Step 1, Step 2, Step 3)",
                "Combat / Resolution Mechanics",
                "End of Game Trigger & Scoring Breakdown"
            ),
            variables = listOf(
                TemplateVariable("game_idea", "Board Game Premise & Mechanics", "A competitive 2-4 player resource-harvesting game set in a deep-sea hydrothermal vent trench with rising pressure", "Board game premise")
            ),
            templateBody = """
# Tabletop Rulebook Specification
Draft a professional, unambiguous rulebook excerpt for: **[game_idea]**.

# Sections Required
1. **Object of the Game**: Victory points and sudden-death end triggers.
2. **Turn Anatomy**: Clear sequential phases on an active player's turn.
3. **Player Interaction & Combat**: How conflicts are resolved without ambiguity.
4. **Tie-Breaker Hierarchy**: 3 sequential tie-breaker conditions to ensure a decisive winner.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "game_rpg_module_11",
            title = "Immersive Game Mechanics & RPG Sandbox 11",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 11.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 11)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 11.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_12",
            title = "Immersive Game Mechanics & RPG Sandbox 12",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 12.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 12)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 12.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_13",
            title = "Immersive Game Mechanics & RPG Sandbox 13",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 13.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 13)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 13.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_14",
            title = "Immersive Game Mechanics & RPG Sandbox 14",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 14.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 14)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 14.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_15",
            title = "Immersive Game Mechanics & RPG Sandbox 15",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 15.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 15)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 15.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_16",
            title = "Immersive Game Mechanics & RPG Sandbox 16",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 16.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 16)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 16.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_17",
            title = "Immersive Game Mechanics & RPG Sandbox 17",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 17.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 17)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 17.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_18",
            title = "Immersive Game Mechanics & RPG Sandbox 18",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 18.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 18)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 18.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_19",
            title = "Immersive Game Mechanics & RPG Sandbox 19",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 19.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 19)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 19.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_20",
            title = "Immersive Game Mechanics & RPG Sandbox 20",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 20.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 20)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 20.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_21",
            title = "Immersive Game Mechanics & RPG Sandbox 21",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 21.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 21)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 21.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_22",
            title = "Immersive Game Mechanics & RPG Sandbox 22",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 22.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 22)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 22.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_23",
            title = "Immersive Game Mechanics & RPG Sandbox 23",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 23.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 23)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 23.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_24",
            title = "Immersive Game Mechanics & RPG Sandbox 24",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 24.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 24)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 24.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_25",
            title = "Immersive Game Mechanics & RPG Sandbox 25",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 25.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 25)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 25.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_26",
            title = "Immersive Game Mechanics & RPG Sandbox 26",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 26.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 26)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 26.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_27",
            title = "Immersive Game Mechanics & RPG Sandbox 27",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 27.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 27)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 27.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_28",
            title = "Immersive Game Mechanics & RPG Sandbox 28",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 28.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 28)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 28.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_29",
            title = "Immersive Game Mechanics & RPG Sandbox 29",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 29.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 29)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 29.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_30",
            title = "Immersive Game Mechanics & RPG Sandbox 30",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 30.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 30)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 30.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_31",
            title = "Immersive Game Mechanics & RPG Sandbox 31",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 31.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 31)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 31.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_32",
            title = "Immersive Game Mechanics & RPG Sandbox 32",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 32.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 32)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 32.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_33",
            title = "Immersive Game Mechanics & RPG Sandbox 33",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 33.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 33)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 33.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_34",
            title = "Immersive Game Mechanics & RPG Sandbox 34",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 34.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 34)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 34.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_35",
            title = "Immersive Game Mechanics & RPG Sandbox 35",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 35.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 35)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 35.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_36",
            title = "Immersive Game Mechanics & RPG Sandbox 36",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 36.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 36)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 36.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_37",
            title = "Immersive Game Mechanics & RPG Sandbox 37",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 37.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 37)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 37.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_38",
            title = "Immersive Game Mechanics & RPG Sandbox 38",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 38.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 38)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 38.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_39",
            title = "Immersive Game Mechanics & RPG Sandbox 39",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 39.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 39)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 39.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_40",
            title = "Immersive Game Mechanics & RPG Sandbox 40",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 40.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 40)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 40.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_41",
            title = "Immersive Game Mechanics & RPG Sandbox 41",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 41.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 41)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 41.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_42",
            title = "Immersive Game Mechanics & RPG Sandbox 42",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 42.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 42)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 42.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_43",
            title = "Immersive Game Mechanics & RPG Sandbox 43",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 43.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 43)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 43.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_44",
            title = "Immersive Game Mechanics & RPG Sandbox 44",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 44.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 44)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 44.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_45",
            title = "Immersive Game Mechanics & RPG Sandbox 45",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 45.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 45)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 45.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_46",
            title = "Immersive Game Mechanics & RPG Sandbox 46",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 46.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 46)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 46.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_47",
            title = "Immersive Game Mechanics & RPG Sandbox 47",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 47.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 47)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 47.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_48",
            title = "Immersive Game Mechanics & RPG Sandbox 48",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 48.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 48)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 48.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_49",
            title = "Immersive Game Mechanics & RPG Sandbox 49",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 49.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 49)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 49.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
            id = "game_rpg_module_50",
            title = "Immersive Game Mechanics & RPG Sandbox 50",
            category = TemplateCategory.GAME_DESIGN_RPG,
            shortDescription = "Encounter balance, narrative branches, combat math, and world immersion 50.",
            rolePersona = "Lead Systems Designer & Dungeon Master",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("GameDesign", "RPG", "Mechanics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("setting", "Game World Setting", "Grimdark Low-Magic Frontier Borderland (Campaign 50)", "Setting"),
                TemplateVariable("mechanic", "Core Design Challenge", "Balancing risk-reward resource attrition in multi-stage boss encounters", "Mechanic")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Lead Systems Designer & Dungeon Master. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Immersive Game Mechanics & RPG Sandbox 50.

# Target Parameters & Context
- **Game World Setting**: [setting]
- **Core Design Challenge**: [mechanic]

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
