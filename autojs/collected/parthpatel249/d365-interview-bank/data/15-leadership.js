T({id:"leadership",code:"LDR",name:"Stakeholders, Leadership & Delivery",blurb:"Client engagement, scope control, methodology, mentoring and behavioural questions."},[
["E","How do you identify and manage stakeholders on a CRM project?",
`- **Identify** everyone affected: sponsor, process owners, end users, IT, finance, compliance, partners.
- **Map** them on a power/interest grid:
  - High power, high interest: manage closely (steering committee).
  - High power, low interest: keep satisfied with summaries.
  - Low power, high interest: keep informed (users, champions).
  - Low power, low interest: monitor.
- **Plan engagement**: frequency, format and owner per group.
- **Review** regularly; stakeholders change during a project.`],
["E","How do you communicate project status to clients?",
`- **Weekly status report**: progress against plan, upcoming milestones, RAG status, risks and issues, decisions needed.
- **Sprint reviews / demos** so clients see working features.
- **Steering committee** monthly for decisions and escalations.
- Ad hoc communication for urgent issues, quickly and honestly.

I keep it short and lead with what the reader needs to know or decide. Bad news is shared early with a plan.`],
["E","What is a RACI matrix?",
`RACI defines roles for each task or decision:
- **R**esponsible: does the work.
- **A**ccountable: owns the outcome and signs off (one person only).
- **C**onsulted: gives input before.
- **I**nformed: told afterwards.

Example: UAT sign-off: Responsible = business testers, Accountable = process owner, Consulted = functional consultant, Informed = steering committee. It prevents confusion about who decides.`],
["M","How do you handle scope creep?",
`- Have a clear **scope baseline** (signed-off requirements and SOW).
- When a new request comes in, acknowledge it and log it.
- **Assess impact**: effort, timeline, cost, risk.
- Present **options**: add with extra budget/time, swap with a lower-priority item, defer to phase 2.
- Decision by the product owner or change board; document it.
- Communicate the decision to the team and stakeholders.

Small "quick favours" add up, so even small changes go through the log.`],
["M","How do you estimate functional effort for a Dynamics 365 project?",
`- Break scope into components: workshops, design documents, configuration items, testing, training, migration support, hypercare.
- Use **historical data** and standard estimates per item (for example a simple BPF = 1 day).
- Add **contingency** based on uncertainty.
- Validate with peers and the technical lead.
- List **assumptions** (number of workshops, users, languages, environments).
- Re-estimate after discovery.

I avoid single-number estimates early; ranges show uncertainty honestly.`],
["M","How do you mentor junior consultants?",
`- **Pair** them with me in workshops, then give them a section to lead.
- Review their documents and configuration, explaining the reasoning behind feedback.
- Give them **stretch tasks** with support: a small feature from requirement to UAT.
- Encourage **certification** (PL-200 and the Dynamics 365 functional consultant exams for Sales, Customer Service or Field Service) and Microsoft Learn paths.
- Share **templates and examples** of good work.
- Regular 1:1s about growth, not only tasks.
- Create a safe environment to ask questions and admit mistakes.`],
["M","How do you work effectively with distributed onsite and offshore teams?",
`- **Clear documentation**: user stories with acceptance criteria and mockups, so work doesn't depend on hallway conversations.
- **Overlap hours** for daily stand-ups and questions.
- **Single backlog** in Azure DevOps with clear owners.
- **Demos** of completed work every sprint.
- Build relationships: introduce offshore team members to client stakeholders where appropriate.
- Be explicit about expectations and respect cultural differences in communication.`],
["M","What delivery methodologies are used for Dynamics 365, and which do you prefer?",
`- **Waterfall**: sequential phases. Fits fixed-scope, regulated projects.
- **Agile/Scrum**: sprints, backlog, demos. Fits evolving requirements.
- **Hybrid**: upfront discovery and design (fit-gap, architecture, data model), then agile sprints for build, followed by structured UAT and cutover. Most common in D365.
- **Success by Design**: Microsoft's framework of phases and reviews.
- **Sure Step**: older Microsoft methodology, still referenced.

I prefer hybrid: enough design to get the data model and security right, then iterative builds with frequent client feedback.`],
["M","How do you balance client satisfaction with project profitability?",
`- Agree a clear **scope** and change control at the start.
- Deliver **value early** so the client trusts the process.
- Say yes to the client's goal while offering options on scope ("we can do this in phase 2").
- Track **effort against estimate** weekly and raise concerns early with the project manager.
- Use standard features and reusable assets to reduce effort.
- Be transparent: clients respect honest conversations about cost more than surprises at the end.`],
["M","The client keeps changing priorities every week. How do you manage it?","S",
`- Understand **why**: unclear business strategy, multiple competing stakeholders, or external pressures.
- Keep a **single prioritised backlog** owned by one product owner.
- Agree that **sprint content is fixed** once the sprint starts; changes go into the next sprint.
- Show the **cost of switching**: half-finished work, delays.
- Use the steering committee to confirm the top priorities.
- Plan short sprints to give flexibility without chaos.`],
["H","A client executive escalates that the project is late and they're unhappy. How do you respond?","S",
`- **Listen first**; acknowledge their frustration without being defensive.
- **Get facts**: what's late, why, and the impact. Share a clear, honest status.
- **Own** our part of the problem.
- Present a **recovery plan** with options: re-prioritise scope, add resources, phase delivery, adjust date.
- Agree next steps and how progress will be reported (for example a weekly call with the executive).
- Follow through and communicate proactively.

Then I'd run a lessons-learned review internally to prevent repeats.`],
["H","A junior consultant gave a client incorrect information about a feature. What do you do?","S",
`- **Correct it quickly** with the client, ideally together with the junior consultant, in a professional way: "We've reviewed this and want to clarify..."
- Explain the correct position and any impact on plans.
- Privately, **coach** the junior: no blame, discuss how to check uncertain answers ("Let me confirm and come back").
- Put a **review step** in place for client-facing commitments if needed.

Handling it this way protects client trust and builds the junior's confidence.`],
["H","You disagree with the project manager about a timeline you think is unrealistic. What do you do?","S",
`- Bring **evidence**: effort breakdown, dependencies, past project data, risks.
- Discuss privately first; understand the pressures they face (contract dates, client expectations).
- Suggest **options**: reduce scope, phase delivery, add resources, accept risk explicitly.
- If we still disagree, document the risk in the RAID log and escalate through the agreed governance.

The goal is a plan the team can commit to; agreeing to an unrealistic timeline only moves the problem later.`],
["H","A client wants a feature that can't be delivered in the agreed timeline. How do you say no?","S",
`I don't just say no. I explain the trade-off:
- Restate the need and show I understand its value.
- Explain **what it would take** (effort, risk) and the impact on the go-live date.
- Offer **alternatives**: a simpler version now, a manual workaround, or phase 2 delivery with a date.
- Let them decide with full information, and document it.

Clients accept a "not now" much more easily when they see options and the reasoning.`],
["H","You take over a failing D365 project. What are your first steps?","S",
`1. **Listen**: meet the sponsor, key users, the team and the PM. Understand expectations and frustrations.
2. **Assess**: scope vs progress, quality of what's built, backlog, defects, documentation, environment and ALM health.
3. **Find root causes**: unclear requirements, too much customisation, resourcing, governance.
4. **Quick wins** to rebuild trust.
5. **Reset plan**: re-baseline scope and timeline with the client, clear priorities, governance cadence.
6. **Communicate** transparently and frequently.

The first two weeks are about facts and trust, not fixes.`],
["H","The client's IT team and business team are in conflict about the solution. How do you handle it?","S",
`- Meet each group to understand **their concerns**: IT often worries about security, support and integration; business about speed and usability.
- Find **shared objectives**.
- Facilitate a joint session with options that address both concerns (for example low-code solutions governed by IT standards, a clear support model).
- Bring in the **sponsor** to make decisions where needed.
- Document agreements in a decision log.

I stay neutral, focusing on the outcome for the organisation.`],
["H","How would you contribute to improving your company's D365 delivery methodology?","S",
`- Collect **lessons learned** from projects into common themes.
- Build **reusable assets**: templates (fit-gap, FSD, test scripts), standard solution components, configuration checklists, demo scripts.
- Define **quality gates** aligned with Success by Design.
- Create **estimation models** based on real data.
- Run internal **knowledge sessions** and documentation of best practices.
- Measure improvement: fewer defects, faster delivery, better client feedback.`],
["H","Tell me about a successful CRM implementation you led. How should you structure the answer?","S",
`Use **STAR**:
- **Situation**: client, industry, users, problem (for example sales data in spreadsheets, no visibility).
- **Task**: your role and responsibility (lead functional consultant for Sales and Service, team of 4).
- **Action**: what you did: discovery workshops, fit-gap with 75% standard fit, security design, migration of X records, UAT with Y users, train-the-trainer.
- **Result**: measurable outcomes: go-live on time, adoption rate, reduced case response time, forecast accuracy.

Add one challenge you overcame and what you learned. Keep it to about 2 minutes.`]
]);
