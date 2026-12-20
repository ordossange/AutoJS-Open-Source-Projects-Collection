T({id:"requirements",code:"REQ",name:"Requirements & Discovery",blurb:"Workshops, user stories, prioritisation, traceability and running discovery."},[
["E","What is the role of a functional consultant, and how does it differ from technical consultants and solution architects?",
`- **Functional consultant**: understands the business process, gathers and documents requirements, configures the system, runs testing and training. Speaks the business language.
- **Technical consultant / developer**: builds plugins, scripts, integrations and complex customisations.
- **Solution architect**: owns the overall design, decides how components fit together, and ensures scalability and alignment with the platform.

The functional consultant is the bridge: translating business needs into system capabilities and checking that what's built meets them.`],
["E","What techniques do you use to gather requirements?",
`- **Workshops** with process owners and users.
- **Interviews** with key stakeholders.
- **Process walkthroughs**: watching users do their job in the current system.
- **Document review**: current process documents, reports, spreadsheets, forms.
- **Surveys** for large user groups.
- **Prototyping and demos**: show D365 early so users react to something concrete.
- **Data analysis** of the current system.

I combine methods: workshops for agreement, observation to catch what people forget to mention.`],
["E","What is the difference between functional and non-functional requirements?",
`- **Functional**: what the system must do. Example: "When a case is resolved, send a satisfaction survey to the customer."
- **Non-functional**: how well it must perform, and the constraints. Examples:
  - Performance: forms load within 3 seconds.
  - Security and compliance: GDPR, data residency.
  - Availability, scalability, data retention, audit.
  - Usability and accessibility, languages.

Non-functional requirements are often missed in discovery, so I use a checklist for them.`],
["E","How do you write a good user story with acceptance criteria?",
`Format: **As a** [role], **I want** [capability], **so that** [benefit].

Example: As a service agent, I want the customer's open cases shown on the account form, so that I can see existing issues before creating a new case.

Acceptance criteria (Given/When/Then):
- Given an account with open cases, when the agent opens the account, then a subgrid lists open cases sorted by created date.
- Given an account with no open cases, then the subgrid shows "No data available".

Good stories are small, testable and independent.`],
["E","What is the difference between as-is and to-be processes?",
`- **As-is**: how the business works today, including workarounds, pain points and manual steps.
- **To-be**: how the business will work with the new solution, using D365 capabilities.

Why both matter: the as-is shows pain points and hidden rules; the to-be shows the change users will experience, which drives training and change management. I avoid spending too long on as-is detail. I focus it on pain points and exceptions.`],
["M","How do you prepare for a discovery workshop?",
`- **Objective and scope**: which processes, what decisions must be made.
- **Right attendees**: decision maker, process owner, and real users. Share the agenda in advance.
- **Pre-read**: request current process documents, reports and sample data.
- **Prepare a demo** of standard D365 functionality for the process.
- **Question list** per process, including exceptions and volumes.
- **Logistics**: timebox, parking lot, note-taker.

After the workshop: send notes, decisions and open actions within 24 hours for confirmation.`],
["M","How do you prioritise requirements?",
`**MoSCoW**:
- **Must have**: go-live can't happen without it.
- **Should have**: important, but a workaround exists.
- **Could have**: nice to have.
- **Won't have (this time)**: agreed out of scope for now.

I combine it with business value and effort, and challenge every "must": "What happens on day one if this isn't there?" Priorities are agreed with the product owner and recorded in the backlog.`],
["M","A stakeholder says 'we want a 360-degree view of the customer'. How do you turn that into requirements?",
`I break it down with questions:
- **Who** needs the view (sales, service, management)?
- **What decisions** will they make with it?
- **What data**: contacts, open opportunities, cases, invoices from ERP, marketing interactions, website activity?
- **Where** does that data live today, and how fresh must it be?
- **How** should it appear: account form tabs, summary cards, Power BI embedded, Copilot summary?

The output is specific stories such as "Show last 5 invoices from ERP on the account form, refreshed daily", each with acceptance criteria.`],
["M","What is a requirements traceability matrix, and why use it?",
`A traceability matrix links each requirement to:
- Its source (workshop, stakeholder).
- Fit-gap classification.
- Design document and configuration item or user story.
- Test cases.
- Status and sign-off.

Benefits:
- Proves every requirement is built and tested.
- Shows the impact of change requests.
- Supports UAT sign-off and audits.

In Azure DevOps, links between work items and test cases give this automatically.`],
["M","How do you use personas and 'day in the life' sessions?",
`- **Personas** describe the main user groups: goals, frequency of use, devices, pain points. Example: field sales rep, mostly mobile, needs quick updates between meetings.
- **Day in the life**: walk through a typical day for the persona, step by step, identifying every system interaction.

They help design role-based apps, forms and dashboards, and they're excellent demo scripts later. They also expose requirements nobody mentioned in formal workshops.`],
["M","How do you make sure requirements are complete?",
`- Walk through **end-to-end scenarios**, not just individual features.
- Use a checklist: data, security, notifications, reports, integrations, migration, non-functional.
- Ask about **exceptions**: what if the customer cancels, what if data is missing?
- Ask about **volumes** and frequency.
- Validate with **real users**, not only managers.
- Play back the requirements and the to-be process in a review session.
- Get formal sign-off on the requirements baseline.`],
["M","How do you manage requirements in Azure DevOps?",
`- **Epics**: large business capabilities (Case Management).
- **Features**: groups of functionality (SLA Management).
- **User stories**: individual requirements with acceptance criteria.
- **Tasks**: configuration or development work.
- **Test cases** linked to stories, and **bugs** linked back.

I use tags or fields for MoSCoW, fit-gap type and module, and queries for dashboards. Area paths per workstream (Sales, Service, Integration) keep the board readable.`],
["H","A stakeholder says 'just replicate our old system in Dynamics'. How do you respond?",
`I acknowledge the concern: they know the old system works, and change feels risky.

Then I explain the cost: replicating means heavy customisation, higher cost, harder upgrades and missing D365's best features.

Approach:
- Focus on **outcomes**: what does each screen help them achieve?
- **Demo** the standard D365 way and compare.
- Keep what is genuinely a business differentiator; adopt standard processes elsewhere.
- Document decisions in the fit-gap with reasons.

This usually moves the discussion from screens to business goals.`,"S"],
["H","Sales and finance have conflicting requirements for how discounts are approved. What do you do?",
`1. **Understand both positions** separately: sales wants speed, finance wants control.
2. **Find the shared goal**: profitable deals closed quickly.
3. **Propose options** with trade-offs: thresholds (auto-approve under 10%, manager approval up to 20%, finance above), SLAs for approval, mobile approvals.
4. **Bring both** to a joint session with the data (how many deals fall in each band).
5. If still not agreed, **escalate** to the sponsor or steering committee with a recommendation.

Document the decision and the rationale in the requirement.`,"S"],
["H","Halfway through build, a new requirement changes the data model. How do you handle it?",
`- **Assess impact**: which tables, forms, flows, integrations, migration mappings and tests are affected; effort and timeline impact.
- **Raise a change request** with the impact, options (do now, defer to phase 2, workaround) and recommendation.
- **Decision** by the product owner or steering committee.
- If approved: update design documents, traceability matrix, backlog and migration mapping; inform the team.
- **Learn**: why was it missed? Improve the discovery checklist.

I never just absorb it quietly, because it hides the real cost.`,"S"],
["H","You have a fixed-price project with a three-month timeline. How do you validate scope in discovery?",
`- Compare discovered requirements against the **SOW scope** and assumptions line by line.
- Classify every requirement: in scope, out of scope, unclear.
- Raise **out-of-scope items early** as change requests or phase 2 candidates.
- Confirm **volumes and complexity** assumptions (number of integrations, migration size, forms, flows).
- Produce a **scope confirmation document** for sign-off before build.
- Agree a change control process with the client.

Clear scope at this point protects both the client and the delivery margin.`,"S"],
["H","The key business SME is never available for workshops. What do you do?",
`- Explain the **impact** to the sponsor: delays, wrong assumptions, rework.
- Offer flexible options: shorter sessions, async reviews, recorded demos.
- Ask for a **delegate** with decision authority.
- Document assumptions and send them for confirmation with a deadline ("If we don't hear back by Friday, we'll proceed with this design").
- Record it in the **RAID log** as a risk and escalate through the project manager if it continues.`,"S"],
["H","How would you lead discovery for a multi-app implementation (Sales, Customer Service and Field Service)?",
`- **Plan**: discovery schedule per workstream plus cross-cutting sessions (customer data model, security, integration, reporting, migration).
- **Team**: assign a functional lead per app; I own the end-to-end processes and cross-app decisions.
- **Start with the customer journey**: lead → sale → onboarding → service → field visit, to find handoffs between apps.
- **Shared design** decisions early: account model, BUs, product catalog, territories.
- **Outputs**: requirements backlog, fit-gap, to-be process maps, high-level solution design, updated estimates and phased roadmap.
- **Governance**: weekly playback with the sponsor and sign-off at the end.`,"S"]
]);
