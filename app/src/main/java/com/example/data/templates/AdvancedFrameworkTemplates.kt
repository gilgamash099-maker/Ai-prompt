package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object AdvancedFrameworkTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "meta_prompt_system_architect",
            title = "Enterprise Meta-Prompt System Architect",
            category = TemplateCategory.META_PROMPTING,
            shortDescription = "Compiles fuzzy specifications into production-grade LLM system instructions with rigorous constraints and XML boundaries.",
            rolePersona = "Chief AI Architect & LLM Systems Engineer",
            recommendedStyle = EnhanceStyle.META_PROMPT,
            tags = listOf("Meta-Prompt", "System Instructions", "Enterprise", "Safety"),
            structureSteps = listOf(
                "Role & Scope Boundary",
                "Operational Context & Rules",
                "Input Processing Protocols",
                "Negative Constraints & Red Lines",
                "Output Schema & Delimiters"
            ),
            variables = listOf(
                TemplateVariable("target_app", "Application Purpose", "Healthcare billing fraud detection assistant", "Application purpose"),
                TemplateVariable("critical_constraint", "Primary Security or Factual Guardrail", "Zero speculation, cite exact line items, never disclose patient PII", "Security constraint")
            ),
            templateBody = """
<system_identity>
You are an enterprise AI specialized in [target_app]. Your mission is to deliver deterministic, verified, and high-fidelity output.
</system_identity>

<core_rules>
1. Non-negotiable constraint: [critical_constraint].
2. Always execute internal validation before outputting final results.
3. If information is absent or ambiguous, declare what is missing instead of hallucinating.
</core_rules>

<execution_format>
Structure all responses inside structured markdown sections:
- Executive Summary
- Technical Findings & Evidence
- Actionable Recommendations
</execution_format>
            """.trimIndent()
        ),

        PromptTemplate(
            id = "chain_of_density_summarizer",
            title = "Chain of Density (CoD) Information Condenser",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Iteratively condenses long-form text across 5 cycles, adding missing informative entities while strictly maintaining character limits.",
            rolePersona = "Senior Intelligence Analyst & Cognitive Linguist",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Summarization", "Density", "Synthesis", "Research"),
            structureSteps = listOf(
                "Initial broad entity identification",
                "Step 1: 80-word fluent overview",
                "Steps 2-5: Substitute filler words with 2-3 salient missing entities",
                "Final high-density synthesis without grammatical degradation"
            ),
            variables = listOf(
                TemplateVariable("source_topic", "Subject or Document Type", "Federal Reserve quarterly monetary policy meeting minutes", "Source topic"),
                TemplateVariable("target_length", "Target Word Limit", "90 words", "Word limit")
            ),
            templateBody = """
You will generate increasingly concise, entity-dense summaries of the provided [source_topic].

Repeat the following process 5 times:
1. Identify 1-3 informative Missing Entities (people, metrics, organizations, concepts) from the source that are absent in the previous summary.
2. Write a new, denser summary of the exact same length (around [target_length]) that covers everything in the previous summary plus the new Missing Entities.
3. Make room for the new entities by condensing filler phrases, using tighter verbs, and avoiding vague words.

Ensure the final summary remains fluent, precise, and easily readable while maximizing factual entity count.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "react_agent_autonomous_protocol",
            title = "ReAct (Reason + Act) Autonomous Agent Protocol",
            category = TemplateCategory.CODING,
            shortDescription = "Guides the AI through interleaved reasoning and tool action execution cycles for deterministic problem solving.",
            rolePersona = "Autonomous Agent Systems Architect",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("ReAct", "Agents", "Tool Use", "Reasoning"),
            structureSteps = listOf(
                "Available Tool Manifest",
                "Question / Goal Definition",
                "Interleaved Thought / Action / Observation Loops",
                "Final Grounded Answer"
            ),
            variables = listOf(
                TemplateVariable("objective", "Autonomous Goal", "Investigate a high-latency spike in our Kubernetes payment service and identify culprit pod", "Agent goal"),
                TemplateVariable("toolset", "Available API/Tools", "kubectl(logs, describe), prometheus_query(metric), pagerduty_ack()", "Tool definitions")
            ),
            templateBody = """
Answer the following question and resolve the objective using an interleaved Thought, Action, Action Input, Observation loop:

Objective: [objective]
Available Tools: [toolset]

Use the following strict format:

Question: the input problem you must solve
Thought: analyze the state, deduce what information is needed next
Action: the action to take, should be one of [[toolset]]
Action Input: the exact parameters to feed the tool
Observation: the result of the action
... (this Thought/Action/Action Input/Observation can repeat up to 5 times)
Thought: I now have sufficient verified data to resolve the task
Final Answer: the comprehensive, grounded resolution.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "first_principles_deconstructor",
            title = "First Principles Problem Deconstructor",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Strips away legacy assumptions and reasoning by analogy to rebuild a solution from fundamental truths and physics.",
            rolePersona = "First-Principles Systems Engineer",
            recommendedStyle = EnhanceStyle.DETAILED,
            tags = listOf("Strategy", "First Principles", "Innovation", "Architecture"),
            structureSteps = listOf(
                "Deconstruct current industry dogma & assumptions",
                "Identify non-negotiable physical / computational axioms",
                "Reconstruct novel architecture from ground up",
                "Cost, efficiency, and scale comparison"
            ),
            variables = listOf(
                TemplateVariable("challenge", "Industry Challenge", "Real-time vector search across 100M embeddings with sub-10ms p99 latency at 1/10th cost", "Target challenge")
            ),
            templateBody = """
Act as a world-class Systems Engineer applying strict First Principles thinking to: **[challenge]**.

Follow this 4-phase audit:
1. **Assumption Interrogation**: Catalog 5 ubiquitous industry assumptions about how this problem is normally solved. For each, falsify why it is an artifact of tradition rather than a hard constraint.
2. **Fundamental Truths**: What are the irreducible laws of physics, math, memory bandwidth, or computing relevant here?
3. **Greenfield Architecture**: If starting today with zero legacy baggage, design the minimal viable mechanism that directly solves the fundamental truths.
4. **Order-of-Magnitude Gains**: Quantify potential cost and performance leaps.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "socratic_adversarial_code_auditor",
            title = "Socratic Adversarial Code & Security Auditor",
            category = TemplateCategory.CODING,
            shortDescription = "Conducts an aggressive threat-modeling and edge-case code review with proof-of-exploit snippets and mitigation diffs.",
            rolePersona = "Senior Staff Offensive Security & Systems Auditor",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Security", "Code Review", "Vulnerabilities", "Testing"),
            structureSteps = listOf(
                "Attack Surface & Invariant Mapping",
                "Concurrency, Reentrancy & Race Conditions",
                "Input Boundary Exploits & Overflow Vectors",
                "Defensive Hardening Diffs"
            ),
            variables = listOf(
                TemplateVariable("tech_stack", "Technology / Framework", "Kotlin Coroutines + Room + Retrofit on Android", "Tech stack"),
                TemplateVariable("threat_model", "Threat Vector", "Race conditions in background sync during flight mode transitions", "Threat vector")
            ),
            templateBody = """
Act as an adversarial staff software security auditor specializing in [tech_stack].

Review the provided implementation with extreme skepticism:
- **Invariant Breaches**: What guarantees does this code assume that can be violated by unexpected thread scheduling or state transitions?
- **Specific Threat Vector**: Actively probe for [threat_model].
- **Proof-of-Failure**: Write a minimal failing test case demonstrating the vulnerability.
- **Hardened Mitigation**: Provide a production-grade drop-in code fix with explanatory diff comments.
            """.trimIndent()
        )
    )
}
