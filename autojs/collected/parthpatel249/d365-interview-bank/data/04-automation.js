T({id:"automation",code:"AUT",name:"Process Automation",blurb:"Business rules, business process flows, Power Automate, workflows and when to use code."},[
["E","What automation options exist in Dynamics 365, and when would you use each?",
`- **Business rules**: simple field logic (show/hide, required, set value, validation) with no code.
- **Business process flows (BPF)**: guide users through stages and steps.
- **Power Automate cloud flows**: asynchronous automation, notifications, approvals, integration.
- **Classic workflows**: still used for synchronous (real-time) logic; background workflows should move to Power Automate.
- **Formula, calculated and rollup columns**: derived values.
- **JavaScript**: complex form behaviour.
- **Plugins**: server-side, synchronous logic that must always run, in the transaction.

I always start with the simplest no-code option that meets the requirement and escalate only when needed.`],
["E","What is a business rule, and what scopes can it have?",
`A business rule applies logic using a visual designer: set field value, clear value, set requirement level, show/hide, enable/lock, show error message, and set default value.

Scopes:
- **Specific form**: runs on that form only.
- **All forms**: runs on every main and quick create form.
- **Entity (Table)**: runs on forms **and on the server**, so it applies to imports and API calls too (for actions that make sense server side, like setting a value or validation).

Visibility and lock actions only apply on forms.`],
["E","What is a business process flow?",
`A BPF is a guided process bar at the top of a form. It has **stages** (Qualify, Develop, Propose, Close) and **steps** (fields to complete) in each stage.

Features:
- Required steps block moving to the next stage.
- **Branching** based on conditions.
- **Multi-table** flows, for example Lead → Opportunity → Quote.
- Each BPF is its own table, so you can report on time in stage and secure access to the process with security roles.
- Users can switch between processes if allowed.`],
["E","What is Power Automate, and what Dataverse triggers are commonly used?",
`Power Automate builds cloud flows that run automatically, on a schedule or on demand.

Common Dataverse triggers:
- **When a row is added, modified or deleted**, with options for change type, table, scope (user, BU, organisation), **select columns** and **filter rows**.
- **When an action is performed** (respond to a custom API or a business event).
- **Selected row**: a manual flow run by the user from the command bar.

Flows can update Dataverse, send emails, post to Teams, start approvals and call hundreds of connectors.`],
["E","What is the difference between a real-time (synchronous) and a background (asynchronous) process?",
`- **Synchronous**: runs immediately as part of the save. The user waits, and if it fails, the whole save rolls back. Examples: plugins on pre-operation, real-time workflows.
- **Asynchronous**: runs after the save in the background. The user continues; failures don't roll back the save. Examples: Power Automate, background workflows, async plugins.

Use synchronous when the user must see the result straight away or when data must be consistent (validation). Use async for notifications, integrations and long operations.`],
["M","What are the limitations of business rules?",
`- Can't read or update **related records** (only the current row; no lookups to other tables' fields except through parent fields on the form).
- No loops or complex logic; conditions are limited.
- Visibility and enable/lock actions only work on forms.
- They run on load and on field change, not as a separate on-save event.
- They don't work with all column types or with subgrids.
- Many business rules on one table become hard to maintain and debug.

When I hit these limits, I move to JavaScript (UI behaviour) or a plugin (server logic).`],
["M","Explain branching and multi-table business process flows.",
`- **Branching**: a stage can have a condition, for example if Deal Size > 100k, go to a "Legal Review" stage; otherwise skip to Propose.
- **Multi-table**: stages can span tables, for example Lead (Qualify) → Opportunity (Develop/Propose) → Quote.

Points to consider:
- The BPF instance is a separate row linked to the records, so access is controlled per process with security roles.
- Too many branches confuse users; I keep branches to a few clear decisions.
- Automation can be triggered on stage change, because the BPF table has its own events.`],
["M","When do you move from low-code to a plugin?",
`I choose a plugin when:
- Logic must run **synchronously** in the database transaction (validate and block save).
- It must run **for every channel**: forms, imports, API, integrations.
- Volume or performance needs are high.
- Logic is complex (calculations across many related rows).

I choose Power Automate when it's asynchronous, needs connectors (email, Teams, SharePoint), or business users will maintain it.

As a functional consultant I write the logic in the functional spec (trigger, conditions, outcome, error message) so the developer can choose the right tool with me.`],
["M","How do you prevent a Power Automate flow from triggering too often or looping?",
`- Use **select columns** so the flow fires only when relevant columns change.
- Use **filter rows** (OData) to limit to rows that meet a condition.
- Use **trigger conditions** for extra checks.
- Avoid updating the same column that triggers the flow; if you must, check a flag or compare old and new values.
- Run as a dedicated service account and exclude changes by that account where appropriate.

These also reduce consumption of Power Platform request limits.`],
["M","How do you handle errors in Power Automate?",
`- Group steps into **Try**, **Catch** and **Finally** scopes.
- Use **Configure run after** on the Catch scope (has failed, has timed out).
- Set **retry policies** on HTTP and connector actions.
- Log failures to a Dataverse error log table or send a Teams alert to the support team.
- Terminate with Failed status so run history shows the issue.

For business-critical flows I also document the manual recovery steps in the support runbook.`],
["M","How do you design an approval process in Dynamics 365?",
`Common pattern with Power Automate approvals:
1. Trigger: record status changes to "Submitted for approval" (or a manual button).
2. Determine the approver: manager from the user record, or a matrix table by amount and region.
3. Start an approval (approve/reject in Teams, Outlook or the approvals centre).
4. Update the record: Approved/Rejected, approver, date, comments.
5. Lock fields when approved (business rule or plugin), and notify the owner.

I also define escalation if no response within a set time, and delegate rules when approvers are absent.`],
["M","Classic background workflows are no longer recommended. How do you approach migrating them?",
`1. **Inventory**: list all active workflows, what triggers them, and what they do.
2. **Classify**: retire unused ones; move background workflows to Power Automate; keep real-time workflows or convert to plugins if they must stay synchronous.
3. **Rebuild** with the Dataverse connector, using filter rows and select columns.
4. **Test** side by side in a sandbox, comparing outcomes.
5. **Switch over**: deactivate the old workflow and activate the flow in the same deployment.

Microsoft's guidance is to use Power Automate for new asynchronous automation.`],
["M","How do duplicate detection, alternate keys and plugin validation differ for preventing duplicates?",
`- **Duplicate detection rules**: warn users during create, update or import; the user can still save. Good for "possible duplicate" scenarios like similar names.
- **Alternate keys**: database-enforced uniqueness on exact values. Blocks the duplicate everywhere, and supports upsert.
- **Plugin validation**: custom logic, for example fuzzy matching or rules across tables, blocking save with a clear message.

Typical design: alternate key on an external ID or email where uniqueness is guaranteed; duplicate detection for names.`],
["M","When is JavaScript the right tool on a model-driven form, and what are the risks?",
`Use JavaScript (form scripts on OnLoad, OnChange, OnSave) when business rules can't do the job:
- Filtering a lookup based on another field.
- Showing a notification banner or field warning.
- Calling an API to fetch related data and setting values.
- Complex show/hide logic across tabs and sections.

Risks and good practice:
- It runs only in the UI, so it doesn't protect data from imports or integrations.
- Use the supported {{formContext}} API, never DOM manipulation, or release waves can break it.
- Keep scripts small and asynchronous so forms stay fast.
- Document each script in the functional spec so support teams know it exists.`],
["H","When an opportunity over £100k is won, finance must be notified, an onboarding project created, and key fields locked. Design it.",
`- **Trigger**: Power Automate on Opportunity when Status changes to Won, filtered to estimated revenue > 100,000.
- **Notify finance**: post an adaptive card to the finance Teams channel and email with the deal details.
- **Create onboarding**: create a row in an Onboarding table (or a project in Project Operations) linked to the account and opportunity, with tasks from a template.
- **Lock fields**: closed opportunities are read-only by default; for related records (account contract fields) use a business rule or plugin based on a status flag.
- **Errors**: Catch scope logs failures and alerts the CRM support team.

I'd document it in the functional spec with acceptance criteria for each outcome.`,"S"],
["H","A flow is running many times for the same record, creating duplicate tasks. How do you fix it?",
`**Diagnose**: check run history. Usually the flow updates the record that triggered it, which fires the trigger again, or several flows update the same row.

**Fix**:
- Add **select columns** so only the relevant column change triggers it.
- Add a **trigger condition** or a flag ("Onboarding task created = Yes").
- Before creating the task, check whether one already exists (List rows with a filter).
- Make the logic **idempotent**: running twice gives the same result.

Then clean up the duplicates and monitor for a few days.`,"S"],
["H","A validation must apply even when records come through imports or integrations. Where do you implement it?",
`Form-level options (business rules on form scope, JavaScript, required fields) don't apply to the API or imports.

Options that do:
- **Table-scope business rule** for simple field validation.
- **Synchronous plugin** in the pre-validation or pre-operation stage that throws a clear error, for more complex logic.
- **Alternate key** for uniqueness.

I'd also tell the integration team about the new rule, add it to the data migration mapping, and agree the error message wording so integration logs are understandable.`,"S"],
["H","Discounts above 15% on quotes need sales director approval before the quote can be activated. Design it.",
`- Add **Approval Status** (Not required, Pending, Approved, Rejected) on Quote.
- A plugin or real-time process calculates the highest discount on quote lines when lines change.
- If above 15%, set status to Pending and **block activation** with a clear message.
- A **Power Automate approval** goes to the sales director (looked up from the owner's region).
- On approval, set Approved and record approver and date. Any later line change resets to Pending.
- Dashboards show pending approvals and approval cycle time.

I'd confirm the threshold is stored as a configurable setting, not hard-coded.`,"S"],
["H","The total open cases on an account must always be up to date, but rollup columns update only every 12 hours. What are your options?",
`- **Recalculate on demand**: users can click recalculate on a rollup, or code can call the CalculateRollupField message, but this depends on someone triggering it.
- **Plugin on Case** create, update of status or account, and delete: increments or recomputes the count on the account, synchronously. Best for accuracy.
- **Power Automate** doing the same asynchronously: a few seconds of delay, low code.
- **Show a subgrid or chart** of open cases instead of a stored number, if the value is only for display.

I'd pick based on whether the number drives other logic. If it does, a plugin.`,"S"],
["H","A nightly job must recalculate a value on 500,000 records. Would you use Power Automate?",
`Probably not. A flow looping over 500k rows would be slow, hit **Power Platform request limits** and Dataverse **service protection limits**, and be hard to restart after failure.

Better options:
- **Azure Function or a console job** using the Dataverse SDK with batching (ExecuteMultiple) and parallel threads.
- **Dataflows** or Azure Data Factory for transformation-type updates.
- **SSIS with KingswaySoft** if the client already uses it.
- Rethink the requirement: can it be a **formula column** computed on read?

I'd present the options with cost and support implications and agree with the solution architect.`,"S"]
]);
