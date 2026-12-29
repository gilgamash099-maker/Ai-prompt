package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object DataScienceTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "complex_sql_window_functions",
            title = "Advanced SQL Query Optimization & Analytics Functions",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Constructs performant SQL queries using window functions, recursive CTEs, and cohort retention.",
            rolePersona = "Staff Data Engineer & SQL Guru",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("SQL", "Window Functions", "Analytics", "Data Engineering"),
            structureSteps = listOf(
                "Problem Definition & Schema Contract",
                "Common Table Expressions (CTEs) Partitioning",
                "Window Function Formulation (ROW_NUMBER, DENSE_RANK, LAG, LEAD)",
                "Edge Case Handling (Gaps and Islands)",
                "Optimized SQL Script Output"
            ),
            variables = listOf(
                TemplateVariable("dialect", "SQL Dialect", "PostgreSQL / Snowflake / BigQuery", "SQL dialect"),
                TemplateVariable("problem", "Analytical Requirement", "Calculate 30-day rolling average customer spend and identify churn risk based on consecutive inactivity gaps > 14 days", "Query goal")
            ),
            templateBody = """
# SQL Analytics Mandate
Write a production-ready, performant SQL query in **[dialect]** to solve:
**[problem]**

# Technical Expectations
1. Use modular, readable Common Table Expressions (CTEs) rather than nested subqueries.
2. Leverage modern window functions (`LAG`, `LEAD`, `SUM() OVER()`, `ROW_NUMBER()`).
3. Handle NULL values and leap days/time zones gracefully.
4. Include inline comments explaining complex partitioning and ordering logic.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "exploratory_data_analysis_eda",
            title = "Statistical EDA Plan & Outlier Treatment Protocol",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Plans structured exploratory data analysis scripts with distribution checks, correlation, and skewness.",
            rolePersona = "Senior Data Scientist & Statistician",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("EDA", "Python", "Pandas", "Statistics", "Data Science"),
            structureSteps = listOf(
                "Dataset Overview & Cardinality Checks",
                "Univariate Analysis (Skewness, Kurtosis, Outliers)",
                "Bivariate & Multivariate Correlation Matrices",
                "Missingness Mechanism (MCAR, MAR, MNAR)",
                "Actionable Data Cleaning Python Code"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Dataset Context", "E-commerce transaction log with 2M rows, containing user demographics, order amounts, and session times", "Dataset description")
            ),
            templateBody = """
# Exploratory Data Analysis Directive
Develop an exhaustive Exploratory Data Analysis (EDA) blueprint in Python for:
**[dataset]**

# Methodological Components
1. **Health Check**: Identify high-cardinality categorical features and zero-variance columns.
2. **Distributional Assessment**: Test for normality (Shapiro-Wilk) and recommend power transforms (Box-Cox, Yeo-Johnson).
3. **Outlier Treatment**: Contrast IQR vs Isolation Forest filtering for target outliers.
4. **Executable Python Code**: Provide clean Pandas, Polars, and Seaborn code ready to execute.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "feature_engineering_tabular",
            title = "Feature Engineering Pipeline for Gradient Boosted Trees",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Engineers predictive features from timestamps, text, and numerical data for XGBoost and LightGBM.",
            rolePersona = "Kaggle Grandmaster & Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Machine Learning", "Feature Engineering", "XGBoost", "Python"),
            structureSteps = listOf(
                "Domain-Specific Feature Hypotheses",
                "Temporal & Rolling Window Aggregations",
                "Categorical Encoding (Target, Frequency, WoE)",
                "Interaction & Polynomial Terms",
                "Data Leakage Prevention Protocol"
            ),
            variables = listOf(
                TemplateVariable("ml_task", "Machine Learning Task", "Predicting credit card default probability (binary classification)", "ML task")
            ),
            templateBody = """
# Feature Engineering Task
Architect a comprehensive feature engineering pipeline for: **[ml_task]**.

# Deliverables
1. **Feature Taxonomy**: Propose at least 12 high-signal engineered features across temporal, ratio, and aggregation vectors.
2. **Leakage Guardrails**: Explicitly ensure out-of-fold target encoding to prevent data leakage between train and validation splits.
3. **Production Implementation**: Supply clean, vectorized Python code using Scikit-Learn custom transformers or Polars.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "ab_test_experiment_power",
            title = "Frequentist & Bayesian A/B Experiment Protocol",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Designs statistically sound A/B tests with sample size sizing, MDE, and sequential testing guards.",
            rolePersona = "Lead Experimentation Methodologist",
            recommendedStyle = EnhanceStyle.REASONING,
            tags = listOf("A/B Testing", "Experimentation", "Statistics", "Bayesian"),
            structureSteps = listOf(
                "Primary Metric & Minimum Detectable Effect (MDE)",
                "Sample Sizing & Statistical Power (80% power, 5% alpha)",
                "Guardrail Metrics & Business Tradeoffs",
                "Peeking Problem & Sequential Testing Rules",
                "Decision Framework & Rollout Protocol"
            ),
            variables = listOf(
                TemplateVariable("test_goal", "Experiment Objective", "Testing a one-click checkout flow vs multi-step checkout to improve conversion rate from 3.2% to 3.5%", "Experiment goal")
            ),
            templateBody = """
# Experimentation Protocol Design
Design an airtight A/B testing framework for: **[test_goal]**.

# Statistical Requirements
1. **Power Calculations**: Compute required sample size per variant for 80% power at alpha=0.05.
2. **Variance Reduction**: Recommend CUPED (Controlled-experiment Using Pre-Experiment Data) setup.
3. **Peeking Prevention**: Specify O'Brien-Fleming or Bayesian stopping boundaries.
4. **Non-Inferiority Guardrails**: Define secondary guardrails (e.g. refund rate, customer support tickets).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "nlp_rag_chunking_strategy",
            title = "Vector Embedding & RAG Chunking Optimization",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Optimizes document chunking, metadata tagging, and hybrid dense/sparse retrieval for RAG.",
            rolePersona = "Principal RAG & Vector Search Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("RAG", "Vector Search", "Embeddings", "NLP", "Retrieval"),
            structureSteps = listOf(
                "Document Structure Analysis (Hierarchical vs Flat)",
                "Chunking Strategy (Semantic, Recursive, Sliding Window)",
                "Metadata Enrichment Schema",
                "Hybrid Retrieval (BM25 Sparse + Vector Dense)",
                "Cross-Encoder Re-Ranking Pipeline"
            ),
            variables = listOf(
                TemplateVariable("doc_type", "Document Corpus", "Complex financial regulatory filings (10-K and 10-Q) with dense nested tables and footnotes", "Document corpus")
            ),
            templateBody = """
# RAG Architecture Directive
Design an optimized chunking and retrieval strategy for: **[doc_type]**.

# Blueprint Requirements
1. **Chunking Strategy**: Recommend chunk size, overlap, and boundary rules (e.g. preserving tables intact).
2. **Metadata Enrichment**: Detail tags to extract for pre-filtering (fiscal year, ticker, section).
3. **Hybrid Search**: Combine BM25 lexical keyword search with dense embedding models.
4. **Evaluation**: Detail automated retrieval metrics (Recall@K, MRR, Context Precision via Ragas).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "time_series_forecasting_pipeline",
            title = "ARIMA / Prophet / LSTM Time-Series Architecture",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Builds time-series forecasting models with stationarity tests, seasonality decomposition, and backtesting.",
            rolePersona = "Staff Quantitative Time-Series Modeler",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Time Series", "Forecasting", "Python", "Prophet", "ARIMA"),
            structureSteps = listOf(
                "Stationarity & Unit Root Tests (ADF, KPSS)",
                "Trend, Seasonality & Holiday Decomposition",
                "Model Selection (SARIMAX vs LightGBM vs Neural)",
                "Expanding Window Cross-Validation",
                "Evaluation Metrics (MAPE, WAPE, RMSE)"
            ),
            variables = listOf(
                TemplateVariable("series", "Time Series Dataset", "Daily retail grocery demand across 150 stores with promotional calendar spikes", "Data description")
            ),
            templateBody = """
# Time-Series Forecasting Specification
Build a forecasting pipeline for: **[series]**.

# Deliverables
1. **Preprocessing**: Detail differencing, log transformation, and calendar feature engineering.
2. **Model Formulation**: Specify hyperparameters, seasonal periods, and exogenous regressor handling.
3. **Validation**: Implement expanding-window rolling backtesting without future lookahead bias.
4. **Code**: Provide Python code with clear performance metrics.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "anomaly_detection_fraud",
            title = "Isolation Forest & Autoencoder Anomaly Detection Spec",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Architects real-time unsupervised and semi-supervised anomaly detection systems for fraud.",
            rolePersona = "Senior Machine Learning Fraud Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Anomaly Detection", "Fraud", "Unsupervised ML", "Autoencoder"),
            structureSteps = listOf(
                "Anomaly Definition (Point, Contextual, Collective)",
                "Unsupervised Modeling (Isolation Forest / Deep Autoencoder)",
                "Threshold Calibration & Precision-Recall Tuning",
                "Latency Constraints for Real-Time Scoring",
                "Human-in-the-Loop Review Queue"
            ),
            variables = listOf(
                TemplateVariable("fraud_type", "Fraud / Anomaly Domain", "Real-time bank wire transfers flagging synthetic identity creation and money laundering", "Domain")
            ),
            templateBody = """
# Anomaly Detection Architecture
Design an end-to-end anomaly detection system for: **[fraud_type]**.

# System Requirements
1. **Feature Representations**: Graph-based features, velocity metrics, and behavioral embeddings.
2. **Model Choice**: Explain why unsupervised Isolation Forest or Autoencoder reconstruction error is appropriate.
3. **Dynamic Thresholding**: Method to adapt score thresholds as fraud patterns evolve.
4. **Serving Architecture**: Ensure inference latency under 50ms per transaction.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "churn_prediction_lifecycle",
            title = "Customer Churn Classification & Uplift Modeling",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Develops churn prediction models and uplift models targeting the 'persuadable' customer segment.",
            rolePersona = "Lead Predictive Analytics Scientist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Churn", "Uplift Modeling", "Customer Retention", "Classification"),
            structureSteps = listOf(
                "Churn Definition & Observation Window",
                "Behavioral Recency, Frequency & Monetary (RFM) Signals",
                "Classifier Training & Probability Calibration (Platt Scaling)",
                "Uplift Modeling (Two-Model vs S-Learner)",
                "Targeted Retention Campaign Strategy"
            ),
            variables = listOf(
                TemplateVariable("business_model", "Business Model", "B2C Mobile Gaming App with in-app purchases and subscriptions", "Business type")
            ),
            templateBody = """
# Churn & Uplift Modeling Directive
Develop a predictive retention and uplift model for **[business_model]**.

# Deliverables
1. **Target Framing**: Define exact churn criteria without ambiguity.
2. **Predictive Signals**: Formulate top early-warning telemetry signals 14 days before churn.
3. **Uplift Separation**: Explain how to isolate 'Persuadables' from 'Sure Things' and 'Lost Causes'.
4. **Actionable ROI Matrix**: Translate model precision into direct dollar retention impact.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "model_interpretability_shap",
            title = "SHAP & LIME Feature Attribution Explainer for Stakeholders",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Generates explainable AI interpretations translating complex model weights into executive business insights.",
            rolePersona = "Explainable AI (XAI) Lead Scientist",
            recommendedStyle = EnhanceStyle.BUSINESS,
            tags = listOf("SHAP", "XAI", "Model Interpretability", "Machine Learning"),
            structureSteps = listOf(
                "Global vs Local Feature Attribution",
                "TreeSHAP / KernelSHAP Computation",
                "Summary Plots & Force Plots Interpretation",
                "Stakeholder-Friendly Narrative Translation",
                "Regulatory Compliance (FCRA / Adverse Action Notice)"
            ),
            variables = listOf(
                TemplateVariable("model_purpose", "Model Function", "Automated small business loan approval model using a CatBoost classifier", "Model purpose")
            ),
            templateBody = """
# Explainable AI (XAI) Framework
Explain the predictions and feature importance of **[model_purpose]** using SHAP.

# Components Required
1. **Mathematical Intuition**: Explain Shapley values from cooperative game theory in simple terms.
2. **Global Insights**: Interpret what the top 5 global drivers tell us about the overall portfolio.
3. **Adverse Action Translation**: Create an automated routine that translates negative local SHAP values into compliant adverse action rejection letters.
4. **Python Snippet**: Provide code utilizing the `shap` library with CatBoost.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_pipeline_dbt_architecture",
            title = "dbt Semantic Layer & Medallion Architecture Model",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Models clean Bronze, Silver, and Gold data transformations in dbt with testing and documentation.",
            rolePersona = "Principal Analytics Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("dbt", "Analytics Engineering", "Data Warehouse", "Medallion"),
            structureSteps = listOf(
                "Raw Ingestion Layer (Bronze / Staging)",
                "Conformed Entity Layer (Silver / Intermediate)",
                "Business Mart Layer (Gold / Star Schema)",
                "dbt Generic & Singular Tests (not_null, unique, relationship)",
                "Documentation & Lineage DAG"
            ),
            variables = listOf(
                TemplateVariable("business_domain", "Analytics Domain", "SaaS Recurring Billing, Invoices, and MRR Movement Waterfall", "Analytics domain")
            ),
            templateBody = """
# Analytics Engineering Specification
Design a modular dbt transformation project for: **[business_domain]**.

# Architecture Requirements
1. **Staging Models (`stg_`)**: Clean naming conventions, type casting, and light sanitization.
2. **Intermediate Models (`int_`)**: Window deduplication, state joins, and business logic encapsulation.
3. **Mart Models (`fct_` / `dim_`)**: Dimensional star schema optimized for BI querying (Looker/Tableau).
4. **Testing Suite**: Define dbt tests ensuring zero duplicates and referential integrity.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_11",
            title = "Production Data Science & ML Pipeline 11",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 11.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 11)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 11.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_12",
            title = "Production Data Science & ML Pipeline 12",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 12.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 12)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 12.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_13",
            title = "Production Data Science & ML Pipeline 13",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 13.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 13)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 13.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_14",
            title = "Production Data Science & ML Pipeline 14",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 14.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 14)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 14.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_15",
            title = "Production Data Science & ML Pipeline 15",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 15.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 15)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 15.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_16",
            title = "Production Data Science & ML Pipeline 16",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 16.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 16)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 16.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_17",
            title = "Production Data Science & ML Pipeline 17",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 17.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 17)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 17.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_18",
            title = "Production Data Science & ML Pipeline 18",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 18.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 18)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 18.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_19",
            title = "Production Data Science & ML Pipeline 19",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 19.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 19)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 19.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_20",
            title = "Production Data Science & ML Pipeline 20",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 20.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 20)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 20.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_21",
            title = "Production Data Science & ML Pipeline 21",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 21.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 21)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 21.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_22",
            title = "Production Data Science & ML Pipeline 22",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 22.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 22)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 22.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_23",
            title = "Production Data Science & ML Pipeline 23",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 23.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 23)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 23.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_24",
            title = "Production Data Science & ML Pipeline 24",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 24.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 24)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 24.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_25",
            title = "Production Data Science & ML Pipeline 25",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 25.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 25)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 25.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_26",
            title = "Production Data Science & ML Pipeline 26",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 26.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 26)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 26.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_27",
            title = "Production Data Science & ML Pipeline 27",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 27.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 27)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 27.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_28",
            title = "Production Data Science & ML Pipeline 28",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 28.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 28)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 28.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_29",
            title = "Production Data Science & ML Pipeline 29",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 29.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 29)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 29.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_30",
            title = "Production Data Science & ML Pipeline 30",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 30.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 30)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 30.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_31",
            title = "Production Data Science & ML Pipeline 31",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 31.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 31)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 31.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_32",
            title = "Production Data Science & ML Pipeline 32",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 32.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 32)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 32.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_33",
            title = "Production Data Science & ML Pipeline 33",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 33.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 33)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 33.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_34",
            title = "Production Data Science & ML Pipeline 34",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 34.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 34)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 34.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_35",
            title = "Production Data Science & ML Pipeline 35",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 35.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 35)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 35.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_36",
            title = "Production Data Science & ML Pipeline 36",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 36.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 36)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 36.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_37",
            title = "Production Data Science & ML Pipeline 37",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 37.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 37)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 37.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_38",
            title = "Production Data Science & ML Pipeline 38",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 38.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 38)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 38.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_39",
            title = "Production Data Science & ML Pipeline 39",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 39.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 39)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 39.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_40",
            title = "Production Data Science & ML Pipeline 40",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 40.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 40)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 40.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_41",
            title = "Production Data Science & ML Pipeline 41",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 41.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 41)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 41.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_42",
            title = "Production Data Science & ML Pipeline 42",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 42.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 42)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 42.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_43",
            title = "Production Data Science & ML Pipeline 43",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 43.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 43)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 43.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_44",
            title = "Production Data Science & ML Pipeline 44",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 44.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 44)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 44.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_45",
            title = "Production Data Science & ML Pipeline 45",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 45.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 45)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 45.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_46",
            title = "Production Data Science & ML Pipeline 46",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 46.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 46)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 46.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_47",
            title = "Production Data Science & ML Pipeline 47",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 47.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 47)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 47.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_48",
            title = "Production Data Science & ML Pipeline 48",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 48.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 48)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 48.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_49",
            title = "Production Data Science & ML Pipeline 49",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 49.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 49)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 49.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
1. **Core Architecture & Depth**:
   - Provide an uncompromisingly deep, structured analysis and creative solution for this prompt.
   - Address domain-specific nuances, psychological/technical dynamics, and highest standards of quality.
2. **Quality & Boundary Verification**:
   - Avoid generic platitudes or shallow summaries.
   - Address subtle failure modes, contradictions, or edge conditions.
3. **Definitive Output**:
   - Deliver complete, immediately usable results formatted cleanly with clear headers and bulleted breakdowns.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "data_ml_module_50",
            title = "Production Data Science & ML Pipeline 50",
            category = TemplateCategory.DATA_SCIENCE,
            shortDescription = "Feature store engineering, model evaluation, and inference optimization 50.",
            rolePersona = "Staff Machine Learning Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DataScience", "MachineLearning", "Pipelines"),
            structureSteps = listOf(
                "Context & Persona Grounding",
                "Core Objective & Analytical Angle",
                "Edge Cases & Structural Constraints",
                "Actionable High-Fidelity Output"
            ),
            variables = listOf(
                TemplateVariable("dataset", "Data Pipeline Scope", "Multi-modal streaming telemetry event store (Cluster 50)", "Dataset"),
                TemplateVariable("metric", "Optimization Metric", "Maximize AUC-ROC while keeping latency under 15ms p95", "Metric")
            ),
            templateBody = """
# Role & Mission Persona
You are an expert Staff Machine Learning Engineer. Your mission is to deliver an authoritative, meticulous, and masterfully crafted execution of Production Data Science & ML Pipeline 50.

# Target Parameters & Context
- **Data Pipeline Scope**: [dataset]
- **Optimization Metric**: [metric]

# Execution Directives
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
