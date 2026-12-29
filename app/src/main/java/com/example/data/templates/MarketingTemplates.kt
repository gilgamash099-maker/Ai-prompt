package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object MarketingTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "viral_hook_copywriting",
            title = "High-Conversion Social Media Hooks (AIDA / PAS)",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Generates scroll-stopping social media opening hooks and threads using psychological triggers.",
            rolePersona = "Viral Copywriter & Growth Marketer",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Copywriting", "Hooks", "Social Media", "Viral", "AIDA"),
            structureSteps = listOf(
                "Curiosity Gap & Pattern Interrupt",
                "Problem Agitation (PAS Framework)",
                "Contrarian or Surprising Data Point",
                "High-Value Skimmable Body Content",
                "Frictionless Call to Action (CTA)"
            ),
            variables = listOf(
                TemplateVariable("topic", "Topic / Product", "How AI prompt engineers make \$150k without writing code", "Topic to promote"),
                TemplateVariable("platform", "Platform Focus", "X / Twitter Threads and LinkedIn Posts", "Platform"),
                TemplateVariable("audience", "Target Audience", "Aspiring tech workers, career switchers, and productivity enthusiasts", "Audience")
            ),
            templateBody = """
# Mission
Create 8 scroll-stopping hooks and a 5-part thread for: **[topic]** targeting **[audience]** on **[platform]**.

# Psychological Frameworks to Deploy
- **Hook 1**: The Contrarian Truth (disproving common consensus).
- **Hook 2**: The Negative Consequence (FOMO / pain of inaction).
- **Hook 3**: The Little-Known Hack (asymmetric upside).
- **Hook 4**: The Personal Transformation (before vs after).

# Body & CTA Directives
- Format with generous line breaks and high readability.
- Never use cheesy hype clichés (e.g. 'game changer', 'unleash the beast').
- Conclude with an irresistible, low-friction call-to-action.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "seo_pillar_content_cluster",
            title = "SEO Pillar Page & Semantic Topic Cluster Blueprint",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Plans semantic SEO cluster architecture targeting high search volume and search intent.",
            rolePersona = "Principal SEO Strategist & Content Architect",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("SEO", "Content Strategy", "Pillar Page", "Organic Growth"),
            structureSteps = listOf(
                "Primary Keyword & Search Intent Mapping",
                "Core Pillar Outline (H1, H2, H3 Hierarchy)",
                "Semantic Keyword Entities (LSI / NLP)",
                "Cluster Sub-Topics (Internal Linking Web)",
                "Featured Snippet Optimization Tactics"
            ),
            variables = listOf(
                TemplateVariable("core_keyword", "Primary Keyword Topic", "Enterprise Data Governance Strategy", "Main keyword"),
                TemplateVariable("intent", "Search Intent", "Informational + Commercial Investigation (B2B Buyers)", "Search intent")
            ),
            templateBody = """
# SEO Architecture Mandate
Design a comprehensive SEO Topic Cluster blueprint centered on the core keyword: **[core_keyword]**.

# Target Search Intent: [intent]

# Deliverables
1. **Master Pillar Page Structure**: Exhaustive H2/H3 outline that outranks top 3 SERP competitors.
2. **6 Supporting Cluster Articles**: Titles, primary long-tail keywords, and internal linking directives.
3. **Semantic Entities**: 15 entities to naturally include for Google NLP/E-E-A-T relevance.
4. **Snippet Capture Sections**: Formulate direct, 45-word answers designed to win featured snippet boxes.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "email_drip_onboarding_sequence",
            title = "5-Day SaaS Lifecycle Email Drip Campaign",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Engineers high-open-rate onboarding email sequences driving users from trial to paid subscription.",
            rolePersona = "Email Lifecycle Marketing Specialist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Email Marketing", "Onboarding", "Retention", "SaaS"),
            structureSteps = listOf(
                "Day 1: The 'Quick Win' Activation Email",
                "Day 2: The Core Pain Relief & Hidden Feature",
                "Day 3: The Customer Transformation Case Study",
                "Day 4: Addressing the #1 Objection & Live Demo Offer",
                "Day 5: Trial Expiration Urgency & Value Recap"
            ),
            variables = listOf(
                TemplateVariable("app_name", "Product / App Name", "Prompt Enhancer Pro", "App name"),
                TemplateVariable("aha_moment", "Core Activation 'Aha!' Moment", "Enhancing their first prompt and seeing 3x better LLM responses in seconds", "Key user milestone")
            ),
            templateBody = """
# Email Lifecycle Strategy
Draft a 5-day automated onboarding sequence for new trial signups of **[app_name]**.

# Critical Milestone
- **Aha! Activation Moment**: [aha_moment]

# Email Deliverables
For each of the 5 emails, supply:
- **Subject Lines**: 2 variants (curiosity vs direct benefit) for A/B testing.
- **Preview Text**: Compelling hook under 90 characters.
- **Email Body**: Conversational, empathetic tone focused entirely on user progress.
- **Single Clear CTA**: One unmistakable button.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "landing_page_above_the_fold",
            title = "High-Converting Landing Page Hero & Value Proposition",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Drafts above-the-fold landing page copy with clear headlines, social proof, and risk reversal.",
            rolePersona = "Direct-Response CRO & Landing Page Strategist",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Landing Page", "CRO", "Copywriting", "Conversion"),
            structureSteps = listOf(
                "H1 Value Proposition Headline",
                "Sub-Headline (How & For Whom)",
                "Primary CTA & Secondary CTA",
                "Micro-Copy Risk Reversal",
                "Social Proof & Trust Badges"
            ),
            variables = listOf(
                TemplateVariable("product", "Product Offering", "AI-powered automated contract review for commercial real estate brokers", "Product name"),
                TemplateVariable("main_benefit", "Core Desired Outcome", "Close leases 5 days faster without missing hidden indemnity liabilities", "Main benefit")
            ),
            templateBody = """
# Landing Page Copy Mandate
Write the above-the-fold hero section for **[product]** delivering **[main_benefit]**.

# Deliverables
1. **Headline (3 Variations)**:
   - Direct outcome driven
   - Pain/anxiety relieving
   - New mechanism / categorical leap
2. **Sub-Headline**: 2 punchy sentences clarifying how it works and who it is for.
3. **Button Micro-Copy**: High-converting CTA text with risk-reversal subtext (e.g. 'No credit card required. Free 14-day trial').
4. **Social Proof Formulation**: Quotes, logos, and metric proofs.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "press_release_newsworthy",
            title = "AP-Style Newsworthy Press Release",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Drafts professional Associated Press style press releases that journalists actually cover.",
            rolePersona = "Senior PR Director & Media Relations Specialist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("PR", "Press Release", "Media", "Journalism"),
            structureSteps = listOf(
                "FOR IMMEDIATE RELEASE & Dateline",
                "Newsworthy Headline & Sub-Head",
                "The Lead Paragraph (5 Ws)",
                "Executive Quote & Industry Impact",
                "Boilerplate & Media Contact"
            ),
            variables = listOf(
                TemplateVariable("announcement", "Core News Announcement", "Series B funding of \$40M led by Andreessen Horowitz to scale quantum-resistant encryption", "News event")
            ),
            templateBody = """
# Press Release Assignment
Draft a standard Associated Press (AP) formatted corporate press release for:
**[announcement]**

# Professional Requirements
1. **Headline**: Catchy, journalistic, under 100 characters.
2. **The Lede**: State the who, what, when, where, and why in the first sentence.
3. **Quotations**: One insightful quote from the CEO, and one from a lead investor/partner.
4. **Context & Industry Significance**: Provide objective market data framing the announcement's importance.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "ad_creative_angle_generator",
            title = "Multi-Variant Paid Ad Angles (Meta / Google Ads)",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Creates high-CTR creative angles, hooks, and body copy for Meta, TikTok, and Google Ads.",
            rolePersona = "Head of Paid Acquisition & Performance Marketer",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Paid Ads", "Meta Ads", "PPC", "Creative Strategy"),
            structureSteps = listOf(
                "Angle 1: The 'Us vs Them' Comparison",
                "Angle 2: The Secret Villain / Hidden Cost",
                "Angle 3: The 'Unpopular Opinion' Contrarian Hook",
                "Angle 4: The Visual Proof / Demo First",
                "Creative Visual Brief for Video Editors"
            ),
            variables = listOf(
                TemplateVariable("product", "Product / Service", "Ergonomic kneeling chair for remote workers with chronic lower back pain", "Product details")
            ),
            templateBody = """
# Paid Creative Strategy
Develop 4 distinct high-converting advertising angles for: **[product]**.

# Deliverables for Each Angle
- **Visual Concept / Hook (0-3 seconds)**: What happens on screen immediately.
- **Primary Text**: Copy under 125 characters focused on the emotional hook.
- **Headline**: Punchy 5-word headline appearing next to the CTA button.
- **Why It Works**: Psychological principle leveraged.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "case_study_customer_hero",
            title = "StoryBrand Customer Success Case Study",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Structures customer success stories where the client is the hero and the product is the guide.",
            rolePersona = "B2B Content Marketing Director",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("Case Study", "StoryBrand", "Social Proof", "B2B"),
            structureSteps = listOf(
                "The Hero & Their Mission",
                "The Looming Villain / Obstacle",
                "Meeting the Guide & The Strategic Plan",
                "Execution & Overcoming Resistance",
                "Transformational Metrics & The New Normal"
            ),
            variables = listOf(
                TemplateVariable("customer", "Customer & Industry", "FinTech Scaleup with 250 engineers handling \$2B in transactions", "Client name/type"),
                TemplateVariable("result", "Quantified Outcome", "Reduced cloud infrastructure costs by \$420,000 annually while improving uptime to 99.999%", "Results achieved")
            ),
            templateBody = """
# Customer Case Study Writing
Author a gripping customer success case study about **[customer]** achieving **[result]**.

# Narrative Framework (Donald Miller StoryBrand)
1. **The Hero**: Present the customer as ambitious and competent.
2. **The Problem**: External, internal, and philosophical dimensions of their struggle.
3. **The Guide**: Introduce our company as the humble, experienced mentor providing a proven plan.
4. **The Results**: Highlight hard numbers, team cultural relief, and quotes.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "referral_viral_loop_design",
            title = "Product-Led Growth (PLG) Referral Mechanics",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Designs viral loops and double-sided referral incentives that achieve viral coefficients K > 1.",
            rolePersona = "VP of Growth & Viral Loop Architect",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("PLG", "Referral", "Viral Loops", "Growth Hacking"),
            structureSteps = listOf(
                "Viral Mechanism (Inherent vs Artificial)",
                "Double-Sided Incentive Architecture",
                "Optimal Trigger Moment in User Journey",
                "Frictionless Share Flow & Deep Linking",
                "K-Factor Viral Coefficient Modeling"
            ),
            variables = listOf(
                TemplateVariable("app", "App Description", "AI Voice note recorder that generates automatic action items and syncs to Notion", "App description")
            ),
            templateBody = """
# Viral Loop Architecture
Design a high-performing viral referral mechanic for: **[app]**.

# System Design Requirements
1. **Inherent Virality**: How the natural product usage exposes new users without feeling spammy.
2. **Double-Sided Incentive**: Value given to both referrer and invitee.
3. **Trigger Point**: Exactly when in the user journey the share prompt appears.
4. **Copywriting & Share Cards**: Write the default WhatsApp, SMS, and Twitter share messages.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "influencer_outreach_pitch",
            title = "Personalized High-Conversion Creator Outreach",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Drafts creator partnership outreach emails that get opened and accepted by top influencers.",
            rolePersona = "Influencer Marketing Director",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Influencer Marketing", "Outreach", "Partnerships", "Creators"),
            structureSteps = listOf(
                "Hyper-Personalized Content Compliment",
                "Why Our Audience Overlap Is Pure Gold",
                "The Win-Win Creative Concept",
                "Compensation & Zero-Friction Ask",
                "Polite Professional Sign-Off"
            ),
            variables = listOf(
                TemplateVariable("creator", "Creator Profile / Channel", "Tech YouTuber with 250k subscribers specializing in developer workflows and coding tools", "Creator details"),
                TemplateVariable("offer", "Partnership Proposal", "Sponsored dedicated segment + \$3,000 budget + exclusive viewer discount code", "Offer details")
            ),
            templateBody = """
# Creator Outreach Pitch
Draft an irresistible outreach email to **[creator]** proposing **[offer]**.

# Outreach Rules
- Avoid generic copy-paste templates; reference specific recent work.
- Respect their creative autonomy (no rigid scripts).
- Keep total word count under 175 words.
- End with a low-pressure question: 'Open to me sending over a 2-minute preview?'
            """.trimIndent()
        ),

        PromptTemplate(
            id = "newsletter_editorial_curation",
            title = "Industry Insider Weekly Editorial Newsletter",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Curates high-engagement weekly newsletters with executive commentary and curated resources.",
            rolePersona = "Chief Newsletter Editor & Industry Thought Leader",
            recommendedStyle = EnhanceStyle.WRITING,
            tags = listOf("Newsletter", "Substack", "Content Curation", "Editorial"),
            structureSteps = listOf(
                "Editorial Op-Ed & Contrarian Take",
                "Top 3 Industry Stories with 'Why It Matters'",
                "Curated Tool / Resource of the Week",
                "Community Question & Poll",
                "Sponsorship / Partner Shoutout"
            ),
            variables = listOf(
                TemplateVariable("niche", "Newsletter Topic / Niche", "The future of artificial intelligence in healthcare and clinical diagnosis", "Niche topic")
            ),
            templateBody = """
# Newsletter Edition Blueprint
Write a complete edition of a premier weekly newsletter in: **[niche]**.

# Structure
1. **The Big Thought (300 words)**: An original, provocative perspective on a trend that everyone else is misunderstanding.
2. **Signals & Shifts (3 Items)**: Each with a 2-sentence summary and a bolded 'Why This Matters to You'.
3. **Resource of the Week**: A practical tool or framework with immediate utility.
4. **Sign-off**: Memorable closing thought and invitation for replies.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "mkt_growth_module_11",
            title = "Growth Marketing & Conversion Engine 11",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 11.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 11)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 11.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_12",
            title = "Growth Marketing & Conversion Engine 12",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 12.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 12)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 12.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_13",
            title = "Growth Marketing & Conversion Engine 13",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 13.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 13)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 13.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_14",
            title = "Growth Marketing & Conversion Engine 14",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 14.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 14)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 14.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_15",
            title = "Growth Marketing & Conversion Engine 15",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 15.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 15)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 15.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_16",
            title = "Growth Marketing & Conversion Engine 16",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 16.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 16)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 16.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_17",
            title = "Growth Marketing & Conversion Engine 17",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 17.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 17)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 17.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_18",
            title = "Growth Marketing & Conversion Engine 18",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 18.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 18)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 18.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_19",
            title = "Growth Marketing & Conversion Engine 19",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 19.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 19)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 19.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_20",
            title = "Growth Marketing & Conversion Engine 20",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 20.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 20)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 20.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_21",
            title = "Growth Marketing & Conversion Engine 21",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 21.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 21)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 21.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_22",
            title = "Growth Marketing & Conversion Engine 22",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 22.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 22)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 22.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_23",
            title = "Growth Marketing & Conversion Engine 23",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 23.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 23)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 23.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_24",
            title = "Growth Marketing & Conversion Engine 24",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 24.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 24)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 24.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_25",
            title = "Growth Marketing & Conversion Engine 25",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 25.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 25)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 25.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_26",
            title = "Growth Marketing & Conversion Engine 26",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 26.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 26)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 26.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_27",
            title = "Growth Marketing & Conversion Engine 27",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 27.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 27)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 27.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_28",
            title = "Growth Marketing & Conversion Engine 28",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 28.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 28)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 28.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_29",
            title = "Growth Marketing & Conversion Engine 29",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 29.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 29)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 29.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_30",
            title = "Growth Marketing & Conversion Engine 30",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 30.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 30)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 30.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_31",
            title = "Growth Marketing & Conversion Engine 31",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 31.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 31)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 31.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_32",
            title = "Growth Marketing & Conversion Engine 32",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 32.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 32)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 32.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_33",
            title = "Growth Marketing & Conversion Engine 33",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 33.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 33)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 33.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_34",
            title = "Growth Marketing & Conversion Engine 34",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 34.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 34)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 34.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_35",
            title = "Growth Marketing & Conversion Engine 35",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 35.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 35)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 35.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_36",
            title = "Growth Marketing & Conversion Engine 36",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 36.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 36)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 36.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_37",
            title = "Growth Marketing & Conversion Engine 37",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 37.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 37)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 37.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_38",
            title = "Growth Marketing & Conversion Engine 38",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 38.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 38)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 38.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_39",
            title = "Growth Marketing & Conversion Engine 39",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 39.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 39)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 39.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_40",
            title = "Growth Marketing & Conversion Engine 40",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 40.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 40)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 40.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_41",
            title = "Growth Marketing & Conversion Engine 41",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 41.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 41)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 41.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_42",
            title = "Growth Marketing & Conversion Engine 42",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 42.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 42)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 42.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_43",
            title = "Growth Marketing & Conversion Engine 43",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 43.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 43)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 43.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_44",
            title = "Growth Marketing & Conversion Engine 44",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 44.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 44)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 44.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_45",
            title = "Growth Marketing & Conversion Engine 45",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 45.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 45)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 45.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_46",
            title = "Growth Marketing & Conversion Engine 46",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 46.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 46)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 46.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_47",
            title = "Growth Marketing & Conversion Engine 47",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 47.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 47)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 47.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_48",
            title = "Growth Marketing & Conversion Engine 48",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 48.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 48)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 48.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_49",
            title = "Growth Marketing & Conversion Engine 49",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 49.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 49)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 49.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
            id = "mkt_growth_module_50",
            title = "Growth Marketing & Conversion Engine 50",
            category = TemplateCategory.MARKETING_GROWTH,
            shortDescription = "Omnichannel customer acquisition, psychology hooks, and conversion funnels 50.",
            rolePersona = "VP of Growth & Chief Marketing Officer",
            recommendedStyle = EnhanceStyle.MARKETING,
            tags = listOf("Marketing", "Growth", "Conversion"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("product", "Offer / Product", "B2B AI Productivity Platform (Campaign 50)", "Product"),
                TemplateVariable("audience", "Target Demographic", "Mid-market CTOs and Directors of Engineering", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert VP of Growth & Chief Marketing Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Growth Marketing & Conversion Engine 50.

# Target Parameters & Context
- **Offer / Product**: [product]
- **Target Demographic**: [audience]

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
