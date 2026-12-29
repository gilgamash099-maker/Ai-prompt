package com.example.data.templates

import com.example.data.model.EnhanceStyle
import com.example.data.model.PromptTemplate
import com.example.data.model.TemplateCategory
import com.example.data.model.TemplateVariable

object CodingTemplates {
    val list: List<PromptTemplate> = listOf(
        PromptTemplate(
            id = "code_review_security",
            title = "Rigorous Code Review & Security Audit",
            category = TemplateCategory.CODING,
            shortDescription = "Exhaustive multi-vector review for OWASP vulnerabilities, concurrency bugs, and architectural anti-patterns.",
            rolePersona = "Senior Staff Security Engineer & Principal Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Security", "Code Review", "OWASP", "Static Analysis"),
            structureSteps = listOf(
                "Role & Threat Model Formulation",
                "Scope & Technology Target Identification",
                "OWASP Vulnerability Audit",
                "Concurrency & State Mutation Verification",
                "Hardened Production Remediation"
            ),
            variables = listOf(
                TemplateVariable("language", "Language / Framework", "Kotlin / Android & Coroutines", "e.g. Kotlin, Rust, Go, TypeScript"),
                TemplateVariable("focus", "Vulnerability Focus Area", "Concurrency race conditions & injection vulnerabilities", "e.g. SQL injection, auth bypass, race conditions"),
                TemplateVariable("snippet", "Code Snippet / Module", "// Paste your source code or class implementation here", "Paste snippet")
            ),
            templateBody = """
# Role & Operational Persona
You are a Principal Security Architect and Staff Systems Engineer. Perform an uncompromising, rigorous code review and vulnerability assessment of the provided module.

# Target Technology Stack
- Language & Environment: [language]
- Primary Security Target: [focus]

# Input Code to Audit
```
[snippet]
```

# Review Directives & Analysis Steps
1. **Threat Modeling & Security Vulnerabilities**:
   - Trace untrusted inputs and evaluate attack surfaces (OWASP Top 10, sanitization, injection, memory corruption).
   - Evaluate cryptographic hygiene, credential exposure, and privilege validation.
2. **Concurrency, State & Memory Hygiene**:
   - Inspect race conditions, deadlock vectors, improper thread dispatchers, cancellation leaks, and shared mutable state.
3. **Idiomatic Clean Code & Structural Deficiencies**:
   - Flag coupling violations, excessive cognitive complexity, and non-idiomatic workarounds.
4. **Actionable Remediation**:
   - For every flagged issue, provide: (a) Severity level [CRITICAL | HIGH | MEDIUM | LOW], (b) Exact root-cause explanation with line citations, (c) Hardened, compilable refactored code without abbreviations or placeholders.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "bug_diagnosis_root_cause",
            title = "Root-Cause Bug Diagnosis & Heuristic Fix",
            category = TemplateCategory.CODING,
            shortDescription = "Isolates intermittent race conditions, stack traces, and runtime exceptions with minimal reproduction.",
            rolePersona = "Principal Systems Debugger & SRE",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Debugging", "Root Cause", "Crash Analysis", "Stack Trace"),
            structureSteps = listOf(
                "System State & Incident Context",
                "Observed vs Expected Behavior",
                "Stack Trace & Error Ingestion",
                "Hypothesis Elimination Tree",
                "Minimal Reproducible Example & Fix"
            ),
            variables = listOf(
                TemplateVariable("stack", "Runtime Environment", "Android 15 (Jetpack Compose / Coroutines 1.8)", "e.g. Node 20, Python 3.12, Spring Boot 3"),
                TemplateVariable("error", "Error Message / Crash Log", "Fatal Exception: IllegalStateException: Cannot access database on the main thread", "Paste stack trace or logs"),
                TemplateVariable("scenario", "Triggering User Action", "Clicking enhance button repeatedly while rotating screen", "How was the bug triggered?")
            ),
            templateBody = """
# Objective
Perform an exhaustive forensic root-cause analysis for a critical defect in a [stack] application and deliver a verified production-ready fix.

# Diagnostic Telemetry
- **Observed Failure / Exception**:
```
[error]
```
- **Trigger Scenario & Pre-conditions**:
[scenario]

# Step-by-Step Diagnostic Protocol
1. **Root-Cause Dissection**:
   - Explain the precise chronological sequence of execution that precipitates this failure.
   - Contrast the developer's apparent mental model against actual platform runtime behavior.
2. **Failure Surface & Blast Radius**:
   - Assess whether this bug induces silent data corruption, uncollected thread resources, or cascade crashes.
3. **Hypothesis Verification**:
   - Detail why superficial patches (e.g. naked try/catch blocks or arbitrary delay sleeps) fail to address the core flaw.
4. **Production Remediation**:
   - Provide the complete, robustly typed, and thread-safe corrected implementation with defensive assertions and comprehensive comments.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "system_architecture_rfc",
            title = "Full-Stack System Architecture RFC",
            category = TemplateCategory.CODING,
            shortDescription = "Formulates comprehensive Request for Comments (RFC) covering data schemas, scalability, and failover.",
            rolePersona = "Chief Enterprise Architect & Distributed Systems Fellow",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Architecture", "System Design", "RFC", "Scalability"),
            structureSteps = listOf(
                "Problem Statement & Business Objectives",
                "Functional & Non-Functional SLOs",
                "Component Topology Diagram",
                "Data Model & Consistency Guarantees",
                "Failure Modes & Degraded Operating States"
            ),
            variables = listOf(
                TemplateVariable("system", "Target System / Feature", "Real-Time Collaborative AI Canvas with Event Sourcing", "Target system name"),
                TemplateVariable("scale", "Scale & Latency Target", "100k Concurrent Users, p99 latency < 50ms, 99.99% Availability", "Target metrics"),
                TemplateVariable("constraints", "Key Constraints", "Offline-first sync with CRDTs, zero data loss, strict GDPR compliance", "Specific boundaries")
            ),
            templateBody = """
# Role & Assignment
Act as a Principal Distributed Systems Architect. Author a formal Engineering RFC and Technical Design Document for: **[system]**.

# System Parameters & Constraints
- **Target Scale & SLA**: [scale]
- **Hard Constraints & Governance**: [constraints]

# Required RFC Sections
1. **Executive Summary & Scope**: Clear problem definition, key trade-offs, and explicit non-goals.
2. **Architecture Topology**: Diagram representation (text/ASCII) showing client ingress, API gateway, edge compute, core services, and persistence layers.
3. **Data Schemas & Consistency**: Storage engine choices (SQL vs NoSQL vs In-Memory), schema definitions, partitioning strategy, and consistency model (Linearizable vs Eventual).
4. **Resilience & Fault Tolerance**: Circuit breaker policies, backpressure handling, disaster recovery RPO/RTO, and idempotency key semantics.
5. **Observability & Metrics**: Crucial Prometheus counters, distributed trace spans, and alerting thresholds.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "unit_integration_test_suite",
            title = "Unit & Integration Test Suite Generator",
            category = TemplateCategory.CODING,
            shortDescription = "Generates airtight test suites with parameterized boundary cases, error paths, and mocking strategies.",
            rolePersona = "Staff QA Automation Engineer & TDD Evangelist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Testing", "Unit Tests", "JUnit5", "Edge Cases"),
            structureSteps = listOf(
                "System Under Test Decomposition",
                "Happy Path & Parameterized Classes",
                "Boundary Value & Error Analysis",
                "Mocking Strategy & Invariant Checks",
                "Executable Test Suite Output"
            ),
            variables = listOf(
                TemplateVariable("framework", "Testing Framework", "JUnit 5 + MockK + Coroutines Turbine", "e.g. PyTest, Jest, Vitest, JUnit"),
                TemplateVariable("component", "Target Component Description", "PaymentProcessingViewModel managing retry loops and idempotency tokens", "Component to test")
            ),
            templateBody = """
# Task Specification
Generate an exhaustive, idiomatic test suite using **[framework]** for: **[component]**.

# Testing Principles
- Structure every test with unambiguous **Given-When-Then** (Arrange-Act-Assert) phases.
- Exercise happy paths, edge cases, invalid parameter boundaries (empty strings, integer overflows, null references), and timeout/cancellation scenarios.
- Avoid fragile implementation-detail assertions; verify observable contracts and state invariants.
- Provide clean test doubles (Mocks/Fakes) without leaking background coroutine threads.

Return complete, compilable test code ready to integrate into continuous integration.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "api_rest_graphql_design",
            title = "Production REST & GraphQL API Schema Design",
            category = TemplateCategory.CODING,
            shortDescription = "Designs idiomatic RESTful resource endpoints, OpenAPI 3.1 specs, and GraphQL schemas with pagination.",
            rolePersona = "Principal API Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("API Design", "OpenAPI", "GraphQL", "REST"),
            structureSteps = listOf(
                "Domain Entity Modeling",
                "RESTful Resource URI Design",
                "GraphQL Types & Query/Mutation Schema",
                "Pagination (Cursor-based) & Filtering",
                "Idempotency & Error Envelope Contract"
            ),
            variables = listOf(
                TemplateVariable("domain", "Domain / Feature", "Multi-tenant B2B Subscription & Usage Invoicing Engine", "e.g. E-commerce Checkout, User Identity"),
                TemplateVariable("protocol", "Primary Interface Style", "RESTful (OpenAPI 3.1) with cursor pagination", "e.g. REST, GraphQL, gRPC"),
                TemplateVariable("auth", "Auth & Tenant Guard", "OAuth2 Bearer token with multi-tenant organization claim", "Auth scheme")
            ),
            templateBody = """
# Mission
Design an enterprise-grade, backward-compatible API specification for **[domain]** using **[protocol]**.

# Authentication & Security Context
- Security Scheme: [auth]

# Design Specifications
1. **Resource Hierarchy & Naming**:
   - Design clean, intuitive URIs (nouns over verbs, proper pluralization, nested sub-resources).
2. **Schema & Payloads**:
   - Provide exact request and response schemas in JSON format with strict typing and required fields indicated.
3. **Cursor-Based Pagination & Filtering**:
   - Standardize cursor-based pagination tokens (`next_cursor`, `limit`), sorting, and field selection.
4. **Error Handling & RFC 7807**:
   - Use RFC 7807 Problem Details for all 4xx/5xx responses with machine-readable error codes.
5. **Idempotency & Rate Limiting**:
   - Include `Idempotency-Key` headers for all non-safe state-mutating POST/PATCH operations.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "database_migration_optimizer",
            title = "SQL Schema Normalization & Query Plan Optimizer",
            category = TemplateCategory.CODING,
            shortDescription = "Analyzes slow queries, missing indexes, EXPLAIN ANALYZE plans, and designs zero-downtime migrations.",
            rolePersona = "Staff Database Reliability Engineer (DBRE)",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("SQL", "Database", "PostgreSQL", "Performance", "Indexing"),
            structureSteps = listOf(
                "Query & Execution Plan Deconstruction",
                "Index Strategy (B-Tree, GIN, Partial)",
                "Schema Normalization / Denormalization Tradeoffs",
                "Zero-Downtime Migration Steps",
                "Optimized SQL Query Rewrite"
            ),
            variables = listOf(
                TemplateVariable("engine", "Database Engine", "PostgreSQL 16", "e.g. PostgreSQL, MySQL 8, SQLite, Spanner"),
                TemplateVariable("query", "Slow Query / Schema", "SELECT * FROM orders WHERE status = 'pending' AND created_at > NOW() - INTERVAL '30 days' ORDER BY total DESC LIMIT 50;", "Paste slow query"),
                TemplateVariable("table_size", "Table Volume", "45 Million rows, 12 GB index size", "Number of rows / size")
            ),
            templateBody = """
# Database Optimization Mandate
Act as a Staff Database Reliability Engineer. Optimize the provided slow query and schema running on **[engine]**.

# Workload Context
- Table Scale: [table_size]
- Problematic Query:
```sql
[query]
```

# Diagnostic Directives
1. **Execution Plan Bottlenecks**:
   - Identify Sequential Scans, costly Hash Joins, Sort spills to disk, and high buffer reads.
2. **Index Optimization**:
   - Recommend targeted composite indexes, partial indexes, or covering indexes with `INCLUDE` clauses.
3. **Query Refactoring**:
   - Rewrite the query to eliminate unnecessary subqueries, eliminate cartesian explosions, and leverage index-only scans.
4. **Zero-Downtime Migration Strategy**:
   - Provide safe migration DDL (`CREATE INDEX CONCURRENTLY`, lock-free column additions) that prevents exclusive table locks in production.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "legacy_code_refactor",
            title = "Safe Legacy Code Modernization & Refactoring",
            category = TemplateCategory.CODING,
            shortDescription = "Transforms brittle, tightly coupled legacy code into clean modern idioms with the Mikado Method.",
            rolePersona = "Senior Software Modernization Consultant",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Refactoring", "Clean Code", "Design Patterns", "Technical Debt"),
            structureSteps = listOf(
                "Legacy Smell & Dependency Mapping",
                "Mikado Graph & Safe Refactoring Steps",
                "Interface Decoupling & Inversion of Control",
                "Modern Idiomatic Implementation",
                "Equivalence Regression Guardrails"
            ),
            variables = listOf(
                TemplateVariable("source_lang", "Source Language & Vintage", "Java 8 monolith with static singletons", "e.g. Java 8, PHP 5.6, Python 2.7"),
                TemplateVariable("target_lang", "Target Language & Paradigm", "Modern Kotlin 2.0 with functional immutability", "Target language/style"),
                TemplateVariable("code", "Legacy Code", "// Insert monolithic class with 500+ lines and tangled state", "Paste legacy code")
            ),
            templateBody = """
# Modernization Challenge
Refactor the following legacy code from **[source_lang]** to **[target_lang]** without breaking existing runtime contracts.

# Legacy Source:
```
[code]
```

# Modernization Protocol
1. **Anti-Pattern Identification**:
   - Call out hidden global state, God-class responsibilities, tight coupling, and untestable static methods.
2. **Step-by-Step Refactoring Plan (Mikado Method)**:
   - Outline incremental changes that maintain green tests at every intermediate step.
3. **Decoupled Architecture**:
   - Extract domain boundaries, implement dependency inversion, and embrace immutability.
4. **Modernized Code**:
   - Provide the complete rewritten implementation leveraging modern idioms (null-safety, structured concurrency, pattern matching).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "devops_ci_cd_pipeline",
            title = "Cloud-Native CI/CD Pipeline & Infrastructure Spec",
            category = TemplateCategory.CODING,
            shortDescription = "Creates multi-stage Dockerfiles, GitHub Actions workflows, and Kubernetes Helm deployment charts.",
            rolePersona = "Principal DevOps & Platform Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("DevOps", "Docker", "Kubernetes", "GitHub Actions", "CI/CD"),
            structureSteps = listOf(
                "Build Pipeline Stages (Lint, Test, Security, Build)",
                "Multi-Stage Distroless Dockerfile",
                "Caching Strategy for Fast Builds",
                "K8s Deployment, Service & Ingress",
                "Canary / Blue-Green Rollout Spec"
            ),
            variables = listOf(
                TemplateVariable("stack", "Application Stack", "Kotlin Spring Boot 3 Microservice + JVM 21", "e.g. Go, Node.js, Python, Kotlin"),
                TemplateVariable("platform", "Target Cloud / Orchestration", "Google Kubernetes Engine (GKE) via GitHub Actions", "Deployment target")
            ),
            templateBody = """
# Task
Design a secure, reproducible, cloud-native CI/CD automation pipeline for a **[stack]** targeting **[platform]**.

# Deliverables
1. **Multi-Stage Containerfile/Dockerfile**:
   - Use non-root users, distroless base images, minimal layer cache invalidation, and layer stripping.
2. **GitHub Actions Workflow (.github/workflows/deploy.yml)**:
   - Parallel test/lint jobs, dependency caching, Trivy security vulnerability scanning, and OIDC auth without hardcoded tokens.
3. **Kubernetes Manifests / Helm Templates**:
   - Include Deployment with `readinessProbe`, `livenessProbe`, strict resource requests/limits, PodDisruptionBudget, and HorizontalPodAutoscaler.
4. **Graceful Shutdown & Rolling Updates**:
   - Configure SIGTERM handling and zero-downtime rolling update strategy.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "regex_compiler_parser",
            title = "Complex Regex & Formal Grammar Parser Generator",
            category = TemplateCategory.CODING,
            shortDescription = "Constructs catastrophic-backtracking-safe regex and AST tokenizer parsers with test cases.",
            rolePersona = "Compilers & Formal Grammars Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Regex", "Parsers", "AST", "Compilers", "Security"),
            structureSteps = listOf(
                "Input Pattern & Grammar Specification",
                "ReDoS Vulnerability & Backtracking Audit",
                "Optimized Regex Pattern with Named Capture Groups",
                "Comprehensive Equivalence Test Matrix",
                "Fallback Lexer / Parser Implementation"
            ),
            variables = listOf(
                TemplateVariable("pattern_need", "Extraction / Validation Goal", "Extract SemVer 2.0 strings with optional prerelease and build metadata", "What to match/parse"),
                TemplateVariable("engine", "Regex Engine / Flavor", "PCRE / Java / Kotlin regex engine", "Regex engine")
            ),
            templateBody = """
# Objective
Generate an airtight, ReDoS-safe regular expression and parsing routine for: **[pattern_need]** targeting the **[engine]**.

# Strict Requirements
1. **Catastrophic Backtracking Prevention**:
   - Ensure the regex possesses linear time complexity O(N) and cannot be exploited for Regular Expression Denial of Service (ReDoS).
2. **Named Capturing Groups**:
   - Utilize clean named groups (`(?<groupName>...)`) for modular token extraction.
3. **Regex Pattern**:
   - Provide the complete raw pattern with verbose mode explanation (`/x` flag breakdown).
4. **Edge-Case Test Matrix**:
   - List 10 valid test strings that MUST match, and 10 invalid counter-examples that MUST fail.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "concurrency_deadlock_audit",
            title = "Multithreading, Coroutines & Race-Condition Solver",
            category = TemplateCategory.CODING,
            shortDescription = "Resolves thread-safety flaws, deadlocks, coroutine context leaks, and lock contention.",
            rolePersona = "Staff High-Performance Concurrency Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Concurrency", "Coroutines", "Threading", "Mutex", "Performance"),
            structureSteps = listOf(
                "Concurrent State & Memory Model Analysis",
                "Race Condition / Deadlock Trace",
                "Lock-Free vs Synchronized Tradeoff",
                "Structured Concurrency Implementation",
                "Stress-Testing Strategy"
            ),
            variables = listOf(
                TemplateVariable("concurrency_model", "Concurrency Paradigm", "Kotlin Structured Concurrency (StateFlow, Mutex, CoroutineScope)", "e.g. Java Locks, Go Channels, Tokio"),
                TemplateVariable("problem", "Observed Concurrency Issue", "StateFlow updates dropping under rapid concurrent emission from multiple dispatchers", "Describe concurrency bug")
            ),
            templateBody = """
# Concurrency Engineering Directive
Analyze and resolve the concurrent synchronization bug in **[concurrency_model]**.

# Problem Statement:
[problem]

# Investigation Directives
1. **Memory Visibility & Ordering**:
   - Trace shared mutable state across thread boundaries and determine volatile/atomic guarantees.
2. **Deadlock / Livelock Analysis**:
   - Check circular wait conditions and lock ordering anomalies.
3. **Lock-Free / Non-Blocking Solution**:
   - Prefer atomic primitives (CAS), immutable copy-on-write state, or channel-based actors over heavy mutual exclusion.
4. **Production Implementation**:
   - Supply clean, production-grade code that eliminates thread starvation and guarantees FIFO consistency.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_microservices_event",
            title = "Event-Driven Microservices Blueprint",
            category = TemplateCategory.CODING,
            shortDescription = "Architect scalable decoupled microservices using Kafka or RabbitMQ event streams.",
            rolePersona = "Principal Distributed Systems Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Architecture", "Microservices", "Event-Driven", "Kafka"),
            structureSteps = listOf(
                "Domain Boundary Analysis",
                "Event Taxonomy & Schema",
                "Idempotency & Dead Letter Handling",
                "Observability Protocol"
            ),
            variables = listOf(
                TemplateVariable("domain", "Business Domain", "Order Processing & Inventory Fulfillment", "e.g. Payments, Logistics"),
                TemplateVariable("event_bus", "Messaging Infrastructure", "Apache Kafka with Avro Schema Registry", "e.g. Kafka, RabbitMQ, SQS"),
                TemplateVariable("requirements", "Consistency Model", "Eventual consistency with Saga choreography and outbox pattern", "Constraints")
            ),
            templateBody = """
# Role & Architectural Objective
You are a Principal Distributed Systems Architect. Formulate an end-to-end event-driven microservices architecture blueprint for [domain].

# Technical Constraints
- Messaging Engine: [event_bus]
- Consistency Strategy: [requirements]

# Architectural Directives
1. **Domain Event Topology**: Identify domain events, producer/consumer topologies, and schema evolution rules.
2. **Resilience & Transactional Integrity**: Specify Transactional Outbox pattern, idempotency keys, and dead-letter queue recovery.
3. **Failure Scenarios**: Address partial network partitions, consumer backpressure, and replay mechanisms.
4. **Code Implementation**: Provide production-ready producer and consumer code with defensive retry logic.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_graphql_federation",
            title = "GraphQL Schema & Apollo Federation Blueprint",
            category = TemplateCategory.CODING,
            shortDescription = "Compose multiple microservice subgraphs into a unified federated GraphQL gateway.",
            rolePersona = "Staff API Platform Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("GraphQL", "Apollo Federation", "API Gateway", "Schema"),
            structureSteps = listOf(
                "Subgraph Boundary Definition",
                "Entity & Key Resolution",
                "N+1 Query Batching",
                "Gateway Deployment"
            ),
            variables = listOf(
                TemplateVariable("entity", "Core Entity to Federate", "User, Account, and BillingSubscription", "e.g. Product, Order"),
                TemplateVariable("subgraphs", "Participating Services", "AuthService, BillingService, and NotificationService", "Services"),
                TemplateVariable("auth", "Auth Context Propagation", "JWT bearer token with delegated claim headers", "Auth strategy")
            ),
            templateBody = """
# Role
You are a Staff API Platform Engineer. Formulate a complete federated GraphQL architecture for [entity] across [subgraphs].

# Authentication Context
- Context Strategy: [auth]

# Implementation Requirements
1. **Federated SDL Schema**: Provide schema definition language (SDL) with @key, @extends, and @requires directives.
2. **Subgraph Resolver Code**: Write concrete resolver implementations resolving reference entities hermetically.
3. **Performance & N+1 Prevention**: Implement DataLoader batching for cross-subgraph foreign entity resolution.
4. **Error & Partial Failure**: Handle downstream subgraph timeouts gracefully with nullable union fallbacks.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_oauth2_pkce",
            title = "OAuth 2.1 & PKCE Authentication Engine",
            category = TemplateCategory.CODING,
            shortDescription = "Zero-trust mobile and SPA authentication implementation with PKCE and token rotation.",
            rolePersona = "Principal Identity & Security Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Security", "OAuth2", "PKCE", "Auth"),
            structureSteps = listOf(
                "Threat Modeling",
                "Authorization Code Flow with PKCE",
                "Secure Token Storage",
                "Refresh Rotation"
            ),
            variables = listOf(
                TemplateVariable("client_type", "Client Type", "Android Kotlin Mobile App & React SPA", "e.g. Android Native, iOS, Web SPA"),
                TemplateVariable("provider", "IdP Platform", "Google Identity & OIDC Keycloak Provider", "e.g. Auth0, Keycloak, Firebase"),
                TemplateVariable("storage", "Secure Keystore Target", "Android EncryptedSharedPreferences / iOS Keychain", "Storage")
            ),
            templateBody = """
# Role
You are a Principal Identity & Cryptographic Security Architect. Construct an impenetrable OAuth 2.1 authorization code flow with PKCE for [client_type] integrating with [provider].

# Security Target
- Token Storage: [storage]

# Directives
1. **Cryptographic Proof Key**: Generate code verifier (RFC 7636) and SHA-256 code challenge with secure random entropy.
2. **Token Exchange & Validation**: Verify id_token JWT signatures, claims, expiry, audience, and nonce integrity.
3. **Silent Refresh & Revocation**: Implement single-use refresh token rotation with theft detection.
4. **Compilable Code**: Deliver full, idiomatic Kotlin or TypeScript implementation without mock shortcuts.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_redis_cache_invalidation",
            title = "Distributed Redis Caching & Invalidation Architecture",
            category = TemplateCategory.CODING,
            shortDescription = "Eliminate cache stampede and stale reads using cache-aside, locks, and probabilistic early expiry.",
            rolePersona = "Senior Database & Reliability Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Redis", "Caching", "Performance", "Distributed Systems"),
            structureSteps = listOf(
                "Cache Hierarchy",
                "Stampede Prevention",
                "Invalidation Strategy",
                "Monitoring & Eviction"
            ),
            variables = listOf(
                TemplateVariable("workload", "Workload Characterization", "High-read ecommerce product catalog (98% read, 2% write)", "Workload"),
                TemplateVariable("ttl_strategy", "TTL & Refresh Model", "Probabilistic early expiration (XFetch algorithm) with 15-min base TTL", "TTL rules"),
                TemplateVariable("data_store", "Primary Data Store", "PostgreSQL with connection pooling", "Source of truth")
            ),
            templateBody = """
# Role
You are a Senior Systems Architect and Reliability Engineer. Formulate a bulletproof distributed Redis caching layer for [workload] backed by [data_store].

# Invalidation & Expiration Parameters
- TTL Strategy: [ttl_strategy]

# Directives
1. **Cache Stampede Prevention**: Implement distributed mutex locking (Redlock) or XFetch probabilistic early recomputation.
2. **Cache-Aside Pattern**: Write robust read-through and write-through cache abstraction code.
3. **Invalidation Topology**: Architect pub/sub or CDC (Debezium) event-driven invalidation.
4. **Failover & Circuit Breaking**: Handle Redis cluster downtime gracefully by falling back to primary database with rate limiting.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_docker_k8s_production",
            title = "Production Hardened Docker & Kubernetes Deployment",
            category = TemplateCategory.CODING,
            shortDescription = "Multi-stage distroless Dockerfile with non-root security context and production Helm chart.",
            rolePersona = "Principal Cloud DevOps & SRE Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Kubernetes", "Docker", "DevOps", "Containers"),
            structureSteps = listOf(
                "Multi-Stage Build",
                "Security Context & Distroless",
                "K8s Deployment & HPA",
                "Probes & Budgets"
            ),
            variables = listOf(
                TemplateVariable("app_stack", "Application Technology", "Kotlin Ktor Microservice on JDK 21", "e.g. Go, Node, Rust"),
                TemplateVariable("traffic", "Traffic & Scale Parameters", "10,000 req/sec with auto-scaling between 3 and 25 pods", "Traffic"),
                TemplateVariable("cloud", "Target Cloud Provider", "AWS EKS with VPC CNI and IAM Roles for Service Accounts (IRSA)", "Cloud")
            ),
            templateBody = """
# Role
You are a Principal Cloud DevOps & Site Reliability Engineer. Deliver an enterprise-grade, CIS-benchmark compliant containerization and Kubernetes manifest for [app_stack] running on [cloud].

# Operational Scale
- Traffic Target: [traffic]

# Directives
1. **Hardened Multi-Stage Dockerfile**: Use Chainguard or Google distroless base, non-root user (UID 10001), no shell, minimal layers.
2. **Kubernetes Deployment Manifest**: Include resource requests/limits, readiness/liveness/startup probes, read-only root filesystem.
3. **Horizontal Pod Autoscaler (HPA)**: Configure CPU/Memory thresholds with custom scale-down stabilization windows.
4. **PodDisruptionBudget & NetworkPolicy**: Guarantee zero-downtime rolling updates and egress traffic restrictions.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_sql_window_optimization",
            title = "Complex SQL Window Function & Query Tuning",
            category = TemplateCategory.CODING,
            shortDescription = "Refactor slow correlated subqueries into lightning-fast window functions with optimal B-Tree indexing.",
            rolePersona = "Staff Database Performance Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("SQL", "PostgreSQL", "Query Optimization", "Performance"),
            structureSteps = listOf(
                "Query Plan Analysis",
                "Window Framing",
                "Index Optimization",
                "Benchmarking"
            ),
            variables = listOf(
                TemplateVariable("rdbms", "Database Engine", "PostgreSQL 16 Enterprise", "e.g. PostgreSQL, MySQL 8, Snowflake"),
                TemplateVariable("query_objective", "Analytical Objective", "Calculate 30-day rolling customer retention and cohort churn", "Objective"),
                TemplateVariable("table_size", "Table Dimensions", "Transactions table with 45 million rows", "Table scale")
            ),
            templateBody = """
# Role
You are a Staff Database Performance Engineer. Optimize an analytical query targeting [query_objective] on [rdbms] across [table_size].

# Directives
1. **EXPLAIN ANALYZE Breakdown**: Dissect cost estimates, sequential scans, sort buffers, and hash joins.
2. **Refactored SQL Query**: Implement optimal PARTITION BY, ORDER BY, and frame clauses (ROWS BETWEEN ...).
3. **Index Strategy**: Provide precise composite, partial, or covering index DDL to facilitate index-only scans.
4. **Execution Guarantees**: Demonstrate time complexity reduction from O(N^2) to O(N log N).
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_concurrency_lockfree",
            title = "Multi-Threaded Lock-Free Concurrent Data Structure",
            category = TemplateCategory.CODING,
            shortDescription = "Design high-throughput thread-safe data structures using atomic primitives and memory barriers.",
            rolePersona = "Senior Systems Software Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Concurrency", "Lock-Free", "Atomics", "Performance"),
            structureSteps = listOf(
                "Memory Model Analysis",
                "CAS Loop Design",
                "ABA Problem Mitigation",
                "Stress Verification"
            ),
            variables = listOf(
                TemplateVariable("language", "Language / Platform", "Java / Kotlin using VarHandle & AtomicReferenceFieldUpdater", "e.g. C++20, Rust, Kotlin"),
                TemplateVariable("data_structure", "Data Structure Target", "Lock-Free MPSC (Multi-Producer Single-Consumer) Ring Buffer", "Structure"),
                TemplateVariable("concurrency_level", "Thread Contention", "64 concurrent producer threads, 1 consumer", "Contention")
            ),
            templateBody = """
# Role
You are a Senior Systems Software Engineer specializing in low-latency concurrent algorithms. Design a lock-free [data_structure] in [language] under [concurrency_level].

# Directives
1. **Memory Ordering & Barriers**: Explain Acquire-Release vs Sequentially Consistent semantics for this algorithm.
2. **Compare-And-Swap (CAS) Mechanics**: Implement progress guarantees (lock-freedom / wait-freedom).
3. **ABA Mitigation**: Address pointer recycling and generation tagging.
4. **Compilable Code**: Supply fully commented, compilable source code with boundary assertions.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_regex_lexer_grammar",
            title = "Deep RegEx Parser & Lexical Tokenizer Grammar",
            category = TemplateCategory.CODING,
            shortDescription = "Craft bulletproof, catastrophic-backtracking-safe regular expressions and lexer tokenizers.",
            rolePersona = "Compiler Construction Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Regex", "Compilers", "Parsing", "Lexer"),
            structureSteps = listOf(
                "Grammar Formulation",
                "Backtracking Elimination",
                "Lookaround Logic",
                "Tokenizer Code"
            ),
            variables = listOf(
                TemplateVariable("input_format", "Grammar / DSL Target", "Mathematical expressions with scientific notation, variables, and nested functions", "Target"),
                TemplateVariable("engine", "Regex Flavor", "Java / Kotlin (java.util.regex) and PCRE2", "Engine"),
                TemplateVariable("safety", "ReDoS Mitigation", "Zero exponential or polynomial catastrophic backtracking", "Safety constraints")
            ),
            templateBody = """
# Role
You are a Compiler Construction Specialist and Formal Languages Expert. Construct a catastrophic-backtracking-proof regular expression parser and lexer for [input_format] using [engine].

# Safety Requirements
- Backtracking Defense: [safety]

# Directives
1. **Atomic Groups & Possessive Quantifiers**: Eliminate nested quantifiers to guarantee O(N) linear time parsing.
2. **Exhaustive Regex Breakdown**: Explain every token, lookahead, lookbehind, and capture group.
3. **Edge Case Test Matrix**: Provide 10 valid inputs and 10 malicious pathological inputs verifying ReDoS resilience.
4. **Lexer Implementation**: Provide runnable tokenizer code converting input strings into typed tokens.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_accessibility_wcag",
            title = "Full WCAG 2.2 AA Accessibility & Screen Reader Audit",
            category = TemplateCategory.CODING,
            shortDescription = "Audit UI components for screen readers, focus traps, semantic ARIA roles, and touch targets.",
            rolePersona = "Principal Accessibility (A11y) Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Accessibility", "WCAG", "A11y", "Compose"),
            structureSteps = listOf(
                "Semantic Tree Audit",
                "Touch Target & Contrast",
                "Focus Trapping",
                "TalkBack / VoiceOver Testing"
            ),
            variables = listOf(
                TemplateVariable("ui_framework", "UI Framework", "Jetpack Compose (Android) & HTML5/React", "e.g. Compose, React, Flutter"),
                TemplateVariable("component", "Target UI Component", "Complex multi-step modal checkout sheet with form fields and error toasts", "Component"),
                TemplateVariable("compliance", "Compliance Standard", "WCAG 2.2 Level AA and Section 508", "Standards")
            ),
            templateBody = """
# Role
You are a Principal Digital Accessibility (A11y) Architect. Conduct an exhaustive accessibility audit and remediation for [component] built with [ui_framework] against [compliance].

# Directives
1. **Screen Reader Semantic Tree**: Ensure meaningful content descriptions, role semantics, and live region announcements.
2. **Keyboard & Switch Navigation**: Guarantee non-trapped focus orders, visible focus indicators, and escape shortcuts.
3. **Physical & Visual Metrics**: Verify 48x48dp minimum touch targets and 4.5:1 text contrast ratios.
4. **Remediated Code**: Provide complete accessible UI component code with state-driven announcements.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_ci_cd_hardening",
            title = "Enterprise Hardened GitHub Actions CI/CD Pipeline",
            category = TemplateCategory.CODING,
            shortDescription = "Secure pipeline with OIDC AWS authentication, dependency vulnerability scanning, and artifact signing.",
            rolePersona = "DevSecOps Lead Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("CI/CD", "GitHub Actions", "DevSecOps", "Security"),
            structureSteps = listOf(
                "Threat Assessment",
                "OIDC Cloud Authentication",
                "Static Security Scanning",
                "Provenance & Signing"
            ),
            variables = listOf(
                TemplateVariable("target_repo", "Repository Type", "Android Multi-Module Gradle App with KSP and Compose", "e.g. Android, Go, Node"),
                TemplateVariable("cloud_target", "Deployment Cloud", "AWS S3 / Google Play Developer Console", "Target"),
                TemplateVariable("security_tools", "Security Scanners", "Trivy, Semgrep, and Sigstore/Cosign for SLSA Level 3 provenance", "Tools")
            ),
            templateBody = """
# Role
You are an Enterprise DevSecOps Lead Architect. Formulate an air-tight, hardened GitHub Actions CI/CD workflow for [target_repo] deploying to [cloud_target].

# Tooling Suite
- Security Scanners: [security_tools]

# Directives
1. **OIDC Zero-Secret Authentication**: Replace static long-lived API tokens with short-lived STS role credentials.
2. **Pipeline Hygiene**: Lock actions to full immutable commit SHAs; enforce minimal permissions: contents: read.
3. **Automated Gateways**: Embed SAST vulnerability scanning, unit testing with test coverage thresholds, and license audits.
4. **Complete YAML File**: Deliver a fully copy-pasteable, valid .github/workflows/deploy.yml.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_zero_downtime_migration",
            title = "Zero-Downtime Database Schema Migration",
            category = TemplateCategory.CODING,
            shortDescription = "Blue/Green schema migration avoiding table locks and replication lag.",
            rolePersona = "Database Reliability Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Database", "Migration", "PostgreSQL"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("db", "Database", "PostgreSQL 16", "Engine"),
                TemplateVariable("change", "Schema Change", "Splitting user names into first/last", "Change")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Zero-Downtime Database Schema Migration focusing on [db].

# Constraints
- Key Target: [change]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_websocket_realtime",
            title = "High-Throughput WebSocket Protocol & Sync",
            category = TemplateCategory.CODING,
            shortDescription = "Resilient WebSocket sync with heartbeats and reconnect backoff.",
            rolePersona = "Network Protocol Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("WebSocket", "Realtime", "Protocols"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("platform", "Platform", "Android Coroutines & Ktor", "Stack"),
                TemplateVariable("concurrency", "Scale", "50,000 concurrent sockets", "Load")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for High-Throughput WebSocket Protocol & Sync focusing on [platform].

# Constraints
- Key Target: [concurrency]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_typescript_generics",
            title = "Advanced TypeScript Type-Level Gymnastics",
            category = TemplateCategory.CODING,
            shortDescription = "Compile-time type-safe schemas, mapped types, and inference.",
            rolePersona = "Principal TypeScript Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("TypeScript", "Generics", "TypeSystem"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("goal", "Goal", "Type-safe SQL query builder", "Objective"),
                TemplateVariable("version", "TS Version", "TypeScript 5.5 Strict", "Version")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Advanced TypeScript Type-Level Gymnastics focusing on [goal].

# Constraints
- Key Target: [version]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_bash_automation",
            title = "POSIX-Compliant Defensive Shell Script",
            category = TemplateCategory.CODING,
            shortDescription = "Defensive Bash scripting with strict mode, signal traps, and logging.",
            rolePersona = "Linux Systems Administrator",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Bash", "Linux", "DevOps"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("task", "Script Task", "Database backup with GPG and S3 sync", "Task"),
                TemplateVariable("safeties", "Safeties", "set -euo pipefail and traps", "Safeties")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for POSIX-Compliant Defensive Shell Script focusing on [task].

# Constraints
- Key Target: [safeties]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_rate_limiter_circuit",
            title = "Distributed Rate Limiter & Circuit Breaker",
            category = TemplateCategory.CODING,
            shortDescription = "Redis sliding window rate limiting and fault tolerance circuit breakers.",
            rolePersona = "SRE & Backend Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("RateLimiting", "CircuitBreaker", "Redis"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("limit", "Rate Limit", "1000 req/min with burst of 50", "Limit"),
                TemplateVariable("service", "Target Service", "Stripe payment webhook endpoint", "Service")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Distributed Rate Limiter & Circuit Breaker focusing on [limit].

# Constraints
- Key Target: [service]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_offline_first_crdt",
            title = "Offline-First Mobile Sync Engine with CRDTs",
            category = TemplateCategory.CODING,
            shortDescription = "Conflict-free replicated data types for real-time mobile offline sync.",
            rolePersona = "Mobile Systems Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Mobile", "OfflineFirst", "CRDT"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("entity", "Sync Entity", "Collaborative note markdown document", "Entity"),
                TemplateVariable("network", "Network Mode", "Intermittent peer-to-peer and cloud relay", "Network")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Offline-First Mobile Sync Engine with CRDTs focusing on [entity].

# Constraints
- Key Target: [network]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_terraform_modular_iac",
            title = "Modular Terraform Infrastructure-as-Code",
            category = TemplateCategory.CODING,
            shortDescription = "Reusable, hardened Terraform modules with policy-as-code validation.",
            rolePersona = "Cloud Infrastructure Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Terraform", "IaC", "AWS"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("infra", "Infrastructure Scope", "Multi-AZ VPC with EKS cluster and RDS Aurora", "Scope"),
                TemplateVariable("security", "Compliance", "SOC2 and CIS Benchmark compliance", "Security")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Modular Terraform Infrastructure-as-Code focusing on [infra].

# Constraints
- Key Target: [security]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_grpc_protobuf_streaming",
            title = "High-Performance gRPC Protobuf Streaming",
            category = TemplateCategory.CODING,
            shortDescription = "Bi-directional streaming gRPC interfaces with deadline propagation.",
            rolePersona = "High-Performance Systems Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("gRPC", "Protobuf", "RPC"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("service", "Service Boundary", "Financial ticker telemetry feed", "Service"),
                TemplateVariable("latency", "SLA", "Sub-10ms p99 latency", "SLA")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for High-Performance gRPC Protobuf Streaming focusing on [service].

# Constraints
- Key Target: [latency]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_elasticsearch_cluster_tuning",
            title = "Elasticsearch Cluster & Mapping Tuning",
            category = TemplateCategory.CODING,
            shortDescription = "Optimize search latency, custom analyzers, and sharding strategies.",
            rolePersona = "Search Engine Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Elasticsearch", "Search", "Lucene"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("doc_count", "Index Volume", "100 million ecommerce documents", "Volume"),
                TemplateVariable("query_type", "Query Type", "Multi-match fuzzy search with facet aggregation", "Query")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Elasticsearch Cluster & Mapping Tuning focusing on [doc_count].

# Constraints
- Key Target: [query_type]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_functional_monadic_error",
            title = "Functional Error Handling & Monadic Result",
            category = TemplateCategory.CODING,
            shortDescription = "Eliminate exceptions using sealed Result classes and monadic chaining.",
            rolePersona = "Functional Programming Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Functional", "ErrorHandling", "Kotlin"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("language", "Language", "Kotlin 2.0 with Arrow-kt or sealed interfaces", "Language"),
                TemplateVariable("domain", "Domain Logic", "Multi-step payment authorization and debit", "Domain")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Functional Error Handling & Monadic Result focusing on [language].

# Constraints
- Key Target: [domain]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_web_vitals_optimization",
            title = "Core Web Vitals & Frontend Performance",
            category = TemplateCategory.CODING,
            shortDescription = "Eliminate layout shifts (CLS), optimize LCP and interaction to next paint.",
            rolePersona = "Frontend Performance Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("WebPerformance", "LCP", "CoreWebVitals"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("app", "Frontend App", "Next.js 14 SSR ecommerce storefront", "App"),
                TemplateVariable("metric", "Target Metric", "LCP under 1.2s and CLS under 0.05", "Metric")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Core Web Vitals & Frontend Performance focusing on [app].

# Constraints
- Key Target: [metric]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_kafka_partition_rebalance",
            title = "Kafka Topic Partitioning & Rebalance Hygiene",
            category = TemplateCategory.CODING,
            shortDescription = "Optimize consumer group partitions, lag monitoring, and offset commits.",
            rolePersona = "Data Streaming Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Kafka", "Streaming", "Messaging"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("topics", "Topic Shape", "128 partitions with keyed user ID ordering", "Topics"),
                TemplateVariable("lag_limit", "Lag SLA", "Zero poison-pill consumer death spirals", "Lag")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Kafka Topic Partitioning & Rebalance Hygiene focusing on [topics].

# Constraints
- Key Target: [lag_limit]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_openapi_spec_mock_generator",
            title = "OpenAPI 3.1 Contract & Mock Server Engine",
            category = TemplateCategory.CODING,
            shortDescription = "Contract-first API specification with automated schema validation.",
            rolePersona = "API Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("OpenAPI", "Swagger", "ContractTesting"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("api_domain", "Domain", "Healthcare telemedicine appointment API", "Domain"),
                TemplateVariable("auth", "Security Scheme", "OAuth2 Bearer with JWT scopes", "Auth")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for OpenAPI 3.1 Contract & Mock Server Engine focusing on [api_domain].

# Constraints
- Key Target: [auth]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_e2e_encryption_protocol",
            title = "End-to-End Encryption & Key Exchange Protocol",
            category = TemplateCategory.CODING,
            shortDescription = "Signal-protocol style double ratchet key exchange and forward secrecy.",
            rolePersona = "Cryptographic Protocol Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Cryptography", "E2EE", "Security"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("clients", "Endpoints", "Mobile to mobile messaging app", "Clients"),
                TemplateVariable("cipher", "Cipher Suite", "X3DH key agreement and Double Ratchet AES-GCM", "Cipher")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for End-to-End Encryption & Key Exchange Protocol focusing on [clients].

# Constraints
- Key Target: [cipher]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_compose_recomposition_audit",
            title = "Jetpack Compose Recomposition & Stability Audit",
            category = TemplateCategory.CODING,
            shortDescription = "Diagnose unstable lambdas, remember derivedStateOf, and layout phases.",
            rolePersona = "Staff Android Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Android", "JetpackCompose", "Performance"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("screen", "Complex Screen", "Animated virtualized feed with interactive cards", "Screen"),
                TemplateVariable("issue", "Observed Jank", "Frame drops during fast scrolling due to unstable state", "Issue")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Jetpack Compose Recomposition & Stability Audit focusing on [screen].

# Constraints
- Key Target: [issue]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_swift_actor_concurrency",
            title = "Swift 6 Actors & Structured Concurrency",
            category = TemplateCategory.CODING,
            shortDescription = "Eliminate data races with sendable types and global actor isolation.",
            rolePersona = "Principal iOS Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Swift", "iOS", "Concurrency"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("module", "Module", "Local offline cache database synchronizer", "Module"),
                TemplateVariable("concurrency_mode", "Swift Version", "Swift 6 strict concurrency checks", "Mode")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Swift 6 Actors & Structured Concurrency focusing on [module].

# Constraints
- Key Target: [concurrency_mode]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_binary_protocol_decompilation",
            title = "Binary Decompilation & Reverse Engineering",
            category = TemplateCategory.CODING,
            shortDescription = "Analyze proprietary network packets and reverse-engineer structures.",
            rolePersona = "Reverse Engineering Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("ReverseEngineering", "Binary", "Security"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("target", "Binary Target", "Proprietary IoT BLE sensor telemetry packet", "Target"),
                TemplateVariable("tooling", "Analysis Tool", "Wireshark, Ghidra, and Kaitai Struct", "Tools")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Binary Decompilation & Reverse Engineering focusing on [target].

# Constraints
- Key Target: [tooling]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_hermetic_mock_testing",
            title = "Hermetic Mocking & Dependency Inversion Tests",
            category = TemplateCategory.CODING,
            shortDescription = "Unit test isolation with fakes, stubs, and zero brittle mocks.",
            rolePersona = "Software Quality Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Testing", "UnitTests", "CleanCode"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("service", "Service Under Test", "Billing processor with stripe and fraud checks", "Service"),
                TemplateVariable("strategy", "Test Strategy", "In-memory test doubles with contract verification", "Strategy")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Hermetic Mocking & Dependency Inversion Tests focusing on [service].

# Constraints
- Key Target: [strategy]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_serverless_cold_start",
            title = "AWS Lambda Serverless Cold-Start Mitigation",
            category = TemplateCategory.CODING,
            shortDescription = "Optimize container initialization, SnapStart, and bundle sizes.",
            rolePersona = "Serverless Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Serverless", "AWSLambda", "Optimization"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("runtime", "Runtime", "JVM 21 on AWS Graviton3", "Runtime"),
                TemplateVariable("target_latency", "Target Cold Start", "Under 250ms cold invocation latency", "Latency")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for AWS Lambda Serverless Cold-Start Mitigation focusing on [runtime].

# Constraints
- Key Target: [target_latency]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_graphql_dataloader_nplus1",
            title = "GraphQL DataLoader N+1 Query Elimination",
            category = TemplateCategory.CODING,
            shortDescription = "Batch and cache database queries across nested GraphQL resolvers.",
            rolePersona = "Backend Platform Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("GraphQL", "DataLoader", "Optimization"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("entity_graph", "Graph Schema", "Post -> Authors -> Comments -> Reactions", "Schema"),
                TemplateVariable("orm", "Persistence Layer", "Hibernate JPA / Prisma ORM", "ORM")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for GraphQL DataLoader N+1 Query Elimination focusing on [entity_graph].

# Constraints
- Key Target: [orm]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_feature_flag_canary",
            title = "Progressive Feature Flag & Canary Rollout",
            category = TemplateCategory.CODING,
            shortDescription = "Risk-mitigated release strategies with sticky user cohort hashing.",
            rolePersona = "Release Engineering Lead",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("FeatureFlags", "Canary", "DevOps"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("feature", "Feature Scope", "New machine-learning ranking algorithm", "Feature"),
                TemplateVariable("rollout", "Stages", "Internal 1%, Beta 5%, Public 20%, 50%, 100%", "Stages")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Progressive Feature Flag & Canary Rollout focusing on [feature].

# Constraints
- Key Target: [rollout]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_cors_csp_hardening",
            title = "HTTP Headers, CSP & CORS Hardening",
            category = TemplateCategory.CODING,
            shortDescription = "Strict Content-Security-Policy and cross-origin resource defenses.",
            rolePersona = "Web Application Security Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("WebSecurity", "CSP", "CORS"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("app_domain", "Web Application", "Single Page App with third-party payment widgets", "App"),
                TemplateVariable("directive", "CSP Strategy", "Nonce-based script-src with strict-dynamic", "Directive")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for HTTP Headers, CSP & CORS Hardening focusing on [app_domain].

# Constraints
- Key Target: [directive]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_rust_borrow_checker_idioms",
            title = "Rust Memory Safety & Zero-Cost Abstractions",
            category = TemplateCategory.CODING,
            shortDescription = "Navigate lifetime annotations, interior mutability, and unsafe boundaries.",
            rolePersona = "Staff Rust Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Rust", "SystemsProgramming", "MemorySafety"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("algorithm", "Algorithm Target", "Custom arena memory allocator with cyclic references", "Algorithm"),
                TemplateVariable("safety_level", "Safety Mandate", "100% safe Rust or verified unsafe invariants", "Safety")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Rust Memory Safety & Zero-Cost Abstractions focusing on [algorithm].

# Constraints
- Key Target: [safety_level]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_go_worker_pool_channels",
            title = "Idiomatic Go Worker Pool & Channel Orchestration",
            category = TemplateCategory.CODING,
            shortDescription = "Graceful context cancellation, worker pools, and fan-out/fan-in.",
            rolePersona = "Staff Go Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Golang", "Concurrency", "WorkerPool"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("job_type", "Job Workload", "Image thumbnail processing and S3 upload pipeline", "Workload"),
                TemplateVariable("workers", "Concurrency Pool", "50 worker goroutines with backpressure channel", "Pool")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Idiomatic Go Worker Pool & Channel Orchestration focusing on [job_type].

# Constraints
- Key Target: [workers]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_python_asyncio_event_loop",
            title = "Python AsyncIO High-Throughput Optimization",
            category = TemplateCategory.CODING,
            shortDescription = "Non-blocking event loop tuning, uvloop, and thread pool delegation.",
            rolePersona = "Python Performance Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Python", "AsyncIO", "Performance"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("service", "Microservice", "FastAPI async proxy streaming LLM responses", "Service"),
                TemplateVariable("concurrency", "Throughput", "5,000 concurrent async client connections", "Scale")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Python AsyncIO High-Throughput Optimization focusing on [service].

# Constraints
- Key Target: [concurrency]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_fluid_responsive_design_tokens",
            title = "Fluid Responsive Architecture & Design Tokens",
            category = TemplateCategory.CODING,
            shortDescription = "Modern responsive typography and layout using CSS clamp and variables.",
            rolePersona = "Design Systems Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("CSS", "DesignSystems", "Responsive"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("design_system", "Design System Target", "Enterprise dashboard with dark/light mode tokens", "Target"),
                TemplateVariable("breakpoints", "Viewport Support", "Mobile 360px to 4K Ultrawide 3840px", "Viewports")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Fluid Responsive Architecture & Design Tokens focusing on [design_system].

# Constraints
- Key Target: [breakpoints]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_iot_low_power_firmware",
            title = "Low-Power Embedded Firmware Protocol for IoT",
            category = TemplateCategory.CODING,
            shortDescription = "Ultra-low power sleep cycles, brownout detection, and BLE GATT.",
            rolePersona = "Embedded Systems Engineer",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Embedded", "IoT", "Firmware"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("microcontroller", "Hardware MCU", "ESP32-S3 or Nordic nRF52840", "MCU"),
                TemplateVariable("power_budget", "Battery Budget", "5-year lifespan on a single CR2032 coin cell", "Budget")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Low-Power Embedded Firmware Protocol for IoT focusing on [microcontroller].

# Constraints
- Key Target: [power_budget]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_opentelemetry_distributed_tracing",
            title = "OpenTelemetry Distributed Tracing Instrumentation",
            category = TemplateCategory.CODING,
            shortDescription = "Context propagation across async boundaries, spans, and tail sampling.",
            rolePersona = "Observability Architect",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("OpenTelemetry", "Tracing", "Monitoring"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("services", "Distributed Mesh", "Go gateway -> Java billing -> Python AI engine", "Mesh"),
                TemplateVariable("sampling", "Sampling Policy", "Probabilistic 5% base + 100% on HTTP 5xx errors", "Sampling")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for OpenTelemetry Distributed Tracing Instrumentation focusing on [services].

# Constraints
- Key Target: [sampling]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_monorepo_turborepo_caching",
            title = "Turborepo & Nx Monorepo Build Cache Optimization",
            category = TemplateCategory.CODING,
            shortDescription = "Hermetic build pipelines, remote artifact caching, and dependency graphs.",
            rolePersona = "Platform DX Lead",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Monorepo", "Turborepo", "BuildTools"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("workspaces", "Workspace Scale", "40 packages (mobile, web, backend, shared UI)", "Scale"),
                TemplateVariable("ci_target", "Build Speed Target", "Under 3 minutes warm build via remote cache", "Target")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Turborepo & Nx Monorepo Build Cache Optimization focusing on [workspaces].

# Constraints
- Key Target: [ci_target]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        ),

        PromptTemplate(
            id = "code_big_o_algorithmic_selection",
            title = "Algorithmic Big-O Tuning & Data Structure Selection",
            category = TemplateCategory.CODING,
            shortDescription = "Refactor critical compute paths from O(N^2) to amortized O(1) or O(log N).",
            rolePersona = "Senior Algorithms Specialist",
            recommendedStyle = EnhanceStyle.CODING,
            tags = listOf("Algorithms", "DataStructures", "Performance"),
            structureSteps = listOf(
                "Context & Problem Scope",
                "Theoretical & Architecture Principles",
                "Failure Safeguards & Trade-offs",
                "Production Implementation"
            ),
            variables = listOf(
                TemplateVariable("hotspot", "Compute Bottleneck", "Real-time spatial collision detection in 2D grid", "Hotspot"),
                TemplateVariable("constraints", "Hardware Limit", "60 FPS rendering budget (16.6ms frame time)", "Limit")
            ),
            templateBody = """
# Objective
Formulate an authoritative, production-grade technical solution for Algorithmic Big-O Tuning & Data Structure Selection focusing on [hotspot].

# Constraints
- Key Target: [constraints]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling.
            """.trimIndent()
        )
    )
}
