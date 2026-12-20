# TDD Part 1 — Technology & Architecture

## 1. Technology Stack

```text
Runtime      : Node.js 22 LTS
Telegram     : GramJS
Database     : MongoDB
ODM          : Mongoose
CLI          : Commander.js
Logging      : Winston
Validation   : Joi
Config       : dotenv + config.json
Dates        : dayjs
Ids          : nanoid
```

---

## 2. Architecture Style

```text
Single Process

node index.js

├── Session Manager
├── Monitoring Worker
├── Recorder Worker
├── Conversion Worker
├── Broadcast Worker
├── Scheduler Worker
└── Admin CLI
```

Workers communicate through MongoDB state.

No direct worker-to-worker communication.

---

## 3. Folder Structure

```text
src/

├── bootstrap/
├── config/
├── models/
├── repositories/
├── services/
├── workers/
├── scheduler/
├── telegram/
├── cli/
├── utils/
└── constants/
```

---

## 4. Layer Rules

```text
Worker
 ↓
Service
 ↓
Repository
 ↓
MongoDB
```

Never:

```text
Worker
 ↓
MongoDB
```

directly.

---

## 5. Repository Pattern

Every collection gets:

```text
AccountRepository
ChannelRepository
MessageRepository
LinkRepository
BatchRepository
BroadcastTaskRepository
```

All database queries stay here.

---

## 6. Service Layer

Business logic belongs here.

Examples:

```text
AccountService
LinkService
MediaService
ConversionService
BroadcastService
```

---

## 7. Error Categories

```text
ValidationError
TelegramError
DatabaseError
ConversionError
BroadcastError
SystemError
```

---

# TDD Part 2 — Data Architecture

## 1. Collections

```text
accounts
channels
messages
links
conversionbatches
broadcasttasks
settings
```

---

## 2. Relationships

```text
Account
  ↓
Channels

Channel
  ↓
Messages

Message
  ↓
Links

Link
  ↓
BroadcastTasks
```

---

## 3. Accounts

Purpose:

```text
Telegram Session Ownership
```

Stores:

```text
name
phone
session
enabled

canMonitor
canConvert
canBroadcast
```

---

## 4. Channels

Stores:

```text
telegramChannelId
title
type

SOURCE
DESTINATION

ownerAccountId
```

Index:

```text
telegramChannelId
```

---

## 5. Messages

Stores:

```text
telegramMessageId
sourceChannelId

messageBody

extractedLinks

mediaId

receivedAt
```

Indexes:

```text
(sourceChannelId, telegramMessageId)
receivedAt
```

FIFO cleanup:

```text
Keep newest N messages

Delete oldest
```

---

## 6. Links

Stores:

```text
normalizedUrl
originalUrl

messageId

sourceChannelId

conversionStatus

broadcastStatus

createdAt
```

Unique index:

```text
normalizedUrl
```

This is primary duplicate protection.

---

## 7. Conversion Batches

Stores:

```text
batchId

provider

requestMessageId

providerResponseMessageId

status

linkIds[]

createdAt
```

Indexes:

```text
status
createdAt
```

---

## 8. Broadcast Tasks

Stores:

```text
linkId

destinationChannelId

accountId

scheduledAt

status

broadcastedAt

telegramMessageId

error
```

Indexes:

```text
status
scheduledAt
destinationChannelId
```

---

## 9. Media Storage

Filesystem only.

Layout:

```text
/media

YYYYMMDD_xxxxxxxxx
```

Example:

```text
20260814_abcd1234
```

MongoDB stores metadata only.

---

## 10. Queue Design

MongoDB collections act as queues.

Examples:

```text
Links

conversionStatus=PENDING
```

```text
BroadcastTasks

status=PENDING
```

No Redis.

No RabbitMQ.

No Kafka.

---

# TDD Part 3 — Processing Flows

## 1. Monitoring Flow

```text
Telegram Update
        ↓
Configured Domain?
        ↓
No → Ignore
        ↓
Yes
        ↓
Create Message
        ↓
Download Media
        ↓
Create Links
```

---

## 2. URL Normalization

Rules:

```text
Lowercase hostname

Remove protocol

Remove trailing slash

Ignore query

Ignore fragment
```

Also map:

```text
terabox
www.terabox

1024tera
1024terabox

terashare
terasharelink
```

to canonical hostname.

Output:

```text
hostname + path
```

only.

---

## 3. Conversion Flow

```text
Link
 ↓
PENDING
 ↓
Batch Builder
 ↓
Batch Created
 ↓
ASSIGNED
 ↓
SENT
 ↓
WAITING_RESPONSE
 ↓
COMPLETED
```

or

```text
FAILED
```

---

### Batch Builder

Every:

```text
batchBuilderIntervalSeconds
```

query:

```js
{
  conversionStatus: "PENDING";
}
```

FIFO order:

```text
Oldest first
```

Batch created only if:

```text
Pending Count >= conversionBatchSize
```

No threshold override.

No forced small batches.

---

## 4. Conversion Message Format

Request:

```text
linkId - URL
linkId - URL
linkId - URL
```

Response expected:

```text
linkId - ConvertedURL
linkId - ConvertedURL
linkId - ConvertedURL
```

Mapping:

```text
Exact linkId matching
```

No fuzzy matching.

---

## 5. Timeout

Default:

```text
300 seconds
```

If exceeded:

```text
Batch → FAILED
```

No retries in MVP.

---

## 6. Broadcast Flow

```text
Link
 ↓
CONVERTED
 ↓
Create Broadcast Tasks
 ↓
PENDING
 ↓
BROADCASTING
 ↓
COMPLETED
```

---

### Broadcast Success

Success means:

```text
Telegram API returned message information
```

Example:

```text
messageId
date
peer
```

---

## 7. Link Lifecycle

```text
PENDING

↓

ASSIGNED_FOR_CONVERSION

↓

CONVERTING

↓

CONVERTED

↓

BROADCAST_TASKS_CREATED

↓

BROADCASTING

↓

ARCHIVED
```

---

## 8. Startup Recovery

```text
Load Config
 ↓
Connect MongoDB
 ↓
Validate Sessions
 ↓
Validate Channels
 ↓
Compare Last Timestamps
 ↓
Fetch Missing History
 ↓
Start Workers
```

---

## 9. Historical Recovery

Per source channel:

```text
Telegram Last Message

vs

Database Last Message
```

If mismatch:

```text
Fetch History
```

Limit:

```text
maxHistoricalMessages
```

After completion:

```text
historyFetchedAt
```

updated.

---

## 10. Logging

Files:

```text
logs/app.log
logs/error.log
```

Rotation:

```text
Daily
```

Retention:

```text
30 days
```

Configurable.

---

## 11. Admin CLI Principle

CLI must only call services.

Never:

```text
CLI
 ↓
MongoDB
```

directly.

Always:

```text
CLI
 ↓
Service
 ↓
Repository
```

---
