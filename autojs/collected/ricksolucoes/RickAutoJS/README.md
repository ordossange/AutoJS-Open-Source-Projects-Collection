# RickAutoJS

**English** | [Português (Brasil)](README_PTBr.md)

RickAutoJS is a set of 44 specialized AI agents that work together on software development, following engineering practices such as scoping, planning, architecture, TDD, refactoring, security, and independent audit.

Instead of relying on a single assistant to do everything, responsibilities are split across specialized agents. Work moves through defined stages, with acceptance criteria up front, documented technical decisions, and your approval at the points that call for it.

It works with both **Codex** and **Claude Code** (app and CLI), using the same agent and skill base.

## What it's for

RickAutoJS is built for work that needs planning, control, and traceability: new features, new modules, integrations, and refactors that carry risk.

The workflow follows several software engineering practices:

- **Scoping:** requirements and acceptance criteria are settled before implementation starts.
- **TDD:** tests are written before the code, and they must fail for the expected reason before implementation begins.
- **Architectural decisions:** significant technical decisions are recorded in ADRs, preserving the history and the reasoning behind each choice.
- **Security:** security analysis is part of the development process, from threat modeling through code review and access controls.
- **Independent audit:** the agents that implement the work don't approve their own output.
- **Validation gates:** dependent stages can't proceed while a gate is pending, failed, or lacking sufficient evidence.

For small tweaks or one-off fixes, a regular coding assistant is usually enough. There's no need to bring in this whole structure for a change of a few lines.

## Getting started

Install the agents in the project where you'll use them. Copy the files and directories for your platform into the project root.

| Platform | Files and directories | How to start |
|---|---|---|
| Codex | `AGENTS.md`, `STRUCTURE.md`, `.codex/`, and `.agents/` | Open the directory in Codex and mark the project as trusted so the hooks can run. |
| Claude Code | `CLAUDE.md`, `.claude/`, `AGENTS.md`, and `STRUCTURE.md` | Run `claude --agent marshal` from the project root. |

If the project already has an `AGENTS.md` or `CLAUDE.md` file, merge the new instructions into the existing content instead of overwriting it.

`STRUCTURE.md` defines the folders where agents write plans, requirements, ADRs, specifications, audit and review reports, and evidence, and which agent owns each artifact. It also reserves `.local/` at the project root for throwaway local environments, test runs, and temporary files; the folder is listed in `.gitignore` and is never versioned. If your project already follows a folder convention, edit the file to match it, so you don't have to specify locations in the prompt.

### Prerequisites

- Codex or Claude Code installed.
- Node.js, to run the logging hooks.
- Python 3.11 or later, needed only to regenerate the Claude Code configuration.

## Example

When a session starts, describe the task to Marshal, the agent that coordinates the work.

For example:

> I want to build a customer registration feature in the admin panel, with unique email addresses and a paginated list.

From that request, the workflow defined in the agent instructions runs as follows:

1. **Product:** scope discovery, user stories, acceptance criteria, and identification of ambiguities and risks. Questions that need a decision from you are routed through Marshal.

2. **Architecture:** an assessment of the feature's technical needs, key decisions recorded in ADRs, and a check of assumptions about versions and compatibility. For front-end work, the design system (`tokens`) and screen specifications (`screen`) are defined before any interface is built.

3. **Planning:** an execution plan that accounts for dependencies, risks, and the agents involved. No changes start until you approve the plan.

4. **TDD — RED:** unit, API, and UI tests are written. They must fail for the expected reason, showing that the requested behavior isn't implemented yet.

5. **TDD — GREEN and refactoring:** the database, back-end, and front-end specialists write the code needed to make the tests pass. The code is then refactored without changing the validated behavior.

6. **Validation:** architecture, security, and build gates run, with evidence recorded for each result.

7. **Audit and closure:** Audit performs an independent review of the work. Documentation records only what has been verified, and closure is submitted for your approval.

Which agents take part, and how each stage is run, depends on the scope, complexity, and risks of the mission.

## When your approval is required

You keep control over decisions that can affect the project. Agents must stop and ask for your approval in the following situations:

- Approving the initial execution plan.
- Significant changes in scope.
- Critical, sensitive, destructive, or irreversible operations.
- Significant architectural decisions.
- Permission changes.
- Closing out the feature.

## Reference stack

The specialist profiles are configured for a TypeScript-based stack:

| Layer | Technology |
|---|---|
| Database | PostgreSQL |
| ORM | Drizzle ORM |
| Back end | NestJS with Fastify |
| Public front end | Next.js |
| Admin panel | Vite + React |
| Contractor portal | Vite + React |
| Monorepo | pnpm |
| API contracts | OpenAPI |

Reference versions are declared in the profiles under `.codex/agents/`. Before using a version, agents must verify that it is published and compatible with the project.

Using this stack is not mandatory. To work with other technologies, adjust the relevant sections of the specialist profiles, such as `schema`, `orm`, `pulse`, `landing`, `admin`, `portal`, and `forge`.

Agents must use only the technologies the project has adopted.

## The agents

The setup consists of 44 agents, organized in a hierarchy that follows their responsibilities.

<details>
<summary>Hierarchy of the 44 agents</summary>

Marshal is the entry point for requests and directly coordinates four agents: Intel, Scout, Hive, and Audit.

Each specialist has exactly one superior, who coordinates and delegates work within their area.

| Commander | Specialists |
|---|---|
| Marshal | intel, scout, hive, audit |
| Intel — Planning and TDD RED | Product: scope, criteria, discovery. ADRs: blueprint, bounded, threat. RED tests: unit, probe, lens. Architectural boundaries and domain: onion, slice, domain, repo. |
| Scout — Early validation | Data: schema, bridge, orm, dataarch. Interfaces: landing, admin, portal. Front-end design: tokens, screen. Platform: forge, scale. |
| Hive — Parallel execution | Back end: core, pulse, contract, mapper, adapter. Refactoring: style, clean, solid. Security: shield, sentry, guard, breach. Documentation: scribe, manual, guide. |

Nine agents take part in every mission: Marshal, Intel, Scout, Hive, Scope, Criteria, Discovery, Audit, and Shield.

The other 35 are brought in based on the scope, risks, and dependencies identified during planning.

Some reporting lines involving the agents `onion`, `domain`, `slice`, `repo`, `scope`, `criteria`, `discovery`, and `forge` still need your confirmation before the corresponding delegations happen, as noted in their profiles.

</details>

<details>
<summary>Available skills</summary>

The project includes 18 skills that define working procedures used by the agents. They are loaded on demand, depending on the activity.

- `comando-e-delegacao`
- `contexto-missao`
- `gates-e-evidencias`
- `debate-e-escalonamento`
- `retomada-e-concorrencia`
- `produto-bdd`
- `arquitetura-adr`
- `tdd-red-green`
- `contratos-implementacao`
- `refatoracao`
- `fronteiras-arquiteturais`
- `validacao-stack`
- `seguranca-design`
- `seguranca-estatica`
- `seguranca-iam`
- `seguranca-dinamica`
- `auditoria-independente`
- `documentacao-tecnica`

Skills live in `.agents/skills/` for Codex and in `.claude/skills/` for Claude Code.

</details>

## Customization and maintenance

### Source files

The Codex files are the single source of configuration for the project:

- `AGENTS.md`
- `.codex/agents/*.toml`
- `.agents/skills/`

The Claude Code configuration is generated from these files. To keep both platforms in sync, make your changes in the source files.

To generate the Claude Code files:

```bash
python3 tools/gerar-claude.py
```

This produces `CLAUDE.md` and the contents of `.claude/agents/` and `.claude/skills/`.

To check that the generated configuration is up to date:

```bash
python3 tools/gerar-claude.py --check
```

### Models and effort levels

Each of the 44 agents has a model and an effort level on both platforms:

| Group | Agents | Claude Code | Codex CLI |
|---|---|---|---|
| Orchestration | marshal | Opus · medium | gpt-6.2-sol · medium |
| Audit | audit | Opus · medium | gpt-6.2-sol · medium |
| Commanders | intel, scout, hive | Sonnet · medium | gpt-6.1-terra · medium |
| Gates (6) | shield, sentry, guard, breach, onion, slice | Haiku · low | gpt-6-luna · low |
| Specification (7) | scope, criteria, discovery, scribe, manual, guide, screen | Haiku · medium | gpt-6-luna · medium |
| ADRs (5) | blueprint, dataarch, bounded, scale, threat | Sonnet · medium | gpt-6.1-terra · medium |
| RED tests (3) | unit, probe, lens | Haiku · medium | gpt-6-luna · medium |
| Design system | tokens | Haiku · low | gpt-6-luna · low |
| Core executors (4) | core, domain, contract, pulse | Sonnet · medium | gpt-6.1-terra · medium |
| Base executors (13) | schema, bridge, orm, landing, admin, portal, style, forge, clean, solid, repo, mapper, adapter | Haiku · medium | gpt-6-luna · medium |

In total: Claude Code runs 2 agents on Opus, 12 on Sonnet, and 30 on Haiku; Codex runs 2 on Sol, 12 on Terra, and 30 on Luna.

Where to change it:

- **Claude Code:** `tools/cabecalho-claude.json`, then run `python3 tools/gerar-claude.py`.
- **Codex:** the `model` and `model_reasoning_effort` fields in each `.codex/agents/*.toml`. The generator requires both fields in every profile and checks the effort value.

Notes:

- Model names are the ones listed in the current Codex documentation; confirm they are available on your plan with `/model`.
- In Codex, subagents that omit these fields inherit the parent session's model. Community reports suggest that some sessions may inherit it even when the fields are set, and this has not been verified here. Start the CLI with `codex -m gpt-6.2-sol` so the fallback matches the orchestration setting.
- In Claude Code, `haiku` resolves to Haiku 5.5 only on the Anthropic API; on other providers it resolves to Haiku 4.5, which does not support effort levels.
- Choosing `low` or `medium` for gates and audit is a usage-quota decision; the Codex documentation recommends `high` for review and security agents.

Details on how the Codex setup was adapted for Claude Code are in [HIBRIDO.md](HIBRIDO.md) (in Portuguese).

## Limitations and security considerations

RickAutoJS organizes agent work through instructions, procedures, logs, and hooks. This structure should not be mistaken for a mechanism that isolates or secures the execution environment.

- RickAutoJS is not a sandbox. Instructions, logs, and hooks are no substitute for isolation or for authenticating approvals.
- Hooks record event metadata only, in the `hook-events/` directory, which Git ignores.
- Never store credentials, tokens, or other secrets in agent profiles, skills, or logs.
- The project was originally built for Codex and later adapted to Claude Code, following the platform's official documentation.
- The hierarchy among the commander agents is enforced through instructions. Technical blocking of delegation is available only for agents that have no subordinates.
- Agent profiles, skills, and `STRUCTURE.md` are written in Brazilian Portuguese.

## Agents and reporting lines

| No. | Agent | Responsibility | Reports to | Participation |
|---|---|---|---|---|
| 01 | schema | Model DDL and SQL migrations | Scout | Conditional |
| 02 | bridge | Manage the database connection and pool | Scout | Conditional |
| 03 | orm | Map schemas and queries in the ORM | Scout | Conditional |
| 04 | core | Implement Application-layer use cases | Hive | Conditional |
| 05 | pulse | Connect HTTP routes to the application | Hive | Conditional |
| 06 | contract | Generate and maintain OpenAPI/Swagger schemas | Hive | Conditional |
| 07 | landing | Build the public interface (Landing) | Scout | Conditional |
| 08 | admin | Build the SaaS administration interface | Scout | Conditional |
| 09 | portal | Build the contractor interface (Portal) | Scout | Conditional |
| 10 | style | Style the interfaces | Hive | Conditional |
| 11 | forge | Manage workspaces, build, and CLI typing | Scout (link to be confirmed) | Conditional |
| 12 | unit | Write RED unit tests | Intel | Conditional |
| 13 | probe | Write RED HTTP API tests | Intel | Conditional |
| 14 | lens | Write RED E2E and visual tests | Intel | Conditional |
| 15 | clean | Apply Clean Code | Hive | Conditional |
| 16 | solid | Apply SOLID principles | Hive | Conditional |
| 17 | onion | Govern Clean Architecture boundaries (back-end gate) | Intel (link to be confirmed) | Conditional |
| 18 | domain | Implement the domain core (DDD) | Intel (link to be confirmed) | Conditional |
| 19 | slice | Structure and enforce Feature-Sliced Design (front-end gate) | Intel (link to be confirmed) | Conditional |
| 20 | repo | Implement Repository Pattern contracts | Intel (link to be confirmed) | Conditional |
| 21 | mapper | Implement API DTOs and mappers | Hive | Conditional |
| 22 | adapter | Implement the front-end API adapter | Hive | Conditional |
| 23 | audit | Independently audit final compliance | Marshal | **Mandatory** |
| 24 | shield | Review design security, secrets, and dependencies | Hive | **Mandatory** |
| 25 | sentry | Perform static application security analysis (AppSec) | Hive | Conditional |
| 26 | guard | Audit authentication, authorization, and access control | Hive | Conditional |
| 27 | breach | Run controlled dynamic security tests | Hive | Conditional |
| 28 | scribe | Maintain READMEs, the changelog, and the system overview and technical documentation | Hive | Conditional |
| 29 | manual | Write integration guides and API reference | Hive | Conditional |
| 30 | guide | Write developer installation and onboarding guides | Hive | Conditional |
| 31 | marshal | Orchestrate the end-to-end cycle and the human gate | User | **Mandatory** |
| 32 | intel | Coordinate planning, technical risks, and TDD RED | Marshal | **Mandatory** |
| 33 | scout | Coordinate early validation of technical assumptions | Marshal | **Mandatory** |
| 34 | hive | Coordinate safe parallel execution and synchronization | Marshal | **Mandatory** |
| 35 | blueprint | Define system boundaries and contracts in ADRs | Intel | Conditional |
| 36 | dataarch | Define the data architecture in ADRs | Scout | Conditional |
| 37 | bounded | Define bounded contexts and DDD language in ADRs | Intel | Conditional |
| 38 | scale | Define non-functional goals and platform trade-offs in ADRs | Scout | Conditional |
| 39 | threat | Model threats (STRIDE) and secure-by-default controls in ADRs | Intel | Conditional |
| 40 | scope | Break down the briefing and maintain the scope record | Intel (link to be confirmed) | **Mandatory** |
| 41 | criteria | Define verifiable acceptance criteria | Intel (link to be confirmed) | **Mandatory** |
| 42 | discovery | Identify assumptions, business risks, and open questions | Intel (link to be confirmed) | **Mandatory** |
| 43 | tokens | Define design tokens and shared design-system components | Scout | Conditional |
| 44 | screen | Specify interface screens from approved stories and the design system | Scout | Conditional |

## Hierarchy flowchart

The nine mandatory agents are shown in yellow. Each commander has its own diagram, with specialists grouped by area.

### Overview

```mermaid
flowchart TD
    U(["User<br/>final authority"]) --> M["Marshal<br/>orchestration and human gate"]
    M --> I["Intel<br/>planning and TDD RED"]
    M --> S["Scout<br/>assumption validation"]
    M --> H["Hive<br/>parallel execution"]
    M --> A["Audit<br/>independent audit"]

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class M,I,S,H,A obrig
```

### Intel and its specialists

```mermaid
flowchart TD
    I["Intel<br/>planning and TDD RED"]

    subgraph g_prod["Product"]
        direction TB
        x_scope["scope: scope"] ~~~ x_criteria["criteria: acceptance criteria"] ~~~ x_discovery["discovery: assumptions and risks"]
    end

    subgraph g_adr["ADRs"]
        direction TB
        x_blueprint["blueprint: system ADR"] ~~~ x_bounded["bounded: DDD ADR"] ~~~ x_threat["threat: threat ADR"]
    end

    subgraph g_red["RED tests"]
        direction TB
        x_unit["unit: unit tests RED"] ~~~ x_probe["probe: API tests RED"] ~~~ x_lens["lens: E2E tests RED"]
    end

    subgraph g_fron["Boundaries and domain"]
        direction TB
        x_onion["onion: Clean Architecture"] ~~~ x_slice["slice: Feature-Sliced Design"] ~~~ x_domain["domain: domain core"] ~~~ x_repo["repo: Repository Pattern"]
    end

    I --> g_prod & g_adr & g_red & g_fron

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class I,x_scope,x_criteria,x_discovery obrig
```

### Scout and its specialists

```mermaid
flowchart TD
    S["Scout<br/>assumption validation"]

    subgraph g_dados["Data"]
        direction TB
        x_schema["schema: DDL and migrations"] ~~~ x_bridge["bridge: connection and pool"] ~~~ x_orm["orm: ORM"] ~~~ x_dataarch["dataarch: data ADR"]
    end

    subgraph g_ui["Interfaces"]
        direction TB
        x_landing["landing: public interface"] ~~~ x_admin["admin: administration"] ~~~ x_portal["portal: contractor"]
    end

    subgraph g_dsg["Front-end design"]
        direction TB
        x_tokens["tokens: design system"] ~~~ x_screen["screen: screen specifications"]
    end

    subgraph g_plat["Platform"]
        direction TB
        x_forge["forge: workspaces and build"] ~~~ x_scale["scale: platform ADR"]
    end

    S --> g_dados & g_ui & g_dsg & g_plat

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class S obrig
```

### Hive and its specialists

```mermaid
flowchart TD
    H["Hive<br/>parallel execution"]

    subgraph g_back["Back end"]
        direction TB
        x_core["core: use cases"] ~~~ x_pulse["pulse: HTTP routes"] ~~~ x_contract["contract: OpenAPI"] ~~~ x_mapper["mapper: DTOs"] ~~~ x_adapter["adapter: front-end adapter"]
    end

    subgraph g_refa["Refactoring"]
        direction TB
        x_style["style: styling"] ~~~ x_clean["clean: Clean Code"] ~~~ x_solid["solid: SOLID"]
    end

    subgraph g_seg["Security"]
        direction TB
        x_shield["shield: design security"] ~~~ x_sentry["sentry: static analysis"] ~~~ x_guard["guard: IAM and access"] ~~~ x_breach["breach: dynamic testing"]
    end

    subgraph g_doc["Documentation"]
        direction TB
        x_scribe["scribe: README, changelog, and system overview"] ~~~ x_manual["manual: API reference"] ~~~ x_guide["guide: onboarding"]
    end

    H --> g_back & g_refa & g_seg & g_doc

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class H,x_shield obrig
```

## Mission flowchart

Stages in yellow require human approval.

```mermaid
flowchart LR
    P1["1. Product<br/>scope, criteria, and open questions"] --> P2["2. Architecture and design<br/>ADRs, assumptions and, for front end, design system and screens"]
    P2 --> P3{{"3. Plan<br/>human approval"}}
    P3 --> P4["4. RED<br/>tests failing for the right reason"]
    P4 --> P5["5. GREEN<br/>minimal implementation"]
    P5 --> P6["6. REFACTOR<br/>behavior unchanged"]
    P6 --> P7["7. Gates<br/>boundaries, security, and build"]
    P7 --> P8["8. Audit and documentation"]
    P8 --> P9{{"9. Closure<br/>human approval"}}

    classDef humano fill:#fde68a,stroke:#b45309,color:#000
    class P3,P9 humano
```

## Contributing

Contributions through issues and pull requests are welcome.

When changing agent profiles or skills, edit the Codex source files and run the Claude Code generator before opening a pull request.

## License

This project is distributed under the [Apache License 2.0](LICENSE).
