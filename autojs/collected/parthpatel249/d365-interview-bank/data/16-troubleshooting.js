T({id:"troubleshooting",code:"TSH",name:"Troubleshooting & Post Go-Live",blurb:"Diagnosing functional issues, support models, tools and continuous improvement."},[
["E","What is your general approach to troubleshooting a functional issue?",
`1. **Understand** the issue: who, what, when, which record, error message, screenshot.
2. **Reproduce** it, ideally as the same user or role (in a sandbox if possible).
3. **Narrow down**: is it data, security, configuration, automation, integration or a platform issue?
4. **Check recent changes**: deployments, release wave updates, data loads.
5. **Use tools**: audit history, flow run history, plugin trace log, solution layers, Monitor.
6. **Fix** the root cause and test.
7. **Communicate** and document for the knowledge base.`],
["E","A user says they can't see a record. What do you check?",
`- **Security role** privileges and access level for that table.
- **Ownership**: who owns the record and in which BU.
- **Teams**, sharing and hierarchy security.
- **The view**: the record might exist but be filtered out ("My Active Accounts", inactive status).
- **App**: is the table included in the app they're using?
- **Search**: Dataverse search indexing or Quick Find columns.

The **Check Access** option on the record (admin view) shows the user's effective permissions and where they come from.`],
["E","A field is missing on a form for some users. What could cause it?",
`- **Different form**: role-based forms; the user sees another form.
- **Column security**: the user lacks a column security profile (field shows masked or hidden).
- **Business rule or JavaScript** hiding the field based on conditions.
- **Tab or section hidden** or collapsed.
- **Customisation not published** or not deployed to that environment.
- **Different app** with a different form.

I check by opening the form as that user's role and reviewing form properties and scripts.`],
["E","What tools do you use for troubleshooting in Dynamics 365?",
`- **Audit history**: who changed what and when.
- **Power Automate run history** and flow checker.
- **Plugin trace log** (enabled in system settings).
- **System jobs**: background workflows, rollups, async plugins and their errors.
- **Solution layers**: which solution changed a component.
- **Monitor** (Power Apps): live trace of form events, network calls and performance.
- **Check Access** for permissions.
- **Power Platform admin center**: analytics, capacity, service health.
- **XrmToolBox** community tools for metadata and data analysis.`],
["M","A business rule isn't working. How do you troubleshoot it?",
`- Is it **activated**? Business rules are drafts until activated.
- **Scope**: is it set to the correct form, or Entity scope?
- Are all **fields in the conditions on the form**? Client-side business rules need the fields present on the form (they can be hidden).
- **Conditions** logic: AND/OR, null values (a rule may not behave as expected when a field is empty).
- **Conflicts** with JavaScript or other rules acting on the same fields.
- **Order**: business rules run in the order they were activated.

I test in a browser session with Monitor to see field changes.`],
["M","A Power Automate flow fails intermittently. How do you investigate?",
`- Review the **run history**: which action fails, and the error message.
- Common causes:
  - **Throttling** (429 errors) or timeouts: add retry policies, reduce parallelism.
  - **Missing data**: null values in some records; add conditions.
  - **Connection** expired or owner left the company: use a service account and connection references.
  - **Concurrency**: two runs updating the same record.
  - **Permissions** of the connection's user.
- Fix, then resubmit failed runs.
- Add error handling and alerts to catch future failures.`],
["M","A user gets a privilege error like 'missing prvReadAccount' or 'principal user is missing privilege'. What do you do?",
`- The error message names the **missing privilege** (for example prvAppendToAccount) and often the table.
- Check the user's **roles** (direct and team) for that privilege.
- Remember **related privileges**: setting a lookup needs Append on the child and Append To on the parent; some actions need privileges on related tables (for example email activities need privileges on activity parties, or queue items).
- Add the privilege to the right role (in Dev, deployed through a solution), not a one-off fix in Production.
- Retest as the user.`],
["M","Forms are loading slowly. How do you diagnose and fix it?",
`**Diagnose**:
- Use **Monitor** or the form's performance insights to see load time breakdown.
- Count subgrids, quick view forms, tabs, web resources and scripts.
- Check JavaScript doing **synchronous calls** on load.
- Check if slowness is everywhere (network) or one form.

**Fix**:
- Remove unused fields and controls; move subgrids to collapsed tabs.
- Make scripts asynchronous and lazy-load.
- Reduce synchronous plugins on retrieve.
- Simplify the form; consider role-based forms.`],
["M","Emails aren't being tracked against records. What do you check?",
`- **Mailbox** approved, tested and enabled; check mailbox alerts.
- **Server-side sync** settings and the email server profile.
- **User options**: which incoming emails to track (all emails, emails in response to CRM emails, from records).
- **Tracking token** and correlation settings.
- **Regarding**: was it set when tracked from Outlook?
- **Sender matching**: whether senders exist as contacts, and duplicates causing unresolved matches.
- Dynamics 365 app for Outlook deployment for the user.`],
["M","Users are creating duplicate accounts and contacts. How do you address it?",
`- **Find how** duplicates are created: manual entry, imports, integrations, lead qualification.
- **Prevent**:
  - Duplicate detection rules for manual creation and imports.
  - Alternate keys for integration IDs or email where strict uniqueness applies.
  - Integrations use upsert.
  - Lead qualification links to existing accounts.
- **Clean**: duplicate detection jobs, merge with care (merge moves related records).
- **Train** users to search before creating.
- **Monitor** with a monthly duplicate report.`],
["M","How do you set up a post go-live support model?",
`- **Tier 1**: key users or service desk: how-to questions, password and access issues.
- **Tier 2**: CRM support team (functional): configuration, data fixes, security changes.
- **Tier 3**: technical team or partner: code, integrations, platform issues; Microsoft support for product defects.
- **Ticketing** with categories, priority and SLAs.
- **Change process**: small enhancements in a backlog with regular release cycles.
- **Knowledge base** of resolved issues.
- **Monthly review** of trends and improvement ideas.`],
["M","When and how do you raise a ticket with Microsoft support?",
`When the issue looks like a **platform or product defect**, a service outage, or behaviour that differs from documentation, after ruling out customisations.

How:
- Raise it through the **Power Platform admin center** (help and support).
- Include environment ID, org URL, steps to reproduce, timestamps, user, screenshots, correlation IDs from errors, and impact.
- Check **Service health** and the **message center** first for known incidents.
- Reproduce in a clean sandbox if possible, to show it's not caused by customisation.`],
["H","After a deployment, a field value on accounts keeps getting overwritten. How do you find the cause?","S",
`1. **Audit history** on the affected records: which user or application changed it, and when.
2. If it's a **service account** or integration user: check integrations and flows running as that account.
3. Search for automation that updates the column: flows (Dataverse trigger and update actions), workflows, business rules with set value, plugins, JavaScript on load, rollup or calculated columns.
4. Check the **deployment contents**: a new flow or a changed business rule.
5. Check **plugin trace logs** and flow run histories at the timestamps from audit.
6. Fix, restore correct values (from audit) and add a test case.`,"S"],
["H","Rollup values on accounts look wrong. How do you investigate?","S",
`- **Timing**: rollups calculate on a schedule (default every 12 hours). Values may simply be out of date; recalculate one record to compare.
- **System jobs**: check the mass and incremental rollup jobs for failures.
- **Definition**: filters in the rollup (status, related records, date range) may not match the business expectation.
- **Security**: rollups run in system context, so a user may see a total including records they can't see.
- **Currency**: conversion of currency rollups.

If real-time accuracy is required, recommend a plugin- or flow-based calculation.`,"S"],
["H","Dashboard numbers don't match an Excel export of the same data. Why might that be?","S",
`- **Different filters**: the chart's view vs the export view (status, owner, date range).
- **Security**: different users see different records.
- **Time zones**: dates in UTC vs user local, especially at month boundaries.
- **Currency**: base currency in charts vs transaction currency in Excel.
- **Duplicates or blank values** grouped differently.
- **Rollup timing**: stale rollup values.
- **Chart limits**: charts aggregate top records and can group the rest as "Other".

I reproduce both side by side with the user, then document the correct definition.`,"S"],
["H","Users in one business unit see the wrong price list on new opportunities. How do you troubleshoot?","S",
`- Check how the price list is **defaulted**: account default price list, territory, a flow, JavaScript, or Sales settings for default price lists by territory.
- Check the **user's territory** and BU setup.
- Check **price list security** (read access) for that BU.
- Check **currency**: price lists are currency-specific; the user's default currency may differ.
- Review recent **changes** to the defaulting logic.
- Test as a user from that BU, fix the configuration, and correct existing opportunities if needed.`,"S"],
["H","After a release wave update, a form stopped working. What do you do?","S",
`1. Check the **message center** and **release notes** for changes or deprecations affecting the form.
2. Identify what fails: browser console errors, Monitor, which script or control.
3. Often the cause is **unsupported JavaScript** (DOM manipulation, deprecated APIs) or an outdated PCF/ISV control.
4. Apply a **fix** in Dev, test and deploy through the pipeline; contact ISVs for updated versions.
5. Raise a Microsoft ticket if it's a product issue.
6. **Prevent**: early access testing in a sandbox before each wave, and supported coding practices.`,"S"],
["H","How do you drive continuous improvement after go-live?","S",
`- **Collect feedback** through champions, surveys, support tickets and usage analytics.
- Maintain a **prioritised enhancement backlog** with business owners.
- Plan regular **releases** (for example monthly) with a governance board.
- Track **KPIs** from the original business case and report progress.
- Review **new Microsoft features** each release wave and adopt useful ones.
- Run periodic **health checks**: unused customisations, performance, security, storage.
- Share **quick wins** to keep engagement high.`,"S"]
]);
