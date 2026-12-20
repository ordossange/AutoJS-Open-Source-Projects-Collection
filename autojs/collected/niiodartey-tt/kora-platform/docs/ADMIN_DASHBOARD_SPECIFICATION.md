# Kora Platform Admin Dashboard Specification

## Overview

The Kora Admin Dashboard is a comprehensive web-based management interface for operating and monitoring the Kora escrow platform. Based on the audited backend and mobile features, this specification outlines all necessary administrative capabilities for platform operations, user management, financial oversight, and system monitoring.

## Core Requirements

### Technology Stack
- **Frontend**: React 18+ with TypeScript
- **UI Framework**: Material-UI (MUI) v5+ or similar enterprise component library
- **State Management**: Redux Toolkit or Zustand
- **Charts**: Chart.js or Recharts for data visualization
- **Real-time Updates**: WebSocket integration for live data
- **Authentication**: JWT-based admin authentication with role-based access

### Security & Access Control
- Multi-level admin roles (Super Admin, Operations Admin, Finance Admin, Support Admin)
- Two-factor authentication for admin accounts
- Session management with automatic logout
- Audit logging for all admin actions
- IP whitelisting and geographic restrictions

## Dashboard Structure

### 1. Main Dashboard (Overview)

#### Key Metrics Cards
```
┌─────────────────────────────────────────────────────────────┐
│                    KORA PLATFORM OVERVIEW                    │
├─────────────────────────────────────────────────────────────┤
│ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ │
│ │ TOTAL USERS │ │ ACTIVE      │ │ TOTAL       │ │ MONTHLY     │ │
│ │             │ │ ESCROWS     │ │ REVENUE     │ │ GROWTH      │ │
│ │  12,847     │ │  1,234      │ │ ₵247,891    │ │  +23.5%     │ │
│ │ +156 this wk│ │ +89 today   │ │ +₵12,345   │ │             │ │
│ └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘ │
├─────────────────────────────────────────────────────────────┤
│ ┌─────────────────────┐ ┌─────────────────────┐              │
│ │ PENDING DISPUTES    │ │ SYSTEM HEALTH       │              │
│ │                     │ │                     │              │
│ │ ⚠️ 23 disputes      │ │ ✅ All systems OK   │              │
│ │ 12 escalated        │ │                     │              │
│ └─────────────────────┘ └─────────────────────┘              │
└─────────────────────────────────────────────────────────────┘
```

#### Real-time Activity Feed
- Recent escrow creations and completions
- Dispute escalations and resolutions
- Failed payment notifications
- System alerts and maintenance notices

#### Charts & Analytics
- User registration trends (daily/weekly/monthly)
- Escrow volume and value over time
- Revenue breakdown by category
- Geographic distribution of users
- Payment method usage statistics

### 2. User Management

#### User Overview Table
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              USER MANAGEMENT                                   │
├─────────────────────────────────────────────────────────────────────────────────┤
│ Search: [_________________] [🔍] [📥 Export] [👤 Add User] [⚙️ Bulk Actions]    │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌───┬──────────────┬─────────────┬────────────┬─────────┬────────────┬──────┐ │
│ │   │ User ID      │ Name        │ Phone      │ Status  │ KYC Status│Role  │ │
│ ├───┼──────────────┼─────────────┼────────────┼─────────┼────────────┼──────┤ │
│ │👤 │ USR-001234   │ John Doe    │ 0241234567 │ ACTIVE  │ APPROVED   │BUYER │ │
│ │👥 │ USR-001235   │ Jane Smith  │ 0541234568 │ PENDING │ PENDING    │SELLER│ │
│ │🚫 │ USR-001236   │ Bad Actor   │ 0201234569 │ SUSPENDED│REJECTED   │BUYER │ │
│ └───┴──────────────┴─────────────┴────────────┴─────────┴────────────┴──────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

#### User Detail View
- Complete user profile information
- Account balances and transaction history
- Device information and login history
- Risk assessment scores
- KYC document status and verification
- Associated escrows and disputes

#### Bulk Operations
- Bulk user status changes
- Bulk messaging
- Bulk export of user data
- Risk scoring updates

### 3. Direct Escrow Management (Not Wallet-Based)

**Direct Escrow Model:** Funds flow directly from buyer's payment method to dedicated escrow accounts, providing enhanced security and fraud prevention without user wallet storage.

#### Direct Escrow Overview
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                        DIRECT ESCROW MANAGEMENT                                │
├─────────────────────────────────────────────────────────────────────────────────┤
│ Filters: [All] [Pending] [Funded] [Shipped] [Delivered] [Disputed] [Completed] │
│ Search: [_________________] [🔍] [📊 Analytics] [📤 Export]                    │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────────┬──────────────┬────────────┬────────────┬────────────┬─────────────┐ │
│ │ Status  │ Reference    │ Buyer      │ Seller     │ Amount     │ Created     │ │
│ ├─────────┼──────────────┼────────────┼────────────┼────────────┼─────────────┤ │
│ │ 🔄 PENDING│ ESC-20241201│ John Doe   │ Jane Smith │ ₵500.00    │ 2 hours ago │ │
│ │ ✅ FUNDED │ ESC-20241201│ Alice Brown│ Bob Wilson │ ₵1,200.00  │ 1 day ago   │ │
│ │ 🚚 SHIPPED│ ESC-20241201│ Charlie D  │ Diana E    │ ₵750.00    │ 3 days ago  │ │
│ │ ⚠️ DISPUTED│ ESC-20241201│ Eve F      │ Frank G    │ ₵300.00    │ 5 days ago  │ │
│ └─────────┴──────────────┴────────────┴────────────┴────────────┴─────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

**Direct Escrow Benefits:**
- Enhanced security with segregated accounts
- No user wallet storage reduces fraud risk
- Immediate fund availability for release
- Clear audit trail from payment to escrow

#### Escrow Detail Management
- Complete escrow timeline with all events
- Payment status and transaction details
- Chat history between buyer and seller
- Document verification status
- Rider assignment and delivery tracking
- Dispute history and resolution

#### Manual Interventions
- Force escrow state changes
- Manual fund releases
- Refund processing
- Cancellation with reason logging
- Priority escalation

### 4. Financial Management

#### Revenue Dashboard
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              FINANCIAL OVERVIEW                                 │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ │
│ │ PLATFORM FEES   │ │ PAYMENT FEES    │ │ WITHDRAWAL FEES │ │ TOTAL REVENUE   │ │
│ │ ₵45,678.90      │ │ ₵12,345.67      │ │ ₵8,901.23       │ │ ₵247,891.45     │ │
│ │ +₵2,134 this wk │ │ +₵567 this wk   │ │ +₵234 this wk    │ │ +₵12,345 this mo│ │
│ └─────────────────┘ └─────────────────┘ └─────────────────┘ └─────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────────────────────────────────────────────────────────────────────────────┐ │
│ │                        REVENUE BREAKDOWN (Last 30 Days)                     │ │
│ │                                                                             │ │
│ │ ████████████████████████████████████████ 65% Escrow Fees                     │ │
│ │ ███████████████ 25% Payment Processing                                      │ │
│ │ ████ 10% Other Services                                                     │ │
│ │                                                                             │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

#### Account Balances & Reconciliation
- System account balances (Float accounts, Revenue, etc.)
- Daily reconciliation status
- Balance discrepancy alerts
- Manual reconciliation tools
- Financial reporting exports

#### Payment Provider Management
- MTN MoMo account status and balances
- Vodafone Cash integration status
- AirtelTigo integration status
- Payment failure analysis
- Provider-specific metrics

### 5. Dispute Resolution Center

#### Dispute Queue Management
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                          DISPUTE RESOLUTION CENTER                             │
├─────────────────────────────────────────────────────────────────────────────────┤
│ Queue: [All] [Auto] [Fast Track] [Escalated] [Appeals]  [🔄 Refresh] [📊 Stats] │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────┬──────────────┬─────────────┬─────────────┬─────────────┬──────────────┐ │
│ │Pri  │ Dispute ID   │ Escrow Ref  │ Category    │ Status      │ Assigned To  │ │
│ ├─────┼──────────────┼─────────────┼─────────────┼─────────────┼──────────────┤ │
│ │🔴   │ DSP-001234   │ ESC-567890  │ ITEM_NOT_   │ ESCALATED   │ John Admin   │ │
│ │      │              │             │ AS_DESCRIBED│             │              │ │
│ │🟡   │ DSP-001235   │ ESC-567891  │ ITEM_DAMAGED│ AUTO_PENDING│ AI System    │ │
│ │🟢   │ DSP-001236   │ ESC-567892  │ SELLER_FRAUD│ RESOLVED    │ AI System    │ │
│ └─────┴──────────────┴─────────────┴─────────────┴─────────────┴──────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

#### Dispute Detail Investigation
- Complete dispute timeline
- Evidence management (photos, chat logs, GPS data)
- AI analysis results and confidence scores
- Manual review interface
- Resolution options with fund movement
- Appeal handling workflow

#### Analytics & Learning
- Dispute rate trends
- Resolution time metrics
- AI accuracy tracking
- Common dispute categories
- Fraud pattern detection

### 6. System Monitoring & Operations

#### System Health Dashboard
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                            SYSTEM HEALTH MONITOR                                │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ │
│ │ API RESPONSE    │ │ DATABASE       │ │ REDIS CACHE     │ │ WEBSOCKET       │ │
│ │ TIME            │ │ CONNECTIONS    │ │ HIT RATE        │ │ CONNECTIONS     │ │
│ │ 145ms ✅        │ │ 23/100         │ │ 94.2%           │ │ 1,247 active    │ │
│ │ Normal          │ │ Healthy        │ │ Good            │ │ Normal          │ │
│ └─────────────────┘ └─────────────────┘ └─────────────────┘ └─────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─────────────────────────────────────────────────────────────────────────────┐ │
│ │                          RECENT SYSTEM EVENTS                               │ │
│ │ ⚠️ High API latency detected (10:23 AM)                                    │ │
│ │ ✅ Database backup completed (9:00 AM)                                     │ │
│ │ 🔄 Ledger integrity check passed (8:00 AM)                                 │ │
│ │ ⚠️ Payment webhook timeout - MTN (7:45 AM)                                 │ │
│ │ ✅ Dispute auto-resolution completed (6:30 AM)                             │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

#### Error Monitoring & Alerts
- Real-time error tracking
- Alert configuration and management
- Error categorization and trends
- Automated incident response
- Performance bottleneck identification

#### Audit Logging
- Complete audit trail of all admin actions
- User activity monitoring
- Security event logging
- Compliance reporting tools

### 7. Content & Communication Management

#### Notification Management
- System-wide announcements
- Targeted user messaging
- Push notification campaigns
- Email template management
- Notification delivery tracking

#### Support Ticket System
- Customer support ticket management
- Knowledge base management
- FAQ and help content
- Automated responses
- Escalation workflows

### 8. Configuration & Settings

#### System Configuration
- Platform fee settings
- Risk threshold adjustments
- Payment provider configurations
- Feature flags and toggles
- Maintenance mode controls

#### Security Settings
- Admin user management
- Role and permission configuration
- Security policy settings
- API rate limiting configuration
- Geographic access controls

## Detailed Mockups

### Main Dashboard Wireframe
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│ KORA ADMIN DASHBOARD                           [👤 Admin User] [⚙️ Settings] [🚪 Logout] │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ DASHBOARD ────────────────────────────────────────────────────────────────┐ │
│ │  [🏠] Dashboard  [👥] Users  [💰] Escrows  [⚖️] Disputes  [📊] Analytics     │ │
│ │  [🔧] Operations  [💳] Finance  [🔔] Notifications  [⚙️] Settings           │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ KEY METRICS ──────────────────────────────────────────────────────────────┐ │
│ │  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ │ │
│ │  │ TOTAL USERS │ │ ACTIVE      │ │ TOTAL       │ │ MONTHLY     │ │ PENDING     │ │ │
│ │  │             │ │ ESCROWS     │ │ REVENUE     │ │ GROWTH      │ │ DISPUTES    │ │ │
│ │  │  12,847     │ │  1,234      │ │ ₵247,891    │ │  +23.5%     │ │     23      │ │ │
│ │  │ +156 this wk│ │ +89 today   │ │ +₵12,345   │ │             │ │ +5 today    │ │ │
│ │  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘ │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ RECENT ACTIVITY ──────────────────┐ ┌─ SYSTEM ALERTS ──────────────────────┐ │
│ │ 🕒 2 min ago: New escrow created   │ │ ⚠️  3 high-priority disputes        │ │
│ │ 🕒 5 min ago: Payment completed    │ │ ⚠️  2 failed payment webhooks       │ │
│ │ 🕒 8 min ago: User registered      │ │ ✅  All systems operational         │ │
│ │ 🕒 12 min ago: Dispute resolved    │ │ 🔄  Next backup in 4 hours          │ │
│ │ 🕒 15 min ago: Withdrawal processed│ │                                      │ │
│ └─────────────────────────────────────┘ └──────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ ANALYTICS CHARTS ──────────────────────────────────────────────────────────┐ │
│ │ ┌─ User Growth ──────────────────┐ ┌─ Revenue Trends ──────────────────────┐ │
│ │ │                               │ │                                       │ │
│ │ │          📈                   │ │          📊                           │ │
│ │ │        📈   📈                │ │        📊     📊                      │ │
│ │ │      📈     📈   📈            │ │      📊        📊    📊               │ │
│ │ │    📈       📈     📈          │ │    📊           📊      📊            │ │
│ │ │  📈         📈       📈        │ │  📊              📊        📊         │ │
│ │ │📈           📈         📈      │ │📊                 📊          📊       │ │
│ │ └───────────────────────────────┘ └───────────────────────────────────────┘ │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

### Dispute Resolution Interface
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│ DISPUTE RESOLUTION CENTER                     [🔙 Back] [📊 Analytics] [📋 Queue] │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ DISPUTE DETAILS ───────────────────────────────────────────────────────────┐ │
│ │ Dispute ID: DSP-001234                    Status: ESCALATED                 │ │
│ │ Escrow: ESC-567890                        Amount: ₵500.00                   │ │
│ │ Buyer: John Doe (USR-001234)              Seller: Jane Smith (USR-005678)   │ │
│ │ Category: ITEM_NOT_AS_DESCRIBED           Priority: HIGH                     │ │
│ │ Created: Dec 18, 2025 10:30 AM           Due: Dec 20, 2025 10:30 AM        │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ EVIDENCE REVIEW ──────────────────────┐ ┌─ AI ANALYSIS ────────────────────┐ │
│ │ 📸 Buyer Photos: 3 uploaded            │ │ 🤖 AI Confidence: 87%            │ │
│ │ 📸 Seller Photos: 2 uploaded           │ │ Recommended: BUYER_REFUND       │ │
│ │ 💬 Chat History: 45 messages           │ │ Reasoning: Photo mismatch        │ │
│ │ 📍 GPS Data: Available                 │ │ Evidence Strength: STRONG        │ │
│ │ 📄 Documents: Purchase receipt         │ │                                     │ │
│ └─────────────────────────────────────────┘ └───────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ RESOLUTION OPTIONS ────────────────────────────────────────────────────────┐ │
│ │ ○ Full refund to buyer (₵500.00)                                            │ │
│ │ ○ Full release to seller (₵500.00)                                          │ │
│ │ ● Partial: [___50___]% to buyer, [___50___]% to seller                     │ │
│ │ ○ Escalate to senior admin                                                  │ │
│ │ ○ Require additional evidence                                               │ │
│ │                                                                             │ │
│ │ Resolution Notes:                                                           │ │
│ │ [________________________________________________________________________]  │ │
│ │ [________________________________________________________________________]  │ │
│ │ [________________________________________________________________________]  │ │
│ │                                                                             │ │
│ │ [💾 Save Draft] [✅ Submit Resolution] [❌ Reject Dispute]                  │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

### User Management Interface
```
┌─────────────────────────────────────────────────────────────────────────────────┐
│ USER MANAGEMENT                              [🔍 Search] [📥 Export] [➕ Add User] │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ FILTERS ───────────────────────────────────────────────────────────────────┐ │
│ │ Status: [All] [Active] [Pending] [Suspended] [Banned]                        │ │
│ │ KYC: [All] [Not Started] [Pending] [Approved] [Rejected]                     │ │
│ │ Role: [All] [Buyer] [Seller] [Admin]                                         │ │
│ │ Risk Level: [All] [Low] [Medium] [High] [Critical]                           │ │
│ │ Date Range: [____________] to [____________]                                 │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ USER LIST ─────────────────────────────────────────────────────────────────┐ │
│ │ ┌───┬──────────────┬─────────────┬────────────┬─────────┬────────────┬─────┐ │ │
│ │ │   │ User ID      │ Name        │ Phone      │ Status  │ KYC Status│Risk │ │ │
│ │ ├───┼──────────────┼─────────────┼────────────┼─────────┼────────────┼─────┤ │ │
│ │ │👤 │ USR-001234   │ John Doe    │ 0241234567 │ ACTIVE  │ APPROVED   │ LOW │ │ │
│ │ │👥 │ USR-001235   │ Jane Smith  │ 0541234568 │ PENDING │ PENDING    │ MED │ │ │
│ │ │🚫 │ USR-001236   │ Bad Actor   │ 0201234569 │ SUSPENDED│REJECTED   │HIGH │ │ │
│ │ └───┴──────────────┴─────────────┴────────────┴─────────┴────────────┴─────┘ │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────────────────────────┤
│ ┌─ USER DETAIL PANEL ─────────────────────────────────────────────────────────┐ │
│ │ ┌─ PROFILE ──────────────────────┐ ┌─ ACCOUNT STATUS ──────────────────────┐ │ │
│ │ │ Name: John Doe                 │ │ Balance: ₵1,250.00                    │ │ │
│ │ │ Phone: 0241234567              │ │ Available: ₵1,000.00                 │ │ │
│ │ │ Email: john@example.com        │ │ Held: ₵250.00                        │ │ │
│ │ │ Joined: Dec 1, 2025            │ │ Last Login: 2 hours ago              │ │ │
│ │ │ KYC Status: APPROVED            │ │ Risk Score: 15/100                  │ │ │
│ │ └─────────────────────────────────┘ └───────────────────────────────────────┘ │ │
│ │ ┌─ RECENT ACTIVITY ────────────────────────────────────────────────────────┐ │ │
│ │ │ 🕒 Dec 18, 10:30 AM - Created escrow ESC-001234 (₵500.00)               │ │ │
│ │ │ 🕒 Dec 17, 3:45 PM - Completed payment to seller                         │ │ │
│ │ │ 🕒 Dec 16, 9:15 AM - Updated profile information                         │ │ │
│ │ │ 🕒 Dec 15, 7:20 PM - Logged in from new device                           │ │ │
│ │ └───────────────────────────────────────────────────────────────────────────┘ │ │
│ │ ┌─ ACTIONS ────────────────────────────────────────────────────────────────┐ │ │
│ │ │ [👁️ View Full Profile] [💬 Send Message] [🚫 Suspend User] [✅ Activate] │ │ │
│ │ │ [📊 View Transactions] [⚠️ Flag for Review] [🗑️ Delete User] [💾 Save]    │ │ │
│ │ └───────────────────────────────────────────────────────────────────────────┘ │ │
│ └─────────────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────────────┘
```

## Implementation Priority

### Phase 1: Core Operations (Weeks 1-4)
1. **Main Dashboard** - Overview metrics and real-time monitoring
2. **User Management** - Basic user CRUD and status management
3. **Escrow Oversight** - View and basic intervention capabilities
4. **System Health** - Basic monitoring and alerts

### Phase 2: Financial Management (Weeks 5-8)
1. **Financial Dashboard** - Revenue tracking and reconciliation
2. **Payment Monitoring** - Provider status and failure analysis
3. **Audit Logging** - Complete audit trail implementation
4. **Reporting Tools** - Basic export and analytics

### Phase 3: Advanced Features (Weeks 9-12)
1. **Dispute Resolution Center** - Full dispute management workflow
2. **Real-time Operations** - WebSocket integration for live updates
3. **Advanced Analytics** - Predictive analytics and insights
4. **Bulk Operations** - Mass user and escrow management

### Phase 4: Enterprise Features (Weeks 13-16)
1. **Multi-admin Support** - Role-based access and team management
2. **API Management** - Third-party integrations and webhooks
3. **Advanced Security** - SOC2 compliance and advanced monitoring
4. **Scalability Features** - Performance optimization and caching

## Technical Requirements

### API Endpoints Needed
```
GET    /admin/dashboard/metrics              # Dashboard metrics
GET    /admin/users                          # User list with filters
POST   /admin/users/{id}/status              # Update user status
GET    /admin/escrows                        # Escrow list with filters
POST   /admin/escrows/{id}/intervene         # Manual escrow intervention
GET    /admin/disputes                       # Dispute queue
POST   /admin/disputes/{id}/resolve          # Dispute resolution
GET    /admin/finance/overview               # Financial metrics
GET    /admin/system/health                  # System health status
POST   /admin/system/maintenance             # Maintenance mode toggle
```

### Database Requirements
- Admin user table with roles and permissions
- Audit log table for all admin actions
- System configuration table
- Notification queue table
- Admin session management

### Security Considerations
- Admin action logging (who, what, when, why)
- Two-factor authentication for all admin accounts
- Session timeout and concurrent session limits
- IP-based access restrictions
- Data export encryption and audit trails

This specification provides a comprehensive foundation for building a production-ready admin dashboard that can effectively manage and monitor the Kora escrow platform operations.