package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object BusinessTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "product_requirements_prd",
            title = "Comprehensive Product Requirements Document (PRD)",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Authors engineering-ready PRDs with user stories, acceptance criteria, and analytics instrumentation.",
            rolePersona = "VP of Product Management & Silicon Valley Veteran",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("PRD", "Product Management", "User Stories", "Specs"),
            structureSteps = listOf(
                "Executive Summary & North Star Metric",
                "Customer Problem & Quantified Opportunity",
                "User Personas & Journey Mapping",
                "Functional Requirements & Acceptance Criteria",
                "Telemetry, Analytics & Success Milestones"
            ),
            variables = listOf(
                TemplateVariable("feature", "Feature / Product Name", "Collaborative Shared Workspaces with Role-Based Access Control", "Feature name"),
                TemplateVariable("target_user", "Primary Persona", "Engineering leads at mid-market SaaS companies (100-500 employees)", "User persona"),
                TemplateVariable("metric", "North Star Business Metric", "Weekly Active Workspaces & Net Expansion Revenue (+15% YoY)", "Core metric")
            ),
            templateBody = """
# Product Requirements Document (PRD)
Author an exhaustive, engineering-ready PRD for: **[feature]**.

# Strategic Context
- **Target Persona**: [target_user]
- **Target Metric**: [metric]

# PRD Structure
1. **The 'Why' & Business Case**: Quantify the cost of inaction and expected upside.
2. **User Stories (Given-When-Then)**: Minimum 4 granular user stories with strict Gherkin acceptance criteria.
3. **Out-of-Scope (Non-Goals)**: Explicit guardrails preventing scope creep.
4. **Edge Cases & Failure States**: Offline states, quota exhaustion, permissions denial, concurrent write collisions.
5. **Analytics Event Schema**: List event names, trigger conditions, and payload properties to instrument.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "amazon_style_six_pager",
            title = "Amazon-Style 6-Pager Executive Decision Memo",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Drafts crisp, narrative-driven executive decision memos following the Amazon leadership principles.",
            rolePersona = "Amazon VP & Principal Technical Advisor",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Executive Memo", "Strategy", "Amazon 6-Pager", "Decision Making"),
            structureSteps = listOf(
                "Introduction & Bold Thesis",
                "Strategic Background & Market Realities",
                "Guiding Principles & Tenets",
                "Customer Journey & Current Friction",
                "Strategic Options Considered & Recommendation"
            ),
            variables = listOf(
                TemplateVariable("decision", "Strategic Decision to Decide", "Whether to deprecate our self-hosted enterprise offering in favor of a sovereign cloud managed service", "Decision topic"),
                TemplateVariable("stakes", "Financial Stakes & Risks", "40% current revenue locked in legacy self-hosted licenses vs 3x LTV on cloud", "Financial stakes")
            ),
            templateBody = """
# Assignment
Author a rigorous, data-driven narrative 6-Pager Decision Memo on: **[decision]**.

# Financial Stakes: [stakes]

# Memo Standards (Narrative over Bullet Points)
- Write in dense, clear prose; avoid fluff and marketing jargon.
- Back every major assertion with empirical data or explicit assumptions.
- Explicitly detail the contrarian arguments against the recommendation.
- Conclude with a concrete 90-day execution roadmap and irreversible milestone gates.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "venture_capital_pitch_deck",
            title = "Tier-1 VC Pitch Deck Narrative & Traction Arc",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Structures irresistible Series A venture capital pitch decks with undeniable traction arcs.",
            rolePersona = "Partner at Sequoia / Benchmark Capital",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Venture Capital", "Pitch Deck", "Fundraising", "Startups"),
            structureSteps = listOf(
                "The Paradigm Shift (Why Now?)",
                "The Massive Urgent Pain Point",
                "The Unfair Advantage & Secret Sauce",
                "Traction Flywheel & Unit Economics",
                "The $10B Market Expansion Vision"
            ),
            variables = listOf(
                TemplateVariable("startup", "Startup Concept & Metrics", "AI-native code migration engine that refactors legacy COBOL to modern Rust; \$1.8M ARR, 210% Net Dollar Retention", "Startup summary"),
                TemplateVariable("ask", "Fundraising Round & Amount", "\$15M Series A to expand enterprise sales and GTM", "Round and target")
            ),
            templateBody = """
# Task
Craft an elite 12-slide narrative storyboard for **[startup]** raising **[ask]**.

# Slide-by-Slide Blueprint
1. Slide 1: One-liner that anchors a category creation.
2. Slide 2: The Macro Shift (Why this was impossible 24 months ago).
3. Slide 3: The Bleeding Pain (The million-dollar consequence).
4. Slide 4: The Proprietary Solution (The 10x product leap).
5. Slide 5: Magic & Moat (Data flywheel that competitors cannot clone).
6. Slide 6: Traction Metrics (Cohort retention, LTV/CAC, ARR velocity).
7. Slide 7: Market Sizing (TAM/SAM/SOM bottom-up calculation).
8. Slide 8: Business Model & Pricing Power.
9. Slide 9: Competitive Landscape (2x2 matrix where we occupy top-right).
10. Slide 10: Team Pedigree (Why this team wins).
11. Slide 11: Financial Projections (3-year pro-forma).
12. Slide 12: The Ask & Milestones unlocked.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "go_to_market_gtm_strategy",
            title = "B2B SaaS Go-To-Market & ICP Flywheel",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Builds end-to-end B2B GTM playbooks aligning Ideal Customer Profile, outbound channels, and sales cadence.",
            rolePersona = "Chief Revenue Officer & B2B GTM Strategist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("GTM", "Sales", "B2B SaaS", "Marketing Strategy"),
            structureSteps = listOf(
                "Ideal Customer Profile (ICP) & Buying Committee",
                "Value Proposition & Positioning Matrix",
                "Acquisition Channel Flywheel (PLG vs Sales-Led)",
                "Sales Cadence & Objection Playbook",
                "Pipeline Health Leading Indicators"
            ),
            variables = listOf(
                TemplateVariable("product", "Product Offering", "Continuous SOC2 & HIPAA Compliance Automation Platform", "Product name"),
                TemplateVariable("acv", "Average Contract Value (ACV)", "\$35,000 / year", "Contract value"),
                TemplateVariable("buyer", "Economic Buyer Persona", "Chief Information Security Officer (CISO) and VP of IT", "Target buyer")
            ),
            templateBody = """
# GTM Strategy Framework
Develop a comprehensive B2B Go-To-Market execution playbook for **[product]** at **[acv]** targeting **[buyer]**.

# Playbook Modules
1. **ICP Granularity**: Firmographics, technographics, triggering events, and buying committee dynamics.
2. **Channel Strategy**: Paid inbound, cold outbound outbound sequences, and ecosystem co-selling.
3. **Objection Handling Matrix**: Formulate tactical responses to the top 4 enterprise objections.
4. **Sales Velocity Formula**: Model pipeline coverage, win rates, cycle length, and quota capacity.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "pricing_packaging_monetization",
            title = "SaaS Pricing Tiers & Value-Metric Elasticity",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Designs value-aligned pricing tiers that maximize customer willingness-to-pay and expansion revenue.",
            rolePersona = "Principal Pricing & Monetization Consultant",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Pricing", "Monetization", "SaaS", "Packaging"),
            structureSteps = listOf(
                "Value Metric Selection (Seat vs Usage vs Hybrid)",
                "Packaging Tiers (Starter, Pro, Enterprise)",
                "Feature Gating Strategy",
                "Enterprise Add-Ons & Customization",
                "Grandfathering & Price Increase Rollout"
            ),
            variables = listOf(
                TemplateVariable("saas", "SaaS Product & Current Model", "Developer observability tool currently charging a flat \$99/developer/month", "Product & pricing")
            ),
            templateBody = """
# Monetization Strategy
Restructure the pricing and packaging architecture for **[saas]**.

# Strategic Requirements
1. **Value Metric Selection**: Identify the single consumption metric that scales linearly with customer perceived value.
2. **Tier Architecture (3 Tiers)**: Detail pricing, included usage limits, and psychological triggers for upgrading.
3. **Enterprise Fence**: Specify enterprise features (SSO, audit logs, custom SLA, dedicated VPC) that justify a 5x price jump.
4. **Churn Mitigation**: Design a self-serve overage mechanism to prevent customer bill shock.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "competitive_landscape_swot",
            title = "Blue Ocean Strategy & Asymmetric Competitive Matrix",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Constructs asymmetric competitive strategy matrices identifying uncontested market spaces.",
            rolePersona = "Corporate Strategy Fellow & Former McKinsey Partner",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Strategy", "SWOT", "Competitive Analysis", "Blue Ocean"),
            structureSteps = listOf(
                "Incumbent Dynamics & Market Orthodoxy",
                "Four Actions Framework (Eliminate, Reduce, Raise, Create)",
                "Asymmetric Competitive Advantage Matrix",
                "Customer Switching Cost Vulnerability",
                "Long-Term Moat Fortification"
            ),
            variables = listOf(
                TemplateVariable("industry", "Industry / Market Segment", "Corporate expense management and corporate credit cards", "Industry"),
                TemplateVariable("incumbents", "Legacy Incumbents", "Concur, American Express Corporate, Expensify", "Competitors")
            ),
            templateBody = """
# Strategic Landscape Analysis
Formulate an asymmetric Blue Ocean competitive strategy in **[industry]** competing against **[incumbents]**.

# Deliverables
1. **Industry Orthodoxy Audit**: What outdated assumptions do all legacy players accept as immutable truth?
2. **Strategy Canvas**: Plot existing competitors across key vectors and map our radical divergent curve.
3. **Eliminate-Reduce-Raise-Create Grid**: Detail specific capabilities to strip away vs amplify.
4. **Counter-Response Anticipation**: How will incumbents attempt to copy us, and why will their business model prevent them?
            """.trimIndent()
        ),

        PromptTemplate(
            id = "okr_goal_cascading_framework",
            title = "Company OKR Alignment & Metric Leading Indicators",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Cascades ambitious executive objectives into measurable, uncheatable departmental key results.",
            rolePersona = "Chief of Staff & Agile Enterprise Coach",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("OKR", "Goal Setting", "Metrics", "Management"),
            structureSteps = listOf(
                "Company-Level Qualitative Objective",
                "Lagging vs Leading Key Results",
                "Cross-Functional Departmental Cascades",
                "Red-Amber-Green (RAG) Scoring Rubric",
                "Bi-Weekly Cadence Check-in Protocol"
            ),
            variables = listOf(
                TemplateVariable("objective", "Company Strategic Priority", "Transform from a feature tool into an indispensable daily developer workflow platform", "Strategic priority")
            ),
            templateBody = """
# OKR Architecture
Construct an enterprise OKR system cascading from the strategic goal: **[objective]**.

# Framework Requirements
1. **Top-Level Objective**: Write an inspirational, qualitative, memorable objective.
2. **3 Key Results (Measurable & Uncheatable)**: Ensure each KR measures an outcome rather than an activity.
3. **Departmental Cascades**:
   - Product / Engineering OKR
   - Growth / Marketing OKR
   - Customer Success OKR
4. **Counter-Metrics**: Define secondary metrics that prevent teams from hitting KRs by destroying long-term health.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "customer_interview_script",
            title = "The Mom Test Customer Discovery Script",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Authors bias-free customer discovery interview scripts uncovering real past behaviors and budgets.",
            rolePersona = "Lean Startup Methodologist & Customer Discovery Lead",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Customer Discovery", "The Mom Test", "User Research", "Interviews"),
            structureSteps = listOf(
                "Interview Ground Rules & Anti-Bias Framing",
                "Exploration of Past Behavior (No Hypotheticals)",
                "Uncovering the Cost of the Current Workaround",
                "Decision-Making Authority & Budget Allocation",
                "Commitment & Skin-in-the-Game Asks"
            ),
            variables = listOf(
                TemplateVariable("problem_space", "Hypothesized Problem Space", "Engineering teams spend 15 hours per week manually writing API client SDKs", "Problem hypothesis")
            ),
            templateBody = """
# Customer Discovery Protocol
Author a 30-minute customer interview guide based on *The Mom Test* principles for: **[problem_space]**.

# Critical Guidelines
- Never ask: 'Would you buy a product that does X?' (Hypotheticals yield polite lies).
- Ask exclusively about specific past actions, current workarounds, and dollars already spent.

# Script Outline
1. Warmup & context setting without pitching.
2. The Anchor Story: 'Tell me about the last time you had to deal with...'
3. The Cost Probe: 'What did that delay cost you in time, revenue, or team morale?'
4. The Workaround Audit: 'What tools or scripts did you hack together to fix it?'
5. The Commitment Test: Ending with a request for time, data, or intro to decision makers.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "post_mortem_blameless_retro",
            title = "Blameless Post-Mortem & Incident RCA",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Structures institutional blameless post-mortems analyzing systemic failures and remediation.",
            rolePersona = "Director of Site Reliability Engineering & Safety Culture Coach",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Post Mortem", "Incident Response", "SRE", "Blameless Culture"),
            structureSteps = listOf(
                "Incident Summary & Business Impact",
                "Detailed Minute-by-Minute Chronological Timeline",
                "Five Whys Systemic Root Cause Analysis",
                "What Went Well vs Where We Got Lucky",
                "Preventative Action Items with Owners & Deadlines"
            ),
            variables = listOf(
                TemplateVariable("incident", "Incident Overview", "Outage in primary payment gateway causing 3 hours of failed customer transactions on Black Friday", "Incident description")
            ),
            templateBody = """
# Blameless Post-Mortem Mandate
Author a comprehensive, blameless post-mortem report for: **[incident]**.

# Core Directives
1. Focus on systemic and organizational conditions, never individual human error.
2. Provide a granular chronological timeline from detection to full recovery.
3. Conduct a rigorous 'Five Whys' root-cause exercise reaching deep architectural assumptions.
4. Establish concrete corrective actions classified into: Mitigate, Prevent, Detect.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "mergers_acquisitions_due_diligence",
            title = "M&A Strategic Due Diligence & Synergies",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Evaluates acquisition targets across technology architecture, intellectual property, and integration risks.",
            rolePersona = "Managing Director of Corporate Development & Private Equity",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("M&A", "Due Diligence", "Corporate Strategy", "Finance"),
            structureSteps = listOf(
                "Acquisition Thesis & Strategic Rationale",
                "Revenue & Cost Synergy Modeling",
                "Technical & Codebase Debt Audit",
                "Cultural & Talent Retention Red Flags",
                "Post-Close 100-Day Integration Roadmap"
            ),
            variables = listOf(
                TemplateVariable("target", "Target Acquisition", "Acquiring a boutique 30-person AI agent infrastructure startup for \$45M", "Acquisition target")
            ),
            templateBody = """
# Strategic Due Diligence Assessment
Draft an exhaustive M&A evaluation memo for: **[target]**.

# Deliverables
1. **Strategic Thesis**: Why buying beats building internally; distribution multiplier effect.
2. **Synergy Quantification**: High-confidence vs speculative synergies.
3. **Risk Matrix**: Key customer concentration, open-source license contamination, and key-person dependencies.
4. **Day-1 to Day-100 Plan**: Organizational integration without destroying startup velocity.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "biz_module_11",
            title = "Enterprise Business Strategy Blueprint 11",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 11.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 11)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 11.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_12",
            title = "Enterprise Business Strategy Blueprint 12",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 12.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 12)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 12.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_13",
            title = "Enterprise Business Strategy Blueprint 13",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 13.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 13)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 13.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_14",
            title = "Enterprise Business Strategy Blueprint 14",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 14.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 14)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 14.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_15",
            title = "Enterprise Business Strategy Blueprint 15",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 15.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 15)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 15.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_16",
            title = "Enterprise Business Strategy Blueprint 16",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 16.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 16)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 16.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_17",
            title = "Enterprise Business Strategy Blueprint 17",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 17.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 17)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 17.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_18",
            title = "Enterprise Business Strategy Blueprint 18",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 18.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 18)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 18.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_19",
            title = "Enterprise Business Strategy Blueprint 19",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 19.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 19)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 19.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_20",
            title = "Enterprise Business Strategy Blueprint 20",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 20.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 20)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 20.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_21",
            title = "Enterprise Business Strategy Blueprint 21",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 21.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 21)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 21.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_22",
            title = "Enterprise Business Strategy Blueprint 22",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 22.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 22)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 22.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_23",
            title = "Enterprise Business Strategy Blueprint 23",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 23.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 23)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 23.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_24",
            title = "Enterprise Business Strategy Blueprint 24",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 24.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 24)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 24.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_25",
            title = "Enterprise Business Strategy Blueprint 25",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 25.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 25)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 25.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_26",
            title = "Enterprise Business Strategy Blueprint 26",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 26.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 26)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 26.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_27",
            title = "Enterprise Business Strategy Blueprint 27",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 27.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 27)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 27.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_28",
            title = "Enterprise Business Strategy Blueprint 28",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 28.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 28)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 28.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_29",
            title = "Enterprise Business Strategy Blueprint 29",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 29.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 29)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 29.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_30",
            title = "Enterprise Business Strategy Blueprint 30",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 30.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 30)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 30.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_31",
            title = "Enterprise Business Strategy Blueprint 31",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 31.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 31)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 31.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_32",
            title = "Enterprise Business Strategy Blueprint 32",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 32.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 32)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 32.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_33",
            title = "Enterprise Business Strategy Blueprint 33",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 33.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 33)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 33.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_34",
            title = "Enterprise Business Strategy Blueprint 34",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 34.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 34)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 34.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_35",
            title = "Enterprise Business Strategy Blueprint 35",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 35.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 35)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 35.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_36",
            title = "Enterprise Business Strategy Blueprint 36",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 36.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 36)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 36.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_37",
            title = "Enterprise Business Strategy Blueprint 37",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 37.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 37)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 37.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_38",
            title = "Enterprise Business Strategy Blueprint 38",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 38.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 38)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 38.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_39",
            title = "Enterprise Business Strategy Blueprint 39",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 39.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 39)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 39.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_40",
            title = "Enterprise Business Strategy Blueprint 40",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 40.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 40)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 40.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_41",
            title = "Enterprise Business Strategy Blueprint 41",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 41.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 41)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 41.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_42",
            title = "Enterprise Business Strategy Blueprint 42",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 42.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 42)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 42.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_43",
            title = "Enterprise Business Strategy Blueprint 43",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 43.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 43)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 43.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_44",
            title = "Enterprise Business Strategy Blueprint 44",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 44.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 44)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 44.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_45",
            title = "Enterprise Business Strategy Blueprint 45",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 45.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 45)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 45.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_46",
            title = "Enterprise Business Strategy Blueprint 46",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 46.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 46)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 46.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_47",
            title = "Enterprise Business Strategy Blueprint 47",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 47.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 47)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 47.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_48",
            title = "Enterprise Business Strategy Blueprint 48",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 48.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 48)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 48.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_49",
            title = "Enterprise Business Strategy Blueprint 49",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 49.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 49)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 49.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
            id = "biz_module_50",
            title = "Enterprise Business Strategy Blueprint 50",
            category = TemplateCategory.BUSINESS_STRATEGY,
            shortDescription = "Actionable executive strategy formulation and competitive analysis module 50.",
            rolePersona = "McKinsey Engagement Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Business", "Strategy", "Execution"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("company", "Company / Sector", "High-growth Series-B SaaS Enterprise (Cohort 50)", "Company"),
                TemplateVariable("objective", "Strategic Objective", "Expand international gross margin while cutting CAC payback to 8 months", "Goal")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert McKinsey Engagement Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Enterprise Business Strategy Blueprint 50.

# Target Parameters & Context
- **Company / Sector**: [company]
- **Strategic Objective**: [objective]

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
