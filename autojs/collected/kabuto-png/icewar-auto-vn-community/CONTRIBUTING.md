# Contributing

Thanks for improving IceWar Auto VN Community. Read [GOVERNANCE.md](GOVERNANCE.md) and [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) before participating.

## Before opening a pull request

1. Search existing issues and pull requests.
2. Open an issue first for new behavior, architecture changes, new tasks, or changes to safety boundaries.
3. Keep changes scoped. Do not bundle unrelated formatting or refactors.
4. Reuse existing manifests, core modules, and test helpers.
5. Run:

```bash
npm ci
npm run validate
```

## Automation requirements

Every UI action must have:

- a recognized precondition;
- one bounded action;
- observable transition or success evidence;
- a retry or timeout limit;
- a safe recovery destination.

Pull requests must not add purchases, premium-currency spending, credential automation, captcha handling, anti-cheat bypasses, game binaries, decompiled game source, memory injection, or personal account data.

Template images must be cropped to the smallest stable UI anchor and follow [THIRD_PARTY_ASSETS.md](THIRD_PARTY_ASSETS.md).

## Pull requests

Describe the problem, decision, safety impact, and exercised verification. Tests must cover consumer-visible behavior rather than source text or implementation wiring. The Project Lead or delegated maintainer may request changes, narrow scope, or decline work outside the project boundaries.

By contributing, you agree that your original code and documentation contributions are licensed under the MIT License. Do not submit material you do not have the right to contribute.
