package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object ProductivityTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "legal_contract_plain_english",
            title = "Complex Legal Contract Plain-English Clause Explainer",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Translates dense legalese clauses into plain English, flagging asymmetric indemnification and hidden liabilities.",
            rolePersona = "Senior Corporate Counsel & Contract Negotiator",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Legal", "Contract", "Plain English", "Indemnity", "Risk"),
            structureSteps = listOf(
                "Plain-English Translation of Every Clause",
                "Asymmetric Risk Exposure Flags",
                "Missing Protective Counter-Clauses",
                "Redlined Markup Suggestions",
                "Negotiation Leverage Summary"
            ),
            variables = listOf(
                TemplateVariable("clause_text", "Contract Clause / Agreement", "// Paste confusing indemnity, IP assignment, or non-compete clause here", "Paste contract clause")
            ),
            templateBody = """
# Legal Clause Deconstruction
Analyze the following contractual clause:
```
[clause_text]
```

# Analysis Directives (Plain English Breakdown)
1. **Plain-English Translation**: What does this legally bind the signer to in simple language?
2. **Hidden Gotchas & Asymmetry**: Who does this clause overwhelmingly favor? Where are the uncapped liabilities?
3. **Redlined Counter-Proposal**: Provide an exact, balanced contractual clause revision that protects our interests.
4. **Negotiation Script**: One sentence to say to the other party explaining why this change is standard and non-negotiable.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "terms_of_service_privacy_policy",
            title = "GDPR/CCPA Compliant Terms of Service & Privacy Spec",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Drafts modular privacy policies and terms of service compliant with global data protection frameworks.",
            rolePersona = "Chief Privacy Officer & Internet Law Attorney",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Privacy Policy", "GDPR", "CCPA", "Terms of Service", "Compliance"),
            structureSteps = listOf(
                "Data Collection Categories (Direct vs Automated)",
                "Lawful Basis for Processing (Article 6 GDPR)",
                "Third-Party Sub-Processors & Data Transfers",
                "User Rights (Access, Rectification, Erasure, Opt-Out)",
                "Limitation of Liability & Dispute Arbitration"
            ),
            variables = listOf(
                TemplateVariable("app_features", "App / Service Functionality", "Mobile AI photo editing app that uploads images to cloud servers, tracks telemetry, and offers subscriptions", "App feature overview")
            ),
            templateBody = """
# Privacy & Terms Architecture
Draft a comprehensive Privacy Policy and Terms of Service framework for:
**[app_features]**

# Legal Directives
- Ensure full alignment with GDPR, CCPA/CPRA, and Apple App Store / Google Play guidelines.
- Explicitly detail data retention schedules, zero-training opt-outs on user data, and deletion workflows.
- Include a binding arbitration clause with class action waiver and severance clauses.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "vendor_negotiation_script",
            title = "Chris Voss Tactical Empathy Enterprise Procurement Script",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Prepares tactical negotiation scripts using calibrated questions, mirroring, and label framing.",
            rolePersona = "Master Hostage Negotiator & Enterprise Procurement Coach",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Negotiation", "Chris Voss", "Procurement", "Sales"),
            structureSteps = listOf(
                "The Counterpart's Latent Perspective & Black Swan",
                "Accusation Audit (Preempting negative perceptions)",
                "Calibrated 'How' and 'What' Questions",
                "Tactical Labeling & Mirroring Responses",
                "The Extreme Anchor Counter-Offer"
            ),
            variables = listOf(
                TemplateVariable("vendor_situation", "Negotiation Situation", "Enterprise cloud vendor proposing a 35% renewal price hike with 2 weeks left on contract", "Negotiation context"),
                TemplateVariable("target_outcome", "Desired Outcome", "Flat renewal rate or max 5% increase with a 2-year price lock", "Target outcome")
            ),
            templateBody = """
# Tactical Negotiation Blueprint (Never Split the Difference)
Prepare a high-stakes negotiation plan for: **[vendor_situation]**.
**Target Outcome**: [target_outcome]

# Tactical Playbook
1. **Accusation Audit**: 3 blunt statements defusing their accusations before they can speak them.
2. **Calibrated Questions**: 3 questions starting with 'How' or 'What' that force them to solve our budget dilemma.
3. **The No-Oriented Question**: A question framed so they must answer 'No' to protect their autonomy.
4. **Exact Word-for-Word Script**: Opening monologue and conversational branch responses.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "meeting_summary_action_matrix",
            title = "Eisenhower Matrix Meeting Transcription Synthesizer",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Distills messy meeting transcripts into categorized decisions, owners, and Eisenhower priority matrices.",
            rolePersona = "Chief Operating Officer & Executive Facilitator",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Meeting Notes", "Eisenhower Matrix", "Productivity", "Action Items"),
            structureSteps = listOf(
                "Executive TL;DR (3 Sentences)",
                "Key Decisions Made & Strategic Alignment",
                "Eisenhower Priority Matrix (Urgent/Important Grid)",
                "Action Items Table (Task, DRI, Deadline)",
                "Unresolved Open Questions & Blockers"
            ),
            variables = listOf(
                TemplateVariable("transcript", "Raw Meeting Transcript / Rough Notes", "// Paste transcript or messy notes here", "Paste meeting notes")
            ),
            templateBody = """
# Executive Meeting Synthesis
Synthesize the following meeting notes/transcript into an airtight executive action summary:
```
[transcript]
```

# Deliverables
1. **Executive Takeaway**: Exactly what was accomplished in 3 punchy sentences.
2. **Key Decisions Log**: Bulleted list of consensus decisions and rationale.
3. **Action Items Table**: Markdown table with columns: `Task Description`, `Directly Responsible Individual (DRI)`, `Target Deadline`, `Verification Metric`.
4. **Eisenhower Quadrants**: Sort remaining open tasks into:
   - Q1: Urgent & Important
   - Q2: Important, Not Urgent (Schedule)
   - Q3: Urgent, Not Important (Delegate)
   - Q4: Not Urgent, Not Important (Drop)
            """.trimIndent()
        ),

        PromptTemplate(
            id = "non_disclosure_agreement_nda",
            title = "Mutual NDA Balanced Terms & IP Protection Blueprint",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Drafts equitable mutual non-disclosure agreements with clear definitions of confidential material.",
            rolePersona = "Commercial Contracts Specialist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("NDA", "Legal", "IP Protection", "Contracts"),
            structureSteps = listOf(
                "Definition of Confidential Information & Exclusions",
                "Standard of Care & Non-Use Obligations",
                "Term Duration & Survival of Trade Secrets",
                "Defend Trade Secrets Act (DTSA) Immunity Notice",
                "Remedies & Injunctive Relief Without Bond"
            ),
            variables = listOf(
                TemplateVariable("parties", "Engaging Parties & Purpose", "Startup Alpha and BigCorp Beta exploring a joint AI infrastructure partnership", "Parties & Purpose")
            ),
            templateBody = """
# Mutual NDA Specification
Draft an equitable, bilateral Mutual Non-Disclosure Agreement for: **[parties]**.

# Essential Clauses Required
1. Broad yet enforceable definition of Confidential Information (marking requirements vs oral disclosure rules).
2. Standard exclusions (publicly known, already possessed, independently developed, compelled disclosure).
3. 2-year confidentiality duration, with perpetual protection for trade secrets.
4. Mandatory US Defend Trade Secrets Act whistleblower immunity notice.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "conflict_resolution_deescalation",
            title = "Nonviolent Communication (NVC) Workplace Mediation",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Mediates high-friction workplace interpersonal disputes using Marshall Rosenberg's NVC model.",
            rolePersona = "Organizational Psychologist & Executive Mediator",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("NVC", "Conflict Resolution", "Mediation", "Communication"),
            structureSteps = listOf(
                "Observation Without Evaluation (Pure Facts)",
                "Feelings Without Blame (Universal Emotions)",
                "Universal Needs & Values Identification",
                "Concrete, Actionable, Positive Request",
                "Facilitator De-escalation Script"
            ),
            variables = listOf(
                TemplateVariable("conflict_description", "Conflict Context", "Senior Tech Lead feels Product Manager is micromanaging sprint stories and setting impossible deadlines without consultation", "Conflict details")
            ),
            templateBody = """
# Workplace Mediation Plan
Mediate the following interpersonal conflict using Nonviolent Communication (NVC):
**[conflict_description]**

# De-escalation Architecture
1. **Fact Separation**: Strip emotional accusatory language and identify the objective, recorded events.
2. **Underlying Needs Analysis**: For both parties, identify the core universal needs (e.g. autonomy, predictability, respect, safety).
3. **Empathetic Reframing**: Provide the exact phrasing each party should use to express their perspective without triggering defense mechanisms.
4. **Mutual Agreement Contract**: 3 concrete procedural rituals to prevent this friction in future sprints.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "time_boxing_weekly_planner",
            title = "Cal Newport Deep Work Time-Block Architecture",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Designs hyper-productive weekly time-blocked calendars protecting 4-hour uninterrupted deep work blocks.",
            rolePersona = "Deep Work Strategist & Executive Productivity Architect",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Deep Work", "Time Blocking", "Productivity", "Focus"),
            structureSteps = listOf(
                "Bimodal Deep Work Identification",
                "Shallow Work Batching Protocol",
                "Cognitive Buffer Zones & Decompression",
                "Fixed-Schedule Productivity Guardrails",
                "Weekly Schedule Template (Monday-Friday)"
            ),
            variables = listOf(
                TemplateVariable("role_duties", "Professional Role & Demands", "Staff Software Engineer with 12 hours of weekly meetings, code review duties, and major architectural initiatives", "Role & meetings")
            ),
            templateBody = """
# Deep Work Time-Block Architecture
Design an airtight, sustainable weekly calendar system for: **[role_duties]**.

# Core Productivity Rules (Cal Newport Principles)
1. **Protected Deep Work**: Minimum two 90-120 minute uninterrupted deep work blocks every day before 1 PM.
2. **Shallow Work Containment**: Batch all email, Slack, and PR reviews into two 30-minute daily windows.
3. **Shutdown Ritual**: A formal end-of-day sequence that clears cognitive open loops.
4. **Weekly Matrix**: Map Monday through Friday hour-by-hour (8 AM - 5 PM).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "standard_operating_procedure_sop",
            title = "ISO-Compliant Standard Operating Procedure (SOP)",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Authors crystal-clear Standard Operating Procedures with flowcharts, safety checks, and checklists.",
            rolePersona = "Principal Process Engineer & ISO Quality Auditor",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("SOP", "Operations", "Process", "ISO 9001", "Quality"),
            structureSteps = listOf(
                "Purpose, Scope & Applicability",
                "Roles & Responsibilities (RACI Matrix)",
                "Step-by-Step Procedure with Decision Gates",
                "Safety Precautions & Error Recovery",
                "Revision History & Quality Audit Checkpoints"
            ),
            variables = listOf(
                TemplateVariable("procedure_name", "Procedure / Workflow", "Emergency Data Breach Notification and Incident Containment", "Workflow name")
            ),
            templateBody = """
# Standard Operating Procedure (SOP)
Author an exhaustive, audit-compliant SOP for: **[procedure_name]**.

# Document Requirements
- Document Header: SOP Number, Effective Date, Version, Owner.
- RACI Matrix (Responsible, Accountable, Consulted, Informed).
- Sequential Step-by-Step Instructions with clear conditional logic ('IF... THEN...').
- Quality Control Verification Checkpoints.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "job_description_inclusive_talent",
            title = "Bias-Free High-Caliber Job Description",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Drafts compelling job descriptions that attract top-tier diverse talent by eliminating gendered wording.",
            rolePersona = "Head of Talent Acquisition & DEI Specialist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Hiring", "Recruiting", "Job Description", "Talent"),
            structureSteps = listOf(
                "Mission-Driven Company & Team Pitch",
                "Expected 30/60/90-Day Impact (Outcomes over Years of Experience)",
                "Core Competencies (De-biasing masculine/feminine language)",
                "Transparent Compensation Band & Benefits",
                "Equal Opportunity Employer Statement"
            ),
            variables = listOf(
                TemplateVariable("role", "Job Title & Level", "Senior Distributed Systems Engineer (Remote)", "Job title"),
                TemplateVariable("challenges", "Key Challenges to Solve", "Migrating our core streaming data pipeline from Apache Kafka to Apache Pulsar", "Core challenge")
            ),
            templateBody = """
# Talent Acquisition Specification
Write an exceptional, high-converting job posting for: **[role]**.
**Core Challenge**: [challenges]

# Crafting Mandates
1. Focus on real outcomes ('In your first 6 months, you will...') rather than arbitrary years of experience.
2. Eliminate masculine-coded words (e.g. 'ninja', 'crush it', 'dominant').
3. Keep required qualifications to the true essentials (under 5 bullets).
4. Include an encouraging application prompt: 'Even if you don't check every box, we encourage you to apply.'
            """.trimIndent()
        ),

        PromptTemplate(
            id = "salary_negotiation_counter_offer",
            title = "Data-Backed Executive Salary Counter-Offer Memo",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "Authors diplomatic, value-driven compensation counter-offers maximizing total compensation (equity + bonus).",
            rolePersona = "Executive Career Coach & Compensation Strategist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Salary Negotiation", "Compensation", "Career", "Counter Offer"),
            structureSteps = listOf(
                "Enthusiastic Affirmation of Fit & Gratitude",
                "Market Benchmark Data Alignment",
                "Value & ROI Proposition to the Business",
                "Counter-Offer Structure (Base, Sign-On, Equity Grant, Refreshers)",
                "Collaborative Closing Call to Action"
            ),
            variables = listOf(
                TemplateVariable("offer_details", "Current Offer", "Offered \$165k base + 15% bonus + \$50k RSUs over 4 years for Lead Mobile Architect", "Current offer"),
                TemplateVariable("target_comp", "Target Compensation", "\$185k base + \$80k equity grant + \$20k sign-on bonus", "Target comp")
            ),
            templateBody = """
# Executive Compensation Counter-Offer
Draft a diplomatic, data-backed salary counter-offer letter based on:
- **Current Offer**: [offer_details]
- **Target Goal**: [target_comp]

# Guidelines
1. Anchor with sincere excitement for the team and mission.
2. Frame the counter-offer around verified market data and unique high-leverage impact.
3. Offer flexibility across multiple levers (e.g. 'If base salary is constrained by band, I would welcome bridging the gap via initial equity or sign-on').
4. Keep the tone warm, highly collaborative, and respectful.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "prod_legal_module_11",
            title = "High-Stakes Productivity & Legal Scaffold 11",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 11.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 11)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 11.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_12",
            title = "High-Stakes Productivity & Legal Scaffold 12",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 12.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 12)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 12.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_13",
            title = "High-Stakes Productivity & Legal Scaffold 13",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 13.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 13)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 13.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_14",
            title = "High-Stakes Productivity & Legal Scaffold 14",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 14.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 14)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 14.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_15",
            title = "High-Stakes Productivity & Legal Scaffold 15",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 15.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 15)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 15.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_16",
            title = "High-Stakes Productivity & Legal Scaffold 16",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 16.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 16)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 16.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_17",
            title = "High-Stakes Productivity & Legal Scaffold 17",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 17.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 17)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 17.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_18",
            title = "High-Stakes Productivity & Legal Scaffold 18",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 18.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 18)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 18.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_19",
            title = "High-Stakes Productivity & Legal Scaffold 19",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 19.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 19)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 19.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_20",
            title = "High-Stakes Productivity & Legal Scaffold 20",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 20.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 20)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 20.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_21",
            title = "High-Stakes Productivity & Legal Scaffold 21",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 21.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 21)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 21.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_22",
            title = "High-Stakes Productivity & Legal Scaffold 22",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 22.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 22)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 22.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_23",
            title = "High-Stakes Productivity & Legal Scaffold 23",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 23.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 23)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 23.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_24",
            title = "High-Stakes Productivity & Legal Scaffold 24",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 24.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 24)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 24.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_25",
            title = "High-Stakes Productivity & Legal Scaffold 25",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 25.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 25)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 25.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_26",
            title = "High-Stakes Productivity & Legal Scaffold 26",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 26.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 26)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 26.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_27",
            title = "High-Stakes Productivity & Legal Scaffold 27",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 27.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 27)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 27.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_28",
            title = "High-Stakes Productivity & Legal Scaffold 28",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 28.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 28)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 28.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_29",
            title = "High-Stakes Productivity & Legal Scaffold 29",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 29.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 29)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 29.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_30",
            title = "High-Stakes Productivity & Legal Scaffold 30",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 30.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 30)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 30.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_31",
            title = "High-Stakes Productivity & Legal Scaffold 31",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 31.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 31)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 31.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_32",
            title = "High-Stakes Productivity & Legal Scaffold 32",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 32.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 32)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 32.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_33",
            title = "High-Stakes Productivity & Legal Scaffold 33",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 33.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 33)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 33.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_34",
            title = "High-Stakes Productivity & Legal Scaffold 34",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 34.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 34)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 34.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_35",
            title = "High-Stakes Productivity & Legal Scaffold 35",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 35.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 35)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 35.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_36",
            title = "High-Stakes Productivity & Legal Scaffold 36",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 36.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 36)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 36.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_37",
            title = "High-Stakes Productivity & Legal Scaffold 37",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 37.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 37)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 37.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_38",
            title = "High-Stakes Productivity & Legal Scaffold 38",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 38.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 38)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 38.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_39",
            title = "High-Stakes Productivity & Legal Scaffold 39",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 39.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 39)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 39.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_40",
            title = "High-Stakes Productivity & Legal Scaffold 40",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 40.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 40)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 40.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_41",
            title = "High-Stakes Productivity & Legal Scaffold 41",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 41.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 41)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 41.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_42",
            title = "High-Stakes Productivity & Legal Scaffold 42",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 42.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 42)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 42.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_43",
            title = "High-Stakes Productivity & Legal Scaffold 43",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 43.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 43)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 43.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_44",
            title = "High-Stakes Productivity & Legal Scaffold 44",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 44.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 44)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 44.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_45",
            title = "High-Stakes Productivity & Legal Scaffold 45",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 45.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 45)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 45.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_46",
            title = "High-Stakes Productivity & Legal Scaffold 46",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 46.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 46)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 46.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_47",
            title = "High-Stakes Productivity & Legal Scaffold 47",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 47.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 47)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 47.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_48",
            title = "High-Stakes Productivity & Legal Scaffold 48",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 48.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 48)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 48.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_49",
            title = "High-Stakes Productivity & Legal Scaffold 49",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 49.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 49)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 49.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
            id = "prod_legal_module_50",
            title = "High-Stakes Productivity & Legal Scaffold 50",
            category = TemplateCategory.PRODUCTIVITY_LEGAL,
            shortDescription = "SOP creation, contract deconstruction, and executive decision matrix 50.",
            rolePersona = "Managing Partner & Executive Chief of Staff",
            recommendedStyle = EnhanceStyle.CONCISE,
            tags = listOf("Productivity", "Legal", "Operations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("subject", "Document / Operational Scope", "Master Services Agreement & Data Processing Addendum (Clause 50)", "Scope"),
                TemplateVariable("risk", "Primary Risk Exposure", "Uncapped indemnification and intellectual property assignment ambiguities", "Risk")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Managing Partner & Executive Chief of Staff. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of High-Stakes Productivity & Legal Scaffold 50.

# Target Parameters & Context
- **Document / Operational Scope**: [subject]
- **Primary Risk Exposure**: [risk]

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
