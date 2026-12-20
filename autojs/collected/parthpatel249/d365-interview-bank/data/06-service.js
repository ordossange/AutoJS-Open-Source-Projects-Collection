T({id:"customer-service",code:"SVC",name:"Customer Service",blurb:"Cases, queues, routing, SLAs, entitlements, knowledge and omnichannel."},[
["E","Describe the case lifecycle in Dynamics 365 Customer Service.",
`1. **Create**: from email, phone, chat, portal, or manually. Customer, title, subject, product and priority are captured.
2. **Route**: to a queue or agent with routing rules or unified routing.
3. **Work**: the agent researches, uses knowledge articles, logs activities, may escalate.
4. **Resolve**: a Case Resolution activity records the resolution type and description. Open activities must be closed first.
5. **Reactivate** if the customer comes back, or **cancel** if not needed.

The standard BPF stages are Identify, Research and Resolve. SLA timers run alongside.`],
["E","What are queues, and what is the difference between public and private queues?",
`A queue is a list of work items (cases, activities, custom records) waiting to be picked up. Agents can **pick** an item, **release** it or **route** it to another queue.

- **Public queue**: visible to everyone with queue access.
- **Private queue**: only members can see it, such as "VIP Support".

Every user and team gets a default queue. In unified routing, queues also hold assignment settings and operating hours.`],
["E","What is an entitlement?",
`An entitlement defines what support a customer is entitled to:
- Number of cases or hours allowed, with a start and end date.
- Allowed channels (phone, email, web).
- Products covered.
- An associated **SLA**.

When a case is created, the default entitlement for the customer is applied and its terms are decremented when the case is resolved. Entitlements replaced the old contract table, which is deprecated.`],
["E","What is an SLA, and what is an SLA KPI?",
`A **Service Level Agreement** defines the time targets for service, such as first response within 4 hours and resolution within 24 hours.

- An **SLA KPI** is the measured metric (first response by, resolve by).
- **SLA items** apply KPIs with conditions, such as priority = High.
- Each item has a **warning** and **failure** time, with actions (Power Automate flows) like notifying a manager.
- **SLA KPI instances** track the status on each case: in progress, nearing non-compliance, succeeded, non-compliant.

SLAs use a **customer service schedule** for business hours and holidays.`],
["E","What are the knowledge article lifecycle stages?",
`- **Draft**: being written.
- **Needs review / In review**: optional review step.
- **Approved**: ready to publish.
- **Scheduled**: will publish on a set date.
- **Published**: visible to agents and, if configured, the portal.
- **Expired**: past its expiry date.
- **Archived** or **Discarded**.

Articles support versions (major and minor) and translations. Agents can link articles to cases, which shows which articles solve which problems.`],
["E","What is the difference between the Customer Service Hub and the Customer Service workspace?",
`- **Customer Service Hub**: single-session app. One record at a time, standard navigation.
- **Customer Service workspace**: **multi-session** app. Agents open several cases or conversations as tabs, with the productivity pane (Copilot, knowledge, smart assist, agent scripts, macros).

For agents handling many cases or live channels, the workspace is the recommended app. Back-office staff often stay in the Hub.`],
["E","What channels can Dynamics 365 support for customer service?",
`- **Email** (email-to-case through automatic record creation rules).
- **Phone**: manual logging, or voice channel with Azure Communication Services.
- **Live chat** on websites.
- **Digital messaging**: SMS, WhatsApp, Facebook Messenger, Microsoft Teams and others.
- **Self-service portal** with Power Pages.
- **Bots** through Copilot Studio with handoff to agents.

Live channels are part of Omnichannel / Contact Center capabilities, which need the right licences.`],
["M","How does automatic record creation and update work (email to case)?",
`Rules are configured per queue or channel:
- When an email arrives in the support mailbox (linked to a queue), the rule checks conditions.
- It creates a **case**, links the email, and sets customer, priority and routing.
- Options control whether to create cases for unknown senders and whether to create a contact for them.
- **Replies** to existing cases are linked by the tracking token or conversation, so they don't create new cases.

Rules are configured with Power Automate behind the scenes, so you can extend the actions.`],
["M","What is the difference between basic routing rules and unified routing?",
`- **Basic routing rule sets**: route cases to a queue or user by conditions. Agents still pick work from queues.
- **Unified routing**: AI-assisted routing of cases, activities and conversations across all channels. It:
  - Classifies work with rules or machine learning (skills, priority, sentiment).
  - Routes to queues through **workstreams** and **route-to-queue rulesets**.
  - **Assigns** to agents based on capacity, presence and skills (push model).

Unified routing is the modern approach for contact centres with live channels or skill-based assignment.`],
["M","Explain the key concepts in unified routing.",
`- **Workstream**: a container of routing and work distribution settings for a type of work (cases, chat).
- **Classification rules**: add data like skills, priority or language.
- **Route-to-queue rules**: send work to the right queue.
- **Assignment methods**: highest capacity, round robin, advanced (custom rulesets), or custom prioritisation.
- **Capacity profiles**: how many items an agent can handle at once.
- **Presence**: Available, Busy, Away.
- **Skills and proficiency**: match work requiring skills to agents who have them.
- **Overflow** handling when queues are full or outside operating hours.`],
["M","Explain parent/child cases, case merge and case resolution.",
`- **Parent/child cases**: a major incident (parent) with many customer cases (children). Settings decide which fields children inherit and whether resolving the parent closes children.
- **Merge**: combine duplicate cases into one; activities and notes move to the master case, and the others are cancelled.
- **Resolution**: requires a resolution type and description, and optionally billable time. Open activities must be closed, unless settings allow resolving with open activities.

These features matter for incident management and accurate reporting.`],
["M","How do SLAs handle business hours, holidays and pausing?",
`- A **customer service schedule** (calendar) defines working hours per day, and a **holiday schedule** defines non-working days.
- The SLA uses the schedule to calculate due times only in working time.
- **Pause and resume**: when the case enters statuses like "Waiting for customer", the SLA timer pauses. Pause statuses are configured in settings, and can be set per SLA.
- Different schedules can apply per region or customer tier.

I always test SLAs with cases created on Friday afternoon and before public holidays.`],
["M","What productivity tools do agents have in the Customer Service workspace?",
`- **Copilot**: case and conversation summaries, draft emails, answers from knowledge.
- **Agent scripts**: guided steps for calls (for example identity verification).
- **Macros**: automate repeated actions with one click (open a form, populate fields, resolve).
- **Knowledge search** in the productivity pane.
- **Smart assist**: suggests similar cases and articles.
- **Quick replies** for chat.
- **Timeline** with filters.

These reduce handle time and help new agents follow the process.`],
["M","How do you capture customer satisfaction in Dynamics 365?",
`- **Post-conversation surveys** for chat and messaging channels.
- **Survey tools** (Customer Voice historically, or Microsoft Forms / third-party tools) triggered by Power Automate when a case is resolved.
- Store responses on the case or a survey response table with a CSAT score.
- Dashboards show CSAT by agent, queue and product, and low scores trigger follow-up tasks.

I check that survey frequency rules avoid sending too many surveys to the same customer.`],
["M","What reporting and analytics options exist for Customer Service?",
`- **Views, charts and dashboards**, including interactive dashboards with streams for agents and tiles for supervisors.
- **Historical analytics**: KPIs like case volume, resolution time, CSAT, agent performance.
- **Real-time analytics** for live channels: wait times, queue length, agent status.
- **Power BI** for cross-system and executive reporting, often through Synapse Link or Fabric.
- **SLA KPI reports** to track compliance.

I define the KPI definitions in a document first, because "resolution time" can be calculated in several ways.`],
["M","What is the difference between contracts and entitlements?",
`Contracts (with contract lines and templates) were the old way of tracking support agreements. They are **deprecated**.

**Entitlements** are the current approach:
- Linked to accounts or contacts.
- Define cases or hours allowed, channels and products.
- Linked to SLAs.
- Can be applied automatically to new cases.

For new implementations I use entitlements, and in upgrades I migrate active contracts into entitlements.`],
["H","Gold customers need a 4-hour response and Silver an 8-hour response. Business hours differ by country. Design it.",
`- Store the support tier on Account (or derive it from the active entitlement).
- Create **customer service schedules** per country with holiday schedules.
- Create an **SLA** with SLA items:
  - Gold: first response 4 business hours.
  - Silver: first response 8 business hours.
  - Warning at 75% of the time, with a flow alerting the queue supervisor.
- Apply the schedule dynamically: use a separate SLA per region if needed.
- Pause the SLA when status is Waiting for Customer.
- Dashboard of cases nearing breach per queue.

Test cases: Gold case created Friday 4pm UK, and a case on a public holiday.`,"S"],
["H","Every customer reply to a support email creates a new case. How do you fix it?",
`**Check**:
- Is the **tracking token** enabled in email settings, and is it in the subject of outgoing emails?
- Is the automatic record creation rule set to create a case for every email, even from known senders on existing cases?
- Are agents replying from Outlook outside CRM, so the email has no link to the case?

**Fix**:
- Enable the tracking token and correlation.
- Configure the rule to **not create a case** if the email is a reply linked to an active case, and to link it instead.
- Train agents to reply from the case.
- Merge existing duplicates.`,"S"],
["H","The client has L1, L2 and L3 support teams with escalation between them. Design the process.",
`- **Queues** for L1, L2 and L3 (per product if needed).
- **Escalation**: a button or field (Escalation Level) that routes the case to the next queue with unified routing or routing rules, with escalation reason required.
- **Escalated** flag and date for reporting.
- **SLAs** continue across levels; L2/L3 may have their own internal KPIs.
- **Knowledge**: L2/L3 create articles after solving so L1 can handle it next time.
- **Dashboards** per level: incoming escalations, ageing.

I'd confirm whether L3 is an external vendor, which might need a portal or integration.`,"S"],
["H","Agents spend too long searching for answers. How would you design a knowledge management approach?",
`- **Content**: audit existing FAQs and documents; prioritise the top 20 case types by volume.
- **Structure**: categories, keywords and article templates (problem, cause, solution).
- **Process**: agents can create drafts from cases; a knowledge manager reviews and publishes. Expiry dates trigger review.
- **Tools**: knowledge search in the productivity pane, suggested articles from Copilot or smart assist, links on cases.
- **Portal**: publish selected articles externally for self-service.
- **Measure**: article usage, cases linked to articles, and reduction in handle time.`,"S"],
["H","The client wants website chat with a bot that answers common questions and hands off to a person when needed.",
`- **Chat channel** configured in Omnichannel / Contact Center, with the widget added to the website.
- **Copilot Studio bot** connected to the chat workstream: answers FAQs from knowledge, collects name, account and issue.
- **Handoff**: when the bot can't help or the customer asks, transfer with context (transcript, collected variables) to a human queue.
- **Routing**: unified routing by language and skill; capacity profiles for agents.
- **Pre-chat survey**, operating hours and offline message.
- **Post-chat**: create or link a case; transcript saved; CSAT survey.

Success measures: containment rate, CSAT and handle time.`,"S"],
["H","The client measures first contact resolution (FCR) and average handle time (AHT). How do you deliver reporting?",
`1. **Define** each KPI with the client. FCR: cases resolved without reopening and with one inbound interaction? AHT: talk time only, or including after-call work?
2. **Capture the data**: reopen count, number of customer interactions, channel, conversation durations (from Omnichannel), resolution date.
3. **Report**: historical analytics for out-of-the-box KPIs; Power BI for custom definitions, using Synapse Link or Fabric for large volumes.
4. **Validate** numbers against a sample of cases with the operations team.
5. **Operationalise**: dashboards in weekly team reviews.`,"S"]
]);
