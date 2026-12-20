# DarkRide portable automatic lighting

One desk for saved portable rigs and the established Dance Hall. Lights load
automatically for visitors and continue when the owner logs out. Each visitor's
lights follow the audio buffered by their existing Shufflizer screen, before
personal volume. No second audio stream is opened.

## Install once

With domain edit/rez and ATP upload permission, load:

```js
Script.load("https://raw.githubusercontent.com/judasshuffle/darkride-portable-lighting/main/Install-Auto.js");
```

Or load [Install-Auto.js](./Install-Auto.js) from disk with its sibling files.
It upgrades discovered managed rigs in place, retaining fixture IDs, saves ATP
undo journals, uploads immutable runtime assets and installs the personal desk.
Running it again updates the installation. It creates one hidden registry,
without adding another lighting rig. For a first migration of distant legacy
rigs, visit their area before running; this installation's local deployment
package automatically visits both known rig locations and returns the avatar.

Every rig carries a persistent ATP entity-client script. Visitors using only
DarkRide's default scripts receive local lights automatically. Shared originals
are muted at zero, preserving the layout without duplicate illumination. Local
lights unload on departure and have renewable 12-second expiry leases.

The installer also registers a **personal desk companion** for the installing
viewer. It provides RIGS, the editor and MIDI, and reconnects to saved rigs on
arrival. DarkRide intentionally reserves MIDI for personal scripts; entity
scripts do not request hardware access or launch personal scripts. The companion
activates only against the exact installed registry. It is not needed for
visitors' automatic lighting or for the owner to remain online.

## Edit an existing rig

1. Open **RIGS** and choose the rig by name: **Dance Hall** or **My portable rig**.
2. Live sliders, per-control Auto, palettes, blackout, pause and MIDI save their
   settings in the domain automatically. They require no session rebind or new rig.
3. **Build / Update** stores ring geometry, movement and cookie changes. It reuses
   the selected rig's fixtures. Use New only when creating another rig.
4. **Existing fixtures** selects individual lights by name. Edit its base power,
   colour, position, beam, falloff or cookie and choose **Save this fixture**.

Dance Hall retains its measured layout and Original choreography. Its floor
movers and wall sweeps have separate control banks. All 39 fixtures are listed,
including the 27 steady lights and two audience washes. Pads raise the existing
audience washes smoothly. The hall cannot be reshaped into rings or removed by
the generic Remove button; use Undo to restore its previous installation.

Portable rigs retain two independent circles/ellipses, equal-arc spacing, static /
sweep / orbit movement, local previews, eight-colour palettes, cookies and cookie
rotation, ten local presets and JSON import/export. Individual fixture overrides
remain until a ring layout rebuild deliberately regenerates its layout defaults.
Preview markers disappear on Build, Cancel, close or expiry. Built rigs remain.

Controls use MIDI CC21–28 on channel 1: brightness, beam size, palette position,
tilt, speed, pan, tilt swing and pan spread. Pads use channel 10. Choose the input
on MIDI; pickup prevents jumps. Hardware stays attached to your own viewer.
Manual brightness uses a squared 0–32× gain and a final intensity cap of 512.
Palette and colour changes do not change power. Pause freezes movement;
blackout/pause and saved controls persist through logout until explicitly changed.

Music uses the screen recorded in each rig's manifest. That existing screen must
be playing in the visitor's viewer. Silence, buffering or missing/stale telemetry
ease back to the authored standalone look. Moving to an area without the playing
screen does not start another player. The integration never writes music files,
the SQLite index, the queue or the playback transport.

## Default-scripts-only arrival test

For a strict visitor test, stop the personal desk companion in Running scripts
along with any manually loaded lighting scripts. This console command identifies
and stops only this installation's companion:

```js
ScriptDiscoveryService.stopScript(Settings.getValue("darkride/portable-auto/personalDesk", ""));
```

Leave the domain, return and allow the existing Shufflizer screen to become ready.
The hall should illuminate and react without loading a lighting script. Leave
and return again: illumination should retain the same count and layout. Personal
volume at zero should leave the music response active. On leaving, the local
lights, callbacks and timers should be removed.

Restore the editing desk after that strict test:

```js
ScriptDiscoveryService.loadOneScript(Settings.getValue("darkride/portable-auto/personalDesk", ""));
```

Normal installations retain this personal script for viewer startup. Closing the
viewer normally saves its startup script list. Default-only visitors need none
of these commands. An owner-PC-off visit from a second machine and actual
hardware knob/pad use should be checked separately from local automated tests.

## Undo

Load [Auto-Undo.js](./Auto-Undo.js) in the installed domain. It restores the first
pre-convergence entity snapshots, previous screen script and shared controller,
removes recorded additions and the personal companion, then returns the avatar.
It preserves immutable ATP assets and refuses to delete foreign attachments.
The Dance Hall's earlier auto-light installation has its own original undo
journal; this undo restores that working installation.

## Build and verify

There are no runtime npm dependencies. After editing sources, run:

```text
python build-auto.py
node test-palettes.cjs
node test-hall.cjs
node test-hub.cjs
node test-browser.cjs
```

[CONVERGENCE.md](./CONVERGENCE.md) explains the architecture. Native installation
records and evidence are in [INSTALLATION.md](./INSTALLATION.md). The older
[HANDOVER.md](./HANDOVER.md) describes version 1 and is historical.
