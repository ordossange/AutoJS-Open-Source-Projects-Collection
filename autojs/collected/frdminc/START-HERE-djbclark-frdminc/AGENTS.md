# Notes for AI sessions in `START-HERE-djbclark-frdminc`

The public index of all of djbclark's public repositories: `README.md`, plus the mirror workflow.
`CLAUDE.md` is a symlink to this file.

## Where to edit

1. Canonical: `github.com/frdminc/START-HERE-djbclark-frdminc`, branch `main`. Edit only there.
2. Mirrors are read-only copies; never push to one by hand:
   - `github.com/{djbclark,djbcsipb,Maynard-Daycare}/START-HERE-djbclark-frdminc`, pushed by
     `.github/workflows/mirror.yml` with one classic token (scopes `public_repo`, `workflow`), held in the
     canonical repo's secret `MIRROR_TOKEN`.
   - `forgejo.mit.edu/djbclark/START-HERE-djbclark-frdminc`, a Forgejo pull mirror of the canonical repo.

## Rules for README.md

1. **Public repositories only.** Never name a private repository, host or service.
2. **Grouped by topic, then ordered by general interest** within each topic: AI development tools, AI not
   development, sysadmin and configuration management, Android/keyboards/hardware, MIT/SIPB, other support repos,
   deprecated, historical. Originals come first; then "Forks we changed", split into the same topics. No grouping
   by owner, and no design/prototype section (a design-only repo says so in its own entry).
3. **Owners covered:** GitHub `djbclark`, `frdminc`, `djbcsipb`, `Bcfg2`, `pkb-rocks`, `pikans` and
   `Maynard-Daycare`; Forgejo `djbclark/`, mostly through its own index
   (`forgejo.mit.edu/djbclark/mit`, `README.md`). Forks with no commits or branches of ours are left out.
4. **Present tense, no history.** Say what each repo is now. A moved or archived repo says where it went.
5. **Update it whenever a public repo is created, made public, archived, renamed or moved**, in the same session.
6. Re-check facts (status, what a fork changes) against the repos when you edit; never copy them forward.
