T({id:"sales",code:"SAL",name:"Sales App",blurb:"Lead to cash, opportunities, product catalog, quotes, forecasting and seller productivity."},[
["E","Walk me through the lead-to-cash process in Dynamics 365 Sales.",
`1. **Lead** is captured (web form, event, import, manual).
2. **Qualify** the lead: creates or links Account, Contact and Opportunity.
3. **Opportunity**: work the deal through the sales BPF stages; add products, competitors and stakeholders.
4. **Quote**: create from the opportunity, activate, send to customer, revise if needed, then mark won.
5. **Order**: created from the won quote.
6. **Invoice**: created from the order, often in ERP instead of CRM.
7. **Close** the opportunity as won or lost with a reason.

Many clients stop at quote in CRM and hand orders to ERP through integration.`],
["E","What happens when you qualify a lead?",
`- The lead's status changes to Qualified and it becomes read-only.
- Depending on settings and the user's choice, the system creates an **Account**, **Contact** and **Opportunity**, copying mapped fields.
- If the lead's company or contact matches existing records, the user can link to existing ones (duplicate detection helps).
- The lead is linked to the new opportunity as the originating lead.

Admins can control whether records are created automatically in Sales settings. Field mappings between Lead and the target tables are configured on the relationship mappings.`],
["E","What is the difference between a lead, a contact and an account?",
`- **Lead**: an unqualified prospect; we don't yet know whether there's a real opportunity. Holds company and person details in one record.
- **Contact**: a person we have a relationship with.
- **Account**: an organisation (customer, partner, supplier).

Keeping leads separate stops unqualified data from cluttering the customer database. Some clients with existing customers skip leads and create opportunities directly on accounts.`],
["E","What key information does an opportunity hold, and how is it closed?",
`Key columns: potential customer, estimated revenue, estimated close date, probability, rating, pipeline phase, products, stakeholders, sales team, competitors.

Closing:
- **Close as Won**: actual revenue and close date; quote is marked won.
- **Close as Lost**: status reason (lost, cancelled, out-sold), competitor and description.

The Opportunity Close activity records the details. Loss reasons should be a controlled list so management can report on why deals are lost.`],
["E","What are the components of the product catalog?",
`- **Unit groups and units**: how products are sold (each, box of 12, hours).
- **Products**: with default unit, default price list, cost and list price.
- **Product families**: grouping with inherited properties.
- **Bundles and kits**: products sold together.
- **Price lists and price list items**: price per product, unit and currency.
- **Discount lists**: volume-based discounts by quantity or amount.
- **Product relationships**: up-sell, cross-sell, substitute and accessory.

Products must be **published** (active) before they can be added to opportunities or quotes.`],
["E","Describe the quote lifecycle.",
`- **Draft**: editable; add products and pricing.
- **Active**: locked and sent to the customer. To make changes, you **revise** it, which closes it and creates a new draft revision.
- **Won**: the customer accepts; you can create an order from it.
- **Closed**: lost, cancelled or revised.

Quote documents are generated with Word templates. I usually add an approval step before activation for discounts.`],
["E","What is the Sales Hub app, and what Sales licence tiers exist?",
`**Sales Hub** is the main model-driven app for sellers and managers: dashboards, leads, opportunities, quotes, forecasting and the sales accelerator.

Tiers (names and features change, so I confirm against current licensing guides):
- **Sales Professional**: core sales force automation for smaller teams.
- **Sales Enterprise**: full customisation, forecasting, territory and advanced features.
- **Sales Premium**: adds advanced AI features such as predictive scoring and conversation intelligence.

Licence choice affects which features I can include in the design.`],
["M","What is the difference between system-calculated and user-provided revenue on an opportunity?",
`- **System calculated**: estimated revenue is the sum of opportunity product lines (price × quantity − discounts + tax). Requires a price list and products.
- **User provided**: the seller types the estimated revenue manually.

Many clients start with user-provided for early-stage deals and move to system-calculated once products are known. The choice affects forecasting accuracy and how quotes inherit lines.`],
["M","What pricing methods can a price list item use?",
`- **Currency amount**: a fixed price.
- **Percent of list**: a percentage of the product's list price.
- **Percent markup – current cost** or **standard cost**: cost plus a markup.
- **Percent margin – current cost** or **standard cost**: price set so that the margin equals the percentage.

Rounding options (none, up, down, nearest) and rounding amounts can be set. If pricing depends on customer contracts or ERP, I recommend a pricing integration or CPQ add-on.`],
["M","How are competitors and sales literature used?",
`- **Competitors**: track who you're up against, their strengths and weaknesses. Link to opportunities; record the winning competitor when closing as lost. Reports show win/loss by competitor.
- **Sales literature**: documents (brochures, spec sheets) linked to products and competitors so sellers find the right material.

Many clients now keep collateral in SharePoint and link it, but the competitor table remains useful for win/loss analysis.`],
["M","How does territory management work in Dynamics 365 Sales?",
`- **Territories** are records with a manager and members, arranged in a hierarchy.
- Accounts are assigned to territories.
- Territories support reporting (pipeline by territory) and, with assignment rules, routing of leads and opportunities.
- Forecasting can use a territory hierarchy.

Territories don't grant security by themselves, so if a territory manager must see the territory's data I align it with BUs, teams or hierarchy security.`],
["M","How do goals and goal metrics work?",
`- A **goal metric** defines what is measured (amount or count), such as revenue from won opportunities.
- **Rollup fields** and **rollup queries** define which records count (for example, opportunities closed as won in the goal period, owned by the goal owner).
- A **goal** sets a target for a person or team in a period, with actual and in-progress values.
- Child goals roll up to parent goals.

Goals recalculate on a schedule or on demand. For more advanced targets and pipeline analysis, I use forecasting or Power BI.`],
["M","How does forecasting work in Dynamics 365 Sales?",
`Forecasting is configured in Sales settings:
- **Hierarchy**: by user manager, territory or a custom hierarchy.
- **Rollup entity**: usually opportunity, with a date column like est. close date.
- **Columns**: Won, Committed, Best case, Pipeline, Quota, often based on forecast category.
- **Period**: monthly or quarterly.
- **Quota** loaded from Excel or a table.

Managers can make **adjustments** with notes, take **snapshots**, and drill into deals. Forecast quality depends on sellers keeping close dates and categories up to date, so I pair it with data hygiene processes.`],
["M","What is the sales accelerator and what are sequences?",
`The **sales accelerator** gives sellers a prioritised **work list** of what to do next.

**Sequences** define a series of steps (email, call, wait 2 days, LinkedIn task) applied to leads or opportunities. Steps show up in the work list and the record's Up Next widget.

Uses:
- Standardise follow-up for inbound leads.
- New sellers follow a proven cadence.

Managers can see sequence performance. I set them up with the sales operations team rather than designing them alone.`],
["M","Leads come from a website form and many are duplicates. How do you handle it?",
`- **Duplicate detection rule** on email and company name for user-created leads.
- For the web integration, use **upsert with an alternate key** (email) or a flow that checks for an existing open lead or contact and updates it or adds an activity instead of creating a new lead.
- Link leads to existing contacts and accounts when the email matches a customer.
- Run scheduled duplicate detection jobs and a merge process for the remainder.

I'd agree with marketing how a "returning" lead should be treated, such as adding a new campaign response.`],
["M","How do sellers work with Dynamics 365 from Outlook?",
`- **Server-side synchronisation** links Exchange mailboxes to Dataverse for email, appointment, contact and task sync.
- The **Dynamics 365 app for Outlook** lets users track emails and meetings and set Regarding.
- **Copilot for Sales** brings CRM data and AI into Outlook and Teams: email summaries, save to CRM, meeting prep.

Setup: configure the email server profile, approve and test mailboxes, set sync filters. Common issues are unapproved mailboxes and duplicate tracking, so I include them in UAT.`],
["M","What lead scoring options exist?",
`- **Predictive lead scoring** (premium licence): a model trained on historical qualified and disqualified leads. Shows a score and the top reasons.
- **Rule-based scoring**: Customer Insights – Journeys scoring models, or a custom score from rules (job title, company size, engagement).
- A **grade** (A–D) built from the score for easy views.

Predictive models need enough historical data. I validate with the sales team that high-scoring leads really convert before rolling it out.`],
["H","A client sells subscriptions and one-time services in GBP, EUR and USD. Quotes need discount approval. Design the solution.",
`- **Products**: separate subscription and one-time products; unit groups for months and units.
- **Price lists**: one per currency; quotes inherit the price list from the opportunity or account.
- **Subscriptions**: add custom columns on quote lines for term (months) and billing frequency; calculate total contract value with a plugin or formula column.
- **Approval**: Power Automate approval when line discount exceeds the threshold; block activation until approved.
- **Quote document**: Word template showing recurring vs one-time totals.
- **Handover**: won quote creates a subscription or order in ERP or billing through integration.

If pricing rules become very complex, I'd evaluate a CPQ add-on during fit-gap.`,"S"],
["H","Sales managers say pipeline data is unreliable. How would you improve it?",
`**Find the root cause** with managers and reps: missing close dates, stale deals, inconsistent stages, deals tracked in spreadsheets.

**Fixes**:
- BPF with required steps per stage, so stage reflects real progress.
- Make estimated close date and revenue required at the right stage.
- Flow or view highlighting opportunities with a close date in the past.
- Forecast categories that reps update weekly, reviewed in pipeline meetings.
- Dashboards managers use in 1:1s, so data is used and therefore maintained.
- Remove unnecessary required fields that cause junk data.

Then track a data quality metric over time.`,"S"],
["H","The client sells to businesses and to individual consumers. How do you design accounts and contacts?",
`- **B2B**: Account (company) with Contacts as people.
- **B2C**: Contact as the customer, with no account required. The Customer lookup on opportunities and cases accepts contacts.
- Add a **Customer Type** on contact to separate consumer and B2B contacts, and use different forms and views.
- Avoid dummy "Individual" accounts holding thousands of contacts; that hurts performance and reporting.
- Lead qualification settings: for B2C leads, create only the contact and opportunity.

I'd confirm reporting needs, since many KPIs must combine accounts and consumer contacts.`,"S"],
["H","Leads must be routed by region and product line to sales teams, then round robin within the team. How?",
`Options:
- **Assignment rules in the sales accelerator** (Sales Enterprise or above): segments by conditions such as region and product, then assign to sellers by round robin or load balancing, considering capacity and availability.
- **Power Automate** with a routing matrix table (region + product → team) and a round-robin counter, if licensing doesn't include assignment rules.

Also define what happens with leads that don't match any rule (a default queue), SLAs for first contact, and a dashboard showing unassigned leads.`,"S"],
["H","A client is moving from Salesforce to Dynamics 365 Sales. What functional mapping considerations do you raise?",
`- **Objects**: Account, Contact, Lead, Opportunity map closely. Person Accounts map to Contacts.
- **Record types** → separate forms, BPFs or a type choice.
- **Opportunity stages** → BPF stages and forecast categories.
- **Profiles, permission sets, role hierarchy** → security roles, Entra group teams, BUs and hierarchy security.
- **Sharing rules** → BU design, owner teams, access teams.
- **Validation rules** → business rules or plugins; **Flows/Apex triggers** → Power Automate or plugins.
- **Reports and dashboards** → views, charts, dashboards and Power BI.
- **Chatter** → timeline notes, posts or Teams.
- **IDs**: keep the Salesforce ID in a column with an alternate key for traceability and upsert.

I'd run a fit-gap rather than a like-for-like copy, to use D365 features properly.`,"S"]
]);
