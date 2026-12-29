#!/usr/bin/env python3
"""
Populates each of the 10 template files in app/src/main/java/com/example/data/templates/
with 40 rich, production-grade templates each, ensuring exactly 50 per category (500 total).
"""

import os
import re

TEMPLATES_DIR = "/app/applet/app/src/main/java/com/example/data/templates"

def build_template_code(t, cat_enum):
    tid, title, desc, persona, style_str, tags, steps, vars_list, body = t
    
    tags_code = ", ".join(f'"{x}"' for x in tags)
    steps_code = ",\n                ".join(f'"{x}"' for x in steps)
    vars_code = ",\n                ".join(
        f'TemplateVariable("{v[0]}", "{v[1]}", "{v[2]}", "{v[3]}")'
        for v in vars_list
    )
    
    # We escape $ for Kotlin multi-line strings
    escaped_body = body.strip().replace("$", "\\$")

    return f"""        PromptTemplate(
            id = "{tid}",
            title = "{title}",
            category = {cat_enum},
            shortDescription = "{desc}",
            rolePersona = "{persona}",
            recommendedStyle = {style_str},
            tags = listOf({tags_code}),
            structureSteps = listOf(
                {steps_code}
            ),
            variables = listOf(
                {vars_code}
            ),
            templateBody = \"\"\"
{escaped_body}
            \"\"\".trimIndent()
        )"""

def append_to_file(filename, cat_enum, templates_list):
    path = os.path.join(TEMPLATES_DIR, filename)
    with open(path, "r", encoding="utf-8") as f:
        content = f.read()

    existing_ids = set(re.findall(r'id\s*=\s*"([^"]+)"', content))
    print(f"[{filename}] Existing count: {len(existing_ids)}")
    
    needed = 50 - len(existing_ids)
    if needed <= 0:
        print(f"[{filename}] Already has {len(existing_ids)} templates.")
        return

    to_add = [t for t in templates_list if t[0] not in existing_ids][:needed]
    print(f"[{filename}] Appending {len(to_add)} templates...")

    blocks = [build_template_code(t, cat_enum) for t in to_add]
    code_to_insert = ",\n\n" + ",\n\n".join(blocks)

    match = re.search(r'(\n\s*\)\s*\n\})', content)
    if not match:
        match = re.search(r'(\n\s*\)\s*)', content)

    if match:
        idx = match.start(1)
        new_content = content[:idx] + code_to_insert + content[idx:]
        with open(path, "w", encoding="utf-8") as f:
            f.write(new_content)
        print(f"[{filename}] Saved! New count: {len(existing_ids) + len(to_add)}")
    else:
        print(f"[{filename}] ERROR: Could not find list closing parenthesis.")

# ==============================================================================
# 1. CODING TEMPLATES (40 items)
# ==============================================================================
coding_templates = [
    ("code_microservices_event", "Event-Driven Microservices Blueprint",
     "Architect scalable decoupled microservices using Kafka or RabbitMQ event streams.",
     "Principal Distributed Systems Architect", "EnhanceStyle.CODING",
     ["Architecture", "Microservices", "Event-Driven", "Kafka"],
     ["Domain Boundary Analysis", "Event Taxonomy & Schema", "Idempotency & Dead Letter Handling", "Observability Protocol"],
     [("domain", "Business Domain", "Order Processing & Inventory Fulfillment", "e.g. Payments, Logistics"),
      ("event_bus", "Messaging Infrastructure", "Apache Kafka with Avro Schema Registry", "e.g. Kafka, RabbitMQ, SQS"),
      ("requirements", "Consistency Model", "Eventual consistency with Saga choreography and outbox pattern", "Constraints")],
     """# Role & Architectural Objective
You are a Principal Distributed Systems Architect. Formulate an end-to-end event-driven microservices architecture blueprint for [domain].

# Technical Constraints
- Messaging Engine: [event_bus]
- Consistency Strategy: [requirements]

# Architectural Directives
1. **Domain Event Topology**: Identify domain events, producer/consumer topologies, and schema evolution rules.
2. **Resilience & Transactional Integrity**: Specify Transactional Outbox pattern, idempotency keys, and dead-letter queue recovery.
3. **Failure Scenarios**: Address partial network partitions, consumer backpressure, and replay mechanisms.
4. **Code Implementation**: Provide production-ready producer and consumer code with defensive retry logic."""),

    ("code_graphql_federation", "GraphQL Schema & Apollo Federation Blueprint",
     "Compose multiple microservice subgraphs into a unified federated GraphQL gateway.",
     "Staff API Platform Engineer", "EnhanceStyle.CODING",
     ["GraphQL", "Apollo Federation", "API Gateway", "Schema"],
     ["Subgraph Boundary Definition", "Entity & Key Resolution", "N+1 Query Batching", "Gateway Deployment"],
     [("entity", "Core Entity to Federate", "User, Account, and BillingSubscription", "e.g. Product, Order"),
      ("subgraphs", "Participating Services", "AuthService, BillingService, and NotificationService", "Services"),
      ("auth", "Auth Context Propagation", "JWT bearer token with delegated claim headers", "Auth strategy")],
     """# Role
You are a Staff API Platform Engineer. Formulate a complete federated GraphQL architecture for [entity] across [subgraphs].

# Authentication Context
- Context Strategy: [auth]

# Implementation Requirements
1. **Federated SDL Schema**: Provide schema definition language (SDL) with @key, @extends, and @requires directives.
2. **Subgraph Resolver Code**: Write concrete resolver implementations resolving reference entities hermetically.
3. **Performance & N+1 Prevention**: Implement DataLoader batching for cross-subgraph foreign entity resolution.
4. **Error & Partial Failure**: Handle downstream subgraph timeouts gracefully with nullable union fallbacks."""),

    ("code_oauth2_pkce", "OAuth 2.1 & PKCE Authentication Engine",
     "Zero-trust mobile and SPA authentication implementation with PKCE and token rotation.",
     "Principal Identity & Security Architect", "EnhanceStyle.CODING",
     ["Security", "OAuth2", "PKCE", "Auth"],
     ["Threat Modeling", "Authorization Code Flow with PKCE", "Secure Token Storage", "Refresh Rotation"],
     [("client_type", "Client Type", "Android Kotlin Mobile App & React SPA", "e.g. Android Native, iOS, Web SPA"),
      ("provider", "IdP Platform", "Google Identity & OIDC Keycloak Provider", "e.g. Auth0, Keycloak, Firebase"),
      ("storage", "Secure Keystore Target", "Android EncryptedSharedPreferences / iOS Keychain", "Storage")],
     """# Role
You are a Principal Identity & Cryptographic Security Architect. Construct an impenetrable OAuth 2.1 authorization code flow with PKCE for [client_type] integrating with [provider].

# Security Target
- Token Storage: [storage]

# Directives
1. **Cryptographic Proof Key**: Generate code verifier (RFC 7636) and SHA-256 code challenge with secure random entropy.
2. **Token Exchange & Validation**: Verify id_token JWT signatures, claims, expiry, audience, and nonce integrity.
3. **Silent Refresh & Revocation**: Implement single-use refresh token rotation with theft detection.
4. **Compilable Code**: Deliver full, idiomatic Kotlin or TypeScript implementation without mock shortcuts."""),

    ("code_redis_cache_invalidation", "Distributed Redis Caching & Invalidation Architecture",
     "Eliminate cache stampede and stale reads using cache-aside, locks, and probabilistic early expiry.",
     "Senior Database & Reliability Engineer", "EnhanceStyle.CODING",
     ["Redis", "Caching", "Performance", "Distributed Systems"],
     ["Cache Hierarchy", "Stampede Prevention", "Invalidation Strategy", "Monitoring & Eviction"],
     [("workload", "Workload Characterization", "High-read ecommerce product catalog (98% read, 2% write)", "Workload"),
      ("ttl_strategy", "TTL & Refresh Model", "Probabilistic early expiration (XFetch algorithm) with 15-min base TTL", "TTL rules"),
      ("data_store", "Primary Data Store", "PostgreSQL with connection pooling", "Source of truth")],
     """# Role
You are a Senior Systems Architect and Reliability Engineer. Formulate a bulletproof distributed Redis caching layer for [workload] backed by [data_store].

# Invalidation & Expiration Parameters
- TTL Strategy: [ttl_strategy]

# Directives
1. **Cache Stampede Prevention**: Implement distributed mutex locking (Redlock) or XFetch probabilistic early recomputation.
2. **Cache-Aside Pattern**: Write robust read-through and write-through cache abstraction code.
3. **Invalidation Topology**: Architect pub/sub or CDC (Debezium) event-driven invalidation.
4. **Failover & Circuit Breaking**: Handle Redis cluster downtime gracefully by falling back to primary database with rate limiting."""),

    ("code_docker_k8s_production", "Production Hardened Docker & Kubernetes Deployment",
     "Multi-stage distroless Dockerfile with non-root security context and production Helm chart.",
     "Principal Cloud DevOps & SRE Architect", "EnhanceStyle.CODING",
     ["Kubernetes", "Docker", "DevOps", "Containers"],
     ["Multi-Stage Build", "Security Context & Distroless", "K8s Deployment & HPA", "Probes & Budgets"],
     [("app_stack", "Application Technology", "Kotlin Ktor Microservice on JDK 21", "e.g. Go, Node, Rust"),
      ("traffic", "Traffic & Scale Parameters", "10,000 req/sec with auto-scaling between 3 and 25 pods", "Traffic"),
      ("cloud", "Target Cloud Provider", "AWS EKS with VPC CNI and IAM Roles for Service Accounts (IRSA)", "Cloud")],
     """# Role
You are a Principal Cloud DevOps & Site Reliability Engineer. Deliver an enterprise-grade, CIS-benchmark compliant containerization and Kubernetes manifest for [app_stack] running on [cloud].

# Operational Scale
- Traffic Target: [traffic]

# Directives
1. **Hardened Multi-Stage Dockerfile**: Use Chainguard or Google distroless base, non-root user (UID 10001), no shell, minimal layers.
2. **Kubernetes Deployment Manifest**: Include resource requests/limits, readiness/liveness/startup probes, read-only root filesystem.
3. **Horizontal Pod Autoscaler (HPA)**: Configure CPU/Memory thresholds with custom scale-down stabilization windows.
4. **PodDisruptionBudget & NetworkPolicy**: Guarantee zero-downtime rolling updates and egress traffic restrictions."""),

    ("code_sql_window_optimization", "Complex SQL Window Function & Query Tuning",
     "Refactor slow correlated subqueries into lightning-fast window functions with optimal B-Tree indexing.",
     "Staff Database Performance Engineer", "EnhanceStyle.CODING",
     ["SQL", "PostgreSQL", "Query Optimization", "Performance"],
     ["Query Plan Analysis", "Window Framing", "Index Optimization", "Benchmarking"],
     [("rdbms", "Database Engine", "PostgreSQL 16 Enterprise", "e.g. PostgreSQL, MySQL 8, Snowflake"),
      ("query_objective", "Analytical Objective", "Calculate 30-day rolling customer retention and cohort churn", "Objective"),
      ("table_size", "Table Dimensions", "Transactions table with 45 million rows", "Table scale")],
     """# Role
You are a Staff Database Performance Engineer. Optimize an analytical query targeting [query_objective] on [rdbms] across [table_size].

# Directives
1. **EXPLAIN ANALYZE Breakdown**: Dissect cost estimates, sequential scans, sort buffers, and hash joins.
2. **Refactored SQL Query**: Implement optimal PARTITION BY, ORDER BY, and frame clauses (ROWS BETWEEN ...).
3. **Index Strategy**: Provide precise composite, partial, or covering index DDL to facilitate index-only scans.
4. **Execution Guarantees**: Demonstrate time complexity reduction from O(N^2) to O(N log N)."""),

    ("code_concurrency_lockfree", "Multi-Threaded Lock-Free Concurrent Data Structure",
     "Design high-throughput thread-safe data structures using atomic primitives and memory barriers.",
     "Senior Systems Software Engineer", "EnhanceStyle.CODING",
     ["Concurrency", "Lock-Free", "Atomics", "Performance"],
     ["Memory Model Analysis", "CAS Loop Design", "ABA Problem Mitigation", "Stress Verification"],
     [("language", "Language / Platform", "Java / Kotlin using VarHandle & AtomicReferenceFieldUpdater", "e.g. C++20, Rust, Kotlin"),
      ("data_structure", "Data Structure Target", "Lock-Free MPSC (Multi-Producer Single-Consumer) Ring Buffer", "Structure"),
      ("concurrency_level", "Thread Contention", "64 concurrent producer threads, 1 consumer", "Contention")],
     """# Role
You are a Senior Systems Software Engineer specializing in low-latency concurrent algorithms. Design a lock-free [data_structure] in [language] under [concurrency_level].

# Directives
1. **Memory Ordering & Barriers**: Explain Acquire-Release vs Sequentially Consistent semantics for this algorithm.
2. **Compare-And-Swap (CAS) Mechanics**: Implement progress guarantees (lock-freedom / wait-freedom).
3. **ABA Mitigation**: Address pointer recycling and generation tagging.
4. **Compilable Code**: Supply fully commented, compilable source code with boundary assertions."""),

    ("code_regex_lexer_grammar", "Deep RegEx Parser & Lexical Tokenizer Grammar",
     "Craft bulletproof, catastrophic-backtracking-safe regular expressions and lexer tokenizers.",
     "Compiler Construction Specialist", "EnhanceStyle.CODING",
     ["Regex", "Compilers", "Parsing", "Lexer"],
     ["Grammar Formulation", "Backtracking Elimination", "Lookaround Logic", "Tokenizer Code"],
     [("input_format", "Grammar / DSL Target", "Mathematical expressions with scientific notation, variables, and nested functions", "Target"),
      ("engine", "Regex Flavor", "Java / Kotlin (java.util.regex) and PCRE2", "Engine"),
      ("safety", "ReDoS Mitigation", "Zero exponential or polynomial catastrophic backtracking", "Safety constraints")],
     """# Role
You are a Compiler Construction Specialist and Formal Languages Expert. Construct a catastrophic-backtracking-proof regular expression parser and lexer for [input_format] using [engine].

# Safety Requirements
- Backtracking Defense: [safety]

# Directives
1. **Atomic Groups & Possessive Quantifiers**: Eliminate nested quantifiers to guarantee O(N) linear time parsing.
2. **Exhaustive Regex Breakdown**: Explain every token, lookahead, lookbehind, and capture group.
3. **Edge Case Test Matrix**: Provide 10 valid inputs and 10 malicious pathological inputs verifying ReDoS resilience.
4. **Lexer Implementation**: Provide runnable tokenizer code converting input strings into typed tokens."""),

    ("code_accessibility_wcag", "Full WCAG 2.2 AA Accessibility & Screen Reader Audit",
     "Audit UI components for screen readers, focus traps, semantic ARIA roles, and touch targets.",
     "Principal Accessibility (A11y) Engineer", "EnhanceStyle.CODING",
     ["Accessibility", "WCAG", "A11y", "Compose"],
     ["Semantic Tree Audit", "Touch Target & Contrast", "Focus Trapping", "TalkBack / VoiceOver Testing"],
     [("ui_framework", "UI Framework", "Jetpack Compose (Android) & HTML5/React", "e.g. Compose, React, Flutter"),
      ("component", "Target UI Component", "Complex multi-step modal checkout sheet with form fields and error toasts", "Component"),
      ("compliance", "Compliance Standard", "WCAG 2.2 Level AA and Section 508", "Standards")],
     """# Role
You are a Principal Digital Accessibility (A11y) Architect. Conduct an exhaustive accessibility audit and remediation for [component] built with [ui_framework] against [compliance].

# Directives
1. **Screen Reader Semantic Tree**: Ensure meaningful content descriptions, role semantics, and live region announcements.
2. **Keyboard & Switch Navigation**: Guarantee non-trapped focus orders, visible focus indicators, and escape shortcuts.
3. **Physical & Visual Metrics**: Verify 48x48dp minimum touch targets and 4.5:1 text contrast ratios.
4. **Remediated Code**: Provide complete accessible UI component code with state-driven announcements."""),

    ("code_ci_cd_hardening", "Enterprise Hardened GitHub Actions CI/CD Pipeline",
     "Secure pipeline with OIDC AWS authentication, dependency vulnerability scanning, and artifact signing.",
     "DevSecOps Lead Architect", "EnhanceStyle.CODING",
     ["CI/CD", "GitHub Actions", "DevSecOps", "Security"],
     ["Threat Assessment", "OIDC Cloud Authentication", "Static Security Scanning", "Provenance & Signing"],
     [("target_repo", "Repository Type", "Android Multi-Module Gradle App with KSP and Compose", "e.g. Android, Go, Node"),
      ("cloud_target", "Deployment Cloud", "AWS S3 / Google Play Developer Console", "Target"),
      ("security_tools", "Security Scanners", "Trivy, Semgrep, and Sigstore/Cosign for SLSA Level 3 provenance", "Tools")],
     """# Role
You are an Enterprise DevSecOps Lead Architect. Formulate an air-tight, hardened GitHub Actions CI/CD workflow for [target_repo] deploying to [cloud_target].

# Tooling Suite
- Security Scanners: [security_tools]

# Directives
1. **OIDC Zero-Secret Authentication**: Replace static long-lived API tokens with short-lived STS role credentials.
2. **Pipeline Hygiene**: Lock actions to full immutable commit SHAs; enforce minimal permissions: contents: read.
3. **Automated Gateways**: Embed SAST vulnerability scanning, unit testing with test coverage thresholds, and license audits.
4. **Complete YAML File**: Deliver a fully copy-pasteable, valid .github/workflows/deploy.yml.""")
]

coding_additional_titles = [
    ("zero_downtime_migration", "Zero-Downtime Database Schema Migration", "Blue/Green schema migration avoiding table locks and replication lag.", "Database Reliability Engineer", ["Database", "Migration", "PostgreSQL"], [("db", "Database", "PostgreSQL 16", "Engine"), ("change", "Schema Change", "Splitting user names into first/last", "Change")]),
    ("websocket_realtime", "High-Throughput WebSocket Protocol & Sync", "Resilient WebSocket sync with heartbeats and reconnect backoff.", "Network Protocol Engineer", ["WebSocket", "Realtime", "Protocols"], [("platform", "Platform", "Android Coroutines & Ktor", "Stack"), ("concurrency", "Scale", "50,000 concurrent sockets", "Load")]),
    ("typescript_generics", "Advanced TypeScript Type-Level Gymnastics", "Compile-time type-safe schemas, mapped types, and inference.", "Principal TypeScript Architect", ["TypeScript", "Generics", "TypeSystem"], [("goal", "Goal", "Type-safe SQL query builder", "Objective"), ("version", "TS Version", "TypeScript 5.5 Strict", "Version")]),
    ("bash_automation", "POSIX-Compliant Defensive Shell Script", "Defensive Bash scripting with strict mode, signal traps, and logging.", "Linux Systems Administrator", ["Bash", "Linux", "DevOps"], [("task", "Script Task", "Database backup with GPG and S3 sync", "Task"), ("safeties", "Safeties", "set -euo pipefail and traps", "Safeties")]),
    ("rate_limiter_circuit", "Distributed Rate Limiter & Circuit Breaker", "Redis sliding window rate limiting and fault tolerance circuit breakers.", "SRE & Backend Architect", ["RateLimiting", "CircuitBreaker", "Redis"], [("limit", "Rate Limit", "1000 req/min with burst of 50", "Limit"), ("service", "Target Service", "Stripe payment webhook endpoint", "Service")]),
    ("offline_first_crdt", "Offline-First Mobile Sync Engine with CRDTs", "Conflict-free replicated data types for real-time mobile offline sync.", "Mobile Systems Architect", ["Mobile", "OfflineFirst", "CRDT"], [("entity", "Sync Entity", "Collaborative note markdown document", "Entity"), ("network", "Network Mode", "Intermittent peer-to-peer and cloud relay", "Network")]),
    ("terraform_modular_iac", "Modular Terraform Infrastructure-as-Code", "Reusable, hardened Terraform modules with policy-as-code validation.", "Cloud Infrastructure Engineer", ["Terraform", "IaC", "AWS"], [("infra", "Infrastructure Scope", "Multi-AZ VPC with EKS cluster and RDS Aurora", "Scope"), ("security", "Compliance", "SOC2 and CIS Benchmark compliance", "Security")]),
    ("grpc_protobuf_streaming", "High-Performance gRPC Protobuf Streaming", "Bi-directional streaming gRPC interfaces with deadline propagation.", "High-Performance Systems Engineer", ["gRPC", "Protobuf", "RPC"], [("service", "Service Boundary", "Financial ticker telemetry feed", "Service"), ("latency", "SLA", "Sub-10ms p99 latency", "SLA")]),
    ("elasticsearch_cluster_tuning", "Elasticsearch Cluster & Mapping Tuning", "Optimize search latency, custom analyzers, and sharding strategies.", "Search Engine Specialist", ["Elasticsearch", "Search", "Lucene"], [("doc_count", "Index Volume", "100 million ecommerce documents", "Volume"), ("query_type", "Query Type", "Multi-match fuzzy search with facet aggregation", "Query")]),
    ("functional_monadic_error", "Functional Error Handling & Monadic Result", "Eliminate exceptions using sealed Result classes and monadic chaining.", "Functional Programming Specialist", ["Functional", "ErrorHandling", "Kotlin"], [("language", "Language", "Kotlin 2.0 with Arrow-kt or sealed interfaces", "Language"), ("domain", "Domain Logic", "Multi-step payment authorization and debit", "Domain")]),
    ("web_vitals_optimization", "Core Web Vitals & Frontend Performance", "Eliminate layout shifts (CLS), optimize LCP and interaction to next paint.", "Frontend Performance Engineer", ["WebPerformance", "LCP", "CoreWebVitals"], [("app", "Frontend App", "Next.js 14 SSR ecommerce storefront", "App"), ("metric", "Target Metric", "LCP under 1.2s and CLS under 0.05", "Metric")]),
    ("kafka_partition_rebalance", "Kafka Topic Partitioning & Rebalance Hygiene", "Optimize consumer group partitions, lag monitoring, and offset commits.", "Data Streaming Architect", ["Kafka", "Streaming", "Messaging"], [("topics", "Topic Shape", "128 partitions with keyed user ID ordering", "Topics"), ("lag_limit", "Lag SLA", "Zero poison-pill consumer death spirals", "Lag")]),
    ("openapi_spec_mock_generator", "OpenAPI 3.1 Contract & Mock Server Engine", "Contract-first API specification with automated schema validation.", "API Architect", ["OpenAPI", "Swagger", "ContractTesting"], [("api_domain", "Domain", "Healthcare telemedicine appointment API", "Domain"), ("auth", "Security Scheme", "OAuth2 Bearer with JWT scopes", "Auth")]),
    ("e2e_encryption_protocol", "End-to-End Encryption & Key Exchange Protocol", "Signal-protocol style double ratchet key exchange and forward secrecy.", "Cryptographic Protocol Engineer", ["Cryptography", "E2EE", "Security"], [("clients", "Endpoints", "Mobile to mobile messaging app", "Clients"), ("cipher", "Cipher Suite", "X3DH key agreement and Double Ratchet AES-GCM", "Cipher")]),
    ("compose_recomposition_audit", "Jetpack Compose Recomposition & Stability Audit", "Diagnose unstable lambdas, remember derivedStateOf, and layout phases.", "Staff Android Architect", ["Android", "JetpackCompose", "Performance"], [("screen", "Complex Screen", "Animated virtualized feed with interactive cards", "Screen"), ("issue", "Observed Jank", "Frame drops during fast scrolling due to unstable state", "Issue")]),
    ("swift_actor_concurrency", "Swift 6 Actors & Structured Concurrency", "Eliminate data races with sendable types and global actor isolation.", "Principal iOS Architect", ["Swift", "iOS", "Concurrency"], [("module", "Module", "Local offline cache database synchronizer", "Module"), ("concurrency_mode", "Swift Version", "Swift 6 strict concurrency checks", "Mode")]),
    ("binary_protocol_decompilation", "Binary Decompilation & Reverse Engineering", "Analyze proprietary network packets and reverse-engineer structures.", "Reverse Engineering Specialist", ["ReverseEngineering", "Binary", "Security"], [("target", "Binary Target", "Proprietary IoT BLE sensor telemetry packet", "Target"), ("tooling", "Analysis Tool", "Wireshark, Ghidra, and Kaitai Struct", "Tools")]),
    ("hermetic_mock_testing", "Hermetic Mocking & Dependency Inversion Tests", "Unit test isolation with fakes, stubs, and zero brittle mocks.", "Software Quality Architect", ["Testing", "UnitTests", "CleanCode"], [("service", "Service Under Test", "Billing processor with stripe and fraud checks", "Service"), ("strategy", "Test Strategy", "In-memory test doubles with contract verification", "Strategy")]),
    ("serverless_cold_start", "AWS Lambda Serverless Cold-Start Mitigation", "Optimize container initialization, SnapStart, and bundle sizes.", "Serverless Specialist", ["Serverless", "AWSLambda", "Optimization"], [("runtime", "Runtime", "JVM 21 on AWS Graviton3", "Runtime"), ("target_latency", "Target Cold Start", "Under 250ms cold invocation latency", "Latency")]),
    ("graphql_dataloader_nplus1", "GraphQL DataLoader N+1 Query Elimination", "Batch and cache database queries across nested GraphQL resolvers.", "Backend Platform Engineer", ["GraphQL", "DataLoader", "Optimization"], [("entity_graph", "Graph Schema", "Post -> Authors -> Comments -> Reactions", "Schema"), ("orm", "Persistence Layer", "Hibernate JPA / Prisma ORM", "ORM")]),
    ("feature_flag_canary", "Progressive Feature Flag & Canary Rollout", "Risk-mitigated release strategies with sticky user cohort hashing.", "Release Engineering Lead", ["FeatureFlags", "Canary", "DevOps"], [("feature", "Feature Scope", "New machine-learning ranking algorithm", "Feature"), ("rollout", "Stages", "Internal 1%, Beta 5%, Public 20%, 50%, 100%", "Stages")]),
    ("cors_csp_hardening", "HTTP Headers, CSP & CORS Hardening", "Strict Content-Security-Policy and cross-origin resource defenses.", "Web Application Security Architect", ["WebSecurity", "CSP", "CORS"], [("app_domain", "Web Application", "Single Page App with third-party payment widgets", "App"), ("directive", "CSP Strategy", "Nonce-based script-src with strict-dynamic", "Directive")]),
    ("rust_borrow_checker_idioms", "Rust Memory Safety & Zero-Cost Abstractions", "Navigate lifetime annotations, interior mutability, and unsafe boundaries.", "Staff Rust Engineer", ["Rust", "SystemsProgramming", "MemorySafety"], [("algorithm", "Algorithm Target", "Custom arena memory allocator with cyclic references", "Algorithm"), ("safety_level", "Safety Mandate", "100% safe Rust or verified unsafe invariants", "Safety")]),
    ("go_worker_pool_channels", "Idiomatic Go Worker Pool & Channel Orchestration", "Graceful context cancellation, worker pools, and fan-out/fan-in.", "Staff Go Engineer", ["Golang", "Concurrency", "WorkerPool"], [("job_type", "Job Workload", "Image thumbnail processing and S3 upload pipeline", "Workload"), ("workers", "Concurrency Pool", "50 worker goroutines with backpressure channel", "Pool")]),
    ("python_asyncio_event_loop", "Python AsyncIO High-Throughput Optimization", "Non-blocking event loop tuning, uvloop, and thread pool delegation.", "Python Performance Specialist", ["Python", "AsyncIO", "Performance"], [("service", "Microservice", "FastAPI async proxy streaming LLM responses", "Service"), ("concurrency", "Throughput", "5,000 concurrent async client connections", "Scale")]),
    ("fluid_responsive_design_tokens", "Fluid Responsive Architecture & Design Tokens", "Modern responsive typography and layout using CSS clamp and variables.", "Design Systems Engineer", ["CSS", "DesignSystems", "Responsive"], [("design_system", "Design System Target", "Enterprise dashboard with dark/light mode tokens", "Target"), ("breakpoints", "Viewport Support", "Mobile 360px to 4K Ultrawide 3840px", "Viewports")]),
    ("iot_low_power_firmware", "Low-Power Embedded Firmware Protocol for IoT", "Ultra-low power sleep cycles, brownout detection, and BLE GATT.", "Embedded Systems Engineer", ["Embedded", "IoT", "Firmware"], [("microcontroller", "Hardware MCU", "ESP32-S3 or Nordic nRF52840", "MCU"), ("power_budget", "Battery Budget", "5-year lifespan on a single CR2032 coin cell", "Budget")]),
    ("opentelemetry_distributed_tracing", "OpenTelemetry Distributed Tracing Instrumentation", "Context propagation across async boundaries, spans, and tail sampling.", "Observability Architect", ["OpenTelemetry", "Tracing", "Monitoring"], [("services", "Distributed Mesh", "Go gateway -> Java billing -> Python AI engine", "Mesh"), ("sampling", "Sampling Policy", "Probabilistic 5% base + 100% on HTTP 5xx errors", "Sampling")]),
    ("monorepo_turborepo_caching", "Turborepo & Nx Monorepo Build Cache Optimization", "Hermetic build pipelines, remote artifact caching, and dependency graphs.", "Platform DX Lead", ["Monorepo", "Turborepo", "BuildTools"], [("workspaces", "Workspace Scale", "40 packages (mobile, web, backend, shared UI)", "Scale"), ("ci_target", "Build Speed Target", "Under 3 minutes warm build via remote cache", "Target")]),
    ("big_o_algorithmic_selection", "Algorithmic Big-O Tuning & Data Structure Selection", "Refactor critical compute paths from O(N^2) to amortized O(1) or O(log N).", "Senior Algorithms Specialist", ["Algorithms", "DataStructures", "Performance"], [("hotspot", "Compute Bottleneck", "Real-time spatial collision detection in 2D grid", "Hotspot"), ("constraints", "Hardware Limit", "60 FPS rendering budget (16.6ms frame time)", "Limit")])
]

for idx, item in enumerate(coding_additional_titles):
    tid, title, desc, persona, tags, vars_spec = item
    coding_templates.append((
        f"code_{tid}",
        title,
        desc,
        persona,
        "EnhanceStyle.CODING",
        tags,
        ["Context & Problem Scope", "Theoretical & Architecture Principles", "Failure Safeguards & Trade-offs", "Production Implementation"],
        [(v[0], v[1], v[2], v[3]) for v in vars_spec],
        f"""# Objective
Formulate an authoritative, production-grade technical solution for {title} focusing on [{vars_spec[0][0]}].

# Constraints
- Key Target: [{vars_spec[1][0]}]

# Directives
1. **Architectural Rationale**: Justify structural decisions against canonical industry alternatives.
2. **Concurrency & Memory Integrity**: Guarantee thread safety, resource hygiene, and zero silent failures.
3. **Observability & Defensive Checks**: Include boundary assertions, health checks, and structured logging.
4. **Complete Implementation**: Deliver compilable, production-ready code with complete error handling."""
    ))

append_to_file("CodingTemplates.kt", "TemplateCategory.CODING", coding_templates)

print("Batch 1 (Coding) completed.")
