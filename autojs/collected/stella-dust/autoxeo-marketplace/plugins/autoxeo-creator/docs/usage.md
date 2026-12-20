# autoxeo-creator Local Usage

Updated: 2026-05-08

`autoxeo-creator` helps developers design and scaffold custom GEO/AEO skills, plugins, packs, and marketplace packages.

Use it when a user needs a custom GEO/AEO skill or workflow that is not already covered by the marketplace: different assets, publishing channels, platforms, compliance rules, workflow boundaries, or success metrics.

## Run in Codex

From the marketplace root:

```sh
cd plugins/autoxeo-creator
npm run check
npm run creator -- --help
```

Print a blueprint:

```sh
npm run creator -- blueprint autoxeo-agency
```

Scaffold a standalone skill into a target directory:

```sh
mkdir -p ../../tmp
npm run creator -- create-skill autoxeo-custom-citability ../../tmp --market china
```

Scaffold a plugin into a target directory:

```sh
mkdir -p ../../tmp
npm run creator -- create autoxeo-agency ../../tmp
cd ../../tmp/autoxeo-agency
npm run check
```

## Required Generated Asset Shape

Every generated standalone skill should define:

- Trigger scenario.
- Inputs.
- Output contract.
- Evidence and safety boundary.
- Install/readme metadata.

Every generated plugin should define:

- Customer segment.
- Asset model.
- Market and vertical scope.
- GEO/AEO execution cycle.
- Skills.
- Packs.
- Commands.
- Artifact contract.
- Safety policy.

## Required GEO/AEO Loop

Every generated workflow plugin must account for:

```text
hot demand research
-> question and prompt production
-> answer and citation collection
-> answer analysis
-> content construction
-> distribution
-> retest and iteration
```

## Plugin Boundary Rule

Create a standalone skill when one focused behavior solves the request. Create a plugin when the workflow needs multiple skills, packs, schemas, templates, commands, or persistent state. Create a pack when the same plugin needs a sub-scenario variation.
