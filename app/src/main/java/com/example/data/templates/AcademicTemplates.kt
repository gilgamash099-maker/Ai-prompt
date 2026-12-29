package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object AcademicTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "literature_review_matrix",
            title = "Systematic Literature Review & Synthesis Matrix",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Synthesizes disparate academic papers into thematic taxonomy matrices with epistemological critique.",
            rolePersona = "Distinguished University Professor & Journal Editor-in-Chief",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Literature Review", "Synthesis", "Academia", "Research"),
            structureSteps = listOf(
                "Research Question & Boundary Scope",
                "Epistemological Taxonomy & Thematic Clusters",
                "Comparative Synthesis Matrix",
                "Critical Methodological Evaluation",
                "Open Gaps & Future Agendas"
            ),
            variables = listOf(
                TemplateVariable("topic", "Research Topic / Field", "Impact of Large Language Models on Cognitive Load in Novice Programmers", "Topic"),
                TemplateVariable("debates", "Central Academic Tension", "Cognitive offloading benefits vs shallow conceptual understanding retention", "Core debate")
            ),
            templateBody = """
# Assignment
Conduct a rigorous systematic literature review synthesis on: **[topic]**.

# Central Tension & Debate: [debates]

# Analysis Directives
1. **Thematic Taxonomy**: Categorize existing literature into three distinct conceptual paradigms.
2. **Comparative Matrix**: For each paradigm, summarize: Theoretical Foundation, Seminal Authors, Primary Methodology, Key Findings, and Known Limitations.
3. **Epistemological Blind Spots**: Pinpoint unresolved paradoxes, selection biases, and under-theorized gaps in the literature.
4. **Actionable Hypothesis**: Propose two novel, empirically testable research questions.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "experimental_methodology_validity",
            title = "Experimental Methodology & Statistical Power Analysis",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Formulates robust empirical methodology protocols addressing confounding variables and statistical power.",
            rolePersona = "Senior Quantitative Methodologist & Biostatistician",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Methodology", "Statistics", "Power Analysis", "Validity"),
            structureSteps = listOf(
                "Hypothesis & Operationalized Variables",
                "Experimental Design (Between/Within/Factorial)",
                "Sample Size & Power Calculation (G*Power)",
                "Confounder Mitigation & Randomization",
                "Statistical Analysis Plan (ANOVA, Mixed Effects)"
            ),
            variables = listOf(
                TemplateVariable("hypothesis", "Primary Research Hypothesis", "Students utilizing real-time generative AI scaffolding exhibit higher code completion speed but 25% lower debugging retention", "Hypothesis"),
                TemplateVariable("paradigm", "Target Research Domain", "Human-Computer Interaction (HCI) / Cognitive Science", "Domain")
            ),
            templateBody = """
# Methodology Protocol Task
Design an airtight quantitative experimental methodology to empirically test: **[hypothesis]** in **[paradigm]**.

# Methodological Specifications
1. **Operationalization**: Define Independent, Dependent, and Controlled variables with exact metrics.
2. **Design & Group Allocation**: Detail randomized control trial (RCT) protocol, blinding procedures, and counterbalancing.
3. **Statistical Power**: Specify alpha, beta, expected effect size (Cohen's d or f), and required sample size.
4. **Threats to Internal & External Validity**: Explicitly address demand characteristics, history effects, attrition bias, and ecological validity.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "peer_review_rebuttal_strategy",
            title = "Peer-Review Critique & Reviewer 2 Rebuttal",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Constructs diplomatic, evidence-backed point-by-point response letters to aggressive peer review feedback.",
            rolePersona = "Tenured Research Scientist & Editorial Board Member",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Peer Review", "Rebuttal", "Journal", "Publishing"),
            structureSteps = listOf(
                "Deconstruction of Reviewer Objections",
                "Conciliatory Affirmation & Framing",
                "Empirical Counter-Evidence & Citations",
                "Manuscript Revision Text Diff",
                "Concluding Polite Deference"
            ),
            variables = listOf(
                TemplateVariable("critique", "Reviewer 2 Harsh Critique", "The sample size (N=42) is fatally underpowered and the cross-sectional design cannot claim causality", "Paste critique"),
                TemplateVariable("counter_evidence", "Author's Defense & Revisions", "Conducted post-hoc sensitivity analysis, added 3 new citations, and softened causal language to correlational throughout", "Author response")
            ),
            templateBody = """
# Academic Rebuttal Task
Draft an authoritative, diplomatic, and scholarly response to Reviewer 2's harsh rejection critique.

# Reviewer 2 Comment:
"[critique]"

# Author's Real Position & Modifications:
[counter_evidence]

# Letter Guidelines
1. Begin with sincere gratitude for the reviewer's rigorous scrutiny.
2. Deconstruct the critique without sounding defensive or condescending.
3. Provide an excerpt of the exact revisions made in the revised manuscript.
4. Maintain academic poise and collaborative respect.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "thesis_abstract_concise",
            title = "High-Impact Thesis & Journal Abstract Condenser",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Condenses complex dissertations into punchy, highly citable 250-word journal abstracts.",
            rolePersona = "Scholarly Publishing Communications Director",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Abstract", "Thesis", "Journal", "Academic Writing"),
            structureSteps = listOf(
                "Background & Motivation (1-2 sentences)",
                "Specific Problem & Research Question (1 sentence)",
                "Methodology & Experimental Approach (2 sentences)",
                "Key Quantitative Findings (2 sentences)",
                "Broader Impact & Theoretical Contribution (1 sentence)"
            ),
            variables = listOf(
                TemplateVariable("paper_content", "Paper Findings & Focus", "Investigated privacy leakage in federated learning models using differential privacy epsilon=0.5; found 18% communication overhead decrease with zero privacy budget degradation across 10,000 edge devices", "Summary of research")
            ),
            templateBody = """
# Objective
Synthesize the following research findings into an impeccably written, high-impact 200-250 word academic abstract:
**[paper_content]**

# Structural Formula
- **Sentence 1**: Context and high-level urgency.
- **Sentence 2**: The crucial unresolved puzzle.
- **Sentence 3**: What we did (method, sample, tools).
- **Sentence 4-5**: Key empirical results with numbers.
- **Sentence 6**: Why this fundamentally shifts the field.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "grant_proposal_nsf_nih",
            title = "Federal Grant Proposal (NSF/NIH Broader Impacts)",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Drafts compelling federal grant aims, intellectual merit statements, and broader impact narratives.",
            rolePersona = "Principal Investigator & Grant Panel Reviewer",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Grant Proposal", "NSF", "NIH", "Funding", "Research"),
            structureSteps = listOf(
                "Specific Aims & Overarching Vision",
                "Significance & Critical Unmet Need",
                "Innovation & Paradigm Shift",
                "Research Strategy & Milestone Timeline",
                "Broader Impacts & Diversity Engagement"
            ),
            variables = listOf(
                TemplateVariable("project", "Research Project Title", "Adaptive Neuromorphic Vision Sensors for Autonomous Deep-Space Navigation", "Project Title"),
                TemplateVariable("aim1", "Specific Aim 1", "Develop low-power spike-based optical flow algorithms operating at < 50mW", "Aim 1"),
                TemplateVariable("aim2", "Specific Aim 2", "Validate radiation-tolerant sensor hardware in simulated solar flare chambers", "Aim 2")
            ),
            templateBody = """
# Grant Proposal Directive
Draft the Specific Aims page and Intellectual Merit narrative for a major grant proposal: **[project]**.

# Aim Structure
- **Aim 1**: [aim1]
- **Aim 2**: [aim2]

# Required Sections
1. **The Hook & Crisis**: State why this problem must be funded right now.
2. **Specific Aims Matrix**: For each aim, detail Hypothesis, Approach, and Expected Outcomes.
3. **Potential Pitfalls & Alternative Strategies**: Show rigorous risk mitigation.
4. **Broader Impacts**: Societal benefits, STEM education pipeline, and open-source dissemination.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "qualitative_thematic_analysis",
            title = "Qualitative Interview Thematic Coding Scheme",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Constructs Braun & Clarke inductive/deductive coding trees and codebooks from interview transcripts.",
            rolePersona = "Senior Qualitative Social Scientist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Qualitative", "Thematic Analysis", "Coding", "Social Science"),
            structureSteps = listOf(
                "Epistemological Stance (Constructivist / Realist)",
                "Phase 1: Initial Open Coding",
                "Phase 2: Axial & Sub-Theme Grouping",
                "Phase 3: Overarching Thematic Narrative",
                "Inter-Coder Reliability & Audit Trail"
            ),
            variables = listOf(
                TemplateVariable("transcripts", "Transcript Excerpt / Topic", "Interviews with 20 ICU nurses describing moral injury and electronic health record documentation fatigue during crisis surges", "Data description")
            ),
            templateBody = """
# Qualitative Analysis Task
Develop a rigorous, publication-grade thematic codebook following Braun & Clarke (2006) for:
**[transcripts]**

# Codebook Requirements
1. **Code Hierarchy**: Define at least 4 major themes with sub-codes.
2. **Code Definitions**: For each code, provide operational definition, inclusion criteria, and exclusion boundaries.
3. **Exemplary Quotations**: Provide simulated or illustrative quotes demonstrating code usage.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "scientific_counter_argument",
            title = "Socratic Dialectic & Devil's Advocate Stress-Test",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Subject hypotheses to brutal adversarial peer critique to uncover hidden premises.",
            rolePersona = "Epistemologist & Adversarial Scientific Inquirer",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Critical Thinking", "Dialectic", "Epistemology", "Stress Test"),
            structureSteps = listOf(
                "Core Thesis & Implicit Axioms",
                "Reductio Ad Absurdum Analysis",
                "Empirical Counter-Examples",
                "Confounding Alternative Explanations",
                "Hardened Defensive Counter-Theses"
            ),
            variables = listOf(
                TemplateVariable("theory", "Scientific Theory / Claim", "Human consciousness is strictly an emergent epiphenomenon of computational complexity in neural networks", "Theory to challenge")
            ),
            templateBody = """
# Dialectical Challenge
Act as an uncompromising scientific devil's advocate. Thoroughly stress-test the following claim:
**[theory]**

# Systematic Critique Directives
1. **Unpack Hidden Assumptions**: Expose unstated philosophical and empirical assumptions.
2. **Construct Formidable Counter-Arguments**: Leverage strongest empirical and logical objections.
3. **Explore Edge Scenarios**: Where does this theory make absurd or self-contradictory predictions?
4. **Synthesis**: How must the proponent refine the theory to survive these objections?
            """.trimIndent()
        ),

        PromptTemplate(
            id = "latex_academic_formatting",
            title = "LaTeX Math Notation & Research Formula Explainer",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Translates complex mathematical formulations into elegant LaTeX equations with intuitive derivations.",
            rolePersona = "Applied Mathematician & Theoretical Physicist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("LaTeX", "Math", "Derivations", "Formulas"),
            structureSteps = listOf(
                "Mathematical Intuition & Geometric Meaning",
                "Rigorous Symbolic Definition in LaTeX",
                "Step-by-Step Derivation Steps",
                "Physical Interpretation of Variables",
                "Boundary Limit Behavior"
            ),
            variables = listOf(
                TemplateVariable("concept", "Mathematical Concept / Equation", "Variational Lower Bound (ELBO) in Variational Autoencoders (VAEs)", "Math concept")
            ),
            templateBody = """
# Mathematical Formulation
Explain, derive, and typeset the mathematical formulation for: **[concept]**.

# Deliverables
1. **Intuitive Mental Model**: Explain what each term represents conceptually before introducing symbols.
2. **Clean LaTeX Math Code**: Provide copy-pasteable LaTeX `align*` equations with proper formatting.
3. **Step-by-Step Derivation**: Show every algebraic manipulation from first principles.
4. **Extreme Limits**: Explain what happens as key parameters approach 0 or infinity.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "meta_analysis_effect_size",
            title = "Meta-Analysis Protocol & Funnel Plot Bias Checker",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Drafts systematic meta-analytic protocols following PRISMA guidelines with heterogeneity tests.",
            rolePersona = "Senior Epidemiologist & Cochrane Reviewer",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Meta-Analysis", "PRISMA", "Effect Size", "Epidemiology"),
            structureSteps = listOf(
                "Eligibility Criteria (PICOS Framework)",
                "Search Strategy & Database Strings",
                "Data Extraction & Effect Size Metric (Hedges' g, OR)",
                "Heterogeneity Assessment (I-squared, Cochran's Q)",
                "Publication Bias Analysis (Egger's Test, Funnel Plot)"
            ),
            variables = listOf(
                TemplateVariable("intervention", "Intervention vs Control", "Cognitive Behavioral Therapy (CBT) vs Pharmacotherapy for adolescent generalized anxiety", "Intervention details")
            ),
            templateBody = """
# Meta-Analysis Protocol
Draft a complete PRISMA-P compliant systematic review and meta-analysis protocol for:
**[intervention]**

# Protocol Specifications
1. **PICOS Criteria**: Define Population, Intervention, Comparator, Outcome, and Study designs.
2. **Effect Size Calculations**: Justify selection of fixed vs random-effects model (DerSimonian-Laird).
3. **Heterogeneity & Subgroup Hypotheses**: Pre-register planned subgroup analyses to explain anticipated variance.
4. **Risk of Bias Assessment**: Detail tool usage (e.g. RoB 2 or ROBINS-I).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "interdisciplinary_synthesis",
            title = "Cross-Domain Interdisciplinary Research Bridge",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Bridges disconnected academic domains to spawn novel cross-disciplinary breakthroughs.",
            rolePersona = "Interdisciplinary Polymath & Complex Systems Scientist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("Interdisciplinary", "Synthesis", "Innovation", "Complex Systems"),
            structureSteps = listOf(
                "Domain A Core Axioms & Mechanisms",
                "Domain B Core Axioms & Mechanisms",
                "Isomorphic Structural Parallels",
                "Cross-Pollinated Hybrid Hypotheses",
                "Joint Empirical Validation Roadmap"
            ),
            variables = listOf(
                TemplateVariable("domainA", "First Academic Domain", "Mycelial fungal communication networks in forest ecologies", "Domain A"),
                TemplateVariable("domainB", "Second Academic Domain", "Decentralized mesh routing protocols in distributed wireless networks", "Domain B")
            ),
            templateBody = """
# Interdisciplinary Synthesis Challenge
Build a groundbreaking theoretical bridge connecting **[domainA]** with **[domainB]**.

# Synthesis Plan
1. **Structural Isomorphism**: Identify the deep mathematical or behavioral symmetries shared by both fields.
2. **The Translational Lexicon**: Translate concepts from Domain A into the native vocabulary of Domain B.
3. **Novel Hybrid Hypothesis**: Formulate a hypothesis that neither domain could have conceived in isolation.
4. **Collaborative Research Framework**: Outline an experimental test combining empirical tools from both traditions.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "confounding_variables_threats",
            title = "Confounding Variable Identification & Control",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Statistical control, instrumental variables, and propensity scores.",
            rolePersona = "Senior Epidemiologist & Statistician",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Statistics", "Causality", "Methodology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("study", "Research Study", "Longitudinal study on remote work and cardiovascular biomarkers", "Study"),
                TemplateVariable("confounder", "Suspected Confounders", "Socioeconomic status, pre-existing anxiety, and sedentary leisure", "Confounders")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Senior Epidemiologist & Statistician. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Confounding Variable Identification & Control.

# Target Parameters & Context
- **Research Study**: [study]
- **Suspected Confounders**: [confounder]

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
            id = "meta_analysis_heterogeneity",
            title = "Meta-Analysis Synthesis & Heterogeneity Assessment",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Cochrane risk-of-bias, forest plots, I-squared, and publication bias.",
            rolePersona = "Meta-Analysis Methodology Specialist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("MetaAnalysis", "SystematicReview", "Evidence"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("domain", "Clinical / Empirical Field", "Efficacy of GLP-1 agonists on cognitive decline in Alzheimer's", "Field"),
                TemplateVariable("metric", "Primary Outcome Metric", "Standardized Mean Difference (SMD) on MMSE scores", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Meta-Analysis Methodology Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Meta-Analysis Synthesis & Heterogeneity Assessment.

# Target Parameters & Context
- **Clinical / Empirical Field**: [domain]
- **Primary Outcome Metric**: [metric]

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
            id = "qualitative_thematic_coding",
            title = "Grounded Theory Qualitative Thematic Coding",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Open, axial, and selective coding matrix for semi-structured interviews.",
            rolePersona = "Qualitative Research Methodologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Qualitative", "GroundedTheory", "Coding"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("corpus", "Interview Transcripts", "40 transcripts from ICU nurses during surge staffing crises", "Transcripts"),
                TemplateVariable("lens", "Theoretical Lens", "Burnout syndrome and moral injury frameworks", "Framework")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Qualitative Research Methodologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Grounded Theory Qualitative Thematic Coding.

# Target Parameters & Context
- **Interview Transcripts**: [corpus]
- **Theoretical Lens**: [lens]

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
            id = "scholarly_tone_elevator",
            title = "Scholarly Tone Elevation & Academic Precision",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Transform informal draft prose into peer-reviewed publication rigor.",
            rolePersona = "Academic Journal Editor-in-Chief",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("AcademicWriting", "Style", "PeerReview"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("text", "Draft Text to Polish", "Our results show that users really liked the fast button responses", "Text"),
                TemplateVariable("field", "Target Discipline", "ACM Transactions on Computer-Human Interaction (TOCHI)", "Discipline")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Academic Journal Editor-in-Chief. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Scholarly Tone Elevation & Academic Precision.

# Target Parameters & Context
- **Draft Text to Polish**: [text]
- **Target Discipline**: [field]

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
            id = "statistical_power_sample",
            title = "Statistical Power & Sample Size Determination",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "G*Power calculations, effect sizes (Cohen's d), and alpha error rates.",
            rolePersona = "Biostatistician & Research Consultant",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Statistics", "PowerAnalysis", "SampleSize"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("test", "Statistical Test", "Two-way mixed design ANOVA (between-group and repeated-measures)", "Test"),
                TemplateVariable("parameters", "Target Effect Size & Alpha", "Medium effect size (f = 0.25), alpha = 0.05, power = 0.90", "Parameters")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Biostatistician & Research Consultant. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Statistical Power & Sample Size Determination.

# Target Parameters & Context
- **Statistical Test**: [test]
- **Target Effect Size & Alpha**: [parameters]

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
            id = "irb_human_subjects_ethics",
            title = "IRB Human Subjects Ethics & Consent Protocol",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Informed consent, vulnerable populations, privacy, and data security.",
            rolePersona = "Institutional Review Board (IRB) Chair",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Ethics", "IRB", "HumanSubjects"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("protocol", "Research Protocol", "Eye-tracking and emotion-recognition AI study on adolescent students", "Protocol"),
                TemplateVariable("risks", "Identified Risks", "Breach of biometric privacy and psychological fatigue", "Risks")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Institutional Review Board (IRB) Chair. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of IRB Human Subjects Ethics & Consent Protocol.

# Target Parameters & Context
- **Research Protocol**: [protocol]
- **Identified Risks**: [risks]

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
            id = "bibliometric_citation_network",
            title = "Bibliometric Citation Network & Historiography",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Co-citation clusters, VosViewer mapping, and foundational literature.",
            rolePersona = "Information Scientist & Bibliometrician",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Bibliometrics", "CitationAnalysis", "Literature"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("topic", "Research Domain", "Generative adversarial networks in synthetic medical imaging", "Topic"),
                TemplateVariable("timeframe", "Literature Window", "2014 to 2025 across Web of Science and Scopus", "Timeframe")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Information Scientist & Bibliometrician. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Bibliometric Citation Network & Historiography.

# Target Parameters & Context
- **Research Domain**: [topic]
- **Literature Window**: [timeframe]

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
            id = "conference_keynote_abstract",
            title = "International Academic Conference Abstract",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Impactful abstract with problem hook, novel contribution, and metrics.",
            rolePersona = "Program Committee Chair",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Conference", "Abstract", "Publishing"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("venue", "Target Conference", "IEEE International Conference on Robotics and Automation (ICRA)", "Conference"),
                TemplateVariable("novelty", "Core Contribution", "Sub-millisecond tactile sensor fusion for soft gripper manipulation", "Contribution")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Program Committee Chair. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of International Academic Conference Abstract.

# Target Parameters & Context
- **Target Conference**: [venue]
- **Core Contribution**: [novelty]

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
            id = "dissertation_defense_viva",
            title = "Dissertation Defense Viva Anticipated Q&A",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Hostile committee questions, theoretical defenses, and boundary limits.",
            rolePersona = "Graduate Dissertation Examiner",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Dissertation", "Viva", "PhDDefense"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("thesis", "Thesis Title", "Decentralized Federated Learning under Byzantine Adversaries", "Title"),
                TemplateVariable("flaw", "Potential Vulnerability", "Assumption of synchronous network communication bounds", "Flaw")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Graduate Dissertation Examiner. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Dissertation Defense Viva Anticipated Q&A.

# Target Parameters & Context
- **Thesis Title**: [thesis]
- **Potential Vulnerability**: [flaw]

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
            id = "theoretical_framework_synthesis",
            title = "Interdisciplinary Theoretical Framework Synthesis",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Harmonize disparate paradigms into a cohesive conceptual framework.",
            rolePersona = "Social Science Epistemologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Theory", "Framework", "Epistemology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("fields", "Intersecting Disciplines", "Behavioral Economics and Cognitive Neuroscience", "Disciplines"),
                TemplateVariable("phenomenon", "Target Phenomenon", "Irrational risk-seeking in crypto derivatives markets", "Phenomenon")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Social Science Epistemologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Interdisciplinary Theoretical Framework Synthesis.

# Target Parameters & Context
- **Intersecting Disciplines**: [fields]
- **Target Phenomenon**: [phenomenon]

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
            id = "reproducibility_replication_audit",
            title = "Reproducibility & Open Science Replication Audit",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Dockerization, deterministic seeds, code repositories, and open data.",
            rolePersona = "Open Science & Reproducibility Officer",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("OpenScience", "Reproducibility", "Auditing"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("manuscript", "Computational Study", "Deep reinforcement learning for autonomous drone racing", "Study"),
                TemplateVariable("artifacts", "Supplied Artifacts", "GitHub repo with PyTorch code, synthetic dataset, and bash scripts", "Artifacts")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Open Science & Reproducibility Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Reproducibility & Open Science Replication Audit.

# Target Parameters & Context
- **Computational Study**: [manuscript]
- **Supplied Artifacts**: [artifacts]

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
            id = "psychometric_scale_validation",
            title = "Psychometric Scale Validation & Factor Analysis",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Cronbach's alpha, exploratory (EFA) and confirmatory (CFA) analysis.",
            rolePersona = "Psychometrician & Survey Methodologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Psychometrics", "Surveys", "FactorAnalysis"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("construct", "Psychological Construct", "Algorithm aversion in autonomous vehicle passengers", "Construct"),
                TemplateVariable("items", "Item Inventory", "24 Likert-scale questionnaire statements", "Items")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Psychometrician & Survey Methodologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Psychometric Scale Validation & Factor Analysis.

# Target Parameters & Context
- **Psychological Construct**: [construct]
- **Item Inventory**: [items]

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
            id = "archival_primary_source_critique",
            title = "Archival Primary Source Historical Critique",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Provenance, hermeneutics, diplomatic analysis, and ideological bias.",
            rolePersona = "Archival Historian & Manuscript Curator",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("History", "Archives", "Hermeneutics"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("source", "Primary Document", "Handwritten diaries of a telegraph operator during the 1877 railroad strike", "Source"),
                TemplateVariable("questions", "Historiographical Lens", "Labor consciousness vs corporate paternalism", "Lens")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Archival Historian & Manuscript Curator. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Archival Primary Source Historical Critique.

# Target Parameters & Context
- **Primary Document**: [source]
- **Historiographical Lens**: [questions]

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
            id = "tenure_impact_statement",
            title = "Academic Tenure Research Impact Narrative",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "H-index narrative, grant capture, doctoral supervision, and vision.",
            rolePersona = "Faculty Tenure & Promotion Committee Member",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Tenure", "Academia", "Career"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("department", "Academic Department", "Associate Professor in Biomedical Engineering seeking tenure", "Department"),
                TemplateVariable("metrics", "Research Metrics", "$4.2M federal grants, 18 high-impact publications, 6 PhD grads", "Metrics")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Faculty Tenure & Promotion Committee Member. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Academic Tenure Research Impact Narrative.

# Target Parameters & Context
- **Academic Department**: [department]
- **Research Metrics**: [metrics]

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
            id = "grant_specific_aims_nih",
            title = "NIH R01 Specific Aims Page Crafting",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Rigorous significance, innovation, preliminary data, and two aims.",
            rolePersona = "NIH Study Section Reviewer",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("NIH", "GrantProposal", "R01"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("disease", "Target Disease", "Targeting drug-resistant glioblastoma stem cells via nanoparticle immunotherapy", "Disease"),
                TemplateVariable("aims", "Two Proposed Aims", "Aim 1: In vitro payload validation; Aim 2: Murine orthotopic model survival", "Aims")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert NIH Study Section Reviewer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of NIH R01 Specific Aims Page Crafting.

# Target Parameters & Context
- **Target Disease**: [disease]
- **Two Proposed Aims**: [aims]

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
            id = "epistemological_paradigm_contrast",
            title = "Epistemological Paradigm Contrast & Justification",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Positivism vs interpretivism vs critical realism in study rationale.",
            rolePersona = "Philosophy of Science Professor",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Epistemology", "Philosophy", "Methodology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("topic", "Investigation", "Workplace surveillance algorithms and employee psychological safety", "Topic"),
                TemplateVariable("paradigm", "Chosen Paradigm", "Critical Realism with retroductive inference", "Paradigm")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Philosophy of Science Professor. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Epistemological Paradigm Contrast & Justification.

# Target Parameters & Context
- **Investigation**: [topic]
- **Chosen Paradigm**: [paradigm]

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
            id = "systematic_scoping_review_protocol",
            title = "PRISMA-ScR Scoping Review Protocol",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Search strings, inclusion/exclusion criteria, and charting synthesis.",
            rolePersona = "Medical Research Librarian",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("PRISMA", "ScopingReview", "Protocol"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("scope", "Research Question", "Digital therapeutic interventions for treatment-resistant major depression", "Scope"),
                TemplateVariable("databases", "Databases to Query", "PubMed, PsycINFO, Embase, and Cochrane Central", "Databases")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Medical Research Librarian. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of PRISMA-ScR Scoping Review Protocol.

# Target Parameters & Context
- **Research Question**: [scope]
- **Databases to Query**: [databases]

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
            id = "statistical_hypothesis_formulation",
            title = "Formal Statistical Hypothesis Matrix",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Null (H0) and directional alternative (H1) hypotheses formulation.",
            rolePersona = "Applied Research Methodologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Hypothesis", "Statistics", "Inference"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("intervention", "Experimental Intervention", "Gamified micro-learning vs traditional textbook reading", "Intervention"),
                TemplateVariable("outcome", "Dependent Variables", "Factual retention at 7 days and cognitive transfer task scores", "Outcomes")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Applied Research Methodologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Formal Statistical Hypothesis Matrix.

# Target Parameters & Context
- **Experimental Intervention**: [intervention]
- **Dependent Variables**: [outcome]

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
            id = "discussion_limitations_section",
            title = "Scholarly Discussion & Epistemic Limitations",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Contextualize findings within field without defensive over-hedging.",
            rolePersona = "Associate Journal Editor",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Discussion", "Writing", "Limitations"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("finding", "Primary Empirical Finding", "LLM tutoring improved test scores by 0.6 SD but reduced student question-asking", "Finding"),
                TemplateVariable("limitation", "Key Limitations", "Single semester duration, homogeneous university cohort", "Limitations")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Associate Journal Editor. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Scholarly Discussion & Epistemic Limitations.

# Target Parameters & Context
- **Primary Empirical Finding**: [finding]
- **Key Limitations**: [limitation]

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
            id = "interdisciplinary_glossary",
            title = "Interdisciplinary Cross-Domain Lexicon",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Bridge terminology disconnects between computer science and medicine.",
            rolePersona = "Interdisciplinary Research Catalyst",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Interdisciplinary", "Lexicon", "Communication"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("domains", "Disciplines to Bridge", "Machine Learning Engineers and Board-Certified Pathologists", "Domains"),
                TemplateVariable("ambiguity", "Conflicting Terms", "Model, sensitivity, feature, recall, and confidence", "Terms")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Interdisciplinary Research Catalyst. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Interdisciplinary Cross-Domain Lexicon.

# Target Parameters & Context
- **Disciplines to Bridge**: [domains]
- **Conflicting Terms**: [ambiguity]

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
            id = "patent_prior_art_academic",
            title = "Academic Patent Prior Art & Novelty Matrix",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Distinguish research discovery from patentable claims and prior art.",
            rolePersona = "Patent Attorney & Technology Transfer Specialist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Patents", "IP", "Innovation"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("invention", "Technological Discovery", "Enzyme catalyst engineered via alphafold for PET plastic depolymerization", "Discovery"),
                TemplateVariable("patents", "Known Prior Art", "US Patent 9,845,123 on bacterial cutinases", "Prior Art")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Patent Attorney & Technology Transfer Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Academic Patent Prior Art & Novelty Matrix.

# Target Parameters & Context
- **Technological Discovery**: [invention]
- **Known Prior Art**: [patents]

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
            id = "book_proposal_university_press",
            title = "Academic Monograph University Press Proposal",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Chapter outline, market competition, target audience, and prospectus.",
            rolePersona = "Acquisitions Editor, Oxford / Harvard University Press",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Monograph", "Publishing", "Scholarship"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("book_title", "Monograph Working Title", "The Algorithmic Sovereign: Automated Governance in Global Finance", "Title"),
                TemplateVariable("audience", "Core Readers", "Scholars in political economy, science & technology studies (STS)", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Acquisitions Editor, Oxford / Harvard University Press. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Academic Monograph University Press Proposal.

# Target Parameters & Context
- **Monograph Working Title**: [book_title]
- **Core Readers**: [audience]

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
            id = "dei_research_statement",
            title = "Diversity, Equity & Inclusion Research Statement",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Actionable inclusive pedagogy, research equity, and outreach initiatives.",
            rolePersona = "Faculty Search Committee Dean",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("DEI", "HigherEd", "Statement"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("field", "Academic Discipline", "Department of Physics and Astronomy", "Field"),
                TemplateVariable("initiatives", "Concrete Actions", "Underrepresented minority undergraduate mentoring and open-source lab equipment", "Actions")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Faculty Search Committee Dean. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Diversity, Equity & Inclusion Research Statement.

# Target Parameters & Context
- **Academic Discipline**: [field]
- **Concrete Actions**: [initiatives]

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
            id = "teaching_philosophy_statement",
            title = "Scholar-Educator Teaching Philosophy Statement",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Evidence-based active learning pedagogy and assessment alignment.",
            rolePersona = "Director of Center for Teaching & Learning",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Pedagogy", "Teaching", "HigherEd"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("courses", "Instructional Courses", "Introductory Statistics and Advanced Econometrics", "Courses"),
                TemplateVariable("pedagogy", "Pedagogical Method", "Flipped classroom with real-world public policy datasets", "Method")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Director of Center for Teaching & Learning. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Scholar-Educator Teaching Philosophy Statement.

# Target Parameters & Context
- **Instructional Courses**: [courses]
- **Pedagogical Method**: [pedagogy]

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
            id = "curriculum_vitae_academic_narrative",
            title = "Academic CV Narrative & Executive Summary",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Distill academic career accomplishments for endowed chair or award.",
            rolePersona = "Distinguished University Professor",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("CurriculumVitae", "Career", "Academia"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("scholar", "Scholar Profile", "Professor of Materials Science with 120 publications and 3 spinout startups", "Profile"),
                TemplateVariable("award", "Target Honor", "Nomination for National Academy of Engineering Fellowship", "Honor")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Distinguished University Professor. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Academic CV Narrative & Executive Summary.

# Target Parameters & Context
- **Scholar Profile**: [scholar]
- **Target Honor**: [award]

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
            id = "response_to_reviewer_two",
            title = "Diplomatic & Firm Response to Hostile Reviewer",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Respectful, evidence-backed rebuttals neutralizing contradictory demands.",
            rolePersona = "Senior Academic Writing Mentor",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("PeerReview", "Rebuttal", "Publishing"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("complaint", "Reviewer 2 Critique", "The entire paper lacks novelty and requires testing on 50 more datasets", "Critique"),
                TemplateVariable("defense", "Empirical Evidence", "Our ablation study already isolates unique 14% performance jump", "Defense")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Senior Academic Writing Mentor. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Diplomatic & Firm Response to Hostile Reviewer.

# Target Parameters & Context
- **Reviewer 2 Critique**: [complaint]
- **Empirical Evidence**: [defense]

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
            id = "mixed_methods_convergent_design",
            title = "Convergent Mixed-Methods Research Design",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Simultaneous collection, integration, and joint display of quant/qual data.",
            rolePersona = "Mixed Methods Research Methodologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("MixedMethods", "Integration", "Research"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("question", "Core Question", "Adoption barriers of surgical robotics in rural community hospitals", "Question"),
                TemplateVariable("data_streams", "Data Sources", "Survey of 200 surgeons (quant) + 15 in-depth ethnographic observations (qual)", "Data")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Mixed Methods Research Methodologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Convergent Mixed-Methods Research Design.

# Target Parameters & Context
- **Core Question**: [question]
- **Data Sources**: [data_streams]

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
            id = "scientific_press_release",
            title = "Peer-Reviewed Study Scientific Press Release",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Accurate translation of complex discovery without journalistic sensationalism.",
            rolePersona = "University Science Communications Director",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("ScienceComm", "PressRelease", "Media"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("journal", "Publication Journal", "Nature Biotechnology publication on CRISPR-Cas12 epigenetic editing", "Journal"),
                TemplateVariable("impact", "Real-World Significance", "Reversible gene silencing without double-stranded DNA breaks", "Impact")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert University Science Communications Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Peer-Reviewed Study Scientific Press Release.

# Target Parameters & Context
- **Publication Journal**: [journal]
- **Real-World Significance**: [impact]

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
            id = "postdoctoral_fellowship_proposal",
            title = "NSF Postdoctoral Research Fellowship (PRFB) Narrative",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Independent project aims, sponsor mentorship, and career trajectory.",
            rolePersona = "NSF Fellowship Review Panelist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Postdoc", "NSF", "Fellowship"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("project", "Postdoctoral Project", "Evolutionary genomics of heat tolerance in coral holobionts", "Project"),
                TemplateVariable("sponsor", "Host Laboratory", "Scripps Institution of Oceanography marine genomics lab", "Host")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert NSF Fellowship Review Panelist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of NSF Postdoctoral Research Fellowship (PRFB) Narrative.

# Target Parameters & Context
- **Postdoctoral Project**: [project]
- **Host Laboratory**: [sponsor]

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
            id = "research_data_management_plan",
            title = "NSF/NIH Research Data Management & Sharing Plan",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "FAIR data principles, repository curation, metadata, and embargoes.",
            rolePersona = "Research Data Curation Specialist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("DataManagement", "FAIR", "Compliance"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Generated Datasets", "Whole-genome sequencing files (FASTQ/BAM) totaling 12 terabytes", "Datasets"),
                TemplateVariable("repository", "Target Open Repository", "NCBI Sequence Read Archive (SRA) and Figshare with DOI", "Repository")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Research Data Curation Specialist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of NSF/NIH Research Data Management & Sharing Plan.

# Target Parameters & Context
- **Generated Datasets**: [dataset]
- **Target Open Repository**: [repository]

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
            id = "academic_conference_poster_layout",
            title = "Academic Conference Poster Content & Visual Flow",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Clear hierarchy, 30-second elevator summary, and scannable visual anchors.",
            rolePersona = "Conference Poster Session Organizer",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Poster", "VisualAbstract", "Conference"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("title", "Poster Presentation Title", "Graph Neural Networks for High-Throughput Drug Repurposing", "Title"),
                TemplateVariable("takeaway", "One Key Takeaway", "Identified 3 FDA-approved molecules that bind to viral protease in silico", "Takeaway")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Conference Poster Session Organizer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Academic Conference Poster Content & Visual Flow.

# Target Parameters & Context
- **Poster Presentation Title**: [title]
- **One Key Takeaway**: [takeaway]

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
            id = "sabbatical_research_proposal",
            title = "Faculty Sabbatical Research Fellowship Proposal",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "High-level intellectual rejuvenation, collaboration, and monograph output.",
            rolePersona = "University Provost Academic Affairs",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Sabbatical", "Faculty", "Research"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("objective", "Sabbatical Objective", "6 months at Max Planck Institute completing archival research on quantum mechanics", "Objective"),
                TemplateVariable("deliverables", "Target Output", "Two lead-author papers and contract for MIT Press book", "Deliverables")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert University Provost Academic Affairs. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Faculty Sabbatical Research Fellowship Proposal.

# Target Parameters & Context
- **Sabbatical Objective**: [objective]
- **Target Output**: [deliverables]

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
            id = "institutional_training_grant_t32",
            title = "NIH T32 Institutional Training Grant Narrative",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Interdisciplinary trainee recruitment, mentor pool, and curriculum.",
            rolePersona = "NIH T32 Program Director",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("T32", "TrainingGrant", "NIH"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("program", "Training Program", "Translational Informatics and Precision Oncology Fellowship", "Program"),
                TemplateVariable("cohort", "Trainee Cohort", "6 predoctoral and 4 postdoctoral fellows annually", "Cohort")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert NIH T32 Program Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of NIH T32 Institutional Training Grant Narrative.

# Target Parameters & Context
- **Training Program**: [program]
- **Trainee Cohort**: [cohort]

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
            id = "clinical_trial_endpoint_design",
            title = "Clinical Trial Primary & Secondary Endpoint Blueprint",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "FDA-compliant surrogate endpoints, safety profiles, and efficacy bounds.",
            rolePersona = "Clinical Trial Principal Investigator",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("ClinicalTrials", "FDA", "Endpoints"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("drug", "Investigational Agent", "Novel small-molecule kinase inhibitor for idiopathic pulmonary fibrosis", "Drug"),
                TemplateVariable("endpoints", "Endpoints", "Primary: Change in Forced Vital Capacity (FVC) at 52 weeks; Secondary: 6MWT", "Endpoints")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Clinical Trial Principal Investigator. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Clinical Trial Primary & Secondary Endpoint Blueprint.

# Target Parameters & Context
- **Investigational Agent**: [drug]
- **Endpoints**: [endpoints]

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
            id = "delphi_expert_consensus_method",
            title = "Delphi Expert Consensus Panel Protocol",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Multi-round iterative survey, consensus thresholds, and panel selection.",
            rolePersona = "Health Policy Consensus Methodologist",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Delphi", "Consensus", "Surveys"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("domain", "Consensus Domain", "Clinical criteria for pediatric sepsis in resource-limited settings", "Domain"),
                TemplateVariable("threshold", "Consensus Metric", "75% agreement threshold across 3 anonymous Delphi rounds", "Threshold")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Health Policy Consensus Methodologist. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Delphi Expert Consensus Panel Protocol.

# Target Parameters & Context
- **Consensus Domain**: [domain]
- **Consensus Metric**: [threshold]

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
            id = "comparative_historical_analysis",
            title = "Comparative-Historical Macro-Sociological Study",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Mill's methods of agreement and difference for regime transitions.",
            rolePersona = "Comparative Politics Scholar",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("ComparativePolitics", "History", "Sociology"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("cases", "National Cases Compared", "Democratization trajectories in South Korea vs Taiwan vs Philippines", "Cases"),
                TemplateVariable("variable", "Explanatory Variable", "State capacity and agrarian land reform timing", "Variable")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Comparative Politics Scholar. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Comparative-Historical Macro-Sociological Study.

# Target Parameters & Context
- **National Cases Compared**: [cases]
- **Explanatory Variable**: [variable]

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
            id = "lab_safety_standard_operating_sop",
            title = "Biosafety Level 2 (BSL-2) Laboratory Safety SOP",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Containment, biohazard waste, autoclaving, spill kits, and PPE.",
            rolePersona = "University Chemical & Biological Safety Officer",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("LabSafety", "BSL2", "Compliance"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("pathogen", "Biological Agent", "Lentiviral vector preparation and pseudotyped viral particles", "Agent"),
                TemplateVariable("incidents", "Emergency Procedures", "Centrifuge bucket rupture and aerosol containment", "Procedures")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert University Chemical & Biological Safety Officer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Biosafety Level 2 (BSL-2) Laboratory Safety SOP.

# Target Parameters & Context
- **Biological Agent**: [pathogen]
- **Emergency Procedures**: [incidents]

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
            id = "dissertation_prospectus_intro",
            title = "Doctoral Dissertation Prospectus Introduction",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Problem statement, historiographical stakes, and 3-essay architecture.",
            rolePersona = "Doctoral Program Graduate Director",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("Prospectus", "Doctorate", "Dissertation"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("field", "Field of Study", "Labor Economics and Economics of Education", "Field"),
                TemplateVariable("stakes", "Core Contribution", "Causal impact of universal preschool subsidies on maternal labor supply", "Contribution")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Doctoral Program Graduate Director. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Doctoral Dissertation Prospectus Introduction.

# Target Parameters & Context
- **Field of Study**: [field]
- **Core Contribution**: [stakes]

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
            id = "academic_job_talk_narrative",
            title = "Faculty Tenure-Track Job Talk Narrative Arc",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Engaging 45-minute faculty research presentation for search committee.",
            rolePersona = "Senior Faculty Search Chair",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("JobTalk", "Interview", "HigherEd"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("research", "Job Talk Research Core", "Quantum computing algorithms for combinatorial logistics optimization", "Core"),
                TemplateVariable("audience", "Diverse Faculty Committee", "Mix of theoretical physicists, computer scientists, and electrical engineers", "Audience")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Senior Faculty Search Chair. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Faculty Tenure-Track Job Talk Narrative Arc.

# Target Parameters & Context
- **Job Talk Research Core**: [research]
- **Diverse Faculty Committee**: [audience]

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
            id = "meta_ethnography_synthesis",
            title = "Meta-Ethnographic Qualitative Synthesis (Noblit & Hare)",
            category = TemplateCategory.ACADEMIC_RESEARCH,
            shortDescription = "Reciprocal translation and lines-of-argument synthesis across studies.",
            rolePersona = "Medical Anthropologist & Meta-Synthesizer",
            recommendedStyle = EnhanceStyle.ACADEMIC,
            tags = listOf("MetaEthnography", "Qualitative", "Synthesis"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("phenomenon", "Phenomenon", "Patient experiences of involuntary psychiatric hospitalization", "Phenomenon"),
                TemplateVariable("studies", "Included Papers", "18 peer-reviewed ethnographic papers published 2010-2024", "Papers")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Medical Anthropologist & Meta-Synthesizer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Meta-Ethnographic Qualitative Synthesis (Noblit & Hare).

# Target Parameters & Context
- **Phenomenon**: [phenomenon]
- **Included Papers**: [studies]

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
