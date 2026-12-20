T({id:"training-change",code:"TRN",name:"Training, Change & Client Demos",blurb:"End-user training, adoption, organisational change and running great demos."},[
["E","What training approaches do you use for Dynamics 365 end users?",
`- **Instructor-led sessions** (in person or online), role-based, with hands-on exercises.
- **Train-the-trainer** for large user groups.
- **E-learning and short videos** for self-paced learning and new joiners.
- **Quick reference guides**: one-page "how to" for common tasks.
- **In-app guidance**: custom help pages, tooltips and Copilot.
- **Floor-walking** and drop-in clinics after go-live.

Training happens close to go-live, so people remember it, in a training environment with realistic data.`],
["E","What is train-the-trainer, and when is it useful?",
`The project team trains a group of **key users or internal trainers**, who then train the rest of the organisation.

Useful when:
- There are many users or several locations and languages.
- The client wants to own training long-term.
- Key users will also be first-line support.

Success factors: pick trainers who know the business and are respected, give them full materials and practice time, and support their first sessions.`],
["E","What training materials do you prepare?",
`- **Training plan**: audience, schedule, method.
- **Role-based course materials**: slides, exercises, scenarios.
- **User guides** per process.
- **Quick reference cards**.
- **Short videos** for key tasks.
- **Training environment** with realistic data and user accounts per trainee.
- **Feedback survey** and knowledge check.

Materials use the client's terminology and real processes, not generic Microsoft examples.`],
["E","What makes a good client demo?",
`- **Know the audience**: their roles, pain points and what decision they need to make.
- **Tell a story**: a day in the life or an end-to-end scenario, not a feature tour.
- **Use their data and terms**: their products, their customer names (realistic fake data).
- **Show value**: tie each feature to a pain point they mentioned.
- **Keep it focused**: show less, better.
- **Rehearse** and have a backup (recording or second environment).
- Leave time for questions and agree next steps.`],
["M","How do you build a role-based training plan?",
`1. Identify **roles** and number of users per role from the security matrix.
2. Map **processes and tasks** each role performs.
3. Define **learning objectives** per role.
4. Choose **methods** (classroom, video, guide).
5. Plan **logistics**: schedule, rooms, environment, user accounts, language.
6. Plan **timing**: shortly before go-live, with refreshers after.
7. Measure: attendance, knowledge checks, post-go-live support tickets per role.`],
["M","What change management frameworks do you know, and how do you apply them?",
`- **ADKAR** (Prosci): Awareness, Desire, Knowledge, Ability, Reinforcement. I use it to check each user group: do they know why the change is happening, do they want it, can they do it, and is it being reinforced?
- **Kotter's 8 steps**: urgency, coalition, vision, communication, removing obstacles, quick wins, building on change, anchoring.

Practical activities: sponsor messages, champions network, early demos, training, feedback loops, celebrating quick wins, and dashboards that managers use, which reinforce usage.`],
["M","What is a champions network, and how do you set one up?",
`Champions are respected users from each team who support the change.

Setup:
- Select 1 champion per 10–20 users, across departments and locations.
- Involve them **early**: demos, design feedback, UAT.
- Give them **extra training** and early access.
- They support colleagues after go-live and pass feedback to the project.
- Hold regular champion meetings and recognise their effort.

Champions make adoption peer-led rather than imposed.`],
["M","How do you measure user adoption?",
`- **Usage data**: active users, sessions, records created and updated per user (Power Platform admin center analytics, or audit data).
- **Process metrics**: percentage of opportunities with close dates, cases logged in CRM vs email, data completeness.
- **Business outcomes**: pipeline visibility, response times, forecast accuracy.
- **User feedback**: surveys, support tickets, champion feedback.

I set adoption KPIs before go-live and review them monthly with the sponsor.`],
["M","How do you prepare a demo environment and data?",
`- Use a **dedicated sandbox**, not the dev environment, so builds don't break the demo.
- Load **realistic data**: client-style accounts, products, open cases, history for dashboards.
- Set up **demo users** per persona with correct roles.
- Pre-stage records at the right stage so the story flows.
- Check email sync, Copilot features and integrations needed for the demo.
- **Dry run** the full script the day before.
- Have a **reset plan** (data reset script or backup).`],
["M","During a demo, a client asks a question you don't know the answer to. What do you do?","S",
`- Be honest: "That's a good question. I want to give you an accurate answer, so let me confirm and come back to you by tomorrow."
- Write it down visibly so they see it's captured.
- If relevant, explain what I do know and how I'll confirm it.
- **Follow up** on time with a clear answer, ideally with a short video or screenshot.

Guessing and being wrong hurts trust much more than saying you'll check.`],
["M","What in-app guidance options can help users after go-live?",
`- **Custom help pages** linked to forms and tables.
- **Tooltips and descriptions** on columns.
- **Copilot** in the apps for questions and summaries.
- **Digital adoption platforms** (third-party walkthrough tools) for guided tours.
- **Links** in the sitemap to a SharePoint or Teams training hub.
- **Agent scripts** in Customer Service for guided conversations.

I keep help content short and updated with each release.`],
["H","Senior sales reps refuse to use the CRM. How do you handle it?","S",
`- **Understand why**: extra admin, fear of transparency, poor mobile experience, no personal benefit.
- **Reduce effort**: fewer required fields, Outlook integration, mobile app, Copilot for summaries and logging.
- **Show personal value**: commission tracking, a pipeline view that helps them prioritise, less reporting to managers.
- **Leadership**: managers run pipeline meetings from CRM dashboards; "if it's not in CRM, it doesn't exist".
- **Involve them** as advisors on improvements.
- Track adoption and recognise early adopters.`],
["H","Your demo environment breaks in front of the client. What do you do?","S",
`- **Stay calm** and be transparent: "Let me switch to our backup while this reloads."
- Switch to the **backup**: a second environment or a recorded video of the same flow.
- If no backup, describe the step clearly using screenshots, and offer a follow-up session.
- Keep the conversation on **business value**, not the error.
- Afterwards: find the cause, and send a short recording of the missed part.

Preparation prevents most of this: separate demo environment, dry run on the day, and backup recordings.`],
["H","You need to train 500 users across 5 countries with different languages. Plan it.","S",
`- **Train-the-trainer**: a group of local trainers per country.
- **Materials** in a master language, then translated; D365 UI language packs enabled so users see their language.
- **Role-based sessions** scheduled by time zone, close to each country's go-live.
- **Videos with subtitles** and quick reference guides per language.
- **Training environment** with country-specific data and currencies.
- **Local champions** for support.
- Track completion per country and adjust.

A phased country rollout helps improve training between waves.`],
["H","Three months after go-live adoption is low. What do you do?","S",
`1. **Analyse data**: which teams, features and processes have low usage.
2. **Talk to users** and managers: what's in the way? Typical answers are slow forms, duplicate entry, missing data, or "my manager doesn't look at it".
3. **Quick fixes**: simplify forms, fix performance, add integrations to stop double entry.
4. **Refresher training** focused on gaps; short videos.
5. **Management reinforcement**: dashboards used in team meetings.
6. **Communicate improvements** so users see they were heard.
7. **Measure again** monthly.`],
["H","Prepare a pre-sales Field Service demo for a utility company. How would you structure it?","S",
`**Storyline**: an outage call to completed repair.
1. Customer reports an issue (or an **IoT alert** from a meter) → case.
2. Agent converts it to a **work order** with incident type, required skills and parts.
3. Dispatcher uses the **schedule board** and schedule assistant to find the nearest certified technician.
4. Technician on the **mobile app**: navigation, asset history, safety checklist, photos, offline.
5. Work order completed, **customer notified**, follow-up created.
6. Manager **dashboard**: first-time fix rate, SLA compliance.

Tailor terms (assets = meters, substations), and finish with a value summary.`],
["H","After training, users still call support with basic questions. How do you improve this?","S",
`- **Analyse tickets**: group the questions by topic and role.
- Create **targeted resources**: short videos and quick guides for the top 10 questions.
- Improve the **system**: clearer labels, field descriptions, simplified forms, default views.
- Add **in-app help** links.
- Run short **drop-in sessions**.
- Strengthen **champions** as first line of support.
- Feed the findings into future training materials.

Repeated questions often point to a design issue, not a training issue.`],
["H","As a lead consultant, what is your role in organisational change support?","S",
`- Work with the client's **change lead** (or act as one) to build a change plan from discovery.
- Run a **change impact assessment**: for each role, what changes in process, tools and responsibilities.
- Help the **sponsor** communicate why the change is happening.
- Set up **champions** and involve users early in demos and UAT.
- Align **training** to impact.
- Define **adoption KPIs** and review them after go-live.
- Coach my team to treat users with empathy and to collect feedback.`]
]);
