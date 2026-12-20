# Protocole bot ↔ dashboard (v1)

Deux transports, **même schéma de messages** :

| Transport | Cible | Sens | Usage |
|---|---|---|---|
| `http` | Dashboard Next.js (même VPS) `POST /api/bot/sync` | bot → serveur (lot), réponse = commandes | toujours disponible, aucun port entrant requis |
| `ws` | Cloudflare Worker `wss://<worker>/ws/bot?machine=<id>` | bidirectionnel | temps réel depuis Internet |

Authentification bot : en-tête `Authorization: Bearer <BOT_TOKEN>` (secret partagé, jamais dans le dépôt).

## Enveloppe (bot → serveur)

```json
{ "v": 1, "type": "status", "machine_id": "csb-01", "ts": 1767225600.123, "seq": 42, "data": { } }
```

| `type` | `data` |
|---|---|
| `hello` | `{ "version": "2.0.0", "hostname": "…", "backend": "emulator|redroid|remote", "capabilities": ["tap","swipe","key","text","snapshot"] }` |
| `status` | `{ "status": "waiting_ready|running|paused|recovering|error|offline", "state": "PLAY_WAVE", "screen": "game", "action": "vague 3 (6 cases)", "progress": {"filled": 52, "total": 81, "n": 9, "box": [3,3]}, "speed": {"mode": "adaptive", "tier": "fast", "wave_size": 8}, "ready": true, "paused": false, "first_launch": false }` |
| `device` | `{ "model": "sdk_gphone64_x86_64", "android": "13", "sdk": 33, "resolution": [1080,2340], "dpi": 420, "ram_mb": 2560, "battery": 100, "adb_state": "device", "emulator_state": "booted", "serial": "emulator-5554" }` |
| `stats` | `{ "games_started": 10, "games_completed": 9, "games_failed": 1, "digits_placed": 412, "corrections": 3, "rereads": 7, "waves": 80, "wave_failures": 2, "errors": 1, "total_game_s": 1234.5, "avg_game_s": 137.2, "avg_digit_ms": 610, "uptime_s": 3600, "total_runtime_s": 90000 }` |
| `log` | `{ "level": "INFO", "logger": "bot.runner", "msg": "Grille 9×9 lue", "extra": { } }` |
| `screenshot` | `{ "mime": "image/jpeg", "w": 540, "h": 1170, "src_w": 1080, "src_h": 2340, "b64": "…" }` |
| `config` | `{ "effective": { …arbre complet… }, "hot_reloadable": ["detection","timing","humanize","waves","speed","labels","screens","reading","input"] }` |
| `ack` | `{ "command_id": "17", "ok": true, "error": null }` |

## Commandes (serveur → bot)

```json
{ "id": "17", "type": "set_speed", "payload": { "tier": "adaptive" } }
```

| `type` | `payload` | Effet |
|---|---|---|
| `ready` | `{}` | équivalent `./run.sh ready` |
| `pause` / `resume` | `{}` | pause immédiate (jamais au milieu d'un couple case→chiffre) |
| `set_speed` | `{ "tier": "adaptive|very_slow|slow|medium|fast|very_fast" }` | à chaud |
| `set_config` | `{ "patch": { … } }` | fusion profonde dans `data/config.override.yaml` + rechargement |
| `set_screenshot_interval` | `{ "seconds": 2 }` | 0 = flux coupé |
| `request_screenshot` | `{}` | capture immédiate |
| `tap` | `{ "x": 0.5, "y": 0.4 }` (relatif 0..1) | écran distant |
| `swipe` | `{ "x1":…, "y1":…, "x2":…, "y2":…, "ms": 300 }` | écran distant |
| `key` | `{ "key": "BACK|HOME|APP_SWITCH|ENTER|DEL" }` | écran distant |
| `text` | `{ "text": "mon texte" }` | saisie clavier distante |
| `save_snapshot` | `{}` | sauvegarde du snapshot émulateur `botstate` |

Les commandes d'écran distant sont refusées par le bot quand il joue (`running` et non `paused`) pour éviter tout conflit.

## HTTP — `POST /api/bot/sync`

Requête : `{ "machine_id": "csb-01", "messages": [ <enveloppes> ] }`
Réponse : `{ "ok": true, "commands": [ <commandes> ], "screenshot_interval": 2 }`
Les commandes livrées passent en `delivered`, puis `acked`/`failed` à réception d'un `ack`.

## WebSocket — Worker

- Bot : `GET /ws/bot?machine=<id>` + Bearer → enveloppes en texte JSON ; reçoit `{"type":"command","command":{"id":…,"type":…,"payload":…}}`.
- Interface : `GET /ws/ui` (cookie de session) → reçoit `{"type":"snapshot","machines":[…]}` puis `{"type":"machine","machine":{…}}`, `{"type":"log","machine_id":…,"entry":{…}}`, `{"type":"screenshot","machine_id":…,"b64":…}` ; envoie `{"type":"command","machine_id":…,"command":{"type":…,"payload":…}}`.
- Reconnexion bot : backoff exponentiel 1 s → 60 s, jitter ±20 %, file d'attente bornée (les logs les plus anciens sont abandonnés en premier).
