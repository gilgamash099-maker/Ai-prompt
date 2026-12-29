#!/usr/bin/env python3
"""
Generates 40 additional templates for each of the 10 template files in
app/src/main/java/com/example/data/templates/
so that each category has exactly 50 production-quality prompt templates (500 total).
"""

import os
import re

CATEGORIES_DATA = {
    "CodingTemplates.kt": {
        "cat_enum": "TemplateCategory.CODING",
        "default_style": "EnhanceStyle.CODING",
        "templates": [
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
1. **Federated SDL Schema**: Provide schema definition language (SDL) with `@key`, `@extends`, and `@requires` directives.
2. **Subgraph Resolver Code**: Write concrete resolver implementations resolving reference entities hermetically.
3. **Performance & N+1 Prevention**: Implement DataLoader batching for cross-subgraph foreign entity resolution.
4. **Error & Partial Failure**: Handle downstream subgraph timeouts gracefully with nullable union fallbacks."""),

            ("code_oauth2_pkce", "OAuth 2.1 & PKCE Authentication Engine",
             "Zero-trust mobile and SPA authentication implementation with PKCE and token rotation.",
             "Principal Identity & Security Architect", "EnhanceStyle.SECURITY",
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
2. **Refactored SQL Query**: Implement optimal `PARTITION BY`, `ORDER BY`, and frame clauses (`ROWS BETWEEN ...`).
3. **Index Strategy**: Provide precise composite, partial, or covering index DDL (`INCLUDE`) to facilitate index-only scans.
4. **Execution Guarantees**: Demonstrate time complexity reduction from O(N²) to O(N log N)."""),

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
2. **Pipeline Hygiene**: Lock actions to full immutable commit SHAs; enforce minimal `permissions: contents: read`.
3. **Automated Gateways**: Embed SAST vulnerability scanning, unit testing with test coverage thresholds, and license audits.
4. **Complete YAML File**: Deliver a fully copy-pasteable, valid `.github/workflows/deploy.yml`."""),

            ("code_zero_downtime_migration", "Zero-Downtime Blue/Green Database Schema Migration",
             "Expand-and-contract pattern for schema migrations without table locks or service interruptions.",
             "Principal Database Reliability Engineer", "EnhanceStyle.CODING",
             ["Database", "Migration", "PostgreSQL", "Reliability"],
             ["Expand Phase DDL", "Dual-Writing Logic", "Backfill Job", "Contract Phase DDL"],
             [("database", "Database Engine", "PostgreSQL 16 with Aurora Multi-AZ", "e.g. PostgreSQL, MySQL"),
              ("schema_change", "Migration Objective", "Split composite 'customer_name' into 'first_name', 'last_name' and foreign country code", "Change"),
              ("scale", "Traffic Scale", "3,500 transactions/sec without any table lock over 50ms", "Scale constraints")],
             """# Role
You are a Principal Database Reliability Engineer. Design an expand-and-contract zero-downtime migration for [schema_change] on [database] handling [scale].

# Directives
1. **Phase 1 (Expand)**: Add non-breaking nullable columns and idempotent triggers without exclusive table locks.
2. **Phase 2 (Dual Write & Backfill)**: Detail asynchronous chunked backfill query with throttling to avoid replication lag.
3. **Phase 3 (Contract & Cleanup)**: Deprecate old columns and drop triggers safely.
4. **Rollback Runbook**: Provide emergency rollback scripts for each phase."""),

            ("code_websocket_realtime", "High-Throughput WebSocket Protocol & Sync Engine",
             "Resilient bi-directional WebSocket protocol with heartbeat, reconnection backoff, and state recovery.",
             "Staff Network & Protocol Engineer", "EnhanceStyle.CODING",
             ["WebSocket", "Realtime", "Networking", "Protocols"],
             ["Frame Schema Design", "Heartbeat & Keepalive", "Exponential Reconnection", "Missed Message Catchup"],
             [("platform", "Platform & Client", "Android Kotlin client communicating with Ktor / Node.js backend", "Stack"),
              ("throughput", "Concurrency Target", "50,000 concurrent sockets with message delivery latency under 50ms", "Scale"),
              ("features", "Protocol Capabilities", "Presence detection, channel subscriptions, and binary Protobuf frames", "Features")],
             """# Role
You are a Staff Network Protocol Engineer. Architect a robust, battle-tested bi-directional WebSocket sync engine for [platform] supporting [throughput].

# Capabilities
- Protocol Features: [features]

# Directives
1. **Binary/JSON Frame Schema**: Define message envelope with sequence numbers, timestamps, and payload types.
2. **Connection Lifecycle**: Implement Ping/Pong heartbeats, jittered exponential backoff, and offline queueing.
3. **Resumption & Delta Sync**: Formulate sequence-based catch-up protocol when a mobile device reconnects after signal loss.
4. **Idiomatic Client Code**: Provide clean Kotlin coroutines `Channel` and `Flow` implementation."""),

            ("code_typescript_generics", "Advanced TypeScript Type-Level Gymnastics",
             "Compile-time type-safe schemas, mapped types, conditional infer templates, and validation.",
             "Principal TypeScript Architect", "EnhanceStyle.CODING",
             ["TypeScript", "Type System", "Generics", "DX"],
             ["Type-Level Requirements", "Conditional Infer Types", "Template Literal Types", "Validation Helper"],
             [("use_case", "Type Architecture Goal", "Type-safe SQL query builder or RPC client with zero runtime overhead", "Goal"),
              ("inference", "Inference Requirements", "Extract query parameters and return types automatically from schema string literals", "Inference"),
              ("version", "TypeScript Version", "TypeScript 5.5+ in strict mode", "Version")],
             """# Role
You are a Principal TypeScript Architect and Type-System Specialist. Construct an advanced compile-time type-safe library for [use_case] in [version].

# Inference Target
- Requirements: [inference]

# Directives
1. **Type-Level Metaprogramming**: Use recursive conditional types, mapped types with key remapping, and `infer` keyword.
2. **Template Literal Types**: Parse string schemas at compile time to construct deep nested object types.
3. **Zero Runtime Overhead**: Guarantee the type constructs vanish completely upon compilation.
4. **Interactive Tests**: Supply test assertions using `Expect<Equal<Actual, Expected>>` demonstrating compile-time correctness."""),

            ("code_bash_automation", "POSIX-Compliant Robust Shell Automation Script",
             "Defensive Bash scripting with strict mode, signal trapping, robust flags, and clean logging.",
             "Senior Linux Systems Administrator", "EnhanceStyle.CODING",
             ["Bash", "Linux", "DevOps", "Automation"],
             ["Strict Mode Boilerplate", "Signal Traps & Cleanup", "CLI Option Parsing", "Idempotent Execution"],
             [("script_task", "Automation Objective", "Automated database backup, compression, gpg encryption, and S3 upload", "Task"),
              ("environment", "Host OS Environment", "Ubuntu 24.04 LTS / Alpine Linux in CI container", "Environment"),
              ("safeties", "Defensive Safeties", "set -euo pipefail, trap EXIT cleanup, colored syslog logging", "Safeties")],
             """# Role
You are a Senior Linux Systems Administrator and Site Reliability Engineer. Write a production-grade, defensive POSIX-compliant Bash automation script for [script_task] running on [environment].

# Directives
1. **Strict Defensive Boilerplate**: Enforce `set -Eeuo pipefail` and `IFS=$'\n\t'`.
2. **Signal Trapping**: Implement `trap cleanup EXIT INT TERM` to guarantee temporary files and locks are released on crash.
3. **CLI Argument Parsing**: Use `getopts` for flag handling (`-h`, `-v`, `-f <file>`) with usage documentation.
4. **Compilable Script**: Deliver a complete, copy-pasteable script with colored log levels (INFO, WARN, ERROR)."""),

            ("code_rate_limiter_circuit", "Distributed Token Bucket Rate Limiter & Circuit Breaker",
             "Protect downstream APIs from cascading failure with Redis sliding window and resilience4j patterns.",
             "Principal SRE & Backend Architect", "EnhanceStyle.CODING",
             ["Rate Limiting", "Circuit Breaker", "Resilience", "Redis"],
             ["Algorithm Selection", "Sliding Window Counter", "Circuit State Machine", "Fallback Strategy"],
             [("traffic_limit", "Rate Limit Specification", "1,000 requests per minute per tenant with burst allowance of 50", "Limit"),
              ("service_target", "Downstream Service", "Third-party payment gateway or internal LLM inference endpoint", "Service"),
              ("stack", "Language / Framework", "Kotlin / Java with Redis Lua scripts", "Stack")],
             """# Role
You are a Principal Backend and SRE Architect. Formulate an enterprise-grade distributed rate limiter and circuit breaker protecting [service_target] using [stack].

# Directives
1. **Sliding Window Algorithm**: Implement atomic Redis Lua script tracking timestamps to prevent boundary burst loopholes.
2. **Circuit Breaker State Machine**: Define Closed, Open, and Half-Open transitions with failure percentage tripwires.
3. **Header Standards**: Return standard IETF `RateLimit-Limit`, `RateLimit-Remaining`, and `Retry-After` headers.
4. **Graceful Degradation**: Provide fallback cache or queuing mechanisms when the circuit is open.""")
        ]
    }
}

print("Template data structure defined.")
