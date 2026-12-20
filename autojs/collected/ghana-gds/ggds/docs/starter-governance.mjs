// The governance pack in every website the builder makes: the registers, trackers and forms that Volume III of the
// Government Digital Presence Governance Framework (the Implementation Standards & Operational Manual, Office of the
// President, 2026) asks every institution to keep, filled in as far as the website's settings allow. Registers are
// CSV, to open in a spreadsheet; forms are Markdown, to fill in, print or paste into a document.
//
// They are the institution's own records, not web pages: keep the governance/ folder off the public website (the
// server settings in hosting/ refuse it, and README.md says so). Runs in the browser and in Node, so no imports.

const csvCell = (v) => { const t = String(v ?? ''); return /[",\n]/.test(t) ? `"${t.replace(/"/g, '""')}"` : t; };
const csv = (head, rows = []) => `${[head, ...rows].map((r) => r.map(csvCell).join(',')).join('\r\n')}\r\n`;
const blank = (n, cols) => Array.from({ length: n }, () => Array(cols).fill(''));

/** How often each content area is reviewed: Volume III B3.5 and B3.8. */
const CONTENT_AREAS = [
  ['Homepage notices and announcements', 'index.html', 'Every 4 weeks'],
  ['About us and mandate', 'about.html', 'Every 6 months'],
  ['Leadership and structure', 'leadership.html', 'When it changes, and every quarter'],
  ['Contact information', 'contact.html', 'Every quarter'],
  ['Services and forms', 'services.html', 'Every 6 months, and when a service changes'],
  ['Fees and charges', 'fees.html', 'When fees change, and every 6 months'],
  ['Client Service Charter', 'service-charter.html', 'Every year, and when a service standard changes'],
  ['Publications', 'publications.html', 'When each is released'],
  ['Laws and regulations', 'laws.html', 'When a law changes, and every 6 months'],
  ['Right to Information and disclosure log', 'rti.html', 'Every quarter'],
  ['Procurement and tenders', 'procurement.html', 'By the procurement law’s timelines'],
  ['News and notices', 'news.html', 'As needed; expired notices to the archive'],
  ['Jobs', 'jobs.html', 'When each closes'],
  ['Emergency information', 'index.html', 'At once, while the emergency lasts'],
  ['Accessibility statement', 'accessibility.html', 'Every year, after the accessibility audit'],
  ['Privacy', 'privacy.html', 'Every year'],
];

/** The functions an institution designates (Volume III A6.1). */
const FUNCTIONS = ['Institutional Implementation Coordinator', 'Website Content Officer', 'Website Administrator', 'Digital Communications Focal Point',
  'Digital Account Custodian', 'ICT / technical function', 'Cyber security function', 'RTI Officer', 'Data Protection Officer',
  'Records and information management', 'Monitoring and compliance', 'Accessibility'];

const READINESS = ['Governance', 'Staffing and functions', 'Website', 'Digital presence', 'Accessibility', 'Cyber security', 'Interoperability',
  'Incident readiness', 'Records and reporting', 'Capacity', 'Resources'];

const MILESTONES = [
  ['P1-1', 'Brief leadership on the Framework (Volumes I to III)', 'Head of Institution', '2026-12-31'],
  ['P1-2', 'Designate the responsible officers and record them in the Responsibility Record (A6.3)', 'Head of Institution', '2026-12-31'],
  ['P1-3', 'Register every official website in the Official Website Register (G2.1)', 'Website Administrator', '2026-12-31'],
  ['P1-4', 'Register every official social media account (G2.2)', 'Digital Communications Focal Point', '2026-12-31'],
  ['P1-5', 'Record every administrator in the Administrative Access Register (G2.3)', 'ICT', '2026-12-31'],
  ['P1-6', 'Name incident and escalation contacts (F4.3)', 'ICT / cyber security', '2026-12-31'],
  ['P1-7', 'First readiness assessment (G6.4)', 'Implementation Coordinator', '2026-12-31'],
  ['P2-1', 'Baseline self-assessment: npx @ggds/check --evidence, plus the Part G checklists', 'Implementation Coordinator', '2027-02-28'],
  ['P2-2', 'Improvement plan from the baseline (H2.2 B)', 'Implementation Coordinator', '2027-03-15'],
  ['P2-3', 'Role-based training for the responsible officers (H2.2 D)', 'Implementation Coordinator', '2027-03-31'],
  ['P2-4', 'Submit the first progress return to the Office of the President (H2.2 E)', 'Head of Institution', '2027-03-31'],
  ['P3-1', 'Corrective actions from the national review (H2.3)', 'Responsible officers', '2027-06-30'],
];

const form = (title, clause, body) => `# ${title}\n\n*Volume III ${clause}. Keep the completed form with your institution's records.*\n\n${body.trim()}\n`;
const fields = (names) => names.map((n) => `**${n}:** ______`).join('  \n');
const checks = (items) => items.map((i) => `- [ ] ${i}`).join('\n');

/**
 * The files of the governance pack, as { path: text }. site: the normalised settings; pages: [{ file, title }];
 * version: the GGDS version.
 */
export function governanceFiles(site, { pages = [], version = '' } = {}) {
  const today = site.reviewed;
  const url = `https://${site.host}/`;
  const has = (file) => pages.some((p) => p.file === file);
  const files = {};
  const g = (name, text) => { files[`governance/${name}`] = text; };

  g('README.md', `# Governance pack: ${site.name}

The records Volume III of the Government Digital Presence Governance Framework (the Implementation Standards &
Operational Manual, Office of the President, 2026) asks your institution to keep for this website. They were made
with the website by GGDS ${version}, and filled in as far as its settings allow: complete the rest.

**Keep this folder off the public website.** It is for your institution's records, not for visitors. The server
settings in \`hosting/\` refuse it, but do not upload it at all.

## Registers and trackers (CSV: open in a spreadsheet)

| File | What it is | Volume III |
|---|---|---|
| \`responsibility-record.csv\` | Who does each digital-governance function | A6.3 |
| \`official-website-register.csv\` | This website, its domain, hosting and reviews | B1.2, G2.1 |
| \`digital-platform-register.csv\` | Every official social media account | D1.3, G2.2 |
| \`administrative-access-register.csv\` | Everyone with administrator access, reviewed each quarter. Never write passwords in it | D2.4, F2.1, G2.3 |
| \`content-ownership-register.csv\` | Who owns, checks and approves each part of the website, and how often it is reviewed | B3.3, B3.5, G2.5 |
| \`digital-incident-register.csv\` | Every material incident | F4.4, G2.4 |
| \`corrective-action-tracker.csv\` | Every deficiency, until it is fixed and checked | F5.3, G6.2 |
| \`accessibility-remediation-tracker.csv\` | Every accessibility barrier, until it is fixed and retested | E3.3, G6.3 |
| \`implementation-milestone-tracker.csv\` | The national timetable, from now to June 2027 | H2, G6.1 |
| \`institutional-readiness-tracker.csv\` | How ready you are, area by area | H4.1, G6.4 |

## Forms (Markdown: fill in, print, or paste into a document)

| File | When | Volume III |
|---|---|---|
| \`deployment-approval-record.md\` | Before a new website, redesign or big change goes live | B2.8 |
| \`website-review-form.md\` | Each review: weekly, quarterly, yearly | G4.1 |
| \`backup-restoration-test-record.md\` | Twice a year | B1.8 |
| \`security-testing-record.md\` | Penetration test and vulnerability scan, at least once a year | B2.9 |
| \`migration-plan.md\` | Before moving the website to new hosting | B1.6 |
| \`incident-escalation-form.md\` | When something goes wrong | F4.3, G4.3 |
| \`access-transfer-form.md\` | When an administrator changes | D2.5, G4.4 |
| \`administrator-handover-checklist.md\` | When someone hands the website over | A6.4, G8.2 |
| \`implementation-status-report.md\` | Each return to the Office of the President | H2.2, G4.5 |
| \`reporting-calendar.md\` | What is due when | Matrix 6 |

## Check the website itself

\`npx @ggds/check ${url} --evidence --institution "${site.name.replace(/"/g, '')}" > website-review.md\` fills in
the website review from the live website, with each finding's Volume III clause. Run it every week (B3.11).
`);

  g('responsibility-record.csv', csv(['Function', 'Responsible officer', 'Position / unit', 'Contact details', 'Date designated', 'Approving authority', 'Principal responsibilities', 'Required access', 'Alternate / backup officer', 'Date ended or changed'],
    FUNCTIONS.map((f) => [f, f === 'RTI Officer' ? site.rti.officer : f === 'Data Protection Officer' ? site.privacy.officer : '', '', f === 'RTI Officer' ? site.rti.email : f === 'Data Protection Officer' ? site.privacy.email : '', '', '', '', '', '', ''])));

  g('official-website-register.csv', csv(['Institution', 'Website name', 'Website URL', 'Approved domain', 'Domain status', 'Domain approval / reference', 'Hosting environment', 'Hosting provider', 'Responsible department / unit', 'Website administrator(s)', 'Technical contact', 'Content officer / owner', 'Date established', 'TLS/HTTPS status', 'Backup status (date last verified)', 'Accessibility review (date / result)', 'Security review (date / result)', 'Last major content review', 'Operational status', 'Third-party support', 'Last register review', 'Next review', 'Outstanding action'],
    [[site.name, `${site.name} website`, url, site.host.replace(/^www\./, ''), site.host.endsWith('.gov.gh') ? 'Active' : 'Pending: move to .gov.gh', '', '', '', '', '', '', '', '', 'HTTPS only (hosting/ settings)', '', site.accessibility.checked, '', today, site.live ? 'Active' : 'Under maintenance', '', today, '', '']]));

  g('digital-platform-register.csv', csv(['Platform', 'Account / page name', 'Handle / identifier', 'Account classification', 'Purpose', 'Date established', 'Institutional owner', 'Digital Account Custodian', 'Digital Communications Focal Point', 'Linked institutional email', 'Authorised administrators (at most 3)', 'Access role / privilege', 'MFA status', 'Verification status', 'Recovery arrangement', 'Third-party access', 'Account status', 'Last access review', 'Last register review', 'Required action'],
    [...site.social.map((x) => [x.platform, site.name, x.url, 'Official institutional account', '', '', site.name, '', '', '', '', '', '', '', '', '', 'Active', '', '', '']), ...blank(site.social.length ? 0 : 3, 20)]));

  g('administrative-access-register.csv', csv(['System / platform', 'Authorised user', 'Designation / unit', 'Access role', 'Privilege level', 'Business justification', 'Approving authority', 'Date granted', 'MFA status', 'Temporary / permanent', 'Expiry date', 'Third party', 'Date last reviewed', 'Modification made', 'Date removed', 'Officer verifying removal', 'Remarks'],
    [['Website content management', '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', ''], ['Web hosting and server', '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', ''], [`DNS for ${site.host.replace(/^www\./, '')}`, '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', ''],
      ...site.social.map((x) => [`${x.platform} account`, '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', ''])]));

  g('content-ownership-register.csv', csv(['Content area', 'Page', 'Responsible unit', 'Content officer', 'Approval authority', 'Review / update frequency', 'Last reviewed', 'Next due', 'Status'],
    CONTENT_AREAS.filter(([, file]) => has(file) || !pages.length).map(([area, file, freq]) => [area, file, '', '', '', freq, today, '', 'Current'])));

  g('digital-incident-register.csv', csv(['Incident reference', 'Date/time detected', 'Date/time reported', 'Reporting source', 'Classification', 'Affected asset / service', 'Description', 'Initial impact', 'Containment action', 'Incident lead', 'Management notified', 'External authority notified (CSA, DPC, other)', 'Notification date/time', 'Evidence preserved', 'Restoration action', 'Restoration date/time', 'Corrective action', 'Responsible officer', 'Post-incident review required', 'Status', 'Closure verified by', 'Closure date'], blank(1, 22)));

  g('corrective-action-tracker.csv', csv(['Ref.', 'Finding / deficiency', 'Source', 'Applicable requirement (clause)', 'Risk / impact', 'Corrective action', 'Responsible officer', 'Target date', 'Support or dependency', 'Evidence', 'Verification', 'Status'], blank(1, 12)));

  g('accessibility-remediation-tracker.csv', csv(['Ref.', 'Asset / content', 'Accessibility barrier', 'WCAG criterion', 'Impact / priority', 'Interim access', 'Corrective action', 'Responsible officer', 'Target date', 'Retest result', 'Verified by', 'Closure'],
    [...site.accessibility.issues.map((x, i) => [`A11Y-${i + 1}`, url, x, '', '', `Call ${site.phone}`, '', '', '', '', '', 'Open']), ...blank(site.accessibility.issues.length ? 0 : 1, 12)]));

  g('implementation-milestone-tracker.csv', csv(['Ref.', 'Requirement / activity', 'Responsible function', 'Start date', 'Target date', 'Dependency', 'Status', 'Evidence', 'Next action'],
    MILESTONES.map(([ref, what, who, target]) => [ref, what, who, '', target, '', 'Not started', '', ''])));

  g('institutional-readiness-tracker.csv', csv(['Readiness area', 'Ready / Partially ready / Not ready', 'Gap identified', 'Implementation consequence', 'Required action', 'Responsible function', 'Target date', 'Support / dependency', 'Follow-up status'],
    READINESS.map((r) => [r, '', '', '', '', '', '', '', ''])));

  g('deployment-approval-record.md', form(`Deployment approval record: ${site.name} website`, 'B2.8', `
${fields(['Website and version', 'Change (new website, redesign, migration, functional change)', 'Planned production date'])}

No new website, redesign, migration or significant change goes live until each review is done.

| Review | What it covers | Reviewer | Date | Result | Defects or exceptions |
|---|---|---|---|---|---|
| 1. Technical review | Architecture, hosting, functionality and integration | | | | |
| 2. Cyber security review | Access, security controls, vulnerabilities (B2.9) | | | | |
| 3. Data protection review | Personal data collected or changed | | | | |
| 4. Accessibility review | WCAG 2.2 AA (covers 2.1): \`npx @ggds/check\` and checks by people | | | | |
| 5. Content validation | Mandatory content, accuracy, owners (B3.3) | | | | |
| 6. Domain and hosting verification | Approved .gov.gh domain, HTTPS, backups (B1) | | | | |
| 7. Testing sign-off | B2.7: functions, search, forms, links, phones, pages load within 3 seconds | | | | |
| 8. Management authorisation | | | | | |

${fields(['Approving authority', 'Signature', 'Date approved', 'Production date'])}
`));

  g('website-review-form.md', form(`Website review: ${site.name}`, 'G4.1', `
## A. Institutional information

**Institution:** ${site.name}
**Website:** ${url}
${fields(['Review date', 'Review type (Routine / Weekly / Quarterly / Annual / Special)', 'Reviewing officer(s)'])}

Fill in what can be tested automatically with \`npx @ggds/check ${url} --evidence\`, then add what only people can check.

## B. Review areas

| Area | Compliant | Partial | Non-compliant | N/A | Evidence / comment |
|---|---|---|---|---|---|
| Domain | | | | | |
| Hosting | | | | | |
| Content currency | | | | | |
| RTI / disclosure | | | | | |
| Accessibility | | | | | |
| Security | | | | | |
| Mobile usability | | | | | |
| Broken links (1% or fewer) | | | | | |
| Services / forms | | | | | |
| Interoperability | | | | | |

## C. Corrective action

${fields(['Finding', 'Action required', 'Responsible officer', 'Target date', 'Verification', 'Status (Open / Closed / Escalated)'])}

${fields(['Reviewer', 'Approving / verifying officer', 'Date'])}
`));

  g('backup-restoration-test-record.md', form(`Backup restoration test: ${site.name} website`, 'B1.8', `
A backup only counts when it can be restored. Test a restore at least twice a year.

${fields(['Date', 'Scope (files, database, configuration)', 'Backup used (date and where it was kept)', 'Responsible officer / team', 'Where it was restored to (never over the live website)'])}

Check that the restored copy:

${checks(['opens, and every page in the A to Z on the Search page loads', 'has the latest content and files', 'keeps its configuration (server settings, HTTPS)', 'lets the administrators sign in', 'has working forms and downloads', 'could take over essential website operations'])}

${fields(['Result (passed / failed)', 'Time it took to restore', 'Restoration deficiencies', 'Corrective action', 'Responsible officer', 'Closure / retest result'])}
`));

  g('security-testing-record.md', form(`Vulnerability assessment and penetration test: ${site.name} website`, 'B2.9', `
At least once a year, after a material security event, and after a significant technical change. Keep this record
access-controlled: never publish vulnerability details.

${fields(['Scope (website, server, admin area, integrations)', 'Testing personnel or provider', 'Testing window and safeguards approved by', 'Date tested', 'Method / tools'])}

| Finding | Severity | Remediation owner | Target date | Fixed on | Retested on | Result |
|---|---|---|---|---|---|---|
| | | | | | | |

Material vulnerabilities that present an immediate risk: escalate under Part F and record them in the Digital
Incident Register.

${fields(['Approved by', 'Date'])}
`));

  g('migration-plan.md', form(`Hosting migration plan: ${site.name} website`, 'B1.6', `
## Step 1: the plan

${fields(['Existing environment', 'Destination environment', 'Scope', 'Responsible personnel / provider', 'Date and window', 'Dependencies', 'Operational, cyber security and continuity risks', 'Rollback arrangement'])}

## Step 2: technical coordination

${checks(['NITA or the platform owner told or asked, if it affects Government hosting, a .gov.gh domain or shared infrastructure'])}

## Step 3: just before

${checks(['A current backup exists and has been restored in a test', 'The rollback arrangement is ready', 'Pre-migration check recorded'])}

## Step 5: after

${checks(['The domain resolves', 'The homepage and important pages load', 'All content is there', 'Forms and downloads work', 'Search works', 'Administrators can sign in', 'Integrations work', 'HTTPS works and the security headers are there', 'Accessibility: npx @ggds/check passes', 'No broken links', 'It works on a phone'])}

## Step 6: close or roll back

${fields(['Result (closed / rolled back)', 'Non-critical exceptions', 'Responsible officer', 'Date'])}
`));

  g('incident-escalation-form.md', form(`Incident escalation: ${site.name}`, 'F4.3, G4.3', `
Contain first: do not wait for this form. A compromised official account or a data breach goes to the Cyber Security
Authority within 24 hours of detection (Volume II; D5.4); personal data also to the Data Protection Commission.

${fields(['Incident reference', 'Date/time detected', 'Affected system / platform', 'Incident type', 'Initial description', 'Operational / public impact', 'Personal data involved (Yes / No / Unknown)', 'Immediate containment taken', 'Evidence preserved', 'Incident lead', 'Management notified', 'Time notified', 'External notification required (Yes / No / To be determined)', 'Authority / institution', 'Applicable deadline', 'Date/time reported', 'Service restoration status', 'Further action', 'Post-incident review required (Yes / No)'])}
`));

  g('access-transfer-form.md', form(`Administrative access transfer: ${site.name}`, 'D2.5, G4.4', `
Remove access within 24 hours of someone leaving.

${fields(['Digital asset', 'Outgoing administrator', 'Incoming administrator', 'Reason for transfer', 'Effective date'])}

${checks(['Institutional ownership verified', 'Incoming access approved', 'Outgoing access removed or revised', 'MFA set up or updated', 'Recovery arrangements updated', 'Third-party access reviewed', 'Devices and tokens returned or reassigned', 'Administrative Access Register updated', 'Operational records handed over', 'Outstanding incidents and actions disclosed', 'Service continuity verified'])}

${fields(['Outgoing officer', 'Incoming officer', 'Technical verification', 'Approving officer', 'Completion date'])}
`));

  g('administrator-handover-checklist.md', form(`Administrator handover: ${site.name}`, 'A6.4, G8.2', `
## Ownership and access

${checks(['Institutional ownership confirmed', 'All administrative accounts identified', 'Incoming administrator approved', 'Incoming access tested', 'Outgoing access removed or revised', 'MFA and recovery arrangements updated', 'Third-party and vendor access reviewed'])}

## Assets and records

${checks([`Domain and DNS for ${site.host.replace(/^www\./, '')} transferred where applicable`, 'Hosting details handed over (see HANDOVER.md)', 'Platform and account details handed over', 'Operational documentation transferred, including ggds-site.json', 'Registers in this folder updated', 'Current backups and recovery arrangements identified', 'Outstanding incidents identified', 'Outstanding corrective actions identified', 'Scheduled content and maintenance identified'])}

${fields(['Outgoing administrator', 'Incoming administrator', 'Technical verification', 'Approving officer', 'Handover date', 'Outstanding action'])}
`));

  g('implementation-status-report.md', form(`Implementation status report: ${site.name}`, 'H2.2 E, G4.5', `
The first institutional implementation progress return is due by 31 March 2027, through the approved reporting arrangements (H2.2 E). From April 2027 the Office of the President, through RSIMD, reviews the returns (H2.3).

${fields(['Reporting period', 'Responsible coordinator'])}

| Implementation area | Status | Key action completed | Outstanding gap | Responsible function | Target date | Support required |
|---|---|---|---|---|---|---|
| Governance | | | | | | |
| Website | | | | | | |
| Social media / digital presence | | | | | | |
| Accessibility | | | | | | |
| Cyber security | | | | | | |
| Interoperability | | | | | | |
| Incident readiness | | | | | | |
| Reporting / records | | | | | | |

${fields(['Major risks', 'Corrective actions overdue', 'Management action required', 'External / national support required', 'Prepared by', 'Reviewed by', 'Approved by', 'Date'])}
`));

  g('reporting-calendar.md', form(`Reporting and review calendar: ${site.name}`, 'Matrix 6', `
Event-triggered duties are done when the event happens, not at the next scheduled review.

| When | What | Who | Record |
|---|---|---|---|
| Every week | Broken links and content integrity: \`npx @ggds/check ${url}\` (B3.11) | Website Administrator | Website review form |
| Every 4 weeks | Homepage notices and announcements (B3.5) | Content owner | Content Ownership Register |
| Every quarter | Leadership, contacts, RTI disclosure log, administrator access, social media register and archive, operational risk, security configuration, accessibility progress | See the registers | Registers |
| Twice a year | Backup restoration test (B1.8); service information and forms; digital-presence accessibility and risk review; crisis escalation matrix | ICT; service owners; communications | Restoration test record |
| Every year | Accessibility audit and statement (E3.2); penetration test and vulnerability scan (B2.9); internal compliance review (F5.2); downloadable documents review (E2.5) | ICT; implementation coordinator | Security testing record; compliance report |
| Before going live | Deployment approval (B2.8) | Management | Deployment approval record |
| On an incident | Contain, preserve evidence, escalate, notify CSA within 24 hours where required (F4) | Incident lead | Incident escalation form |
| On a staff change | Remove or transfer access within 24 hours (D2.5) | ICT / account custodian | Access transfer form |
| 31 March 2027 | First progress return to the Office of the President (H2.2 E) | Head of Institution | Implementation status report |
`));

  return files;
}
