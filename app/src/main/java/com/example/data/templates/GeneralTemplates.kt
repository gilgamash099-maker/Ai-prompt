package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object GeneralTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "general_executive_summary",
            title = "Executive Summary & Key Insights",
            category = TemplateCategory.GENERAL,
            shortDescription = "Distills complex memos, articles, or transcripts into a high-impact executive summary.",
            rolePersona = "Chief of Staff & Strategic Communications Advisor",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Summary", "Executive", "Synthesis", "Briefing"),
            structureSteps = listOf(
                "Bottom Line Up Front (BLUF)",
                "Strategic Context & Core Objectives",
                "Key Decisions & Trade-Offs",
                "Action Items & Responsible Owners",
                "Risks & Mitigations"
            ),
            variables = listOf(
                TemplateVariable("source_content", "Source Content / Memo / Notes", "Our Q3 product roadmap review and quarterly operational metrics.", "Paste content or describe document"),
                TemplateVariable("target_audience", "Target Executive Audience", "C-suite leadership team and Board of Directors", "Audience"),
                TemplateVariable("focus_priority", "Key Focus / Metric", "Revenue runway, engineering delivery velocity, and key platform risks", "Primary focus area")
            ),
            templateBody = """
# Task: Executive Synthesis & Key Decisions
Act as an elite Chief of Staff to synthesize the following document:

## Source Content:
[source_content]

## Target Audience:
[target_audience]

## Core Priority:
[focus_priority]

## Structure:
1. **Bottom Line Up Front (BLUF)**: 2-3 sentences capturing the core takeaway and recommended path forward.
2. **Key Strategic Highlights**: Bulleted insights backed by quantified facts from the text.
3. **Decisions Made & Remaining Ambiguities**: What has been settled vs what requires executive unblocking.
4. **Immediate Action Items**: Who owns what, with target completion milestones.
5. **Critical Risks & Proposed Mitigations**: Flag any red-line concerns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_meeting_action_items",
            title = "Meeting Action Items & Notes Extractor",
            category = TemplateCategory.GENERAL,
            shortDescription = "Extracts decisive action items, owners, deadlines, and key agreements from meeting notes.",
            rolePersona = "Lead Technical Program Manager",
            recommendedStyle = EnhanceStyle.STANDARD,
            tags = listOf("Meeting", "Action Items", "Productivity", "Follow-up"),
            structureSteps = listOf(
                "Meeting Context & Attendees",
                "Key Discussion Points",
                "Decisions Agreed Upon",
                "Action Items Table (Task, Owner, Due Date)",
                "Open Questions for Next Sync"
            ),
            variables = listOf(
                TemplateVariable("meeting_notes", "Meeting Notes / Raw Transcript", "Discussed mobile release deadline, pending API review, and QA test plan sign-off.", "Paste notes or transcript"),
                TemplateVariable("project_name", "Project / Initiative", "AI Studio Android Mobile Release", "Project name"),
                TemplateVariable("deadline_horizon", "Next Milestone / Deadline", "Friday sprint close & production release freeze", "Milestone timeline")
            ),
            templateBody = """
# Task: Extract Meeting Minutes & Action Matrix
Transform these raw meeting notes for **[project_name]** into an organized operational briefing.

## Raw Notes:
[meeting_notes]

## Target Milestone:
[deadline_horizon]

## Output Requirements:
1. **Context & Goals**: 1 paragraph summarizing meeting purpose and attendance alignment.
2. **Key Decisions Confirmed**: Bulleted list of definitive choices made during the discussion.
3. **Action Items Table**:
   | Action Item | Responsible Owner | Due Date | Priority (High/Med/Low) |
4. **Unresolved Roadblocks**: Highlight blocked items needing executive intervention.
5. **Follow-Up Email Draft**: A ready-to-send 100-word follow-up message to attendees.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_decision_matrix",
            title = "Structured Decision & Trade-Off Framework",
            category = TemplateCategory.GENERAL,
            shortDescription = "Evaluates competing choices against explicit criteria, weights, and long-term implications.",
            rolePersona = "Principal Decision Strategist & Systems Thinker",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Decision Making", "Evaluation", "Trade-offs", "Strategy"),
            structureSteps = listOf(
                "Problem Statement & Success Criteria",
                "Option Formulations",
                "Weighted Scoring Matrix",
                "Reversibility & Asymmetric Upside Analysis",
                "Final Recommendation & Pre-Mortem"
            ),
            variables = listOf(
                TemplateVariable("decision_question", "Core Decision Question", "Should we build our in-house indexing engine or integrate a third-party managed vector search?", "What choice are you evaluating?"),
                TemplateVariable("options_list", "Options Under Consideration", "Option A: Custom local SQLite + vector extension; Option B: Cloud Firestore + Algolia; Option C: Hybrid on-device cache with cloud sync", "Options to compare"),
                TemplateVariable("constraints", "Key Constraints & Budgets", "3-week engineering timeline, zero mandatory monthly recurring server cost, offline-first reliability", "Constraints & boundaries")
            ),
            templateBody = """
# Task: Multi-Criteria Decision Analysis
Conduct an objective, structured decision analysis for:

## Core Question:
[decision_question]

## Alternatives:
[options_list]

## Constraints & Guardrails:
[constraints]

## Analytical Framework:
1. **Decision Framing**: Clarify whether this is a Type 1 (irreversible) or Type 2 (reversible) decision.
2. **Comparative Matrix**:
   - Compare all options across: Implementation Effort, Maintenance Overhead, Scalability, Cost, and User Experience.
3. **Hidden Failure Modes (Pre-Mortem)**: Assume each option fails in 12 months; pinpoint why.
4. **Final Recommendation**: Provide a definitive choice, the rationale, and the specific trigger conditions that would prompt revisiting this decision.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_5_whys_root_cause",
            title = "5-Whys Root Cause Problem Solver",
            category = TemplateCategory.GENERAL,
            shortDescription = "Drills down through layers of symptoms to identify the root cause of an issue and permanent fixes.",
            rolePersona = "Senior Quality & Operations Reliability Engineer",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Problem Solving", "Root Cause", "5 Whys", "Troubleshooting"),
            structureSteps = listOf(
                "Problem Definition & Observable Symptom",
                "5 Sequential Why Investigations",
                "Root Cause Identification",
                "Short-Term Containment Action",
                "Systemic Long-Term Safeguards"
            ),
            variables = listOf(
                TemplateVariable("problem_symptom", "Observed Problem / Incident", "Users are reporting that the app slows down after opening multiple prompt comparison dialogs.", "Describe the issue"),
                TemplateVariable("context_details", "Environment / Background", "Android Compose app running local Room database queries and large text diff computations on the main thread.", "System or process context")
            ),
            templateBody = """
# Task: 5-Whys Root Cause Analysis
Investigate the root cause of this operational/technical issue:

## Problem:
[problem_symptom]

## Technical & Process Context:
[context_details]

## Investigation Protocol:
1. **Clarify the Problem Statement**: Frame the issue in terms of expected vs actual behavior.
2. **Iterative 5-Whys Chain**:
   - *Why 1*: Immediate trigger
   - *Why 2*: Contributing mechanism
   - *Why 3*: Underlying failure mode
   - *Why 4*: Systemic or architectural gap
   - *Why 5*: Fundamental root cause
3. **Corrective Action Plan**:
   - Immediate containment (mitigate impact within 24 hours)
   - Permanent preventive architecture (prevent recurrence permanently)
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_concise_rewriter",
            title = "Clarity & Brevity Text Enhancer",
            category = TemplateCategory.GENERAL,
            shortDescription = "Eliminates fluff, corporate jargon, and passive voice to make writing punchy, direct, and compelling.",
            rolePersona = "Senior Editor & Plain-Language Communications Expert",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Writing", "Clarity", "Editing", "Brevity"),
            structureSteps = listOf(
                "Analysis of Wordiness & Jargon",
                "Ultra-Concise Direct Version",
                "Polished Professional Version",
                "Key Structural Improvements Explained"
            ),
            variables = listOf(
                TemplateVariable("draft_text", "Draft Text to Enhance", "In order to facilitate the optimization of our communication protocols, it is recommended that team members utilize the standardized templates.", "Paste draft text"),
                TemplateVariable("desired_tone", "Target Tone & Voice", "Direct, warm, confident, and free of corporate jargon", "Tone preference")
            ),
            templateBody = """
# Task: Plain-Language Rewrite & Polish
Rewrite and improve the following text:

## Draft Text:
[draft_text]

## Target Tone:
[desired_tone]

## Output Variations:
1. **Ultra-Concise Version**: Cut word count by 50%+ while preserving 100% of the meaning.
2. **Polished Professional Version**: Balanced for clarity, elegance, and natural cadence.
3. **Bullet Summary**: If the message contains instructions or requests, present them as actionable items.
4. **Editor's Note**: Briefly highlight the 2-3 specific improvements made (e.g. passive to active voice, eliminated filler).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_smart_email_composer",
            title = "High-Impact Professional Email Composer",
            category = TemplateCategory.GENERAL,
            shortDescription = "Drafts email messages with high response rates, clear subject lines, and unambiguous calls to action.",
            rolePersona = "Executive Communications Specialist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Email", "Outreach", "Communication", "Professional"),
            structureSteps = listOf(
                "Compelling Subject Lines (3 options)",
                "Opening Context & Value Proposition",
                "Core Message / Proposal",
                "Explicit Low-Friction Call-to-Action (CTA)",
                "Sign-off & Follow-up Timeline"
            ),
            variables = listOf(
                TemplateVariable("recipient_role", "Recipient & Relationship", "Prospective enterprise client VP of Engineering whom we met at a developer conference", "Who are you emailing?"),
                TemplateVariable("purpose", "Goal / Purpose of Email", "Request a 20-minute product demo of our prompt engineering suite and share key benchmark results", "What outcome do you want?"),
                TemplateVariable("call_to_action", "Desired Call to Action", "Confirm if Tuesday 2pm or Thursday 10am works for a brief Zoom walk-through", "Specific action requested")
            ),
            templateBody = """
# Task: High-Converting Professional Email
Draft a compelling email to achieve the specified goal:

## Recipient:
[recipient_role]

## Purpose:
[purpose]

## Call to Action (CTA):
[call_to_action]

## Output Requirements:
1. **Subject Lines**: Provide 3 alternatives (curiosity-driven, direct/urgent, and value-focused).
2. **Email Body**:
   - Keep total length under 150 words.
   - Frontload the reason for reaching out in the first 2 sentences.
   - Use bolding strategically for readability.
   - End with the single low-friction call to action.
3. **Tone**: Respectful of recipient's time, crisp, and confident.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "general_daily_standup_productivity",
            title = "Daily Standup & Priority Focus Planner",
            category = TemplateCategory.GENERAL,
            shortDescription = "Structures your daily workflow into top high-leverage priorities, meetings, and blocker resolutions.",
            rolePersona = "High-Performance Executive Coach",
            recommendedStyle = EnhanceStyle.STANDARD,
            tags = listOf("Standup", "Productivity", "Time Management", "Priorities"),
            structureSteps = listOf(
                "Yesterday's Tangible Wins",
                "Today's #1 Most Important Task (MIT)",
                "Secondary Objectives & Milestones",
                "Blockers & Dependencies",
                "Time-Blocked Schedule Outline"
            ),
            variables = listOf(
                TemplateVariable("yesterday_work", "What Was Completed Yesterday", "Implemented Room DB template entities, fixed build errors, and verified unit tests.", "Yesterday's work"),
                TemplateVariable("today_focus", "Today's Key Objectives", "Implement prompt versioning history and add pre-built template library categories.", "Today's main goals"),
                TemplateVariable("current_blockers", "Any Blockers or Waiting On", "Awaiting product team sign-off on export formats.", "Blockers or write 'None'")
            ),
            templateBody = """
# Task: Daily Standup & Execution Blueprint
Format today's operational plan into a clean, disciplined status report and personal execution schedule.

## Yesterday's Output:
[yesterday_work]

## Today's Targets:
[today_focus]

## Blockers:
[current_blockers]

## Structure:
1. **Scrum / Standup Message**: Ready-to-paste Slack/Teams message (Yesterday, Today, Blockers).
2. **The #1 Most Important Task (MIT)**: Identify the single item that produces 80% of today's impact.
3. **Time-Boxing Strategy**: Propose 90-minute deep-work focus blocks to conquer the MIT without distraction.
4. **Proactive Blocker Resolution**: Specific next steps to unblock dependencies today.
            """.trimIndent()
        )
    )
}
