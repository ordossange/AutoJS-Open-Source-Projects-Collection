# Installed automatic lighting — 22 November 2026

Installed and checked in DarkRide 1.1.4.4. The existing Dance Hall and portable
rig were updated in place. All 47 original fixture IDs remain; the only new
persistent domain entity is the hidden lighting registry. Shared originals are
muted; each nearby visitor renders local replacements from persistent ATP assets.

## Installed assets

Registry: `{c9e0dcd5-8a84-483d-8817-68a33fbf65f9}`.
Registry script: `atp:/portable-lighting/v2/18441201334b6fe192b2b3ef39030c58909dfb8edd9881199d376a6df165482e.js`.

The trusted personal desk is registered in viewer Settings
`darkride/portable-auto/personalDesk`:
`atp:/portable-lighting/v2/36fcd6edbdc273539b1d5f7cdb7976f8769a7361f797d458947eaa30c4fd71c7.js`.
It is independent of visitor lighting; world entity scripts do not use MIDI.

### Portable Rig · Dance Hall

- Existing controller/root: `{09964227-808c-4c83-bbf1-e3fba65ad5ca}`.
- Persistent client: `atp:/portable-lighting/v2/76cc7aeb645d86980c46c7f91eb7097ee721afec58882b2b8c893b965f176bf8.js`.
- Manifest: `atp:c27f764319f95d2676ae658d86123da767eaf8cf712315a4af9117c13e235e86`.
- First-install undo journal: `atp:e6c1127af3ea04b5459277aea3d09f59fc206844b5c6b0c7efaf1e72117d363b`.
- Fixtures: 39; each original is hidden with intensity zero.

### Portable Rig · My portable rig

- Existing controller/root: `{6c4f972d-cb8d-4287-8844-677b9097c01c}`.
- Persistent client: `atp:/portable-lighting/v2/7fd01d799a553bd41d45e55aa2c1cac6848ea836cb3b351d415cf94b229febc4.js`.
- Manifest: `atp:0d3944ad93825d574b78b4927de72a8c3b7d09eae9ae7b17d10e8659908d4b4a`.
- First-install undo journal: `atp:22bcb2e9cbb9c06410794b65869733bebd51410e1fdb99e1dd901c60651fdb41`.
- Fixtures: 8; each original is hidden with intensity zero.

The existing Shufflizer Web entity remains
`{acb9a76b-80a0-401d-ad39-aec3f5e3c11c}`.
Its source URL remains the existing `/dr-screen?music-feed=1795179825407` page.
Its script is the bridge only:
`atp:/portable-lighting/v2/6281bf049268cdf72324ef43782d992e541e51e16a8390d7f45d09b06dc681bf.js`.
The old coupled 12-light renderer was unloaded and replaced by the managed hall
runtime. The screen itself was not reloaded by installation.

## Native evidence

- 12:33:35: hall started 39 local lights; old auto runtime logged complete cleanup.
- 12:33:46: the distant portable rig started eight local lights during automatic migration.
- 12:53:24: repeat installer succeeded with the same roots, fixtures and original journals.
- 12:56:16 and 12:59:19: default-only returns automatically started 39 hall lights with fresh local IDs.
- 13:03:33: the final cleanup-fixed hall and portable clients both logged zero lights, timers and subscriptions on departure. The away probe found zero live local IDs.
- 13:03:42: return automatically started 39 hall lights; fresh music was active by 13:03:47.
- Zero personal volume retained 39 lights and fresh music measurements at 12:56:06, 12:59:10 and 13:03:33. Volume was restored to its original 100.
- 13:07:53: the visitor had the six default/child scripts plus the temporary inspection probe, with 39 local lights and a new login-session UUID. The probe does not render lights and stopped before each arrival.
- 13:07:55: writing the saved floor brightness to 0.1 produced intensity 10.751999855 on all eight native LOCAL lights (expected 33.6 × 32 × 0.1² = 10.752). Original settings were restored.
- 13:08:01: both rig clients again completed cleanup. The personal companion remained running, with its desk/MIDI callbacks cleaned.
- 13:08:11: the companion reopened the named-rig desk automatically after return. The actual desk showed Dance Hall selected, RIG RUNNING, 39 LIGHTS and named individual fixtures. Launchkey Mini / MIDIIN2 input choices were observed.

Coloured pools and their changing positions/colours were seen in the native
hall. Music freshness and native light properties were read from script logs.
This is not a claim that the agent heard the audio or physically operated MIDI.

The final saved-world verifier read the active NAS data mount, validated ATP
file hashes and journals, confirmed both old shared controllers are stopped,
found one registry and verified all 47 original IDs are uniquely present and muted.
Both the DarkRide and Shufflizer containers retained their previous IDs/start times;
neither was restarted. Music, index and owner credentials were not changed.

## Automated checks

`npm test` passes actual-source native-mock suites for persistent controls,
ID reuse, local-only animation, new sessions, audio fallback, permission checks,
MIDI routing/pickup/pads, palettes, all 39 hall fixtures, recovery, revoked-world
cleanup, personal companion re-entry, upload failure and undo after resizing.
`node test-browser.cjs` passes at 540px and 390px, including 39 fixture names and
fixture save messages. The unchanged Shufflizer relay/screen tests also pass.

## Remaining human checks and engine note

- Listen and compare the sound with light timing; confirm there is only the expected existing playback.
- Operate a real knob/pad on the selected MIDI input. Device enumeration was seen; actual hardware messages were not.
- Have another visitor enter with the owner PC off, leaving Synology and the domain server running.
- A full viewer shutdown/startup or account sign-out/sign-in was not performed. Domain departure/re-entry and new session IDs were tested; the companion was registered through the viewer startup-script API.
- During disconnect DarkRide itself emits a `runtime.js` empty-engine `fileName` diagnostic. The final integration cleanup has no corresponding runtime exception and automatic return was verified. No engine code was changed.

Default-only arrival instructions and undo: [README.md](./README.md).

## Retained fixture IDs

| Rig | Existing fixture | Entity ID |
| --- | --- | --- |
| Dance Hall | Dance Hall Audience Blinder 02 | `{c810296a-ef75-4ba9-bd43-e3d5a6ba2490}` |
| Dance Hall | Dance Hall Central Wall Sweep 02 | `{eae37e9e-fdc8-48bc-a6b1-e3012b81bfd0}` |
| Dance Hall | Dance Hall Central Wall Sweep 01 | `{f94756ab-7cd6-4998-80f7-c71261c77400}` |
| Dance Hall | Dance Hall Top Balcony Dance Light R01 | `{0e1ab5b3-5401-4f4a-8037-4790556d2ed6}` |
| Dance Hall | Dance Hall Audience Blinder 01 | `{e7201d27-d8ef-40f9-b63b-68218b025c5c}` |
| Dance Hall | Dance Hall Top Balcony Dance Light R03 | `{225feedb-5bde-424c-97ac-85a0217c48a9}` |
| Dance Hall | Dance Hall Top Balcony Dance Light R05 | `{08dc0bba-99be-40ca-ba26-9a985d735267}` |
| Dance Hall | Dance Hall Top Balcony Dance Light L01 | `{06019667-1620-4236-abba-5992b1c9d65d}` |
| Dance Hall | Dance Hall Top Balcony Dance Light L03 | `{06f1d516-8817-4849-ab9a-172a89ad46a3}` |
| Dance Hall | Dance Hall Top Balcony Dance Light L05 | `{5276ecf7-024d-4c08-a9fb-5fc9537ed380}` |
| Dance Hall | Dance Hall Stage Wash Left | `{16e21785-75da-424a-93bf-28ad2c69dd65}` |
| Dance Hall | Dance Hall Top Balcony Dance Light R07 | `{43f88634-2c9e-440f-88b7-f9ea0777ce50}` |
| Dance Hall | Dance Hall Top Balcony Dance Light L07 | `{15f4dfe3-2893-40bf-9ef6-4a3220ef82be}` |
| Dance Hall | Dance Hall Ceiling Metal Reveal 3 | `{d157cffc-fbf3-4f34-b5f8-a41c1a96876f}` |
| Dance Hall | Dance Hall Stage Wash Right | `{2d92251a-4111-4c0f-99b1-354631fdd6dd}` |
| Dance Hall | Dance Hall Ceiling Metal Reveal 1 | `{2064b27f-6d0e-4b25-bbc0-168f527e3e56}` |
| Dance Hall | Dance Hall Ceiling Metal Reveal 2 | `{3f152497-c3cc-4956-9768-acc345b5ce31}` |
| Dance Hall | Dance Hall Stage Back Rose | `{6176194b-d77b-4cee-99ed-e5c5aaaa2668}` |
| Dance Hall | Dance Hall Stage Back Amber | `{57fb538d-7236-4031-b16a-425304e1db5c}` |
| Dance Hall | Dance Hall Foot Light 14 | `{e3fb05a3-4477-48a0-9e94-8ad8e98dca65}` |
| Dance Hall | Dance Hall Foot Light 15 | `{edb1b3f8-3fba-4d87-be63-8e1384eae6bd}` |
| Dance Hall | Dance Hall Foot Light 13 | `{6ccbb7fa-d1af-4a0b-9dda-0a82f620e860}` |
| Dance Hall | Dance Hall Foot Light 16 | `{a5a59227-b603-4e6d-bba3-07e190510a16}` |
| Dance Hall | Dance Hall Foot Light 17 | `{515cd205-1759-4f6a-9380-61ee215b5e83}` |
| Dance Hall | Dance Hall Foot Light 12 | `{57abed70-7745-4643-a7d8-ad0294b623c5}` |
| Dance Hall | Dance Hall Foot Light 11 | `{7ddfcec0-486d-4f30-b745-d002c92e11f6}` |
| Dance Hall | Dance Hall Foot Light 18 | `{a7a869b8-4110-42be-84e5-f3af58abed20}` |
| Dance Hall | Dance Hall Foot Light 19 | `{7f522b37-dcd1-44aa-9254-e54048751cf1}` |
| Dance Hall | Dance Hall Foot Light 09 | `{48ce085b-f1e0-4046-9e20-2166a9180c61}` |
| Dance Hall | Dance Hall Foot Light 10 | `{7cd25ada-37ce-45a3-b33e-27e4b42ba7d5}` |
| Dance Hall | Dance Hall Foot Light 08 | `{d464d88b-12ca-465e-8b24-df4a09758df3}` |
| Dance Hall | Dance Hall Foot Light 07 | `{7cacd5aa-3ed1-4921-9664-b77ee0afdc60}` |
| Dance Hall | Dance Hall Foot Light 06 | `{b00fe438-d870-45fd-8c9d-864c9dc191b8}` |
| Dance Hall | Dance Hall Foot Light 05 | `{cd7f3760-1aaa-4a1b-b0ae-44d2608c46ee}` |
| Dance Hall | Dance Hall Foot Light 04 | `{407f78fb-8fe7-484a-8d30-7e7bbd4257e1}` |
| Dance Hall | Dance Hall Foot Light 03 | `{504a0f8e-d1e8-4e16-9517-1d67ff86b5af}` |
| Dance Hall | Dance Hall Foot Light 02 | `{d61e5d22-8dd7-4b8e-b429-f330cddf3be1}` |
| Dance Hall | Dance Hall Foot Light 01 | `{b37474b4-0128-4c3d-a6a2-f7bfd634762d}` |
| Dance Hall | Dance Hall Stair Wash Amber | `{8cf1a945-93f7-427a-93a0-492239ac3ded}` |
| My portable rig | My portable rig · Ring 1 Light 01 | `{3f3583e1-faf6-47e9-b557-aeed11276172}` |
| My portable rig | My portable rig · Ring 1 Light 02 | `{25116868-bada-43d4-9cbe-332f9e7092e7}` |
| My portable rig | My portable rig · Ring 1 Light 03 | `{53732e00-c01b-4c88-8d3a-246775aa0749}` |
| My portable rig | My portable rig · Ring 1 Light 04 | `{8d42fa61-191a-49ae-951a-dd9ccd558eb2}` |
| My portable rig | My portable rig · Ring 1 Light 05 | `{e0c51e13-115a-4c10-9507-5a6167af7312}` |
| My portable rig | My portable rig · Ring 1 Light 06 | `{2dbd7084-7f1a-4dc2-a72c-c0795449c50f}` |
| My portable rig | My portable rig · Ring 1 Light 07 | `{b705a721-9b58-4b65-9950-ac36b821f290}` |
| My portable rig | My portable rig · Ring 1 Light 08 | `{250a9442-ea74-49da-93c7-531b80ff1cb2}` |
