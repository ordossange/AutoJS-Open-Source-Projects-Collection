#!/usr/bin/env python3
"""autoxrecon — find a domain's Shodan-indexed IPs and show each host's details.

Given a domain, this searches Shodan for hosts whose hostname matches it
(``hostname:<domain>``), collects the unique IPs, then runs a Shodan host
lookup on each one. By default the results are printed in the same layout as
``shodan host <ip>``; pass ``--json`` for a structured, pipe-friendly dump.

The Shodan API key is read from the ``SHODAN_API_KEY`` environment variable,
falling back to ``[api] sh_api`` in ``autoxrecon.ini`` (git-ignored so the key
is never committed).
"""

from __future__ import annotations

import argparse
import json
import os
import sys
from configparser import ConfigParser
from pathlib import Path

import shodan

DEFAULT_CONFIG = "autoxrecon.ini"
ENV_VAR = "SHODAN_API_KEY"


def load_api_key(config_path: str) -> str:
    """Return the Shodan API key from the environment or the ini file.

    The key value itself is never printed; only its absence is reported.
    """
    key = os.environ.get(ENV_VAR)
    if key:
        return key.strip()

    path = Path(config_path)
    if path.is_file():
        parser = ConfigParser()
        parser.read(path)
        key = parser.get("api", "sh_api", fallback="").strip()
        if key:
            return key

    raise SystemExit(
        f"No Shodan API key found. Set the {ENV_VAR} environment variable "
        f"or add an [api] sh_api entry to {config_path}."
    )


def find_ips(api: shodan.Shodan, domain: str) -> list[str]:
    """Return the unique IPs Shodan has indexed under ``hostname:<domain>``.

    Order is preserved from the search results. Only the first page (~100
    matches) is returned, which is plenty for a single organization's domain.
    """
    result = api.search(f"hostname:{domain}")
    ips: list[str] = []
    for match in result.get("matches", []):
        ip = match.get("ip_str")
        if ip and ip not in ips:
            ips.append(ip)
    return ips


def format_host(host: dict) -> str:
    """Render a Shodan host dict in the ``shodan host`` pretty layout."""
    lines = [host.get("ip_str", "")]
    if host.get("hostnames"):
        lines.append("{:25s}{}".format("Hostnames:", ";".join(host["hostnames"])))
    if host.get("city"):
        lines.append("{:25s}{}".format("City:", host["city"]))
    if host.get("country_name"):
        lines.append("{:25s}{}".format("Country:", host["country_name"]))
    if host.get("os"):
        lines.append("{:25s}{}".format("Operating System:", host["os"]))
    if host.get("org"):
        lines.append("{:25s}{}".format("Organization:", host["org"]))
    if host.get("last_update"):
        lines.append("{:25s}{}".format("Updated:", host["last_update"]))
    lines.append("{:25s}{}".format("Number of open ports:", len(host.get("ports", []))))

    vulns = [v for v in host.get("vulns", []) if not v.startswith("!")]
    if vulns:
        lines.append("{:25s}{}".format("Vulnerabilities:", "\t".join(vulns)))

    lines.append("")
    lines.append("Ports:")
    for banner in sorted(host.get("data", []), key=lambda b: b.get("port", 0)):
        product = banner.get("product") or ""
        version = "({})".format(banner["version"]) if banner.get("version") else ""
        transport = banner.get("transport", "")
        lines.append(
            "{:>7d}/{} {} {}".format(banner.get("port", 0), transport, product, version)
        )

        http = banner.get("http") or {}
        if http.get("title"):
            lines.append("\t|-- HTTP title: {}".format(http["title"]))

        ssl = banner.get("ssl") or {}
        cert = ssl.get("cert") or {}
        if cert.get("issuer"):
            issuer = ", ".join(f"{k}={v}" for k, v in cert["issuer"].items())
            lines.append("\t|-- Cert Issuer: {}".format(issuer))
        if cert.get("subject"):
            subject = ", ".join(f"{k}={v}" for k, v in cert["subject"].items())
            lines.append("\t|-- Cert Subject: {}".format(subject))
        if ssl.get("versions"):
            # Shodan lists disabled protocols with a leading "-" (e.g.
            # -TLSv1.1); the pretty view shows them all, so we do too.
            lines.append(
                "\t|-- SSL Versions: {}".format(", ".join(sorted(ssl["versions"])))
            )

    return "\n".join(lines)


def host_to_dict(host: dict) -> dict:
    """Trim a Shodan host dict down to the fields the text view shows."""
    return {
        "ip": host.get("ip_str"),
        "hostnames": host.get("hostnames", []),
        "city": host.get("city"),
        "country": host.get("country_name"),
        "os": host.get("os"),
        "org": host.get("org"),
        "updated": host.get("last_update"),
        "open_ports": len(host.get("ports", [])),
        "vulns": [v for v in host.get("vulns", []) if not v.startswith("!")],
        "ports": [
            {
                "port": b.get("port"),
                "transport": b.get("transport"),
                "product": b.get("product"),
                "version": b.get("version"),
                "http_title": (b.get("http") or {}).get("title"),
                "cert_issuer": ((b.get("ssl") or {}).get("cert") or {}).get("issuer"),
                "cert_subject": ((b.get("ssl") or {}).get("cert") or {}).get("subject"),
                "ssl_versions": (b.get("ssl") or {}).get("versions"),
            }
            for b in sorted(host.get("data", []), key=lambda b: b.get("port", 0))
        ],
    }


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(
        prog="autoxrecon",
        description="Find a domain's Shodan-indexed IPs and show each host's details.",
    )
    parser.add_argument("domain", help="Domain to search for, e.g. example.com")
    parser.add_argument(
        "--config",
        default=DEFAULT_CONFIG,
        help=f"Path to the ini config file (default: {DEFAULT_CONFIG}).",
    )
    parser.add_argument(
        "--json",
        action="store_true",
        help="Emit a JSON array of hosts instead of the text layout.",
    )
    args = parser.parse_args(argv)

    api = shodan.Shodan(load_api_key(args.config))

    try:
        ips = find_ips(api, args.domain)
    except shodan.APIError as exc:
        raise SystemExit(f"Shodan search failed: {exc}")

    if not ips:
        print(f"No Shodan-indexed hosts found for {args.domain}.", file=sys.stderr)
        return 0

    print(f"Found {len(ips)} host(s) for {args.domain}", file=sys.stderr)

    hosts = []
    for ip in ips:
        try:
            hosts.append(api.host(ip))
        except shodan.APIError as exc:
            print(f"Host lookup failed for {ip}: {exc}", file=sys.stderr)

    if args.json:
        print(json.dumps([host_to_dict(h) for h in hosts], indent=2))
    else:
        for i, host in enumerate(hosts):
            if i:
                print()
            print(format_host(host))

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
