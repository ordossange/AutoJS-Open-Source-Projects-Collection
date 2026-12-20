# AutoJs6 model distribution acceptance

This repository exercised the code-generation model release workflow with the controlled
`autojs6.codegen.tiny-test` fixture. It contains no AutoJs6 host application history.

- Repository: `SuperMonster003/AutoJs6-Codegen-Distribution-Test`.
- Initial branch: `main`.
- Source tools: AutoJs6-Shared-Assets local commit `397f844`.
- Test key ID: `p256-fc44588d1cb789dc`.
- Public SPKI SHA-256: `fc44588d1cb789dc3ac0002821b8f698b663b44529606a2937910c0a80ccb7c3`.

## Acceptance runs

Both runs dispatched `publish-codegen-models.yml` from `main` with `allow_test_models: true`
and passed, including the final downloaded-asset verification step. Both releases are
pre-releases.

| Release | Date (Asia/Shanghai) | Tag commit | Workflow run |
|---|---|---|---|
| `codegen-models-v1` | 2026-10-04 | `8a0ae01` | [37138706446](https://github.com/SuperMonster003/AutoJs6-Codegen-Distribution-Test/actions/runs/37138706446) |
| `codegen-models-v2` | 2026-10-07 | `39b6507` | [37570326238](https://github.com/SuperMonster003/AutoJs6-Codegen-Distribution-Test/actions/runs/37570326238) |

| SHA-256 | Catalog v1 | Catalog v2 |
|---|---|---|
| Catalog | `7a96afa530738232f521ee53d76dce628e960947cb8f97d7aa879ebd19796b43` | `177aaa5b0212cba28c0d85d33427cf47da0a37a7c02dfc541b088db73c283906` |
| Signature envelope | `04cd4032ae1f8342f8289924c17f0e942832f69d37a0a7e0b922d5a8d829dda4` | `b001294f3e36d348065f0cab7597c819b317b4e8fbdf26d9029e51dc37fd4a44` |
| Tiny package | `9ab137a6e184f52246768a905ea98a09a03cf4da97f221526d70e7b6f32afc17` | `908bd23ff3efc04cfe8fc21f83dc0a8fd1713044d3a449f1e778e559cbc91591` |

The current catalog and signature are `codegen-models/catalogs/catalog-v1.json` and
`codegen-models/catalogs/catalog-v1.sig.json` (catalog version 2), with identical copies under
`catalogs/pending/v2/`. The signed version 1 catalog is kept under `catalogs/history/v1/`.

## Verification

Private keys remain outside this repository. `verify_catalog.py --allow-test-models` checks a
signed catalog; `python -m unittest discover tools/codegen-model-distribution` runs the
63-test distribution suite. The workflow requires the signature before it creates anything
remotely and refuses an existing tag or release. These test keys and catalogs never establish
production model trust.
