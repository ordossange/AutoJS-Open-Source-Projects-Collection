T({id:"security",code:"SEC",name:"Security & Administration",blurb:"Business units, security roles, teams, field security, hierarchy, auditing and admin."},[
["E","Explain the main components of the Dynamics 365 security model.",
`- **Business units (BUs)**: a hierarchy that groups users and records.
- **Security roles**: sets of privileges (create, read, write, delete, append, append to, assign, share) with an access level per table.
- **Teams**: groups of users that can own records and hold roles.
- **Record ownership and sharing**: rows are owned by a user or team and can be shared.
- **Column (field) security profiles**: protect individual columns.
- **Hierarchy security**: managers see their reports' data.
- **Environment security group**: limits who can access the environment at all.

Access is **additive**: a user gets the union of all their roles and team roles.`],
["E","What is a business unit, and how should a BU structure be designed?",
`A business unit is a container in a hierarchy, starting from the root BU (the organisation). Every user and team belongs to one BU, and records owned by them sit in that BU.

Design guidance:
- Design BUs around **data access boundaries**, not the org chart. If two departments can see each other's data, they may not need separate BUs.
- Keep the hierarchy shallow; deep trees are harder to maintain.
- Use teams and hierarchy security for finer access instead of creating many BUs.`],
["E","Explain the access levels in a security role.",
`For each privilege on each table:
- **None**: no access.
- **User**: rows the user owns, rows owned by their teams, and rows shared with them.
- **Business Unit**: all rows in the user's BU.
- **Parent: Child Business Units**: the user's BU and all BUs below it.
- **Organization**: all rows.

Example: a sales rep has User-level Read on Opportunity; a regional manager has Parent:Child BU Read so they see the region and its sub-BUs.`],
["E","What types of teams exist, and when do you use each?",
`- **Owner team**: can own records and hold security roles. Use for shared queues of work, like "Collections Team".
- **Access team**: doesn't own records and has no roles; it grants access to one specific record through an access team template. Use for deal teams on large accounts.
- **Microsoft Entra ID group team** (security or Office group): membership is managed in Entra ID, so IT controls access in one place.

Entra group teams are my default for role assignment at scale because joiners and leavers are handled automatically.`],
["E","What is the difference between user/team-owned and organization-owned tables in terms of security?",
`- **User/team-owned**: security roles can grant access at User, BU, Parent:Child or Organization level. Good for transactional data.
- **Organization-owned**: only None or Organization level. Everyone with the privilege sees all rows.

For example, Product is organisation-owned: everyone sees the catalogue. A custom "Commission Statement" table must be user-owned, otherwise you can't restrict reps to their own statements.`],
["E","What is column-level (field-level) security?",
`It restricts Read, Create and Update on specific columns, regardless of the user's access to the row.

Steps:
1. Enable column security on the column.
2. Create a **column security profile** granting Read/Create/Update.
3. Add users or teams to the profile.

Users without permission see the field masked. It works across forms, views, API and reports. Typical uses: salary, credit limit, national ID numbers. System columns and some standard columns can't be secured.`],
["M","How does sharing work, and what are its downsides?",
`Sharing gives a user or team access to one specific row (Read, Write, Append, Assign, Share, Delete), beyond what their role allows.

Downsides:
- Each share adds rows to the internal **principal object access** table. Heavy sharing (millions of rows) slows queries and complicates maintenance.
- It is hard to audit who has access and why.
- Cascading relationships can multiply shares across child records.

I use sharing for exceptions. For repeatable patterns I use access teams, owner teams or BU design instead.`],
["M","Explain hierarchy security. What is the difference between manager and position hierarchy?",
`Hierarchy security lets a person see records owned by people below them, without changing BUs.

- **Manager hierarchy**: based on the Manager field on the user record. The manager gets Read/Write (depending on configuration) to direct reports' data, and Read to deeper levels within the hierarchy depth set. The manager must be in the same BU or a parent BU.
- **Position hierarchy**: based on positions, independent of BUs. Useful when managers and reports sit in different BUs.

You set the depth and choose which tables are included.`],
["M","What is the modernized business unit feature (matrix data access)?",
`Classically, a record's BU always matched its owner's BU. With the modernized business unit feature enabled, a record can belong to a different BU than its owner, and users can hold security roles from multiple BUs.

Example: a support agent in the UK BU can also be given a role in the Germany BU so they work German cases without moving BU.

It solves matrix organisations (product lines × regions) that previously needed many teams or heavy sharing. It must be enabled in environment settings and tested carefully with existing roles.`],
["M","Explain the difference between Append and Append To privileges.",
`Both are needed to link two records.

- **Append**: on the table you're attaching **from**, the child. It allows the record to have something attached to it, for example setting the Account lookup on a Contact.
- **Append To**: on the table you're attaching **to**, the parent. It allows other records to point to it.

To set Contact.ParentAccount, the user needs Append on Contact and Append To on Account. A missing Append To is a common reason for "you don't have permission" errors when saving a lookup.`],
["M","What is the 'Member's privilege inheritance' setting on a security role?",
`Roles assigned to a team have an inheritance setting:

- **Team privileges only** (default): team members get access to records **owned by the team**, but can't create records owned by themselves using that role.
- **Direct User (Basic) access level and Team privileges**: members inherit the privileges as if the role were assigned to them directly, at User level.

This lets you assign all roles through Entra ID group teams, so no one needs direct role assignment. I use it to make access fully group-driven.`],
["M","What happens when you change a user's business unit?",
`- The user's directly assigned security roles are removed by default and must be reassigned.
- Records owned by the user move to the new BU (with the classic behaviour).
- Team memberships stay, but the user may lose access granted through BU-level roles.

So I plan BU changes: document the user's roles, schedule the move, reassign roles straight away, and test access. With Entra group teams and role inheritance, much of this is automatic.`],
["M","How do you restrict who can access an environment at all?",
`- Assign an **Entra ID security group** to the environment in the Power Platform admin center. Only members are added as users and can log in, even if they have a licence.
- Users still need a security role to see data.
- For Production, I combine this with conditional access policies (managed by the client's IT) and data loss prevention policies for connectors.

This prevents licensed users from other departments appearing in the environment.`],
["M","What is the difference between System Administrator, System Customizer and Environment Maker?",
`- **System Administrator**: full access to all data and settings in the environment.
- **System Customizer**: can customise the system (tables, forms, solutions) and has full access to the customization tables, but record access is limited to records they own for most tables.
- **Environment Maker**: can create apps, flows and connections, but has no data access by default.

On projects I keep System Administrator to a small group, give developers System Customizer in Dev, and never give customization rights in Production except through deployment pipelines.`],
["M","How do you configure auditing, and what should you audit?",
`Auditing is enabled at three levels: environment, table, and column.

What to audit:
- Sensitive columns (credit limit, owner, status, price).
- Security changes (role assignments, sharing).
- User access logging if required by compliance.

Considerations:
- Audit logs consume **log capacity**; set a retention period.
- Avoid auditing high-volume integration fields that change constantly.
- Users see changes in the record's Audit History; admins can delete old audit logs.

I document the audit policy as part of the non-functional requirements.`],
["H","Reps see only their own opportunities, managers see their team's, regional directors see their region, and finance sees everything read-only. Design it.",
`- **BUs**: Root → Region (UK, EMEA, APAC). Avoid BUs per team unless data must be hidden between teams.
- **Sales Rep role**: Opportunity Create/Read/Write at **User** level.
- **Sales Manager**: use **manager hierarchy security** (depth 1–2) so managers see and edit direct reports' opportunities without extra BUs.
- **Regional Director role**: Read at **Business Unit** or Parent:Child level for their region BU.
- **Finance Viewer role**: Read at **Organization** level, no Write/Delete.

All roles assigned through Entra group teams. I'd prove it with a test matrix: one test user per persona, checking what each can see and edit.`,"S"],
["H","The credit limit on Account must be visible and editable only by finance. Others shouldn't even see it. How?",
`1. Enable **column security** on Credit Limit.
2. Create a column security profile "Finance – Credit" with Read, Create and Update allowed.
3. Add the Finance Entra group team to the profile.
4. Optionally a second profile with Read only for sales managers if they should see it.

Others will see the field masked on forms and empty in views, exports and API calls. I'd also check reports and integrations that read the field use an account with access, and confirm auditing is on for that column.`,"S"],
["H","Large accounts are worked by reps from different BUs. Only those reps should edit those specific accounts. How do you design it?",
`Use **access teams**:
1. Enable access teams on Account.
2. Create an **access team template** with Read, Write, Append and Append To.
3. Add an **access team subgrid** to the Account form so the account owner can add team members.
4. Members get access to that account only. If the template is also on Opportunity, the same pattern applies there.

This avoids ad hoc sharing and creating new BUs. For a very large number of accounts, I'd review the modernized BU feature as an alternative and keep access teams for named-account exceptions.`,"S"],
["H","A user can see an account but not its opportunities. How do you troubleshoot?",
`1. Check the user's **security roles** (direct and through teams) for Opportunity Read and its access level.
2. Check **who owns** the opportunities and which BU they sit in, compared with the user's BU.
3. Check whether the account was **shared** with the user. Sharing an account doesn't share its opportunities unless cascade share is set.
4. Check whether the **subgrid view** has a filter (for example "My opportunities").
5. Check hierarchy security and team memberships.

Tools: the **Check Access** feature on the record shows the user's effective privileges and their source.`,"S"],
["H","A global company in 40 countries must keep some data separate between countries for legal reasons. How do you design security?",
`- Confirm what must be separated: all data, or only certain tables such as HR-sensitive cases.
- **BU per legal entity or country group** where data must not be visible across borders. Keep it shallow: Root → Region → Country only where required.
- Shared reference data (products, price lists) stays organisation-owned.
- Global roles (global account managers, executives) get Parent:Child or Organization access, or modernized BU roles in specific BUs.
- Consider **separate environments** if data residency laws require storage in different regions.
- Use column security for personal data.

I'd document it as a security matrix and get legal and data protection sign-off.`,"S"]
]);
