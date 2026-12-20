T({id:"fundamentals",code:"FUN",name:"Platform Fundamentals",blurb:"Dynamics 365 CE, Dataverse, Power Platform, environments and the app landscape."},[
["E","What is Microsoft Dynamics 365 Customer Engagement (CRM), and how does it relate to Dataverse and the Power Platform?",
`Dynamics 365 Customer Engagement (CE) is Microsoft's family of CRM apps: Sales, Customer Service, Field Service, Customer Insights and Project Operations.

All of them are **model-driven apps built on Dataverse**, the Power Platform's data and business-logic layer. So a D365 Sales environment is really a Dataverse environment with Microsoft's Sales solutions installed.

- Dataverse stores the data (tables, columns, relationships) and enforces security.
- Power Apps, Power Automate, Power BI, Power Pages and Copilot Studio all work on the same data.
- This means I can extend D365 with low-code tools instead of custom code in most cases.`],
["E","What is Dataverse, and what changed in its terminology?",
`Dataverse is the cloud data platform under Dynamics 365 and Power Apps. It provides tables, relationships, security, business logic, auditing and APIs.

Microsoft renamed the core terms in 2020, and interviewers expect you to know both:
- Entity → **Table**
- Field / attribute → **Column**
- Record → **Row**
- Option set → **Choice**; multi-select option set → **Choices**
- Two options → **Yes/No**

In client conversations I use the term the client recognises, and in documents I use the current terms.`],
["E","What is the difference between a model-driven app and a canvas app?",
`- **Model-driven app**: the UI is generated from the data model. You configure tables, forms, views, dashboards and the sitemap, and the layout is consistent and responsive. All D365 CE apps are model-driven. Best for process-heavy, data-rich work.
- **Canvas app**: you design the screen pixel by pixel, like a slide, and connect to many data sources. Best for task-focused or mobile experiences, such as a site inspection checklist.

A canvas app can also be embedded in a model-driven form or opened as a custom page when a specific screen needs a richer layout.`],
["E","Name the main Dynamics 365 Customer Engagement apps and what each one is for.",
`- **Sales**: leads, opportunities, quotes, orders, forecasting and seller productivity.
- **Customer Service**: cases, queues, SLAs, entitlements, knowledge base and multi-session agent workspace.
- **Contact Center / Omnichannel**: chat, voice, SMS and social messaging with unified routing.
- **Field Service**: work orders, scheduling, resources, inventory and the technician mobile app.
- **Customer Insights – Journeys** (formerly Marketing): emails, journeys, events and lead nurturing.
- **Customer Insights – Data**: unified customer profiles and segments.
- **Project Operations**: project-based services from quote to invoice.`],
["E","What is the Unified Interface?",
`The Unified Interface is the modern, responsive client for all model-driven apps. It replaced the legacy web client, which was retired in 2020.

Key points:
- One UI that adapts to desktop, tablet and phone.
- Apps are built with the app designer: each app shows only the tables and areas a role needs.
- Supports multi-session workspaces, custom pages and PCF controls.
- Old client-side code using {{Xrm.Page}} had to move to the {{formContext}} API.`],
["E","How does Dynamics 365 CE differ from Dynamics 365 Finance & Operations, and how do they connect?",
`- **CE** (Sales, Service, Field Service) manages customer-facing processes and runs on Dataverse.
- **Finance & Operations** (Finance, Supply Chain) is the ERP: general ledger, inventory, procurement and production, on its own database.

They connect through:
- **Dual-write**: near real-time, bidirectional sync of shared tables such as customers, products and sales orders.
- **Virtual tables**: F&O data shown in Dataverse without copying it.
- Business events and custom integration.

As a functional consultant I make sure each data domain has one system of record, for example customer credit limits are mastered in Finance.`],
["E","What is an environment, and what types exist?",
`An environment is a container for apps, data, flows and security. Each Dataverse environment has one database.

Types:
- **Production**: live business use; fully supported.
- **Sandbox**: for development, testing and UAT; can be reset or copied.
- **Trial**: short-lived evaluation.
- **Developer**: personal environment for a maker.
- **Default**: created per tenant; everyone can make apps there, so it should not hold business solutions.

A typical project uses Dev → Test/UAT → Production, all in the same region as the client's data residency needs.`],
["E","Where do you configure things: Power Apps maker portal, app settings, or Power Platform admin center?",
`- **Power Apps maker portal (make.powerapps.com)**: tables, columns, forms, views, apps, solutions and business rules.
- **App settings areas** (Sales Hub app settings, Customer Service admin center, Field Service settings): app-specific features such as forecasting, routing or work order settings.
- **Power Platform admin center**: environments, capacity, security groups, data policies, backups, release waves and user licensing status.
- **Microsoft 365 admin center / Entra ID**: user creation and licence assignment.

Knowing which admin surface owns which setting saves a lot of time in workshops and troubleshooting.`],
["M","What is a solution, and why does every change need to be in one?",
`A solution is a package of components (tables, forms, flows, security roles, plugins, web resources) used to move changes between environments.

- **Unmanaged** solutions are used in development; you can edit components directly.
- **Managed** solutions are deployed to Test and Production; they are locked and can be uninstalled cleanly.

Every change should live in a solution with a client-specific publisher and prefix (for example {{cap_}}). Changes made outside solutions in the default solution are hard to track and are a common cause of failed deployments.`],
["M","What is the Common Data Model, and why does it matter for a functional consultant?",
`The Common Data Model (CDM) is a standard set of table definitions (Account, Contact, Case, Product, and so on) shared across Microsoft business apps.

Why it matters:
- I start from standard tables before creating custom ones, which keeps the solution aligned with Microsoft's roadmap and AI features.
- Integrations, Power BI templates and ISV products expect these standard tables.
- Reporting and Customer Insights work best when data uses standard structures.

Rule of thumb: extend a standard table with columns before inventing a parallel custom table.`],
["M","What is Power Pages, and when would you recommend it?",
`Power Pages (formerly Power Apps portals) builds external websites on Dataverse data for customers, partners or the public.

Typical uses:
- Customer self-service portal: log cases, view case status, search knowledge articles.
- Partner portal: register deals, view leads assigned to them.
- Application or registration forms that create Dataverse rows.

I recommend it when external users must read or write CRM data securely. Access is controlled with web roles and table permissions, so the security design must be documented as carefully as internal roles.`],
["M","Explain table ownership types and activity tables.",
`When you create a table you choose its ownership:
- **User or team owned**: each row has an owner; security roles can restrict access to own, business unit or organisation rows. Use for transactional data like opportunities or cases.
- **Organization owned**: no owner; access is all or nothing. Use for reference data like countries or product categories.

**Activity tables** (email, phone call, task, appointment, or custom activities) share common columns, appear on the timeline and can be tracked from Outlook. Ownership type cannot be changed after creation, so it must be decided in design.`],
["M","What are activities, activity parties and the timeline?",
`Activities record interactions: emails, phone calls, tasks, appointments and custom activity types.

- **Regarding**: links the activity to one record, such as an opportunity or case.
- **Activity parties**: hold the people involved (From, To, CC, Required attendees). One email can involve several contacts and users.
- **Timeline**: the form control that shows activities, notes and posts in date order.

When migrating, activity parties need special mapping because one activity can reference many participants.`],
["M","How would you position Copilot and AI features in a Dynamics 365 implementation?",
`I treat AI features as accelerators on top of a sound process, not as a replacement for good data.

Common in-app capabilities:
- Summaries of opportunities, leads, cases and conversations.
- Drafting email replies and knowledge-based answers for agents.
- Natural-language questions over CRM data.
- Copilot Studio agents for customer self-service.

My approach: confirm licensing and data residency, enable features in a sandbox, define success measures (for example handle time), and set governance on what data the AI can use. Poor data quality gives poor AI output, so data hygiene comes first.`],
["M","Explain Dynamics 365 licensing at a level a functional consultant needs.",
`Prices change, so I describe the structure and involve the licensing partner for quotes.

- Users need a licence for the app they use: Sales, Customer Service, Field Service and so on.
- The first app is a **base licence**; additional apps are cheaper **attach licences**.
- **Team Members** licences give limited read and light-use rights.
- Some features (premium forecasting, advanced routing) need higher tiers.
- **Capacity** (database, file and log storage) is pooled per tenant and affects migration and audit decisions.

I design security roles and apps with licence types in mind so users are not given access their licence doesn't cover.`],
["H","When would you recommend Dynamics 365 CE versus a custom Power App on Dataverse?",
`**Approach:** compare the process to what the apps provide out of the box.

Recommend **D365 CE** when the client needs standard CRM processes (lead to opportunity, case management, scheduling), plus features that would be expensive to build: forecasting, SLAs, unified routing, schedule board, Copilot features.

Recommend a **custom Power App** when the process is unique (for example grant applications), uses few CRM features, and a cheaper Power Apps licence covers it.

I would build a short capability matrix, map each requirement to OOB features, compare licence cost against build and maintenance cost, and present it as a decision paper.`,"S"],
["H","A client wants to use a single environment for development, testing and live use. How do you advise them?",
`I explain the risks in business terms: an untested change can break live processes, test data mixes with real customer data, and there is no safe way to roll back.

Recommended strategy:
- **Dev** (unmanaged), **Test/UAT** (managed), **Production** (managed only).
- Optionally a **training** sandbox with masked data.
- Deploy through solutions with Power Platform pipelines or Azure DevOps.
- Restrict maker and admin rights in Production.

If budget is the concern, sandboxes use the tenant's pooled capacity and don't need extra user licences, which usually resolves the objection.`,"S"],
["H","A client on Dynamics CRM 2016 on-premises wants to move to Dynamics 365 online. What functional areas do you assess?",
`- **Deprecated features**: dialogs, legacy web client, {{Xrm.Page}} scripts, classic workflows that should move to Power Automate, and contracts (replaced by entitlements).
- **Custom code**: plugins must run in sandbox isolation; no direct SQL access.
- **Reports**: only FetchXML-based SSRS reports work online, so SQL reports need rebuilding or replacing with Power BI.
- **Integrations**: anything that reads the database directly must use the Web API.
- **Security and identity**: users move to Entra ID; review BU and role design.
- **Data volume and storage** costs in Dataverse.
- **ISV solutions**: confirm online versions exist.

I deliver this as an upgrade assessment with fit-gap, effort and a phased migration plan.`,"S"]
]);
