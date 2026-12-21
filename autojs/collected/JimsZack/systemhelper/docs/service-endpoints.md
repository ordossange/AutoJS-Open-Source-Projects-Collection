# SystemHelper service endpoints

SystemHelper-owned network addresses use the single origin
`https://systemhelper.010124.xyz`. This page is the contract between the
application and the project service. Third-party package, font, library, and
license URLs remain on their publishers' hosts.

## Update and release

| Path | Purpose | Notes |
| --- | --- | --- |
| `/version.properties` | Latest version metadata | Same `VERSION_NAME` / `VERSION_BUILD` keys as the repository file |
| `/releases/latest.json` | Latest release manifest | Same JSON shape as a GitHub release: `tag_name`, `name`, `html_url`, `body`, `published_at`, `prerelease`, and `assets[]` with `name`, `size`, `browser_download_url`, and `digest` (`sha256:<hex>`) |
| `/releases` | Release history page | Used by the About page project link and as the manifest `html_url` |
| `/releases/download/<tag>/<apk-name>` | Release APK artifact | Referenced by `browser_download_url` in the release manifest |
| `/changelog/CHANGELOG-<language-tag>.md` | Localized changelog | `<language-tag>` is the compatible language tag, for example `en` or `zh-Hans` |

The update checker reads `/version.properties` and then `/releases/latest.json`.
Release notes are rendered locally from the manifest `body`; the localized
changelog file is used by the release-history page and as the detailed notes
source. Debug builds may still override the update source with a local test
endpoint; release builds always use the paths above.

## Documentation and community

| Path | Purpose |
| --- | --- |
| `/docs/` | Online documentation (Docsify hash routes) |
| `/issues` and `/issues/<number>` | Issue tracker landing page and issue links |
| `/pulls/<number>` | Pull-request references retained in historical notes |
| `/tools/vscode` | VS Code extension project page |
| `/tools/jetbrains` | JetBrains plugin project page |
| `/plugins` | Plugin catalog landing page |

## Plugin Center and bundled catalogs

| Path | Purpose |
| --- | --- |
| `/plugins/index/plugins.official.generated.json` | Official plugin index |
| `/plugins/index/<path>` | Official plugin index artwork and other published index assets |
| `/plugins/community/plugins.generated.json` | Community/third-party plugin index |
| `/plugins/apk-builder/compat-matrix.json` | APK Builder Template compatibility matrix |
| `/plugins/apk-builder/releases/download/<tag>/<apk-name>` | APK Builder Template release artifacts referenced by the compatibility matrix |
| `/plugins/nodejs-runtime/releases/latest` | Node.js Runtime plugin download guidance |
| `/plugins/three-shell-terminal` | 3-Shell Terminal plugin project page |
| `/assets/ace-fonts/<release-tag>/<file>` | Ace editor font artifacts and license files (for example `ace-fonts-v4`) |
| `/assets/codegen-models/catalogs/catalog-v1.json` | Signed codegen model catalog |
| `/assets/codegen-models/catalogs/catalog-v1.sig.json` | Codegen model catalog signature |
| `/assets/codegen-models/releases/<tag>/<file>` | Codegen model artifacts |

Plugin index entries still carry each plugin publisher's own package,
changelog, and download URLs. Moving a catalog to the SystemHelper service does
not make third-party plugin packages SystemHelper property.

## Signature and trust compatibility

The signed Ace font catalog and codegen model catalog are fetched from the
SystemHelper service, but their signatures were produced over the original
catalog payloads. Verification therefore stays on the original bytes. Artifact
URLs that pointed at the inherited shared-assets release host are rewritten to
the `/assets/...` paths above only after verification, so download routing can
move to SystemHelper without invalidating signatures. The catalog trust
identity (`SuperMonster003/AutoJs6-Shared-Assets`) remains in the signed
payload and in `ModelCatalogParser.OFFICIAL_REPOSITORY` for signature
compatibility; it is not a runtime download or project-home address.

## Network security policy

`network_security_config.xml` (main and debug) allows cleartext for the
SystemHelper documentation domain and keeps `githubusercontent.com` HTTPS-only.
The internal offline-documentation WebView origin is
`https://offline-docs.systemhelper.local`.
