T({id:"integration",code:"INT",name:"Integration & Integration Testing",blurb:"Integration patterns, APIs, virtual tables, dual-write, error handling and SIT."},[
["E","What integration options are available for Dynamics 365 / Dataverse?",
`- **Dataverse Web API** (REST, OData) and the SDK for .NET.
- **Power Automate** with hundreds of connectors.
- **Azure Logic Apps** and **Azure Functions** for enterprise integrations.
- **Webhooks** and **Azure Service Bus** for event-driven messages from plugins.
- **Virtual tables**: show external data without copying it.
- **Dual-write**: D365 Finance & Operations sync.
- **Synapse Link / Microsoft Fabric link**: export data for analytics.
- **Middleware**: SSIS/KingswaySoft, MuleSoft, Boomi and others.`],
["E","What is the Dataverse Web API?",
`A RESTful API following the **OData v4** standard. External systems use it to create, read, update and delete rows, call actions and functions, and run queries.

Key points:
- Authentication with **Microsoft Entra ID** (OAuth), usually via an **application user** (app registration) with a security role.
- Supports batching, upsert with alternate keys, and change tracking.
- Subject to **service protection limits**.

Functionally, I define what the integration user can access, so I make sure it gets a dedicated security role with only the needed privileges.`],
["E","When do you choose real-time versus batch integration?",
`**Real-time** (synchronous API calls or near real-time events) when:
- Users need the data immediately (credit check before saving an order).
- Processes depend on the response.

**Batch** (scheduled) when:
- Large volumes (nightly product price updates).
- Data isn't time-critical (reporting).
- The source system can't handle constant calls.

Near real-time event-driven integration (Service Bus) is a good middle option: decoupled, reliable and fast.`],
["E","What is integration testing (SIT), and what does it cover?",
`System integration testing checks that Dynamics 365 and connected systems exchange data correctly end to end.

It covers:
- **Data mapping**: fields arrive with correct values and formats.
- **Triggers**: the right events send data.
- **Direction and timing**: real-time vs batch, order of messages.
- **Error handling**: invalid data, system unavailable, retries.
- **Security**: authentication and permissions.
- **Volumes and performance**.
- **End-to-end business scenarios**, such as order created in CRM → order in ERP → invoice back to CRM.`],
["M","What are virtual tables, and when would you use them?",
`Virtual tables show data from an external source (SQL, SharePoint, OData, F&O) as Dataverse tables **without copying** the data. Users see them in views, forms and lookups.

Use when:
- Data is owned elsewhere and must be current (ERP invoices, stock levels).
- You want to avoid storage costs and sync jobs.

Limitations:
- Performance depends on the source.
- Limited support for some features (some automation, offline, auditing, certain relationships).
- Security is not row-level like normal tables by default.`],
["M","When would you use dual-write versus virtual tables with Finance & Operations?",
`- **Dual-write**: near real-time, bidirectional **copy** of data between F&O and Dataverse. Use for shared master and transactional data that both apps work with: customers, vendors, products, sales orders. Data is physically in both.
- **Virtual tables**: **read or write F&O data live** without storing it in Dataverse. Use for reference data CE users need occasionally: invoice history, inventory.

Many projects use both: dual-write for core master data, virtual tables for look-ups.`],
["M","How do webhooks and Azure Service Bus integrations work with Dataverse?",
`You register a **service endpoint** (Service Bus queue/topic or webhook URL) using the Plugin Registration Tool, then register a step for an event (for example create of Order).

When the event happens, Dataverse sends the execution context (record data) to the endpoint. Asynchronous steps are queued and retried if the endpoint fails.

Benefits:
- No custom code in Dataverse.
- **Decoupled**: if the target system is down, messages wait in the queue.
- Azure Functions or Logic Apps process the messages.`],
["M","Power Automate, Logic Apps or Azure Functions: how do you choose?",
`- **Power Automate**: business-facing automations, approvals, Microsoft 365 connectors, moderate volumes. Licensed per user or per flow.
- **Logic Apps**: enterprise integrations with the same connector designer, Azure monitoring, source control, pay per execution, better for high volume and IT ownership.
- **Azure Functions**: custom code for complex transformation, high performance or anything connectors can't do.

The functional consultant contributes the requirements (volume, latency, ownership); the architect makes the final choice.`],
["M","How do Azure Synapse Link and Microsoft Fabric fit into reporting?",
`They continuously export Dataverse data to a data lake or Fabric (OneLake) with near real-time sync, without loading the transactional system.

Use for:
- **Power BI** reporting on large volumes.
- Combining CRM data with ERP and other sources.
- Historical analysis and data science.

They replaced the older Data Export Service. Functionally, I define which tables are needed, the refresh expectation, and how to handle choice labels (metadata tables).`],
["M","How should integration errors be handled and monitored?",
`- **Retry** transient errors automatically (timeouts, throttling).
- Send failed messages to a **dead-letter queue** or error table.
- **Log** each message with status, correlation ID and error description.
- **Alerts** to the support team via email or Teams when errors exceed a threshold.
- A **dashboard** of integration health in D365 or Azure Monitor.
- **Reprocess** capability once the data is fixed.
- Functional rules for business errors: "customer not found in ERP" should create a task for a user, not just a log entry.`],
["M","What goes into an integration test plan?",
`- **Scope**: interfaces, systems, environments.
- **Entry criteria**: unit-tested interfaces deployed, test data available in all systems.
- **Test scenarios**: create, update, delete, each direction, boundary values, special characters, nulls.
- **Negative tests**: invalid data, target down, duplicate messages, timeouts.
- **End-to-end business flows**.
- **Volume and performance** tests.
- **Roles**: who checks each system.
- **Defect process** and exit criteria.

Each test case lists expected results in both systems.`],
["M","What is the functional consultant's role in an integration?",
`- Define the **business need**: what data, when, why, and who uses it.
- Decide the **system of record** for each data element.
- Produce **data mappings** and transformation rules.
- Define **triggers** (which event sends data) and frequency.
- Define **business error handling**: what users see and do.
- Write **integration test scenarios** and support SIT and UAT.
- Explain integration behaviour in training ("credit limit is read-only because it comes from ERP").`],
["M","Why is master data ownership important, and how do you decide the system of record?",
`If two systems can change the same data without rules, they overwrite each other and data becomes unreliable.

For each data domain (customers, products, prices, credit limits) I agree:
- **Which system creates** the record.
- **Which system owns each field**: CRM may own contacts and phone numbers, ERP owns payment terms and credit limits.
- **Direction of sync** and timing.

Fields owned elsewhere become **read-only** in D365. This is documented in the integration design and signed off by data owners.`],
["H","Customers are mastered in ERP, but sales creates prospects in CRM. Design the account integration.","S",
`- **Prospects** are created in D365 as accounts with Type = Prospect. No ERP record yet.
- When an opportunity is won (or credit check requested), a **"Create customer in ERP"** event sends the account to ERP.
- ERP returns the **customer number**, stored on the account with an alternate key; type becomes Customer.
- Afterwards ERP owns financial fields (payment terms, credit limit), synced to CRM as read-only. CRM owns contacts and marketing fields.
- Address changes follow agreed rules (for example billing address from ERP only).
- Errors create a task for sales ops.

Integration tests include duplicates, rejected credit checks and updates from both sides.`],
["H","Orders are missing in ERP, and the integration shows no errors. How do you investigate?","S",
`1. Pick **specific missing orders** and trace them by ID.
2. Check whether the **trigger fired**: did the order meet the trigger conditions (status, filter)? Check flow run history or the plugin step.
3. Check **message queues**: dead-letter queue, unprocessed messages.
4. Check the **middleware logs** and ERP import logs; errors might be logged only in ERP.
5. Check whether the ERP **rejected silently** (validation), returning success.
6. Fix the cause, reprocess missed orders, and add **reconciliation**: a daily report comparing order counts between systems, and alerts on mismatches.`],
["H","Leads from the company website must create records in Dynamics 365. How would you design it?","S",
`Options:
- **Customer Insights – Journeys forms** embedded on the website: creates contacts or leads, handles consent and duplicates.
- **Power Pages** form if a portal exists.
- **Website calls an API** (Azure Function or Power Automate HTTP trigger) that validates and upserts into Dataverse.

Design points:
- **Spam protection** (captcha), validation.
- **Duplicate handling** by email.
- **Consent** capture for GDPR.
- **Campaign source** fields (UTM parameters).
- **Routing**: assignment rules, and a confirmation email to the prospect.`],
["H","Users' emails stopped syncing with Dynamics 365 after a change. How do you troubleshoot server-side sync?","S",
`1. Check **mailbox status** in D365: approved, test and enable result, and alerts on the mailbox record.
2. Check the **email server profile** (Exchange Online) and its authentication.
3. Check whether the **user's licence or Exchange mailbox** changed (moved, renamed, disabled).
4. Check **synchronisation settings**: incoming email set to Server-Side Synchronization, and user personal options (which emails to track).
5. Review the **Server-side sync performance dashboard** for errors.
6. Retest and re-enable mailboxes; if org-wide, check recent changes to Exchange or the admin account.`],
["H","The ERP test system is not available during your integration testing window. What do you do?","S",
`- **Raise the risk** early with the project manager; it affects the timeline.
- Test the D365 side with **mocks or stubs**: a mock API returning sample responses, or messages verified on the Service Bus queue.
- Test **mappings and payloads** against the agreed contract (schema).
- Agree a **reduced end-to-end test** window when ERP is available, focusing on critical flows.
- Make sure **UAT** includes end-to-end integration scenarios.
- Document what was and wasn't tested for the go-live decision.`]
]);
