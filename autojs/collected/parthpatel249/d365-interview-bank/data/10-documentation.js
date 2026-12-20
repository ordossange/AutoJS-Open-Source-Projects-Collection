T({id:"documentation",code:"DOC",name:"Functional Documentation",blurb:"BRDs, functional specs, process flows, workflow docs, mapping and sign-off."},[
["E","What key documents are produced during a Dynamics 365 implementation?",
`- **Project charter / SOW**: scope and objectives.
- **Business requirements document (BRD)** or requirements backlog.
- **Fit-gap analysis**.
- **Solution blueprint / high-level design**.
- **Functional specifications (FSD/FDD)** per feature or process.
- **Technical design documents (TDD)**.
- **Process flows**: as-is and to-be.
- **Data mapping** and migration plan.
- **Security matrix**.
- **Test plan and test scripts**, UAT sign-off.
- **Training materials** and user guides.
- **Cutover plan** and support runbook.`],
["E","What is the difference between a BRD, an FSD and a TDD?",
`- **BRD (Business Requirements Document)**: what the business needs and why, in business language. No system detail.
- **FSD (Functional Specification Document)**: how the system will meet the requirement from a user's point of view: screens, fields, rules, automation, security, error messages.
- **TDD (Technical Design Document)**: how it will be built: plugins, code, integration endpoints, data structures.

The functional consultant owns the BRD and FSD; the technical lead owns the TDD.`],
["E","What goes into a functional specification for a Dynamics 365 feature?",
`- Purpose, related requirement IDs and user stories.
- Process flow for the feature.
- **Data**: tables, columns (name, type, required, choices), relationships.
- **UI**: forms, views, dashboards, which roles see them.
- **Business rules and automation**: trigger, conditions, actions, error messages.
- **Security**: who can create, read, update, delete.
- **Notifications** and integrations involved.
- **Assumptions, dependencies, out of scope**.
- **Acceptance criteria and test scenarios**.`],
["E","How do you document process flows?",
`- **Swimlane diagrams**: one lane per role or system, showing handoffs. Easy for business users to read.
- **BPMN**: standard notation for events, tasks, gateways (decisions) and flows. Good for detailed or complex processes.
- Tools: Visio, Lucidchart, draw.io, or Azure DevOps wiki with diagrams.

I mark which steps are manual, which are automated in D365, and which systems are involved, and number the steps so they link to requirements and test scripts.`],
["M","How do you document automation (workflows and flows) functionally?",
`For each automation:
- **Name and purpose**.
- **Trigger**: table, event (create, update of specific columns, status change, schedule).
- **Conditions** and filters.
- **Actions** in order, with field mappings.
- **Run as** (user or service account) and synchronous or asynchronous.
- **Error handling** and notifications.
- **Dependencies**: other flows, integrations.
- **Test scenarios**, including negative cases.

I also keep an automation inventory per table, which helps support teams find what updates a field.`],
["M","What is a data mapping document, and what does it contain?",
`It maps source data to target Dynamics 365 tables and columns.

Columns:
- Source system, table, field, data type, sample values.
- Target table, column (logical name), data type.
- **Transformation rules**: concatenation, lookup mapping, value mapping (source code "A" → choice "Active").
- Default values, required flag.
- Lookup resolution method (alternate key).
- Owner and comments.

It's used for both data migration and integrations, and the business must sign it off.`],
["M","How do you document the security model?",
`A **security matrix**:
- Rows: tables (and key columns for column security).
- Columns: security roles or personas.
- Cells: privileges with access levels (C/R/W/D/Append/Append To/Assign/Share at User, BU, Parent:Child, Org).

Also document:
- BU hierarchy diagram.
- Teams and Entra groups, and which roles they hold.
- Column security profiles.
- Hierarchy security settings.
- Apps assigned per role.

It's reviewed with the business and used to build test cases for each persona.`],
["M","How do you keep documentation current in an Agile project?",
`- Keep **user stories** with acceptance criteria as the living requirements.
- Maintain a lightweight **solution design** that is updated each sprint as part of the "definition of done".
- Use a **wiki** (Azure DevOps or SharePoint) rather than many Word documents.
- Document **decisions** in a decision log with dates and owners.
- Produce detailed specs only for complex features.
- Before go-live, consolidate into a handover document for support.`],
["M","What is a configuration workbook?",
`A configuration workbook records all configuration settings and reference data, such as:
- Business units, teams, queues.
- SLA settings, calendars and holidays.
- Product catalog, price lists, units.
- Choices and their values.
- Email settings, routing rules, number formats.
- Field Service settings: incident types, booking statuses, territories.

It helps rebuild environments, supports the Configuration Migration Tool and gives support teams a reference.`],
["M","Who signs off functional documents, and how do you manage sign-off?",
`- The **business process owner** signs off requirements and functional specs for their area.
- The **product owner or sponsor** signs off scope and major design decisions.
- **IT/security** signs off security and integration designs.

Process: share the document with a review deadline, walk through it in a meeting (people rarely read alone), track comments, update, then record the sign-off (email or DevOps approval). Changes after sign-off go through change control.`],
["H","A developer built a feature differently from the functional spec. What do you do?","S",
`- **Check the facts**: compare the build to the spec. Was the spec ambiguous? Was there a later conversation?
- **Talk to the developer** directly; understand the reason (technical constraint, misunderstanding).
- **Assess impact**: does the build still meet the business need?
- Decide: accept with a spec update, or log a defect to fix.
- **Prevent repeat**: clearer acceptance criteria, a walkthrough of specs with developers before build, and demo of completed stories in sprint reviews.

No blame. The goal is the right outcome for the client.`],
["H","The client says your documents are too long and nobody reads them. How do you respond?","S",
`I take it as useful feedback.
- Ask what they actually use the documents for: decisions, sign-off, reference.
- Add a **one-page summary** at the front of each document: decisions, changes, what they need to approve.
- Use **visuals**: process diagrams, screenshots, tables instead of paragraphs.
- Move detail into appendices or the backlog.
- Replace some documents with **walkthrough sessions** and recorded demos.

The goal is shared understanding, not page count.`],
["H","You inherit a live Dynamics 365 system with no documentation. How do you start?","S",
`1. **Inventory** the solution: solutions installed, custom tables and columns, forms, flows, workflows, plugins, business rules, security roles, integrations. Tools like XrmToolBox (Metadata Document Generator, Solution Layers) help.
2. **Talk to users and support** to understand key processes and known issues.
3. **Map processes** to the components that support them.
4. Document the **security model** and integrations first, as they carry most risk.
5. Prioritise documenting what changes most or breaks most.
6. Store it in a shared wiki and keep it updated with each change.`],
["H","Outline a functional spec for 'auto-assign new cases to agents by product'.","S",
`1. **Purpose**: reduce time to first touch; requirement IDs.
2. **Scope**: cases from email and portal; excludes phone cases created by agents.
3. **Process flow**: case created → classify product → route to product queue → assign by capacity.
4. **Data**: Product lookup required on case; queue per product line; agent skills.
5. **Rules**: routing logic table; no product → General queue; VIP → priority.
6. **Configuration**: unified routing workstream, rulesets, assignment method, capacity profiles.
7. **Security**: queue membership.
8. **Notifications** and SLA impact.
9. **Exceptions**: agent unavailable, overflow.
10. **Acceptance criteria and test cases**.`],
["H","As a lead, how do you set documentation standards for a consulting team?","S",
`- **Templates** for BRD, FSD, fit-gap, security matrix, test scripts and training guides, with examples of good entries.
- **Naming conventions**: requirement IDs, file naming, version numbers.
- **Where** documents live (single SharePoint or DevOps wiki) and who owns them.
- **Definition of done** includes documentation updates.
- **Peer review** before documents go to clients.
- **Knowledge base** of reusable designs from past projects.
- Brief training sessions for new joiners.

I review a sample regularly and adjust templates based on feedback.`]
]);
