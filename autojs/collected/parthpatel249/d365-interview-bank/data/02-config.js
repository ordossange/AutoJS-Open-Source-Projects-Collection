T({id:"configuration",code:"CFG",name:"Data Model & Configuration",blurb:"Tables, columns, relationships, forms, views, choices and app design."},[
["E","What column data types are available in Dataverse?",
`- **Text**: single line (text, email, URL, phone), multiple lines.
- **Number**: whole number, decimal, float, **currency**.
- **Choice** (single select), **Choices** (multi-select), **Yes/No**.
- **Date and time** or date only.
- **Lookup** (to one table), **Customer** (account or contact), Owner.
- **File** and **Image**.
- **Autonumber** for reference numbers like INV-{SEQNUM:5}.
- **Formula** (Power Fx), **calculated** and **rollup** columns.

Choosing the right type matters because some cannot be changed after creation, for example text cannot become a lookup.`],
["E","What is the difference between a local choice and a global choice?",
`- A **local choice** belongs to one column on one table.
- A **global choice** is defined once and reused by columns on many tables.

Use a global choice when the same list appears in several places, for example Region or Industry, so values stay consistent and reporting can join them. Use a local choice when the list is specific to one field.

If the list changes often, has extra attributes (manager, active flag) or is maintained by business users, a **lookup to a reference table** is usually better than any choice.`],
["E","Explain the relationship types in Dataverse.",
`- **One-to-many (1:N)**: one account has many contacts. The child holds a lookup to the parent.
- **Many-to-one (N:1)**: the same relationship seen from the child side.
- **Many-to-many (N:N)**: for example contacts and events. Dataverse creates a hidden intersect table.

For N:N there are two designs:
- **Native N:N**: quick, no extra columns on the link.
- **Manual intersect table** with two 1:N relationships: use when the link needs its own data, such as role or attendance status.`],
["E","What form types exist in a model-driven app?",
`- **Main form**: the full record form with tabs, sections and subgrids.
- **Quick create form**: a short form for fast data entry from a lookup or the + New menu.
- **Quick view form**: read-only display of a related record's fields, for example showing the account's phone on a case.
- **Card form**: compact layout used in some views, the interactive dashboard streams and the mobile client.

Main forms can be assigned to security roles, so different teams see different layouts.`],
["E","What view types exist, and what is each used for?",
`- **Public views**: shared, created by makers, visible to everyone with access to the table.
- **Personal views**: saved by a user from advanced find or the view filter; can be shared.
- **System views**:
  - **Quick Find**: defines which columns the search box searches.
  - **Lookup**: columns shown in a lookup drop-down.
  - **Associated**: shown in related tabs.
  - **Advanced Find**: default results layout.

A common workshop deliverable is a list of public views per persona, such as "My open opportunities closing this quarter".`],
["E","What is the sitemap, and how do you configure what users see in an app?",
`The sitemap is the app's navigation: areas, groups and subareas listing tables, dashboards and pages.

Configure it in the **app designer**:
- Add only the tables the role needs.
- Choose which forms, views, charts and dashboards are included in the app.
- Assign the app to security roles so only the right users see it.

Building role-specific apps (for example "Sales Hub" and "Service Manager") reduces clutter and training effort.`],
["E","Explain the date and time behaviour options for a date column.",
`- **User local**: stored in UTC, shown in each user's time zone. Default for most dates such as meeting start times.
- **Date only**: no time and no time-zone conversion. Use for birthdays or contract start dates, where a shift would change the date.
- **Time-zone independent**: stored and shown exactly as entered, for example a hotel check-in time.

A classic bug is a birthday showing one day earlier for users in another time zone because the column was left as User local.`],
["M","Explain relationship behaviours and cascading rules.",
`Each 1:N relationship defines what happens to child records when the parent is assigned, shared, unshared, reparented, deleted or merged.

- **Parental**: all actions cascade. Deleting the parent deletes the children.
- **Referential**: nothing cascades; deleting the parent clears the lookup.
- **Referential, restrict delete**: the parent cannot be deleted while children exist.
- **Custom**: choose per action (Cascade All, Active, User-owned, None).

Example: an account to opportunity relationship often cascades **assign** for active records only, so when an account changes owner its open opportunities move too but closed ones keep their history.`],
["M","Compare calculated, rollup and formula columns.",
`- **Calculated column**: computed from columns on the same row or a parent row when the row is read. Example: full address.
- **Rollup column**: aggregates child rows (count, sum, min, max). Calculated by a system job, by default every 12 hours, or on demand with the recalculate button.
- **Formula column**: Power Fx expression, computed in real time on read. Microsoft is steering new work here instead of calculated columns.

None of these run on save, and rollups are not real time. If the business needs live totals or values that trigger automation, I use a plugin or flow that writes to a normal column.`],
["M","What is a Customer lookup, and what are polymorphic lookups?",
`A **Customer** column can point to either an Account or a Contact. It is used on Case, Opportunity and Quote so the system supports both B2B and B2C.

**Polymorphic lookups** point to several tables. Examples:
- Regarding on activities.
- Owner (user or team).
- Custom multi-table lookups you can create today.

Reporting and integrations must handle the target type, because one column can hold IDs from different tables.`],
["M","When do you use a native N:N relationship versus a manual intersect table?",
`**Native N:N** is fine when the link carries no information: "Product is in Marketing List".

Use a **manual intersect table** when:
- The link has attributes: a contact's role on a project, start and end dates.
- You need views, forms, business rules or automation on the link.
- You need to report on the link itself.
- You need better control in data migration and integration.

In workshops, if the client describes the connection with adjectives or dates, that is a sign it should be its own table.`],
["M","What are alternate keys, and why are they useful?",
`An alternate key is a unique combination of one or more columns other than the GUID, for example an ERP customer number.

Benefits:
- **Prevents duplicates** at the database level.
- Enables **upsert** in imports and integrations: update if found, create if not.
- Lets external systems reference records without storing GUIDs.

Points to remember: key creation runs as a background job and fails if duplicates already exist, so clean the data first.`],
["M","Explain field requirement levels and their limits.",
`- **Business required**: user cannot save the form without a value.
- **Business recommended**: shows a blue marker but doesn't block save.
- **Optional**.

The limit: the requirement is enforced in the **form UI only**. Imports, the Web API, Power Automate and integrations can create rows without the value.

If data must always be complete, I add server-side validation with a plugin or a table-scope business rule where suitable, and include the rule in the data migration mapping.`],
["M","When do you use a quick view form, a subgrid or a related tab?",
`- **Quick view form**: show a few fields from one related parent. Example: account's credit status on an opportunity.
- **Subgrid**: show a list of related children on the main form. Example: open cases on an account.
- **Related tab**: let users drill into any related table without loading it on the form.

For performance I keep subgrids to the ones users look at on every visit and move the rest to collapsed tabs or the Related menu, because each subgrid is a separate query when the form loads.`],
["M","How does multi-currency work in Dynamics 365?",
`- The organisation has one **base currency**, set at environment creation and cannot be changed.
- Each transaction can use a **transaction currency** with an exchange rate.
- Every currency column gets a hidden **base** column (for example {{estimatedvalue_base}}) for consolidated reporting.
- Exchange rates are maintained manually or through integration; the rate is stored on the record when currency columns change.

Price lists are per currency, so a multi-currency sales design needs a price list per currency or a pricing integration.`],
["M","How do duplicate detection rules work?",
`Duplicate detection rules define matching criteria, such as same email address or same account name with the first 10 characters matching.

They can fire:
- When a user creates or updates a record (a warning dialog).
- During data import.
- As scheduled duplicate detection jobs.

They only **warn**; the user can still save. For hard prevention I use alternate keys or a plugin. I also recommend running duplicate detection jobs before migration sign-off.`],
["H","Sales wants to track multiple addresses per account and pick one on each quote. How would you design it?",
`Account has two address blocks out of the box (Address 1 and 2), stored in the **Customer Address** table, which supports more rows.

Design:
- Use the Customer Address table (or a custom Address table if more control is needed) with an Address Type choice: billing, shipping, site.
- Add a lookup on Quote to the selected address, filtered to the quote's account.
- Use a flow or plugin to copy the selected address into the quote's Ship To columns, so the quote keeps a snapshot even if the address changes later.
- Mark one address as primary and keep it in sync with Address 1 for reports.

I'd validate with sales ops whether order and invoice need the same pattern.`,"S"],
["H","The account form has 150 fields and loads slowly. Users complain it's confusing. What do you do?",
`**Discover**: run a session with each persona to find the fields they use. Field usage analysis (count of non-empty values) helps.

**Redesign**:
- Group into tabs by purpose; show the summary tab first.
- Remove unused fields from the form (keep the columns if they hold data).
- Use **role-based forms** so sales and service see different layouts.
- Move rarely used subgrids into collapsed tabs or the Related menu.
- Use business rules to hide sections that only apply in certain cases.

**Measure**: compare load time with the Monitor tool before and after, and run a short UAT with real users.`,"S"],
["H","The client needs a 'Region' value on Account, Contact, Opportunity and Case. Global choice or lookup to a Region table?",
`I ask about the region data first:

Choose a **global choice** if the list is short and stable and only used as a label.

Choose a **lookup to a Region table** if:
- Regions have attributes: regional manager, currency, business unit, active flag.
- The business wants to add regions without a deployment.
- Automation uses region data, for example routing cases to the region's queue.
- Reports need a hierarchy (region → country).

Usually the lookup wins. I'd set Region on Account and derive it on child records through automation, so users don't type it four times.`,"S"],
["H","Sales and Service users both work on Account but need very different layouts. How do you handle it?",
`- Create two main forms: **Account – Sales** and **Account – Service**.
- Assign each form to the relevant **security roles**; set the form order so the role's form loads first.
- Include each form in the right app through the **app designer**.
- Keep a fallback form for system administrators and for users with neither role.
- Share common sections so changes are made in both forms (document this).

Users with both roles can switch forms with the form selector. I would confirm with both teams in a demo before building the full detail.`,"S"]
]);
