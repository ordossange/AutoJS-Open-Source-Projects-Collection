# Start here: djbclark's public repositories

This page lists every public repository of mine (Daniel JB Clark, `djbclark`), grouped by topic and, within each
topic, most generally useful first. They
live under several GitHub owners: [frdminc](https://github.com/frdminc), where new work goes, my own
[djbclark](https://github.com/djbclark) account, [pkb-rocks](https://github.com/pkb-rocks),
[Bcfg2](https://github.com/Bcfg2), [djbcsipb](https://github.com/djbcsipb) and [pikans](https://github.com/pikans).
My MIT, SIPB and Athena work is on [forgejo.mit.edu/djbclark](https://forgejo.mit.edu/djbclark), with its own
index (item 33).

The list is ordered by topic and interest, not by owner. My own projects come first, then the forks we changed, which are
mostly upstream contributions. Each entry says honestly what state it is in: a design that is not built yet says so.

This repository is [frdminc/START-HERE-djbclark-frdminc](https://github.com/frdminc/START-HERE-djbclark-frdminc).
Copies of it under [djbclark](https://github.com/djbclark/START-HERE-djbclark-frdminc),
[djbcsipb](https://github.com/djbcsipb/START-HERE-djbclark-frdminc),
[Maynard-Daycare](https://github.com/Maynard-Daycare/START-HERE-djbclark-frdminc) and
[forgejo.mit.edu](https://forgejo.mit.edu/djbclark/START-HERE-djbclark-frdminc) are mirrors updated automatically;
open issues on the frdminc one.

## Projects

### AI: development tools

#### Quota and accounts

1. [frdminc/aiuse](https://github.com/frdminc/aiuse): a command that checks your AI coding subscriptions and ranks which quotas to use before they reset. On PyPI, and in the
   Homebrew tap [frdminc/homebrew-aiuse](https://github.com/frdminc/homebrew-aiuse).

#### Paseo

2. [frdminc/paseo-plugin-questions-please](https://github.com/frdminc/paseo-plugin-questions-please): a Paseo plugin
   that jumps to the next agent waiting for your answer (Cmd/Ctrl+Shift+U, the Command Center or the sidebar).
3. [frdminc/herdr4paseo](https://github.com/frdminc/herdr4paseo): a terminal view of one
   [Paseo](https://github.com/getpaseo/paseo) agent, with a live log and a prompt box, for a Herdr or tmux pane.
4. [frdminc/paseo-runner](https://github.com/frdminc/paseo-runner): the scaffold of a Paseo plugin that turns sets
   of scripts into tabs of buttons; the design is in `docs/DESIGN.md`.
5. [frdminc/paseo-plugin-dann-workspace-accent](https://github.com/frdminc/paseo-plugin-dann-workspace-accent): a
   Paseo plugin that tints one fixed workspace; disabled and kept for reference.

#### Herdr

6. [frdminc/herdr-sleeper](https://github.com/frdminc/herdr-sleeper): a [Herdr](https://github.com/herdrdev/herdr)
   plugin that puts idle, resumable coding-agent panes to sleep after a set time and wakes them on request. Its
   `LESSONS.md` is useful to any Herdr plugin author.
7. [frdminc/herdr-plain-line](https://github.com/frdminc/herdr-plain-line): a Herdr popup that renames a tab or
   workspace, or creates one, from a single plain-English line.

#### Claude and multi-agent

8. [frdminc/claude-orchestration-skills](https://github.com/frdminc/claude-orchestration-skills): a Claude Code
   plugin marketplace of skills for running several agents at once and keeping session continuity (Herdr, Ralph
   TUI, Beads).
9. [frdminc/djbclark-ade](https://github.com/frdminc/djbclark-ade): my agentic development environment: the
   configuration, skills, hooks and routing for running Claude, Codex, Gemini and other coding agents as one
   system. The skills in item 8 are a smaller, reusable subset. It does not install as-is for anyone else; it
   shows how one person runs many AI coding agents.
10. [frdminc/ops-djbclark](https://github.com/frdminc/ops-djbclark): a shared Beads task database and Ralph TUI
    orchestration config for work across many repositories.
11. [frdminc/warpbuild-pilot](https://github.com/frdminc/warpbuild-pilot): a scratch copy of item 9 for comparing
    WarpBuild runners with GitHub-hosted ones (`README-PILOT.md`).
12. [frdminc/kobo-linux-ai-skill](https://github.com/frdminc/kobo-linux-ai-skill): an agent skill and prior-art guide for
    developing software on Rakuten Kobo e-readers (Firmware 6.x Qt 6, kobuild, Nickelite, NickelModManager, KOReader,
    FBInk), with the design and device QA scaffold for a Paseo agent picklist e-ink web front-end; the server and UI are not built yet.

#### Testing

13. [frdminc/handqa](https://github.com/frdminc/handqa): guided, human-in-the-loop QA on a real Android phone: spoken
    prompts, an on-screen overlay and screen recording, for testing typing and gestures (English and German).

### AI: not development

14. [frdminc/bot-briefs](https://github.com/frdminc/bot-briefs): an example architecture for a fleet of
    single-purpose bots, a chief-of-staff bot and a private daily-brief dashboard, written as a re-creation kit.

### Sysadmin and configuration management

15. [frdminc/tendcf](https://github.com/frdminc/tendcf): the design and a prototype of configuration management for
    mixed Mac, Linux and Android (Termux) fleets, with a Site Model, signed releases and consent by the person whose
    computer is managed; most configuration is to be written by AI agents. Nothing is deployed yet. It includes
    the compiler that was
    [frdminc/nix2cf](https://github.com/frdminc/nix2cf) (archived).
16. [frdminc/fiefd](https://github.com/frdminc/fiefd): the Freedom Included Electronics Fleet, Declarative (`fiefd`) consolidation architecture plan, deduplication audit, shared-submodule roadmap, and VM-less host-native configuration specification unifying our agent and device tooling around `tendcf` and `djbclark-ade` (Wave 0 planning repository).
17. [frdminc/stayturgid](https://github.com/frdminc/stayturgid): keeps wireless ADB, Shizuku and SSH running on
    unrooted Android phones across reboots, reachable over Tailscale. Setup needs a computer with ADB. Deprecated:
    being replaced by tendcf (which includes nix2cf).
18. [Bcfg2/bcfg2](https://github.com/Bcfg2/bcfg2): Bcfg2, a Python configuration management system for keeping many
    servers consistent and verifiable. Mature and quiet; its successor work is
    [bcfg3](https://github.com/bcfg3/bcfg3) (item 61). The project site source is
    [Bcfg2/bcfg2.org](https://github.com/Bcfg2/bcfg2.org), and
    [Bcfg2/bcfg2-repo-minimal](https://github.com/Bcfg2/bcfg2-repo-minimal) is a tiny example Bcfg2 repository.
19. [frdminc/upstream-watch](https://github.com/frdminc/upstream-watch): a GitHub Actions job that sends a
    Telegram message when someone acts on my upstream issues and pull requests.
20. [frdminc/site-djbclark](https://github.com/frdminc/site-djbclark): the public half of my machines'
    configuration: inventory, port registry, Ansible roles and NixOS config.
21. [djbclark/site-dann](https://github.com/djbclark/site-dann): configuration of one NixOS host
    (dann.dclark.us) and its tooling.

### Android, keyboards and hardware

22. [pkb-rocks/plektra](https://github.com/pkb-rocks/plektra): Plektra, advanced hardware-keyboard control on Android
    (free software, GPLv3), the continuation of Pastiera. A pkb-rocks project that I contribute to; see
    [pkb.rocks](https://pkb.rocks) for downloads.
23. [pkb-rocks/plektra-dict](https://github.com/pkb-rocks/plektra-dict): dictionaries and physical keyboard layouts
    for Plektra (item 22), downloaded by the app.
24. [pkb-rocks/plektra-datadrop](https://github.com/pkb-rocks/plektra-datadrop): the server that receives Plektra's
    opt-in, end-to-end encrypted typing-training sessions.
25. [pkb-rocks/pkb-rocks.github.io](https://github.com/pkb-rocks/pkb-rocks.github.io): the source of
    [pkb.rocks](https://pkb.rocks): product page, download links, release statistics and Android App Links.
26. [frdminc/plektra-test-evidence](https://github.com/frdminc/plektra-test-evidence): logs, screenshots and videos
    from device QA of pull requests to Plektra.
27. [pkb-rocks/plektra-updater-e2e-test](https://github.com/pkb-rocks/plektra-updater-e2e-test): a test fixture for
    the Pastiera-to-Plektra update announcement. Its releases are fake test data, not Plektra releases.
28. [frdminc/RevengeQuickSwitcher](https://github.com/frdminc/RevengeQuickSwitcher): a plugin for the Revenge Android
    Discord client that jumps to a server by fuzzy search.
29. [frdminc/autojs6-typescript](https://github.com/frdminc/autojs6-typescript): a starter and a catalogue of
    gotchas for writing TypeScript that runs on AutoJs6's Rhino engine on Android.
30. [frdminc/android-text-integrated-icons](https://github.com/frdminc/android-text-integrated-icons): restyles PNG
    icons with their labels drawn in, and builds an Android icon pack APK from the command line.
31. [frdminc/PalmChord](https://github.com/frdminc/PalmChord): the design of a seven-key Bluetooth chording keyboard
    the size of a key fob, for typing discreetly with smart glasses. Design only: nothing is built yet.
32. [frdminc/wristchess-phone](https://github.com/frdminc/wristchess-phone): an unofficial phone build of the Wear OS
    chess app Wrist Chess; the working notes for the Unihertz Titan 2 Elite port are in
    [frdminc/wristchess-unihertz-titan-2-elite-mod](https://github.com/frdminc/wristchess-unihertz-titan-2-elite-mod).

### MIT, SIPB and Athena

33. **MIT, SIPB and Athena** ([forgejo.mit.edu/djbclark/mit](https://forgejo.mit.edu/djbclark/mit)): the index of
    my repositories on MIT's Forgejo. The ones of most interest outside MIT:
    - [kerberos-jail](https://forgejo.mit.edu/djbclark/kerberos-jail): run any Kerberos client confined by Landlock
      and seccomp, with no root, holding only the service tickets you mint for it.
    - [barnowl](https://forgejo.mit.edu/djbclark/barnowl): BarnOwl (Zephyr) modules, including `:goose`, which
      drives the client in plain English, and themes; with Debian packages in
      [barnowl-debian](https://forgejo.mit.edu/djbclark/barnowl-debian).
    - [youtube-tv-proxy](https://forgejo.mit.edu/djbclark/youtube-tv-proxy): YouTube's TV app through a proxy, for
      devices with a browser but no YouTube app (an Echo Show).
    - [firecrawl-hyades](https://forgejo.mit.edu/djbclark/firecrawl-hyades): self-hosted Firecrawl and SearXNG as
      microVMs, a worked example of turning a `docker-compose.yml` into microVMs.
    - [athena-mac](https://forgejo.mit.edu/djbclark/athena-mac): MIT Kerberos tickets kept alive on a Mac, Duo-once
      ssh to Athena, and AFS lockers.
    - The GitHub copy [frdminc/ci-image-plektra](https://github.com/frdminc/ci-image-plektra) (an Android/Gradle CI
      image), whose canonical repository is on Forgejo.

### Other support repositories

34. [frdminc/homebrew-sudo-secretspec](https://github.com/frdminc/homebrew-sudo-secretspec): the Homebrew tap for
    sudo-secretspec (item 45); its formula is not published yet.
35. [frdminc/barnowl-test-evidence](https://github.com/frdminc/barnowl-test-evidence): test logs and screenshots for
    my pull requests to BarnOwl (item 67).
36. [frdminc/box-scripts-site](https://github.com/frdminc/box-scripts-site): the homepage, privacy policy and terms
    pages that a Google OAuth app needs. The profile pages that point here are
    [djbclark/djbclark](https://github.com/djbclark/djbclark) and the `.github` repositories of
    [frdminc](https://github.com/frdminc/.github), [djbcsipb](https://github.com/djbcsipb/.github),
    [Maynard-Daycare](https://github.com/Maynard-Daycare/.github) and [Bcfg2](https://github.com/Bcfg2/.github), plus
    [djbclark/.profile](https://forgejo.mit.edu/djbclark/.profile) on Forgejo.

### Deprecated

37. [frdminc/chrome-schismator](https://github.com/frdminc/chrome-schismator): runs several Google Chrome profiles
    on macOS as separate apps, each with its own Dock icon. Untested on current Chrome and macOS.
38. [frdminc/termim](https://github.com/frdminc/termim): a pseudo-terminal wrapper that adds input methods (compose
    key, Korean, Japanese) to any terminal program; a copy of
    its authors' original, not my own code.
39. [frdminc/nix-globalprotect](https://github.com/frdminc/nix-globalprotect): the GitHub copy of MIT's
    GlobalProtect VPN client on headless NixOS; the canonical repository is on Forgejo (see item 33).

### Historical

40. [frdminc/bb10qnx](https://github.com/frdminc/bb10qnx): a pkgsrc tree, patches and tools for running Unix
    software on BlackBerry 10 (QNX). Related: [frdminc/qnxpkgsrcmirror](https://github.com/frdminc/qnxpkgsrcmirror),
    a snapshot kept for one analysis.
41. [frdminc/terminal-emulator-pty-compose-key](https://github.com/frdminc/terminal-emulator-pty-compose-key):
    compose-key input for pseudo-terminals, based on item 38, for BlackBerry Q10 keyboards.
42. [frdminc/blackberry10-audiosubs](https://github.com/frdminc/blackberry10-audiosubs): shell scripts that turned
    online video and podcasts into audio for a BlackBerry 10 phone.
43. Smaller and older: [frdminc/git2sqlite3](https://github.com/frdminc/git2sqlite3) (git history metadata into
    SQLite), [frdminc/sheet-music](https://github.com/frdminc/sheet-music) (LilyPond sheet music),
    [pikans/query-list](https://github.com/pikans/query-list) (prints an MIT Moira list's members),
    [frdminc/pushbullet2irc](https://github.com/frdminc/pushbullet2irc) (a placeholder, never written) and
    [djbclark/djbclark.github.io](https://github.com/djbclark/djbclark.github.io) (an unused Jekyll template).

Copies of other people's software, kept for reference with no changes of mine:
[frdminc/OSCAR-code-sleep-apnea](https://github.com/frdminc/OSCAR-code-sleep-apnea) (OSCAR, CPAP data analysis),
[frdminc/docfetcher](https://github.com/frdminc/docfetcher) (desktop document search),
[frdminc/luke](https://github.com/frdminc/luke) (Lucene index browser),
[frdminc/gloox](https://github.com/frdminc/gloox) (C++ XMPP library),
[frdminc/psyced](https://github.com/frdminc/psyced) (PSYC chat server) and
[frdminc/directfb-core-DirectFB](https://github.com/frdminc/directfb-core-DirectFB) (DirectFB). Use their upstream
projects instead.

### Electronics and bench

44. [frdminc/ssmaxx-pub](https://github.com/frdminc/ssmaxx-pub): a two-channel
    stimulation-device test instrument driven by a Digilent Analog Discovery 2 — a
    constant-current biphasic/triphasic channel pair and a high-voltage
    capacitive-discharge channel, reproducing TENS/EMS/NMES-class waveform
    envelopes into resistive dummy loads for verifying electrodes, cables,
    isolation barriers and dosimetry. Design record, lookups and the AD2
    controller emulator (159 tests) after three review rounds; hardware build
    not started. Feedback welcome on the parts questions in its
    `docs/feedback-questions.md`.


## Forks we changed

The forks below are grouped by topic. Some are projects in their own right, and their entries say what they add.
The others carry the branches of pull requests I sent upstream: use the upstream project; the fork is only where
the change came from.

### AI: development tools

45. [frdminc/sudo-secretspec](https://github.com/frdminc/sudo-secretspec) (from
    [cachix/secretspec](https://github.com/cachix/secretspec)): a privilege-separated, audited secrets broker, so
    local AI agents can use credentials without being able to read them. Adds the `sudo-secretspec` client, a
    service-user boundary, an audit ledger, encrypted backups and Homebrew, Linux and Nix packages.
    [djbclark/secretspec-sqlite](https://github.com/djbclark/secretspec-sqlite) develops its SQLite provider for
    upstream.
46. [frdminc/paseo](https://github.com/frdminc/paseo) (from [getpaseo/paseo](https://github.com/getpaseo/paseo)): my
    patched build of Paseo, which runs many coding agents from desktop, phone and CLI: searchable settings,
    `paseo://` deep links, workspace pins, Android performance work, question cards for Antigravity and signed
    Android builds. Changes go upstream as pull requests.
47. [frdminc/CodexBar](https://github.com/frdminc/CodexBar) → [steipete/CodexBar](https://github.com/steipete/CodexBar)
    (macOS menu bar AI usage limits): notification threading, all-accounts usage, provider sorting, Google credit
    display.
48. [frdminc/herdr](https://github.com/frdminc/herdr) → [herdrdev/herdr](https://github.com/herdrdev/herdr)
    (terminal workspace for coding agents): many small fixes to copy mode, clipboard, focus, scrolling and the sidebar.
49. [frdminc/paseo4herdr](https://github.com/frdminc/paseo4herdr) (from [sdananjay/paseo-herdr](https://github.com/sdananjay/paseo-herdr)): a Paseo plugin for
    chatting with OMP agents running in Herdr terminal sessions, from desktop or phone. Rewritten and hardened
    here; alpha.
50. [frdminc/cline](https://github.com/frdminc/cline), [frdminc/litellm](https://github.com/frdminc/litellm),
    [frdminc/litellm-docs](https://github.com/frdminc/litellm-docs), [frdminc/firecrawl](https://github.com/frdminc/firecrawl),
    [frdminc/crush](https://github.com/frdminc/crush), [frdminc/orca](https://github.com/frdminc/orca) and
    [frdminc/Graft](https://github.com/frdminc/Graft): one or two pull requests each to these AI coding tools (shell
    isolation for Cline, a ClinePass provider for LiteLLM, an SSRF proxy port for Firecrawl, YOLO mode for Crush,
    sidebar filters for Orca, a hook-guard fix for Graft).
51. Paseo and Herdr plugins: [frdminc/paseo-plugins-omercnet](https://github.com/frdminc/paseo-plugins-omercnet) (PR
    Radar features), [frdminc/paseo-plugins-gpambrozio](https://github.com/frdminc/paseo-plugins-gpambrozio),
    [frdminc/paseo-baton](https://github.com/frdminc/paseo-baton) (install and handoff fixes),
    [frdminc/paseo-session-recovery](https://github.com/frdminc/paseo-session-recovery) (prerelease support),
    [frdminc/paseo-vitals](https://github.com/frdminc/paseo-vitals) (macOS memory pressure) and
    [frdminc/herdr-park](https://github.com/frdminc/herdr-park) (a first test suite).
52. Smaller tools for AI coding agents: [frdminc/ralph-tui](https://github.com/frdminc/ralph-tui) (Antigravity and
    Grok agent plugins), [frdminc/refined-antigravity-acp](https://github.com/frdminc/refined-antigravity-acp)
    (client name override), [frdminc/bb](https://github.com/frdminc/bb) (installer fix),
    [frdminc/coding_agent_account_manager](https://github.com/frdminc/coding_agent_account_manager) (Grok probe),
    [frdminc/openusage](https://github.com/frdminc/openusage) (OpenCode 2 plugins),
    [frdminc/openusage-robinebers](https://github.com/frdminc/openusage-robinebers) (fork of Robin Ebers’s OpenUsage),
    [frdminc/pi-goal](https://github.com/frdminc/pi-goal) (persistent goals for Pi),
    [frdminc/KIRA](https://github.com/frdminc/KIRA) (container mounts),
    [frdminc/tgcli](https://github.com/frdminc/tgcli) (chronological listing),
    [frdminc/claude-code-mods](https://github.com/frdminc/claude-code-mods) (background-shell status line) and
    [frdminc/pi-grok](https://github.com/frdminc/pi-grok) (Pi 1.5 compatibility; archived).

### AI: not development

53. [frdminc/hermes-agent](https://github.com/frdminc/hermes-agent) (from Nous Research's
    [Hermes Agent](https://github.com/NousResearch/hermes-agent)): my deployment's changes: a durable memory
    journal, cost guards, provider fixes and Telegram resume.
54. [frdminc/superbrain](https://github.com/frdminc/superbrain) (from [sidinsearch/superbrain](https://github.com/sidinsearch/superbrain)): a self-hosted save-it-later app
    for Instagram, YouTube and web links, with configurable categories, local-model routing and YouTube playlist
    sync added.
55. [frdminc/VESTI](https://github.com/frdminc/VESTI) (icon fix, English README).

### Sysadmin and configuration management

56. [frdminc/core](https://github.com/frdminc/core) and [frdminc/libntech](https://github.com/frdminc/libntech) →
    [cfengine/core](https://github.com/cfengine/core) and [NorthernTechHQ/libntech](https://github.com/NorthernTechHQ/libntech) (CFEngine): simulate-mode fixes, a `--simulate-json` option,
    JSON parsing and crash fixes.
57. [frdminc/ShizukuTendCF](https://github.com/frdminc/ShizukuTendCF) (from [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku)): Shizuku that starts
    headless on unattended, fleet-managed Android devices, with fleet profiles, boot retry and a trusted-signer
    allowlist. Made for item 17; for an ordinary phone, use upstream Shizuku.
58. [frdminc/Obtainium](https://github.com/frdminc/Obtainium) (from
    [ImranR98/Obtainium](https://github.com/ImranR98/Obtainium)): Obtainium with a headless fleet-profile applier,
    `obtainium://` deep links and trusted-caller checks, partly offered upstream.
59. [frdminc/AutoJs6](https://github.com/frdminc/AutoJs6) (from [SuperMonster003/AutoJs6](https://github.com/SuperMonster003/AutoJs6)):
    fleet configuration profiles, file-path hardening and accessibility-service rebinding.
60. [frdminc/termux-packages](https://github.com/frdminc/termux-packages) →
    [termux/termux-packages](https://github.com/termux/termux-packages): a CFEngine build fix.
61. [frdminc/bcfg3](https://github.com/frdminc/bcfg3) → [bcfg3/bcfg3](https://github.com/bcfg3/bcfg3): the historical
    Bcfg2 papers added to the documentation.

### Android, keyboards and hardware

[frdminc/lamda](https://github.com/frdminc/lamda) is a fork of the LAMDA Android device-control platform.

62. [frdminc/plektra-djbclark](https://github.com/frdminc/plektra-djbclark) (from item 22): my upstream contributions
    to Plektra (autocorrect undo, Alt/Ctrl latching, Enter-to-send, device-test selectors) and personal builds.
    Not an official release.
63. [frdminc/ShizukuPlus](https://github.com/frdminc/ShizukuPlus) (from
    [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus)): a fork of Shizuku+ with about 15 of my fix
    pull requests on thejaustin/ShizukuPlus, all closed upstream.
64. [frdminc/physiboard](https://github.com/frdminc/physiboard) (from
    [brobata/physiboard](https://github.com/brobata/physiboard)): a fork of PhysiBoard, a keyboard for the Unihertz
    Titan 2 Elite. My long-press behaviour screen pull request is closed and a docs and spec pull request is open. Its
    main branch is the 3.0 spec rewrite, not the shipping app.

### MIT, SIPB and Athena

65. [djbcsipb/libkrun-sipb](https://github.com/djbcsipb/libkrun-sipb) and
    [djbcsipb/crun](https://github.com/djbcsipb/crun): libkrun and crun as patched for SIPB's Hyades microVM hosting
    (TSI networking fixes, exec-server hardening); see item 33.
66. [frdminc/libkrun](https://github.com/frdminc/libkrun) and [frdminc/libkrunfw](https://github.com/frdminc/libkrunfw)
    → [libkrun/libkrun](https://github.com/libkrun/libkrun) and [libkrunfw](https://github.com/libkrun/libkrunfw): microVM init and TSI kernel-patch fixes.
67. [frdminc/barnowl](https://github.com/frdminc/barnowl) → [barnowl/barnowl](https://github.com/barnowl/barnowl)
    (Zephyr chat client): module loading, styles and header display fixes.

### Other apps

68. [frdminc/bottom](https://github.com/frdminc/bottom) → [ClementTsang/bottom](https://github.com/ClementTsang/bottom)
    (terminal system monitor): hidden-column width fix.
69. [frdminc/plocate-macos](https://github.com/frdminc/plocate-macos) →
    [ylluminate/plocate-macos](https://github.com/ylluminate/plocate-macos) (fast `locate` for macOS): four firmlink and
    atime fixes.
70. Apps: [djbclark/Thaw](https://github.com/djbclark/Thaw) (macOS menu bar manager),
    [frdminc/right-folder](https://github.com/frdminc/right-folder) (Mac Open and Save dialogs) and
    [frdminc/wastebin](https://github.com/frdminc/wastebin) (pastebin feature branches).

### Old forks and group repositories

71. [pikans](https://github.com/pikans) house tools, with changes by its members:
    [simple-https-server](https://github.com/pikans/simple-https-server) (HTTPS file server with Let's Encrypt),
    [mealplan](https://github.com/pikans/mealplan), [musicazooing](https://github.com/pikans/musicazooing),
    [listproxy](https://github.com/pikans/listproxy) (Moira-list-gated HTTPS proxy),
    [gollum-public](https://github.com/pikans/gollum-public) and [pikarush](https://github.com/pikans/pikarush).
72. Old experiments: [djbclark/huginn](https://github.com/djbclark/huginn) (Huginn agent branches),
    [frdminc/picasa](https://github.com/frdminc/picasa) (Picasa database export) and
    [djbclark/SDL](https://github.com/djbclark/SDL) (SDL for the BlackBerry Term48 terminal).

Forks with no changes of ours are not listed.

License: CC0 for this file. Each repository carries its own license.
