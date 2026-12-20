T({id:"data-migration",code:"MIG",name:"Data Migration",blurb:"Planning, mapping, tools, load order, validation, cutover and common pitfalls."},[
["E","What are the phases of a data migration in a Dynamics 365 project?",
`1. **Scope**: which entities, how much history, which sources.
2. **Analyse** source data: profiling, quality issues, volumes.
3. **Map** source to target with transformation rules.
4. **Cleanse** and deduplicate.
5. **Build** migration packages or scripts.
6. **Trial migrations** (mock loads) into test environments.
7. **Validate** and reconcile with the business.
8. **Cutover**: final load, often with a delta.
9. **Sign-off** and decommission or archive the old system.`],
["E","What tools can you use to migrate data into Dynamics 365?",
`- **Import Data Wizard**: Excel/CSV imports for small, simple loads.
- **Configuration Migration Tool**: reference and configuration data between environments, keeping GUIDs.
- **Dataflows** (Power Query): repeatable loads from many sources.
- **SSIS with KingswaySoft**: popular for large, complex migrations.
- **Azure Data Factory**: large-scale cloud ETL.
- **Custom code** with the Dataverse SDK or Web API.
- Third-party tools for specific source CRMs.

Choice depends on volume, complexity, repeatability and the team's skills.`],
["E","In what order do you migrate data, and why?",
`Load **parents before children**, so lookups can resolve:
1. Reference and configuration data: currencies, BUs, teams, users, products, price lists.
2. Accounts (parent accounts first, then update parent lookups in a second pass).
3. Contacts, then update the account's primary contact.
4. Leads, opportunities, quotes and lines, orders.
5. Cases, work orders and other transactions.
6. Activities (emails, calls, tasks) and notes/attachments.
7. Status changes last (close opportunities, resolve cases).

Circular references are handled with a second update pass.`],
["E","What are the limitations of the Import Data Wizard?",
`- File size limits and slower performance for large volumes.
- Limited transformation logic.
- Lookups are matched by primary name, so duplicates in names cause errors (you can map to other unique columns).
- Not repeatable or automatable.
- Limited control over status and closed records.

It's fine for a few thousand rows of simple data, or for business users. For a project migration, I use a proper ETL tool.`],
["M","What transformations are common in a migration mapping?",
`- **Value mapping**: source status codes → D365 choices.
- **Lookup resolution**: source customer ID → account GUID using an alternate key.
- **Splitting or concatenating**: full name → first and last name.
- **Format conversion**: dates, phone numbers, currency.
- **Defaulting** missing required values.
- **Owner mapping**: source user → D365 user or team; inactive users mapped to a default owner.
- **Address standardisation** and country codes.

Every rule is documented in the mapping and agreed with the data owner.`],
["M","How do you approach data cleansing and deduplication?",
`- **Profile** the data first: nulls, invalid formats, duplicates, orphan records.
- Agree **ownership**: the business decides what's correct; the project provides tools and reports.
- **Clean at source** where possible, or in a staging database.
- **Deduplicate** with matching rules (exact on email or VAT number, fuzzy on name and postcode). Choose a survivor record and merge.
- Decide what **not to migrate**: inactive, test, or very old data.
- Run duplicate detection jobs after load as a check.

Start cleansing early; it always takes longer than planned.`],
["M","How do you preserve the original created date and owner of records?",
`- **Created on**: map the source date to {{overriddencreatedon}} during create. Dataverse then sets Created On to that value. It can only be set on create.
- **Modified on** cannot be set; it will show the migration date. Store the original in a custom column if needed.
- **Owner**: set the owner on create. Users must exist and be enabled; disabled users can't own records, so map them to a default owner or a team, and store the original owner name in a custom column.
- **Created by** shows the migration user; keep the source creator in a custom column if required.`],
["M","How do you migrate closed opportunities, resolved cases and inactive records?",
`Records must be created active first, then their status changed, because many tables don't allow creating directly in a closed state.

- **Opportunities**: create, add lines, then close as won or lost (which creates the opportunity close activity) with the actual close date and revenue.
- **Cases**: create, then resolve with a case resolution record.
- **Quotes**: draft → active → won/closed.
- **Accounts, contacts**: set status to inactive.

So the migration has a separate status step at the end, in the right order.`],
["M","What are alternate keys and upsert, and why use them in migration?",
`- An **alternate key** on the legacy ID column lets you find records without knowing their GUID.
- **Upsert** creates the record if the key doesn't exist and updates it if it does.

Benefits:
- **Re-runnable** loads: running twice doesn't create duplicates.
- Easy **delta** loads at cutover.
- **Lookup resolution** in child records by the parent's legacy ID.
- **Traceability** back to the source.

I keep the legacy ID columns after go-live for reconciliation and support.`],
["M","How do you migrate activities, notes and attachments?",
`- **Activities**: map type (email, call, task, appointment), Regarding (polymorphic lookup), and **activity parties** (from, to, cc, attendees), which are separate records.
- Set status after creation (completed, cancelled).
- **Emails**: decide whether to migrate full body and attachments; large volumes use a lot of storage.
- **Notes and attachments**: migrate to notes (annotations) in file storage, or move documents to SharePoint and link them, which is cheaper.
- Check file size limits for attachments.

Often the business agrees to migrate only recent activities (for example, two years).`],
["M","How do you make large migrations perform well, and what limits matter?",
`- **Service protection limits**: per user, Dataverse limits the number of requests (6,000 in a 5-minute window), combined execution time and concurrent requests. Exceeding returns throttling errors to retry.
- Use **multiple threads** and several application users to spread load.
- Use **batching** (ExecuteMultiple or the tool's batch option).
- **Bypass custom logic**: use the bypass options for plugins and flows during the load where approved, or disable non-essential automation.
- Turn off **auditing** and duplicate detection during the load if acceptable.
- Load during off-peak hours.

Measure throughput in trial loads to plan the cutover window.`],
["M","What are trial migrations, and how do you reconcile data?",
`**Trial (mock) migrations** are full rehearsals into a test environment. They show timing, errors and data quality issues. I plan at least two or three before cutover.

**Reconciliation**:
- **Counts**: source vs target per table and status.
- **Totals**: sum of opportunity revenue, open case counts by queue.
- **Sampling**: business users check specific records end to end.
- **Error log** review: every failed row explained or fixed.

The business signs off reconciliation reports before go-live.`],
["M","What is a delta migration, and how do you plan cutover?",
`A **delta migration** loads only records created or changed since the main load. This lets you do the bulk load days earlier and keep downtime short.

Cutover plan:
- Freeze changes in the old system at a set time (or make it read-only).
- Run the delta load using modified dates and upsert.
- Run reconciliation and smoke tests.
- Switch integrations to the new system.
- Go/no-go decision, then open the system to users.

Every step has an owner, a timing and a rollback point.`],
["M","What is the Configuration Migration Tool used for?",
`It moves **configuration and reference data** between environments, keeping the same GUIDs. Examples: queues, SLAs, product catalog, price lists, territories, Field Service incident types, custom reference tables.

Steps: create a schema (tables, columns, uniqueness conditions), export data from the source environment, then import into the target.

Keeping GUIDs means flows and integrations that reference these rows work in every environment. It can be scripted in a deployment pipeline with the Package Deployer.`],
["H","You must migrate 5 million records from a legacy CRM in a weekend. How do you plan it?","S",
`- **Reduce** what's needed in the window: load historical and static data in the weeks before; only the delta at cutover.
- **Tooling**: SSIS/KingswaySoft or ADF with multiple threads and application users.
- **Performance**: bypass plugins and flows, turn off auditing, run trial loads to measure throughput and size the thread count.
- **Order**: parents first, then children, then status updates.
- **Monitoring**: live dashboard of rows loaded and errors; a team on shifts.
- **Validation**: automated count checks after each table.
- **Contingency**: rollback plan and go/no-go checkpoints during the weekend.`],
["H","Customer data comes from three systems with many duplicates. How do you handle it?","S",
`- Agree a **golden record** strategy: which system is most trusted for each field (for example billing address from ERP, email from marketing).
- Load all sources into a **staging** database.
- Apply **matching rules**: exact on VAT or registration number, then fuzzy on name and postcode.
- Business reviews uncertain matches.
- **Merge** into one record and keep a **cross-reference table** of source IDs.
- Load the golden records to D365, storing source IDs for integration.
- After go-live, prevent new duplicates with alternate keys and duplicate rules.`],
["H","After migration, users report missing records. How do you investigate?","S",
`1. Get **specific examples** from users.
2. Check the **migration error log** for those source IDs.
3. Check whether they were **filtered out** by scope rules (inactive, too old).
4. Check **security**: the records may exist but be owned by someone the user can't see. Use admin access or Check Access.
5. Check **lookup failures**: child records may have loaded without the parent link.
6. Run **reconciliation** counts again by owner and status.
7. Fix the root cause, reload the missing records with upsert and confirm with the users.`],
["H","During a test migration, flows ran and sent emails to real customers. What went wrong, and how do you prevent it?","S",
`**Causes**: automation was active in the target environment, and real email addresses were in the data with mailbox sending enabled.

**Immediate**: stop the load, disable the flows, and inform the client so they can handle customer communication.

**Prevent**:
- Use the **bypass** options for custom plugins and flows during migration, or deactivate automation before loading.
- **Mask emails** in non-production environments.
- Disable outgoing email in sandboxes (mailboxes not approved, or server-side sync turned off).
- Add these checks to the migration runbook checklist.`],
["H","Plan a Salesforce to Dynamics 365 data migration.","S",
`- **Extract** via the Salesforce API or Data Export; keep all Salesforce IDs.
- **Map objects**: Account/Contact/Lead/Opportunity map directly; Person Accounts → Contacts; Opportunity line items → opportunity products; Cases → cases; Tasks/Events → activities; custom objects → custom tables.
- **Map picklists** to choices and record types to type columns or forms.
- **Users and ownership**: map Salesforce users to Entra ID users.
- **Files and attachments** (ContentDocument): migrate to notes or SharePoint.
- Create **alternate keys** on Salesforce IDs for upsert and child lookups.
- Migrate **closed** records in status order.
- **Delta** at cutover using LastModifiedDate.`],
["H","The client has 10 years of history. What do you migrate?","S",
`I avoid "migrate everything" by default.
- Ask **who needs historical data** and for what: reporting, compliance, service history.
- Options:
  - Migrate **active and recent** records (2–3 years) into D365.
  - **Archive** older data in a data lake or SQL with Power BI access.
  - Use **Dataverse long-term data retention** for data that must stay in Dataverse but isn't used daily.
  - Summarise history (lifetime revenue on account) instead of all detail.
- Consider **storage cost**, migration time, and data protection rules on retention.

The business owner signs off the scope.`]
]);
