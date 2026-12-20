# Automatic lighting, version 2

The portable desk and visitor-local automatic lighting now share persistent
named rig definitions. Each rig's hidden root carries an immutable ATP client
script and manifest. Its domain Light originals remain as layout records, muted
at zero. Each nearby visitor creates local replacements, measures only their
existing Shufflizer playback, and cleans them up on unload or leaving.

Saved controls are domain entity metadata, changed through native edit
permissions. They do not trust a network control sender or a previous login's
session UUID. Closing the desk or logging out leaves persistent settings intact.
Personal listening volume remains downstream of the existing analyser.

The hall adapter retains the measured floor and wall paths in Original mode.
All 39 original fixture IDs are retained. Floor movers and wall sweeps have two
control banks; all 39 fixtures have a name-based editor. The other 27 steady
lights keep their authored settings. The two audience washes retain crescendo
behaviour. The adapter discards all zone edits from the reused choreography.

The hidden controllers and registry have a large query volume so their names
and settings remain available across this domain. Local illumination starts
within 200 metres and stops outside it. Controller boxes are invisible,
collisionless, and do not change fixture positions. This trades a few extra
always-available metadata entities for reliable named-rig discovery.

## Source and build

Run `python build-auto.py` after editing runtime/UI files. It creates the
generated [Auto-Package.js](./Auto-Package.js), including an embedded desk and
client source. The installed regular-client desk needs no local files, Pages
HTML or GitHub login. All runtime assets are uploaded to immutable ATP mappings.
The generated local deployment installer includes saved-world positions for
initial migration of old distant rigs and is ignored by Git.

[Install-Auto.js](./Install-Auto.js) updates discovered rigs and installs the
registry plus a trusted personal desk companion. DarkRide denies world scripts
MIDI hardware access and launching regular scripts. The installer registers the
personal companion for startup from its permitted regular client context. The
companion activates only when the exact installed registry is present. Default-only
visitors still receive automatic entity lighting without that companion.
[Auto-Undo.js](./Auto-Undo.js) restores first-install
ATP journals, including the previous hall screen client. Immutable ATP assets
remain available after undo; they are not deleted speculatively.

## Editing

Open RIGS and choose a saved rig by name. Live sliders, Auto, palette, MIDI,
blackout and pause save automatically in the domain. Build / Update applies
ring geometry and movement settings. Existing fixtures can be selected by name
and saved individually. These edits update manifests, preserving original IDs.
Music still requires the selected existing screen to be playing in that viewer;
there is no additional player or audio stream. Silence and stale measurements
return to the authored standalone look.

Editing remains subject to DarkRide's domain permissions. MIDI hardware remains
attached to the editing viewer; saved settings and automatic music do not need
that hardware or the owner's viewer to remain connected.

## Verification

`node test-palettes.cjs`, `node test-hall.cjs`, and `node test-browser.cjs` test
actual generated scripts with native mocks and the real desk in Edge. Native
deployment results and remaining checks are recorded separately after testing.
