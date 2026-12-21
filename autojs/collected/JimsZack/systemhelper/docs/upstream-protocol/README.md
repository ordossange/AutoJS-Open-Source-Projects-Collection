# Archived protocol specifications

These are unchanged snapshots of the protocol specifications currently kept in
`docs/dev/`. They are kept in this dedicated folder for protocol reference;
protocol behavior and ongoing edits remain documented in `docs/dev/`.

The specifications retain their original attribution and notices. See
[`../upstream/README.md`](../upstream/README.md) and the repository
[`LICENSE`](../../LICENSE).

## Index

[`index.json`](index.json) is the machine-readable catalog. Each entry records:

- `id`, `title`, and `kind` (`specification`, `evaluation`, or `conformance`)
- the protocol or contract `version`
- the archived `document` and its working `sourceDocument` in `docs/dev/`
- the `contractModules` under `plugin-api/` that implement or consume the
  contract
- notes for documents that contain multiple protocol versions or are decision
  records rather than wire specifications

The archive currently contains 42 indexed documents. Version-suffixed file names
(`-v2`, `-v28`, and so on) identify a single archived version; documents such as
`media-studio-plugin-protocol.md`, `speech-plugin-protocol-v1.md`, and
`ui-preview-plugin-protocol-v1.md` contain later additive contract versions in
the same file, as noted in the index.

## Validation

Run the index checker from the repository root:

```bash
python3 tools/upstream-protocol/verify-index.py
```

It verifies that every index entry points to an existing archived document,
working document, and `plugin-api` module, and that every archived Markdown file
is indexed. Add `--check-snapshots` to require the archived documents to be
byte-identical to their `docs/dev/` copies:

```bash
python3 tools/upstream-protocol/verify-index.py --check-snapshots
```

When a protocol changes, update the working specification in `docs/dev/` first.
Refresh or add the archived snapshot only when a versioned snapshot is intended;
then update `index.json` in the same change.
