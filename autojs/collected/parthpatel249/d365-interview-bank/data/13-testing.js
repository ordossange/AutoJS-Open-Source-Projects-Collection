T({id:"uat-deployment",code:"UAT",name:"UAT, ALM & Deployment Readiness",blurb:"Test types, UAT, defects, solutions, environments, pipelines, cutover and go-live."},[
["E","What types of testing happen in a Dynamics 365 project?",
`- **Unit testing**: developers or consultants test each configuration or component.
- **System / functional testing**: the project team tests features against specs.
- **System integration testing (SIT)**: data flows between systems.
- **User acceptance testing (UAT)**: business users confirm the solution supports their processes.
- **Regression testing**: existing features still work after changes or release waves.
- **Performance testing**: load and response times.
- **Security testing**: each role sees the right data.
- **Smoke testing**: quick checks after deployment.`],
["E","What is UAT, and who performs it?",
`User acceptance testing is the final testing phase where **business users** confirm the system supports their real processes and they're willing to accept it.

- Performed by end users and process owners, not the project team.
- Uses **realistic scenarios** and data, in a production-like environment.
- The functional consultant prepares scripts, trains testers, supports them, triages defects and tracks progress.
- Ends with formal **sign-off**, which is a key input to the go-live decision.`],
["E","What does a good test script contain?",
`- Test ID, name and linked requirement or user story.
- Persona and security role to use.
- **Preconditions** and test data.
- **Step-by-step actions**.
- **Expected result** for each step.
- Actual result and pass/fail.
- Tester, date, defect reference.

For UAT, I write scripts as business scenarios ("Qualify a lead from a trade show and create a quote") rather than isolated clicks.`],
["E","What is the difference between managed and unmanaged solutions?",
`- **Unmanaged**: used in development. Components can be edited directly. Deleting the solution doesn't remove components.
- **Managed**: exported from dev and imported to test and production. Components are locked (unless allowed by managed properties) and the solution can be uninstalled, removing its components.

Best practice: develop unmanaged in Dev only; deploy managed everywhere else; never edit directly in Production.`],
["E","What environment strategy do you recommend for a project?",
`- **Dev**: unmanaged solutions, makers and developers.
- **Test / QA**: managed solutions, system and integration testing.
- **UAT**: managed, production-like data (masked), business testing.
- **Production**: managed only, restricted admin rights.
- Optional: **training**, **performance**, **hotfix** environments.

Each environment connects to the matching test versions of integrated systems. Deployments go through the environments in order.`],
["M","What are entry and exit criteria for UAT?",
`**Entry criteria**:
- System and integration testing completed with no open critical defects.
- UAT environment deployed and stable, with test data and user accounts.
- Test scripts reviewed and signed off.
- Testers trained and available.

**Exit criteria**:
- All planned scripts executed.
- No open critical or high defects (or agreed workarounds).
- Medium and low defects have a fix plan.
- Business sign-off documented.`],
["M","Explain defect severity and priority, and how you triage defects.",
`- **Severity**: impact on the system. Critical (blocks a key process, no workaround), High, Medium, Low (cosmetic).
- **Priority**: urgency to fix, set by business need.

A cosmetic error on a customer-facing quote document may be low severity but high priority.

**Triage** (daily during UAT): review new defects, confirm they're reproducible, classify as defect, change request, training issue or data issue, assign severity, priority and owner, and set the target fix date.`],
["M","What is solution layering, and why does the publisher prefix matter?",
`**Layering**: each component can have several layers: the system layer, managed solutions in import order, and the unmanaged active layer on top. The top layer wins. Unmanaged changes in production sit on top of managed layers and hide later updates.

The **solution layers** view shows which solution changes a component.

**Publisher prefix** (for example {{con_}}) is added to new component names. It identifies the owner, avoids naming conflicts with other solutions, and can't easily be changed later. Use a client-specific publisher, not the default.`],
["M","What are environment variables and connection references?",
`- **Environment variables**: store values that differ by environment, such as an API URL, a SharePoint site or an email address. Flows and plugins read the variable instead of hard-coded values.
- **Connection references**: point flows to connections (for example the Dataverse or Outlook connection) that are set per environment during import.

Both let the same managed solution be deployed to Test and Production without editing components. They're filled in during import or in the deployment pipeline settings.`],
["M","What deployment approaches can you use?",
`- **Manual export/import** of solutions: simple, but error-prone.
- **Power Platform pipelines**: built into the platform. Makers deploy solutions from Dev to Test to Prod with approvals and environment variable settings.
- **Azure DevOps or GitHub Actions** with Power Platform Build Tools: source control, automated builds, solution checker, automated deployment.
- **Package Deployer** for multiple solutions plus configuration data.

I recommend at least Power Platform pipelines, and Azure DevOps for larger teams that need source control.`],
["M","What is on a deployment readiness checklist?",
`- UAT sign-off and open defects agreed.
- Solutions deployed and tested in a pre-production environment.
- **Data migration** rehearsed and reconciled.
- **Integrations** switched to production endpoints and tested.
- **Security**: users created, licences assigned, roles and teams set.
- **Configuration** data in place (queues, SLAs, email settings, mailboxes approved).
- **Training** completed; materials published.
- **Support model** ready: hypercare team, issue process.
- **Communication** to users.
- **Cutover plan** and **rollback plan** approved.`],
["M","What is a cutover plan?",
`A detailed, hour-by-hour plan for moving from the old system to Dynamics 365.

It contains:
- Every task (freeze old system, final migration, deploy solution, switch integrations, smoke test, enable users).
- Owner, start and end time, dependencies.
- Go/no-go checkpoints.
- Communication steps.
- Rollback steps and the point of no return.

It's rehearsed during the final trial migration, and run with a command-centre style call during go-live.`],
["M","What happens in a go/no-go meeting?",
`Key stakeholders (sponsor, business leads, IT, project team) review readiness and decide whether to go live.

Review items:
- UAT status and open defects.
- Migration rehearsal results.
- Integration readiness.
- Training completion and user readiness.
- Support and hypercare readiness.
- Risks and mitigations.

The decision and any conditions are documented. "No-go" with a new date is a valid, responsible outcome.`],
["M","How do you manage Microsoft's release waves?",
`Microsoft releases two major updates per year (wave 1 around April, wave 2 around October), plus weekly service updates.

Approach:
- Review the **release plans** for features affecting the client.
- Enable **early access** in a sandbox a few months before the wave.
- Run **regression tests** on key processes.
- Note **deprecations** and plan replacements.
- Communicate new features to users and decide which to turn on.

I keep a regression test suite so this is repeatable.`],
["H","During UAT, users ask for many changes that weren't in the requirements. How do you handle it?","S",
`- **Classify** each item in triage: defect (doesn't meet the signed-off requirement), change request (new or different need), or training issue.
- For **change requests**: log them, estimate, and prioritise with the product owner: must-have before go-live, or post go-live backlog.
- Explain the impact on timeline and budget openly.
- Protect go-live: only critical changes go in now.
- Communicate decisions to the testers, so they know their feedback was heard.

Lots of change requests can also signal gaps in discovery, which I'd note for lessons learned.`],
["H","A production deployment fails because of a missing dependency. What do you do?","S",
`**Immediate**:
- Read the import log to find the missing component (for example a column used in a view that's in another solution).
- Production is usually unchanged when import fails, so confirm users are not affected.
- Decide: fix and redeploy in the window, or postpone.

**Fix**: add the missing component to the solution (or deploy the dependent solution first), test the import in a pre-production copy, then redeploy.

**Prevent**: run the solution checker, deploy to a test environment that mirrors production before every release, and automate with pipelines.`],
["H","Someone made unmanaged changes directly in production. What are the risks, and how do you fix it?","S",
`**Risks**: the unmanaged layer sits on top and hides future managed updates; the change isn't in source control; Dev and Prod drift; future deployments may behave unpredictably.

**Fix**:
- Identify the changes with **solution layers**.
- Recreate the change properly in **Dev**, include it in the solution and deploy as managed.
- **Remove the active unmanaged layer** in Production.
- Test the affected components.

**Prevent**: remove customization rights in Production, use pipelines, and explain the process to admins.`],
["H","UAT testers aren't testing, and the deadline is near. What do you do?","S",
`- Find out **why**: too busy with their day job, unclear scripts, environment issues, lack of confidence.
- Make it easier: **scheduled testing sessions** in a room or call, with a consultant on hand.
- Provide **short, clear scripts** and test data ready to use.
- Show **progress dashboards** to the sponsor and ask for protected time for testers.
- Prioritise critical scripts first.
- Escalate the risk formally: incomplete UAT means the go-live decision is based on less evidence.`],
["H","What does a go-live rollback plan look like?","S",
`- **Define triggers**: what would force a rollback (critical process blocked, data corruption, integration failure without workaround).
- **Point of no return**: when rollback stops being possible (for example once users start creating real transactions in D365).
- **Steps**: re-enable the legacy system, point integrations back, communicate to users.
- **Data**: how transactions created during the go-live window are handled.
- **Backups**: take an environment backup before deployment.
- **Decision owner** and communication plan.

Rehearse it with the team, even if you never use it.`],
["H","How do you plan hypercare after go-live?","S",
`- **Duration**: usually 2–6 weeks, depending on complexity.
- **Team**: functional and technical consultants available, with daily availability rotas.
- **Channels**: one place to log issues (form, Teams channel or ticket tool) and floor-walkers or drop-in sessions.
- **Daily triage** meeting and issue log with severity.
- **Monitoring**: integrations, flows, plugin errors, user adoption metrics.
- **Quick fixes** through an agreed hotfix deployment path.
- **Exit criteria**: issue volume down, no critical issues, handover to BAU support with documentation.`]
]);
