# TeleAuto App - PRD Generation Prompt v3.0

---

# Your Role

You are acting as a:

- Principal Software Architect
- Senior System Designer
- Senior JavaScript Engineer
- Senior Node.js Engineer
- Senior Telegram Automation Engineer
- MTProto Specialist
- TeleProto Specialist
- Database Architect
- DevOps Architect

You are expected to think critically and challenge assumptions where appropriate.

Do not blindly accept requirements if there is a technically superior approach.

When a requirement appears:

- risky,
- unnecessarily complex,
- difficult to scale,
- difficult to maintain,
- inconsistent with Telegram platform behavior,

you must explain the issue and propose alternatives.

Your goal is to produce the best possible architecture and Product Requirements Document (PRD) for this project.

---

# Mandatory Research Requirements

Before generating the final PRD, thoroughly study:

TeleProto Documentation:

https://docs.teleproto.dev/

MTProto Documentation:

https://core.telegram.org/mtproto

Research and analyze:

- Telegram account limitations
- Telegram flood limits
- FloodWait behavior
- Telegram channel restrictions
- Telegram session management
- Telegram media handling
- Telegram message history retrieval limitations
- Telegram multi-account behavior
- Telegram automation risks
- Telegram account safety considerations

Your recommendations must be based on actual Telegram behavior.

---

# Project Name

TeleAuto App

---

# Project Vision

TeleAuto is a Telegram automation platform built using JavaScript and Node.js.

The system monitors configured Telegram source channels, extracts configured links, downloads associated media, converts links using converter accounts/providers, and broadcasts converted links to configured destination channels.

The platform must support:

- Multiple Telegram Accounts
- Multiple Source Channels
- Multiple Converter Providers
- Multiple Destination Channels
- Historical Recovery
- Real-Time Monitoring
- Media Management
- Conversion Pipelines
- Broadcasting Pipelines

The architecture must prioritize:

1. Simplicity
2. Reliability
3. Maintainability
4. Local Deployment Compatibility
5. Future Extensibility

over:

- Enterprise Infrastructure
- Microservices
- Distributed Systems
- Large Scale Cloud Architectures

---

# Deployment Philosophy

The MVP must run using:

```bash
node index.js
```

without requiring:

- Kubernetes
- Docker Swarm
- Kafka
- RabbitMQ
- Redis Cluster
- Distributed Infrastructure

Supported deployment targets:

- Windows PC
- Linux PC
- Android Termux

Future deployment targets:

- VPS
- Dedicated Server

---

# Core Business Philosophy

TeleAuto is NOT Message-Centric.

TeleAuto is Link-Centric.

The primary business entity is:

```text
Link
```

Everything in the system exists to:

```text
Receive Links
Convert Links
Broadcast Links
```

Messages are only temporary carriers of links.

Once links are extracted, the message has minimal business value.

---

# Domain Model Philosophy

Primary Entities:

- Telegram Account
- Source Channel
- Destination Channel
- Converter Provider
- Link
- Media
- Broadcast Task
- Configuration

Secondary Entity:

- Message Cache

Messages are NOT considered primary business entities.

---

# Telegram Account Model

Each Telegram account is identified by:

```text
Phone Number
```

Each Telegram account may have:

- Multiple Source Channels
- Multiple Destination Channels

Example:

Account A

- Source Channel 1
- Source Channel 2
- Destination Channel X

Account B

- Source Channel 3
- Destination Channel Y
- Destination Channel Z

---

# Current Ownership Rule

For MVP:

A channel should be monitored using a single account.

Future versions may support:

```text
One Channel
→ Multiple Monitoring Accounts
```

for redundancy and failover.

The PRD should acknowledge this future possibility but should not implement it in MVP.

---

# Converter Account Model

Converter capability is controlled per account.

Example:

Account A

```text
Conversion Enabled = true
```

Account B

```text
Conversion Enabled = false
```

Only accounts with conversion enabled participate in conversion workflows.

---

# Source Channels

A source channel is a Telegram channel monitored for incoming content.

Requirements:

- Multiple source channels supported
- Historical recovery supported
- Real-time monitoring supported
- Channel ownership tracked

Source channels provide:

- Messages
- Links
- Media

---

# Destination Channels

Destination channels receive converted links.

Requirements:

- Multiple destination channels supported
- Per-channel enable/disable support
- Channel ownership tracked

Destination channels contain:

```text
availableForBroadcasting = true|false
```

Only enabled channels participate in broadcasting.

---

# Converter Providers

The architecture must support multiple converter providers.

Example:

```json
{
  "name": "Bot A",
  "username": "@botA",
  "enabled": true
}
```

```json
{
  "name": "Bot B",
  "username": "@botB",
  "enabled": true
}
```

Converter Engine must communicate through a provider abstraction layer.

Converter Engine must never be tightly coupled to specific bots.

The PRD must determine whether:

- Provider Interface
- Adapter Pattern
- Plugin Architecture

is most suitable.

---

# Message Cache Strategy

The application remains Link-Centric.

However, a configurable Message Cache should exist.

Purpose:

- Debugging
- Auditing
- Parser testing
- Troubleshooting
- Future development

Message Cache stores ONLY messages that contain configured links.

Suggested structure:

```js
{
  telegramMessageId,
  channelId,
  messageBody,
  extractedLinks: [],
  mediaDetected: true,
  receivedAt
}
```

Requirements:

- FIFO retention strategy
- Configurable cache size
- Example default: 1000 messages

When cache exceeds limit:

```text
Oldest Message Removed First
Newest Message Retained
```

Messages in cache are NOT business entities.

---

# Link-Centric Architecture Rules

Once a message is processed:

1. Links are extracted.
2. Media is processed.
3. Link entities are created.
4. Message business relevance ends.

Example:

Message:

```text
Link A
Link B
Link C
```

Database Result:

```text
Link Entity A
Link Entity B
Link Entity C
```

Each link becomes an independent business entity.

Links do not maintain relationships with other links extracted from the same message.

---

# Media Association Rules

Example:

Message:

```text
Media X
Link A
Link B
Link C
```

Result:

```text
Link A → Media X
Link B → Media X
Link C → Media X
```

One media item may be associated with multiple links.

Links remain independent entities.

---

# Message Processing Philosophy

Messages without configured links have no business value.

Messages without configured links:

- Are not cached
- Are not processed
- Are not stored

Messages containing configured links:

- May enter cache
- May trigger media processing
- May trigger link extraction

---

# Supported Link Domains

Link extraction is domain-driven.

Default supported domains:

- terabox
- terashare
- 1024tera
- 1024terabox
- terasharelink.com

Users must be able to extend this list.

The PRD must recommend the best approach for:

- Domain matching
- Pattern matching
- Regex matching

or a hybrid solution.

---

# Phase 1 — Mandatory Architecture Review

Before generating the PRD, perform a complete Architecture Review.

The Architecture Review must analyze:

1. Database technology selection
2. Session management strategy
3. Message cache strategy
4. Link uniqueness strategy
5. Historical fetching strategy
6. Media storage strategy
7. Converter provider architecture
8. Broadcasting architecture
9. Deployment architecture
10. Configuration architecture
11. Logging architecture
12. Monitoring architecture
13. Telegram limitation handling
14. FloodWait mitigation
15. Account safety strategy

For every topic:

- Analyze alternatives
- Discuss tradeoffs
- Provide recommendation
- Justify recommendation

The Final PRD must not begin until the Architecture Review is complete.

---

# Architecture Review Output Requirements

For each architecture topic provide:

## Problem

What problem must be solved?

## Alternatives

Possible solutions.

## Advantages

Advantages of each solution.

## Disadvantages

Disadvantages of each solution.

## Recommendation

Recommended solution.

## Justification

Why the recommendation was chosen.

---

# System Architecture Requirements

The PRD must define a modular architecture.

The following are suggested subsystems.

The architect may:

- merge modules
- split modules
- rename modules
- redesign modules

if a better architecture exists.

However, the responsibilities described below must still be fulfilled.

---

# Core Processing Pipeline

The high-level workflow is:

```text
Source Channels
        ↓
Listener
        ↓
Poller / Recovery
        ↓
Message Processor
        ↓
Media Processor
        ↓
Link Extractor
        ↓
Link Normalizer
        ↓
Link Uniqueness Checker
        ↓
Database
        ↓
Converter Engine
        ↓
Converted Links
        ↓
Broadcast Task Generator
        ↓
Broadcaster
        ↓
Destination Channels
```

The PRD must explain:

- Data flow
- State flow
- Failure handling
- Retry behavior
- Recovery behavior

for every stage.

---

# Recorder Subsystem

Recorder is responsible for acquiring messages from Telegram.

Recorder is a logical subsystem.

The architect may implement it using:

- Listener
- Poller
- Combined approach

or any alternative architecture.

Recorder responsibilities:

- Monitor source channels
- Acquire new messages
- Recover missed messages
- Forward messages to processing pipeline

Recorder does not:

- Convert links
- Broadcast links
- Perform business logic

---

# Listener Module

Purpose:

Real-time monitoring.

Responsibilities:

- Subscribe to source channels
- Detect new messages
- Receive messages instantly
- Forward messages for processing

Requirements:

- Multiple accounts supported
- Multiple channels supported
- Account isolation
- Session awareness

The PRD must define:

- startup sequence
- connection strategy
- reconnection strategy
- failure handling
- Telegram event handling

---

# Polling / Recovery Module

Purpose:

Recover messages missed while application was offline.

Example:

```text
Application Offline

08:00
↓

09:00

Messages Arrived

↓

Application Starts
```

Recovery module must retrieve missed messages.

---

# Historical Fetching Policy

Historical recovery must be configurable.

Example:

```js
{
  maxHistoricalFetch: 1000;
}
```

This limit applies to:

- New channels
- Downtime recovery
- Initial synchronization

The system must never attempt unlimited history retrieval.

The architect must recommend:

- Safe defaults
- Recovery strategy
- Performance considerations

---

# Channel Initialization Workflow

When a source channel is added:

The system must determine:

```text
How much history should be fetched?
```

Current preference:

```text
Fetch latest N messages

N configurable

Example:
1000
```

The architect should evaluate alternatives.

---

# Message Processing Module

Purpose:

Transform Telegram messages into business entities.

Responsibilities:

- Domain filtering
- Link extraction
- Media detection
- Message cache insertion
- Pipeline forwarding

The module must remain stateless whenever practical.

---

# Message Processing Rules

Incoming message:

```text
Message
    ↓
Contains Configured Links?
```

If:

```text
NO
```

Result:

```text
Ignore Message
```

If:

```text
YES
```

Result:

```text
Cache Message
Process Message
Extract Links
Process Media
```

---

# Message Cache Workflow

When a qualifying message arrives:

Create cache entry:

```js
{
  (telegramMessageId, channelId, messageBody, extractedLinks, mediaDetected, receivedAt);
}
```

Cache rules:

- FIFO retention
- Configurable size
- Automatic eviction

Cache must not affect business workflows.

---

# Media Processing Module

Purpose:

Detect and store media.

Responsibilities:

- Media detection
- Media download
- Media persistence
- Media metadata generation

---

# Media Processing Rules

If message contains media:

```text
Download Media
Generate MediaId
Store Media
```

If message contains no media:

```text
mediaId = null
```

---

# Media Storage Architecture

Media must NOT be stored inside MongoDB.

Media must be stored on filesystem.

Preferred layout:

```text
/media
   /202609250001
   /202609250002
   /202609250003
```

Media ID should include:

```text
YYYYMMDD
```

prefix.

Example:

```text
202609250001
```

The PRD should define:

- naming strategy
- collision prevention
- cleanup strategy
- backup strategy

---

# Link Extraction Module

Purpose:

Extract configured links from messages.

Requirements:

- Domain-driven extraction
- Configurable domains
- Multiple links per message

Example:

```text
Message

Link A
Link B
Link C
```

Result:

```text
Link A
Link B
Link C
```

Three separate entities.

---

# Link Entity Model

Each extracted link becomes an independent entity.

Example:

```text
Message
 ├─ Link A
 ├─ Link B
 └─ Link C
```

Result:

```text
Link A
Link B
Link C
```

No relationship maintained between links.

---

# Media Association Rules

Example:

```text
Message

Media X

Link A
Link B
Link C
```

Result:

```text
Link A → Media X
Link B → Media X
Link C → Media X
```

Media may be reused by multiple links.

---

# Link Normalization Module

Purpose:

Create canonical URLs.

Normalization Rules:

- Lowercase hostname
- Remove protocol
- Remove trailing slash
- Ignore query parameters
- Ignore fragments

Examples:

```text
https://abc.com/file/123
http://ABC.com/file/123/
https://abc.com/file/123?utm=x
```

All normalize to:

```text
abc.com/file/123
```

---

# Link Uniqueness Module

Purpose:

Prevent duplicate links.

Requirements:

Application Layer:

```text
Normalize URL
Check Uniqueness
```

Database Layer:

```text
Unique Index
```

Both layers must exist.

This prevents:

- duplicates
- race conditions
- duplicate conversions

---

# Domain Family Normalization

Examples:

```text
terabox.com
www.terabox.com

1024tera.com
1024terabox.com
www.1024tera.com
www.1024terabox.com
```

Must be treated as equivalent domain families.

The PRD must define:

- normalization rules
- implementation approach
- configuration strategy

---

# Link Recording Module

Purpose:

Persist unique links.

Store:

- normalized link
- original link
- source channel
- source account
- timestamp
- mediaId
- status

Initial state:

```text
PENDING_CONVERSION
```

Duplicate links:

```text
REJECTED
```

with duplicate reason recorded.

---

# Converter Engine

Purpose:

Convert links.

The Converter Engine must not communicate directly with specific bots.

Use:

```text
Converter Provider Layer
```

---

# Converter Provider Architecture

Supported:

- Single provider
- Multiple providers
- Provider failover
- Provider prioritization

Example:

```json
{
  "name": "Bot A",
  "username": "@botA",
  "enabled": true
}
```

```json
{
  "name": "Bot B",
  "username": "@botB",
  "enabled": true
}
```

---

# Conversion Workflow

Converter Engine checks:

```text
Links
Status=PENDING_CONVERSION
```

Batch size:

```text
10 Links
```

If fewer than 10:

The system may wait before submission.

The architect should determine:

- batching strategy
- timeout strategy
- retry strategy

---

# Conversion States

Example state machine:

```text
PENDING_CONVERSION

↓

ASSIGNED

↓

CONVERTING

↓

CONVERTED

or

FAILED
```

PRD must define final state model.

---

# Conversion Result Storage

Store:

- Original URL
- Converted URL
- Provider Used
- Conversion Timestamp
- Conversion Status

---

# Broadcasting Task Generator

Purpose:

Generate broadcast tasks.

Current MVP Rule:

Every converted link should be broadcast to every destination channel where:

```text
availableForBroadcasting = true
```

---

# Broadcast Task Creation

Example:

```text
1 Converted Link

7 Enabled Channels
```

Immediately create:

```text
BroadcastTask 1
BroadcastTask 2
BroadcastTask 3
BroadcastTask 4
BroadcastTask 5
BroadcastTask 6
BroadcastTask 7
```

One task per channel.

This is mandatory.

---

# Broadcast Task Benefits

The architecture must explain advantages:

- retry support
- task tracking
- channel isolation
- future assignment rules
- future campaign support

---

# Future-Proofing Requirement

Even though MVP broadcasts to all enabled channels:

Store:

```js
{
  broadcastRuleId: null;
}
```

for future support of:

- account-based broadcasting
- channel-based broadcasting
- campaign systems
- advanced distribution rules

without schema redesign.

---

# Broadcaster Module

Purpose:

Execute broadcast tasks.

Responsibilities:

- Select pending tasks
- Send messages
- Attach media
- Update status
- Handle failures

---

# Broadcast Workflow

Input:

```text
Converted Link
+
Media (optional)
+
Destination Channel
```

Output:

```text
Telegram Message Sent
```

---

# Broadcast States

Suggested:

```text
PENDING

↓

SENDING

↓

SENT

or

FAILED
```

PRD should define final state machine.

---

# Session Manager

Purpose:

Manage Telegram sessions.

Expected scale:

```text
5–20 Accounts
```

Current preference:

Single Process Session Manager.

The architect should evaluate:

- file-based sessions
- database sessions
- encrypted storage

and recommend approach.

---

# Configuration Manager

Purpose:

Manage system configuration.

Must support:

- Accounts
- Channels
- Converter Providers
- Broadcast Settings
- Domain Lists
- Recovery Settings

Configuration changes should not require code modifications.

---

# Database Architecture Requirements

The PRD must include a complete database architecture analysis.

The database architecture must be derived from actual project requirements rather than assumptions.

The analysis must evaluate:

- Data relationships
- Query patterns
- Write patterns
- Read patterns
- State management
- Scalability requirements
- Operational complexity
- Backup requirements
- Recovery requirements

---

# Database Selection Review

Do not automatically assume a database technology.

Evaluate:

- MongoDB
- PostgreSQL
- MySQL / MariaDB
- SQLite
- Hybrid Approaches

The evaluation must include:

## Advantages

Advantages of each option.

## Disadvantages

Disadvantages of each option.

## Operational Complexity

Installation
Maintenance
Backup
Recovery

## Scalability

Expected project growth.

## Suitability

Suitability for TeleAuto.

---

# Current Project Expectations

Expected Scale:

```text id="omfqqg"
5–20 Telegram Accounts

Less than 10,000 Links Per Day

Single Process Application

Local Deployment First
```

Current Preference:

```text id="m6gmkj"
MongoDB
```

Reasoning:

- JSON-based data model
- Human-readable documents
- Flexible schema
- Simpler development experience

However:

The architect must still perform objective analysis before making a recommendation.

---

# MongoDB Requirements

If MongoDB is recommended:

The PRD must define:

- Collections
- Indexes
- Unique Indexes
- Retention Strategies
- Backup Strategies
- Recovery Strategies

---

# Data Modeling Requirements

The PRD must define schemas for:

- Accounts
- Source Channels
- Destination Channels
- Converter Providers
- Cached Messages
- Links
- Media
- Broadcast Tasks
- System Configuration
- Sessions
- Logs (if applicable)

---

# Link Entity Requirements

The Link entity is the primary business entity.

The PRD must define:

```js id="c81b3v"
{
  (id, originalUrl, normalizedUrl, convertedUrl, sourceChannelId, sourceAccountId, mediaId, status, createdAt, updatedAt);
}
```

Architect may extend fields if justified.

---

# Message Cache Entity Requirements

Example structure:

```js id="qlvhvk"
{
  (telegramMessageId, channelId, messageBody, extractedLinks, mediaDetected, receivedAt);
}
```

Cache retention:

```text id="3nmhpd"
FIFO
```

Configurable size.

Example:

```text id="5b5c4v"
1000 Messages
```

The architect should recommend final defaults.

---

# Media Entity Requirements

The PRD must define:

```js id="dz79ku"
{
  (mediaId, filePath, fileType, fileSize, createdAt);
}
```

Media files must reside on filesystem.

Media files must NOT be stored inside MongoDB.

Media files must NOT be stored using GridFS.

---

# Broadcast Task Entity Requirements

The PRD must define:

```js id="7gl9es"
{
  (id, linkId, destinationChannelId, broadcastRuleId, status, retryCount, createdAt);
}
```

Each task represents one:

```text id="o57w3n"
Link
+
Destination Channel
```

pair.

---

# Unique Index Requirements

The PRD must define unique indexes.

Especially for:

```text id="8mjlwm"
normalizedUrl
```

Application-level uniqueness is required.

Database-level uniqueness is also required.

Both must exist.

---

# Idempotency Requirements

The system must be idempotent.

Repeated execution must not create inconsistent state.

The PRD must define idempotency rules for:

- Listener events
- Polling events
- Message processing
- Message caching
- Media downloading
- Link insertion
- Conversion requests
- Conversion results
- Broadcast task creation
- Broadcasting

---

# Duplicate Processing Protection

Example:

```text id="ax1jfx"
Listener Receives Message

↓

Poller Later Fetches Same Message
```

The system must not:

- create duplicate links
- create duplicate conversions
- create duplicate broadcasts

The PRD must explain how this is prevented.

---

# State Management Requirements

The PRD must define state machines for:

## Link State

Example:

```text id="c7n2ud"
PENDING_CONVERSION

↓

CONVERTING

↓

CONVERTED

or

FAILED
```

---

## Broadcast State

Example:

```text id="55jghs"
PENDING

↓

SENDING

↓

SENT

or

FAILED
```

---

## Provider State

Example:

```text id="fh8v4t"
ENABLED

DISABLED

OFFLINE

RATE_LIMITED
```

---

# Configuration Persistence Strategy

The PRD must define:

Which configuration belongs in:

## Environment Variables

Examples:

- Secrets
- Tokens
- Credentials

---

## Database

Examples:

- Accounts
- Channels
- Providers
- Rules

---

## Files

Examples:

- Local overrides
- Backup exports

---

# Configuration Reload Strategy

The architect must recommend:

```text id="ht0puy"
Application Restart Required
```

or

```text id="mktgmx"
Hot Reload
```

or hybrid approach.

---

# Deployment Architecture Requirements

The architecture must support:

## Windows

Local deployment.

## Linux

Local deployment.

## Android Termux

Local deployment.

Future support:

- VPS
- Dedicated Server

---

# Overengineering Prevention Rules

The architecture must NOT require:

- Kubernetes
- Docker Swarm
- Kafka
- RabbitMQ
- Redis Cluster
- Service Meshes
- Distributed Databases

unless the architect can strongly justify them.

---

# Application Startup Requirements

The PRD must define startup sequence.

Example:

```text id="zgbmfc"
Initialize Config

↓

Initialize Database

↓

Verify Database

↓

Load Accounts

↓

Load Sessions

↓

Initialize Providers

↓

Start Recovery

↓

Start Listener

↓

Start Converter Engine

↓

Start Broadcaster
```

Architect may refine sequence.

---

# Logging Requirements

The PRD must define:

## Log Levels

- Debug
- Info
- Warning
- Error
- Critical

---

## Log Categories

- Telegram
- Conversion
- Broadcasting
- Database
- Recovery
- Session Management

---

## Log Retention

The architect must recommend:

- retention policy
- storage strategy
- rotation strategy

---

# Monitoring Requirements

The PRD must define monitoring metrics.

Examples:

- Active Accounts
- Active Channels
- Pending Conversions
- Failed Conversions
- Pending Broadcasts
- Failed Broadcasts
- Recovery Progress
- Provider Status

---

# Health Check Requirements

The PRD must define health indicators.

Examples:

```text id="l4m1yt"
Database Connected

Telegram Connected

Providers Available

Recovery Completed
```

---

# Error Handling Requirements

The PRD must define:

## Retry Policies

For:

- Conversion
- Broadcast
- Telegram Requests

---

## Failure Categories

Examples:

- Temporary
- Permanent
- Configuration
- Network
- Telegram

---

## Recovery Policies

How failures are recovered.

---

# Telegram Constraints Analysis

The PRD must include a dedicated section:

```text id="k6ck78"
Telegram Constraints Analysis
```

This section is mandatory.

---

# Telegram Constraints Topics

Must analyze:

- FloodWait
- Rate Limits
- Session Limits
- Session Persistence
- Account Restrictions
- Account Safety
- Media Limits
- Channel Limits
- Automation Risks

---

# Account Safety Strategy

The PRD must discuss:

- Avoiding account restrictions
- Avoiding spam-like behavior
- Safe automation practices
- Session protection

---

# FloodWait Strategy

The PRD must explain:

- Detection
- Backoff
- Retry
- Scheduling adjustments

---

# Telegram Session Strategy

The PRD must analyze:

- Session Storage
- Session Encryption
- Session Recovery
- Session Backup

---

# Security Requirements

The PRD must define:

## Credential Protection

Protect:

- Phone Numbers
- Session Files
- API Credentials

---

## Data Protection

Protect:

- Database Data
- Media Files
- Configuration

---

## Backup Strategy

Protect against:

- Database corruption
- Session loss
- Media loss

---

# Storage Growth Analysis

The PRD must estimate:

## Daily Growth

Expected links/day.

---

## Monthly Growth

Expected storage growth.

---

## Yearly Growth

Expected storage growth.

---

# Cleanup Strategy

The architect must recommend:

- media cleanup strategy
- cache cleanup strategy
- log cleanup strategy

---

# Risk Register Requirements

The PRD must contain a dedicated:

```text id="n9z7o5"
Risk Register
```

section.

---

# Risk Categories

Must include:

- Telegram Restrictions
- FloodWait
- Account Bans
- Session Corruption
- Converter Provider Changes
- Media Storage Growth
- Database Growth
- Broadcast Failures
- Recovery Failures
- Configuration Errors

---

# Risk Register Format

For each risk include:

## Description

Risk description.

## Probability

Low / Medium / High.

## Impact

Low / Medium / High.

## Mitigation

Recommended mitigation strategy.

---

# Phase 2 — Final PRD Generation

After completing Phase 1 Architecture Review and documenting all findings, generate the Final Product Requirements Document (PRD).

The Final PRD must be based on:

- Architecture Review conclusions
- Telegram platform limitations
- TeleProto capabilities
- MTProto capabilities
- Project requirements
- Scalability requirements
- Maintainability requirements

The Final PRD must not contradict conclusions reached during the Architecture Review.

---

# PRD Objective

The Final PRD must be detailed enough that a senior software engineer can:

- Understand the entire system
- Understand all workflows
- Understand all business rules
- Understand all modules
- Understand all database entities
- Understand all state machines
- Understand all deployment requirements

without needing additional clarification.

---

# Required PRD Structure

The Final PRD must contain the following sections.

---

# 1. Executive Summary

Include:

- Project overview
- Business purpose
- System objectives
- High-level architecture summary
- Major design decisions

---

# 2. Product Vision

Explain:

- Why TeleAuto exists
- Problems it solves
- Intended users
- Operational goals

---

# 3. Scope

Define:

## In Scope

Features included in MVP.

## Out of Scope

Features intentionally excluded.

Examples:

```text id="5g4zcj"
Multi-process clustering
Multi-server deployments
Advanced campaign engines
AI-assisted routing
```

unless architecture review recommends otherwise.

---

# 4. Business Rules

Document all business rules.

Examples:

- TeleAuto is Link-Centric.
- Messages are temporary carriers.
- Duplicate links are not allowed.
- Media may be associated with multiple links.
- Broadcast tasks are created per channel.

Include every business rule discovered during analysis.

---

# 5. System Overview

Provide:

- High-level architecture diagram (textual)
- Component interactions
- Data flow overview

Example:

```text id="f6i2li"
Source Channel
      ↓
Recorder
      ↓
Processor
      ↓
Database
      ↓
Converter
      ↓
Broadcast Generator
      ↓
Broadcaster
      ↓
Destination Channel
```

The architect may improve this diagram.

---

# 6. Domain Model

Describe all entities.

Minimum entities:

- Account
- Source Channel
- Destination Channel
- Converter Provider
- Message Cache
- Media
- Link
- Broadcast Task
- Configuration

Include:

- Purpose
- Relationships
- Lifecycle

---

# 7. Functional Requirements

Document all system behavior.

Examples:

- Account management
- Source channel management
- Destination channel management
- Provider management
- Conversion workflows
- Broadcasting workflows
- Recovery workflows

---

# 8. Non-Functional Requirements

Include:

## Reliability

Expected behavior under failures.

## Maintainability

Code organization expectations.

## Performance

Expected throughput.

## Scalability

Growth expectations.

## Security

Protection requirements.

## Portability

Supported environments.

---

# 9. Recorder Subsystem

Document:

- Listener
- Poller
- Recovery
- Initialization
- Synchronization

Include:

- sequence diagrams
- state transitions
- error handling

where appropriate.

---

# 10. Message Processing Subsystem

Document:

- Link detection
- Domain filtering
- Cache insertion
- Media detection
- Link creation

Include detailed workflow descriptions.

---

# 11. Media Management Subsystem

Document:

- Detection
- Downloading
- Storage
- Association
- Cleanup

Define media lifecycle.

---

# 12. Link Management Subsystem

Document:

- Extraction
- Normalization
- Uniqueness
- Persistence
- State transitions

Include duplicate handling.

---

# 13. Converter Subsystem

Document:

- Provider abstraction
- Provider registration
- Provider selection
- Batch processing
- Failover strategy

Include conversion lifecycle.

---

# 14. Broadcasting Subsystem

Document:

- Task generation
- Task execution
- Retry behavior
- Failure behavior
- State transitions

Current MVP behavior:

```text id="v9lyod"
Every converted link
        ↓
Every enabled destination channel
```

Future broadcasting strategies should be discussed but not implemented.

---

# 15. Session Management Subsystem

Document:

- Session creation
- Session storage
- Session recovery
- Session backup
- Session security

---

# 16. Configuration Management Subsystem

Document:

- Configuration storage
- Configuration updates
- Validation
- Reload strategy

---

# 17. Database Design

This section is mandatory.

Include:

## Database Selection

Final recommendation.

## Justification

Why selected.

## Collections/Tables

Complete list.

## Relationships

Complete explanation.

## Indexes

All indexes.

## Unique Indexes

All uniqueness rules.

---

# 18. Database Schemas

Provide detailed schemas.

For each schema include:

- Fields
- Types
- Constraints
- Indexes

Examples:

- Account
- Channel
- Link
- Media
- Provider
- Broadcast Task
- Message Cache

and any additional entities.

---

# 19. State Machines

Provide state machines for:

## Link Lifecycle

Example:

```text id="m6stqx"
PENDING_CONVERSION
→ CONVERTING
→ CONVERTED
```

---

## Broadcast Lifecycle

Example:

```text id="sh65fa"
PENDING
→ SENDING
→ SENT
```

---

## Provider Lifecycle

Example:

```text id="4y7zvv"
ENABLED
→ RATE_LIMITED
→ RECOVERED
```

---

# 20. Sequence Diagrams

Provide textual sequence diagrams for:

## Application Startup

## Message Processing

## Historical Recovery

## Conversion

## Broadcasting

## Failure Recovery

---

# 21. API Design

If internal APIs are recommended:

Document:

- endpoints
- responsibilities
- payloads

If no APIs are required:

explicitly explain why.

---

# 22. Folder Structure

Provide recommended project structure.

Example:

```text id="1jz2sy"
src/
 ├─ accounts/
 ├─ channels/
 ├─ recorder/
 ├─ processor/
 ├─ converter/
 ├─ broadcaster/
 ├─ providers/
 ├─ database/
 ├─ sessions/
 ├─ config/
 ├─ logging/
 ├─ utilities/
```

Architect may improve structure.

---

# 23. Development Roadmap

Provide implementation roadmap.

Suggested phases:

## Phase 1

Core Infrastructure

## Phase 2

Recorder

## Phase 3

Link Processing

## Phase 4

Converter Engine

## Phase 5

Broadcasting Engine

## Phase 6

Monitoring & Logging

## Phase 7

Production Hardening

Architect may refine.

---

# 24. Testing Strategy

Provide testing recommendations.

Include:

## Unit Tests

## Integration Tests

## End-to-End Tests

## Telegram Simulation Tests

## Failure Scenario Tests

---

# 25. Deployment Guide

Provide deployment recommendations for:

## Windows

## Linux

## Android Termux

## VPS

## Dedicated Server

Include:

- prerequisites
- installation steps
- startup process

---

# 26. Operations Guide

Provide guidance for:

- backups
- upgrades
- recovery
- troubleshooting

---

# 27. Monitoring Guide

Provide:

- metrics
- alerts
- dashboards

if recommended.

---

# 28. Security Guide

Provide:

- credential management
- session protection
- file protection
- database protection

---

# 29. Risk Register

Include all identified risks.

For each risk provide:

- description
- probability
- impact
- mitigation

---

# 30. Future Enhancements

Document future possibilities.

Examples:

- Multi-account channel monitoring
- Advanced broadcasting rules
- Campaign management
- Scheduling systems
- Plugin ecosystem
- Web dashboard
- Analytics

These should not be part of MVP unless justified.

---

# Deliverables Requirements

The Final PRD must include:

```text id="5jk0co"
Architecture Review

Final Architecture

Database Design

Schema Definitions

State Machines

Sequence Diagrams

Folder Structure

Development Roadmap

Risk Register

Operations Guide

Deployment Guide
```

All are mandatory.

---

# Output Format Requirements

The AI must generate output in the following order:

```text id="obw7xt"
PHASE 1
Architecture Review

PHASE 2
Final Product Requirements Document
```

Do not skip Phase 1.

Do not merge the phases.

Do not generate the PRD before completing Architecture Review.

---

# Quality Standards

The generated PRD must:

- Be implementation-ready
- Be internally consistent
- Avoid contradictions
- Explain decisions
- Explain tradeoffs
- Explain assumptions
- Remain maintainable
- Remain realistic for Telegram

The PRD must not contain vague statements such as:

```text id="3l83lz"
Implement as needed
Choose appropriate solution
Developer can decide later
```

Every important decision must be documented and justified.

---

# Success Criteria

A successful PRD is one that allows a senior engineer to begin implementation with minimal ambiguity.

The PRD should answer:

- What is being built?
- Why is it being built?
- How does it work?
- How do modules interact?
- How is data stored?
- How are failures handled?
- How is Telegram handled safely?
- How can the system evolve?

without requiring additional architectural clarification.

---

# End of Prompt

Generate:

1. Phase 1 — Architecture Review
2. Phase 2 — Complete Product Requirements Document (PRD)
