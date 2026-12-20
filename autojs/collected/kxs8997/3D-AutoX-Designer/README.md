# 3D AutoX Designer

A browser-based **autocross course designer** built on a real 3D model of the
Seneca Army Depot runway (Romulus, NY). Place true-to-scale SCCA cones on the
actual terrain, lay out your course, and export the cone positions as **GPS
coordinates** to stake the physical course on-site.

**Live site:** https://kxs8997.github.io/3D-AutoX-Designer/

Everything runs client-side — no backend, no build step. three.js and proj4 load
from a CDN; the terrain is a single glTF model.

## Apps

| Page | What it does |
|------|--------------|
| **Landing** (`index.html`) | Entry point: Free View, Designer, or load a saved course |
| **Course Designer** (`designer.html`) | Place / move / rotate cones, measure, save & export |
| **Site Free View** (`flythrough.html`) | Walk/fly the textured 3D terrain to scout the lot |

## Features

- **True-to-scale SCCA cones** — 18" and 28", standing or laid-down.
- **Direct manipulation** — click to place; drag to move; drag to rotate.
- **Map-style navigation** — left-drag pan, right-drag orbit, wheel zoom-to-cursor; plus a first-person **Drive** mode.
- **Cone list** with click-to-fly-to, and per-cone delete.
- **Measure tool** — drop two points for temporary distance lines in **feet**.
- **Undo / redo**, save/load course as **JSON**.
- **GPS export** — download cone positions as **GeoJSON** and **CSV** (lat/lon + UTM 18N easting/northing, heading, standing/laid state).
- Fast picking via a **BVH** over the ~1M-triangle terrain.

## Keyboard shortcuts

| Key | Action |
|-----|--------|
| `1` / `2` / `3` / `4` | Place / Select / Rotate / Measure tool |
| `L` | Toggle standing / laid-down |
| `,` / `.` | Rotate selection |
| `Delete` | Delete selected cone |
| `Ctrl+Z` / `Ctrl+Shift+Z` | Undo / Redo |
| `Esc` | Deselect / cancel measurement |
| **Drive mode:** `W A S D` move · `Space` / `Shift` up / down · `Esc` exit |

## Data & georeferencing

- Terrain built from **NY State LiDAR** (classified ground) draped with the
  **0.3 m NY orthophoto**.
- Projected in **UTM Zone 18N (EPSG:26918)**; exports convert to **WGS84** lat/lon.
- `georef.json` stores the local→UTM offset so exported coordinates are real-world accurate.

## Run locally

Must be served over http(s) (ES-module imports fail from `file://`):

```bash
python3 -m http.server 8000
# then open http://127.0.0.1:8000
```

## Files

`index.html` · `designer.html` · `flythrough.html` · `runway_terrain.glb` (terrain) · `georef.json` (georeference) · `.nojekyll`
