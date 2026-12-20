# Security Policy

purechart is built for security-sensitive use, so vulnerability reports are taken seriously.

## Reporting a vulnerability

**Please do not open a public issue for security vulnerabilities.**

Report privately through GitHub's **Private vulnerability reporting**:
the repository's **Security** tab → **"Report a vulnerability"**
([report form](https://github.com/madnh/purechart/security/advisories/new)).
Only the maintainer can see the report.

Please include: the affected version or commit, a description of the issue, and a
minimal reproduction if possible. You'll get a response as soon as the maintainer can
review it; fixes are published to the newest release.

## Supported versions

This is a single-maintainer project — only the **latest release on `main`** is supported.
There are no backports.

## Scope

- purechart has **zero runtime dependencies** and **no build step**, so there is no
  dependency / supply-chain surface — only the library's own source code.
- Every renderer escapes the values it emits. The most relevant report would be any case
  where untrusted input can break out of the SVG/HTML string a renderer returns.
