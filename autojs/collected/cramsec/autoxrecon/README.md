# autoxrecon

Automated reconnaissance tooling built on the [Shodan](https://www.shodan.io/) API.

Given a domain, `autoxrecon` searches Shodan for the hosts indexed under that
domain, collects the unique IPs, and shows each host's details (hostnames,
location, organization, open ports, products, HTTP titles, and TLS/cert info) —
the same information you'd get from running `shodan host <ip>` on each IP by
hand.

This is intentionally a single, small script. More recon components may be
added later, but Shodan host lookups are the only functionality today.

## Requirements

- Python 3.10+
- A Shodan API key

## Setup

```bash
python -m venv .venv
source .venv/bin/activate        # Windows: .venv\Scripts\activate
pip install -r requirements.txt
```

## Configuration

The Shodan API key is resolved in this order:

1. The `SHODAN_API_KEY` environment variable.
2. The `[api] sh_api` value in `autoxrecon.ini`.

`autoxrecon.ini` is git-ignored so the key is never committed. Do not commit
real API keys to source control.

Example `autoxrecon.ini`:

```ini
[api]
sh_api = YOUR_SHODAN_API_KEY
```

## Usage

Look up every Shodan-indexed host for a domain and print the details:

```bash
python autoxrecon.py example.com
```

Emit a JSON array instead (one object per host — pipe-friendly for further
processing):

```bash
python autoxrecon.py --json example.com
```

Use a config file in a non-default location:

```bash
python autoxrecon.py --config /path/to/autoxrecon.ini example.com
```

Progress messages (host counts, per-IP errors) are written to stderr, so stdout
stays clean for piping.

### Notes and limitations

- Discovery uses Shodan's `hostname:<domain>` search, so it only finds hosts
  Shodan has already indexed under that hostname — it is not a DNS resolver.
- Only the first page of search results (~100 matches) is used, which is ample
  for a single organization's domain.
- Vulnerability data depends on your Shodan plan; hosts with none simply show
  an empty list.

## Layout

```
autoxrecon.py    the whole tool (search + host lookup + output)
autoxrecon.ini   local config (git-ignored)
requirements.txt runtime dependency (shodan)
```
