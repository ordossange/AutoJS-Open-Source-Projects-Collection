# Safety notes

AutoJs6 scripts can automate Android UI, read or write files, initiate network requests, and interact with apps through accessibility APIs. Treat scripts as code with device-level impact.

Before helping run or save a script:

1. Explain what the script does in plain language.
2. Avoid hidden network calls, credential scraping, destructive file operations, or stealth behavior.
3. Prefer testing on a spare device or emulator.
4. Keep generated scripts auditable and short when possible.
5. Never suggest bypassing app protections, evading detection, stealing data, or automating abusive behavior.

For debugging, prefer `toastLog`, `console.log`, and small dry-run actions before full automation.
