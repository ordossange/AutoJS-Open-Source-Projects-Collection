T({id:"fit-gap",code:"FIT",name:"Fit-Gap & Solution Design",blurb:"Fit-gap analysis, configure vs customise, solution blueprints and design decisions."},[
["E","What is fit-gap analysis?",
`Fit-gap analysis compares each business requirement with what Dynamics 365 offers, and classifies how it will be met.

Steps:
1. List requirements from discovery.
2. Map each to D365 standard features.
3. Classify as fit, partial fit or gap.
4. For gaps, propose an approach and estimate.
5. Review with the client and agree decisions.

It drives the scope, estimate and design, and shows the client how much is standard versus custom.`],
["E","What are the classifications in a fit-gap, and how do you resolve gaps?",
`- **Fit**: met by standard functionality or simple configuration.
- **Partial fit**: mostly met; needs configuration, low-code extension or a small process change.
- **Gap**: not available. Options:
  - **Change the process** to match the standard.
  - **Low-code extension**: Power Automate, business rules, custom tables.
  - **Pro-code**: plugins, PCF controls, custom APIs.
  - **ISV solution** from AppSource.
  - **Defer** to a later phase or accept a manual workaround.`],
["E","What is the difference between configuration, customisation and extension?",
`- **Configuration**: using built-in settings: SLAs, queues, BPF, views, security roles, business rules. No code; low risk at upgrade.
- **Customisation**: changing the data model and UI: new tables, columns, forms. Still supported, but adds to maintenance.
- **Extension (development)**: code such as plugins, JavaScript, PCF controls, integrations. Most flexible, highest cost and risk.

I follow "configure before customise, customise before code" and record the reason whenever we move down the list.`],
["M","How do you run a fit-gap session, and what columns does the fit-gap sheet have?",
`Session: demo the standard functionality for each requirement and agree the classification with the business in the room.

Typical columns:
- Requirement ID and description
- Process area and priority (MoSCoW)
- D365 module and standard feature
- Classification: fit / partial / gap
- Proposed solution and alternative
- Complexity and estimate
- Owner, decision, status and date

The sheet becomes the bridge to the solution design and backlog.`],
["M","How do you estimate the effort for gaps?",
`- Break each gap into components: tables, forms, flows, plugins, integrations, tests, documentation.
- Use **complexity ratings** (simple, medium, complex) with standard hours per component from past projects.
- Add effort for testing, deployment and support (often 30–40% on top of build).
- Involve the technical lead for code estimates.
- State **assumptions** clearly, such as "no more than 3 approval levels".
- Give ranges, and refine after design.

Estimates are documented so changes can be compared later.`],
["M","How do you evaluate an ISV solution from AppSource?",
`- **Fit**: does it meet the requirement without extra customisation?
- **Vendor**: track record, support model, references, roadmap.
- **Compatibility**: supports current release waves, managed solution, no unsupported customisations.
- **Licensing** cost over several years.
- **Security**: what data it accesses, where it's stored, certifications.
- **Trial** in a sandbox with the client's key scenarios.
- **Exit plan** if the vendor stops supporting it.

I compare total cost against building it in-house.`],
["M","What does a solution blueprint or high-level design document contain?",
`- Business context, scope and objectives.
- Solution overview: apps, environments, licences.
- **Data model**: key tables and relationships (ERD).
- **Security model**: BUs, roles, teams.
- **Process designs**: to-be flows mapped to D365 features.
- **Integrations**: systems, direction, frequency, method.
- **Data migration** approach.
- **Reporting and analytics**.
- **Non-functional design**: performance, ALM, environments, backup.
- Assumptions, risks and decisions log.

Microsoft's Success by Design reviews use a similar structure.`],
["M","Why do you 'configure before you customise'?",
`- **Faster delivery** and lower cost.
- **Upgrade safety**: Microsoft updates the platform twice a year (release waves); standard features keep working and get new capabilities, while heavy customisation can break or block new features.
- **Lower maintenance** and easier support.
- **Faster adoption** of AI and new features that rely on standard tables.
- Easier to find skilled support people.

I still customise when the requirement is a real competitive differentiator, not just a habit.`],
["M","What is Success by Design, and how does FastTrack help?",
`**Success by Design** is Microsoft's framework for Dynamics 365 implementations. It defines phases (Initiate, Implement, Prepare, Operate) and structured reviews such as the solution blueprint review and go-live readiness review, covering areas like data, security, integration, performance and testing.

**FastTrack** is Microsoft's programme where architects support eligible customers (based on licence volume), running these reviews and highlighting risks.

Even without FastTrack, I use the Success by Design checklist as a quality gate.`],
["M","How do you decide between a model-driven app, a canvas app and Power Pages for a requirement?",
`- **Internal users, data-heavy processes, many related records** → model-driven app.
- **Internal users, simple task-focused screen, mobile-first or many data sources** → canvas app, or a custom page inside the model-driven app.
- **External users** (customers, partners, public) → Power Pages.

Also consider licensing, offline needs, and who will maintain it. For example, a technician site-survey form with photos might be a canvas app embedded in the Field Service mobile app.`],
["M","How do you design for performance and large data volumes?",
`- Estimate **volumes** per table per year and plan storage capacity.
- Avoid heavy **synchronous** plugins and real-time workflows on high-volume tables.
- Keep forms light: fewer subgrids, tabs that load on demand.
- Design **views** with indexed filters; avoid "contains" searches on big tables.
- Use **Dataverse search** for global search.
- Archive old data using retention policies or Dataverse long-term data retention.
- Reduce sharing; prefer BU or team ownership.
- Test with production-like volumes before go-live.`],
["H","The client wants to heavily customise the standard opportunity close process. How do you handle it?","S",
`First I understand **why**: what's missing in the standard dialog? Often it's extra fields (loss reason detail) or a validation (can't close without a signed contract).

Options from least to most custom:
- Add custom columns to the **Opportunity Close** table and form; they appear in the close dialog.
- Use a **BPF stage** that requires the information before closing.
- Validate with a plugin when the opportunity is closed.
- Fully custom close page only if the business case is strong.

I'd demo the lighter option. Most clients accept it once they see it covers the need.`],
["H","The client needs complex configure-price-quote (product configurations, rules, approvals). Standard features don't fit. What do you recommend?","S",
`- Clarify complexity: number of products, configuration rules, pricing rules, approval levels, document output.
- Map to standard: product families with properties, bundles, price lists, discount lists, Word templates.
- If rules are complex (dependent options, guided selling, margin rules), evaluate **CPQ ISV solutions** that integrate with D365 Sales.
- Compare with a **custom build** (PCF configurator plus plugins) on cost, time and maintenance.
- Present options with a recommendation, and possibly a proof of concept for the top two.`],
["H","The client insists on a gap requirement but the budget is tight. What do you do?","S",
`- Restate the requirement and its **business value**; quantify it if possible (time saved, revenue).
- Offer **alternatives**: simpler design meeting 80% of the need, a manual workaround for phase 1, or an ISV.
- Show the **trade-off**: what else would be dropped to fund it, or the extra cost.
- Let the product owner decide with the information, and document the decision.

My job is to make the trade-off visible, not to say yes to everything or no by default.`],
["H","Design a data model for a franchise business: head office, franchisees, their stores, and customers buying from stores.","S",
`- **Account** for head office and each franchisee (Account Type = Franchisee), with parent account to head office.
- **Store** as a custom table (or an account with type Store) linked to the franchisee; holds address, territory, manager.
- **Contact** for customers; a lookup to their home store; consents tracked.
- **Opportunities or orders** linked to store and customer.
- **Security**: BU per franchisee if franchisees must not see each other's data; head office has organisation-level read.
- **Reporting** across stores through the store lookup.

I'd validate with franchise agreements on data ownership.`],
["H","You disagree with the solution architect on a design. What do you do?","S",
`- Understand their reasoning first; they may be considering technical constraints I haven't seen.
- Explain my view in terms of **business impact**: user experience, process fit, adoption, maintenance by the client.
- Bring evidence: requirement details, user feedback, prototype.
- Look for a combined option.
- If we still disagree, document both options with pros and cons and let the design authority or client decide.

Disagreement stays professional and within the team; the client sees one aligned recommendation.`],
["H","In a future-state workshop the client resists every change from their current process. How do you handle it?","S",
`- Find the **real concern**: fear of losing control, extra workload, audit requirements.
- Show the **benefits** for them personally ("this removes your manual weekly report").
- Use **real D365 demos** with their data rather than slides.
- Identify **champions** in the group who see the value.
- Separate what is a real business rule from habit: "Is this required by regulation or customer contracts?"
- Accept some compromises, and escalate unresolved decisions with a recommendation.

Change support starts in design, not at training.`],
["H","How do you present a solution design to a steering committee?","S",
`- **Start with outcomes**: how the design meets business objectives and KPIs.
- **Summarise** at a high level: apps, key processes, integrations, data, phases. One-page visuals.
- **Show the fit-gap** split (for example 70% standard) and the main gaps with approach and cost.
- **Highlight decisions needed** with options and a recommendation.
- **Risks** and mitigations.
- **Timeline and next steps**.

Keep the detail in appendices. Steering committees want decisions, risks and confidence, not configuration detail.`]
]);
