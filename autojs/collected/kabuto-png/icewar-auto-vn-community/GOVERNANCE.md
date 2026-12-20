# Governance

## Project leadership

**[@kabuto-png](https://github.com/kabuto-png) is the Project Lead and Maintainer.** The Project Lead owns the roadmap, release decisions, repository administration, maintainer appointments, and final resolution of technical or community disputes.

Open-source participation does not transfer project leadership. Contributors influence the project through issues, design discussion, review, and pull requests; merge authority remains with the Project Lead and explicitly appointed maintainers.

## Decision process

1. Small fixes use pull-request review and the existing safety contract.
2. Behavioral or architectural changes require an issue describing the user-visible outcome, safety boundary, and verification plan before implementation.
3. The Project Lead evaluates compatibility, maintainability, game-account risk, and project scope.
4. When consensus is absent, the Project Lead records and makes the final decision.

## Maintainers

The Project Lead may appoint or remove maintainers. Maintainers may triage, review, and merge within delegated scope, but may not change project ownership, licensing, safety boundaries, or governance without the Project Lead's approval.

## Releases

Only the Project Lead or an explicitly delegated release maintainer may publish releases. A release must pass required checks and must not contain credentials, personal account data, game binaries, decompiled game source, or memory-injection tooling.

## Changes to governance

Governance changes require a pull request approved by the Project Lead. Repository ownership and GitHub administrative control remain with `kabuto-png`.
