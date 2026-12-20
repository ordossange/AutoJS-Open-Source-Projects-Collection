# Safety policy

The automation may act only through visible UI on an account and device the operator is authorized to control.

## Hard boundaries

The project does not automate or include:

- purchases or premium-currency spending;
- passwords, account recovery, captchas, or multi-factor authentication;
- anti-cheat bypasses, memory injection, or game-process modification;
- game executables or decompiled game source;
- destructive account actions;
- actions outside the verified game package.

## Runtime invariants

- Unknown screen means stop or recover, never guess.
- Every loop has a tap, time, or retry limit.
- Screen geometry and screenshot size are checked before actions.
- Templates and color checks are bounded to expected regions.
- Missing optional OCR is a non-match, never fabricated text.
- Logs must not retain credentials, account identifiers, chat content, or unrelated screenshots.

Contributions that weaken these boundaries require explicit Project Lead approval and may be rejected regardless of test coverage.
