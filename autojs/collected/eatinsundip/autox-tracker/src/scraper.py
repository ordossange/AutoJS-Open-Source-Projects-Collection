import logging
import re
from datetime import datetime

import requests
from bs4 import BeautifulSoup

logger = logging.getLogger(__name__)

BASE_URL = "https://www.motorsportreg.com"
LOGIN_API = f"{BASE_URL}/api/auth/login"
DASHBOARD_URL = f"{BASE_URL}/index.cfm/event/dashboard"
TIMEOUT = 30


def login(username: str, password: str) -> requests.Session:
    """Log into motorsportreg.com via the JSON API and return an authenticated session."""
    session = requests.Session()
    session.headers.update({
        "User-Agent": "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36",
        "Accept": "application/json",
        "Content-Type": "application/json",
    })

    resp = session.post(LOGIN_API, json={"email": username, "password": password}, timeout=TIMEOUT)
    resp.raise_for_status()

    if resp.status_code != 200 or "session" not in resp.json():
        raise RuntimeError("Login failed — check MSR_USERNAME and MSR_PASSWORD")

    logger.info("Successfully logged into motorsportreg.com")
    return session


def get_registered_events(session: requests.Session) -> list:
    """Return list of upcoming events the user is registered for.

    Each event dict: {id, name, date, url, entry_list_url}
    """
    session.headers.update({"Accept": "text/html"})
    resp = session.get(DASHBOARD_URL, timeout=TIMEOUT)
    resp.raise_for_status()
    soup = BeautifulSoup(resp.text, "lxml")

    events = []
    seen_ids = set()
    today = datetime.today().date()

    for link in soup.select("a[href*='event.status']"):
        href = link.get("href", "")
        uid_match = re.search(r"uidEvent/([A-F0-9\-]+)", href, re.IGNORECASE)
        if not uid_match:
            continue
        event_id = uid_match.group(1)
        if event_id in seen_ids:
            continue
        seen_ids.add(event_id)

        # Find event name — look for sibling/parent link with event.dashboard
        name = "Unknown Event"
        event_date = "Unknown"
        dashboard_link = soup.select_one(f"a[href*='event.dashboard'][href*='{event_id}']")
        if dashboard_link:
            name = dashboard_link.get_text(strip=True)

        entry_list_url = f"{BASE_URL}/index.cfm/event/event.status/uidEvent/{event_id}"
        events.append({
            "id": event_id,
            "name": name,
            "date": event_date,
            "url": f"{BASE_URL}/index.cfm/event/event.dashboard/uidEvent/{event_id}",
            "entry_list_url": entry_list_url,
        })

    logger.info(f"Found {len(events)} registered events")
    return events


def get_registrants(session: requests.Session, event: dict) -> list:
    """Return list of registrants for a given event.

    Each registrant dict: {id, name, car_class, car_number, year, make, model,
                           hometown, sponsor, photo_url, driver_photo_url}
    """
    resp = session.get(event["entry_list_url"], timeout=TIMEOUT)
    resp.raise_for_status()
    soup = BeautifulSoup(resp.text, "lxml")

    registrants = []
    for row in soup.select("table tbody tr"):
        cells = row.find_all("td")
        if len(cells) < 3:
            continue

        try:
            # Car number is first cell
            car_number = cells[0].get_text(strip=True)

            # Name cell — strip out any icon/badge text
            name_cell = cells[1]
            name = name_cell.get_text(strip=True)
            # Clean up single-letter prefixes like "T" (tour) or "R" (rookie)
            name = re.sub(r"^[A-Z]\s+", "", name).strip()

            # Class
            car_class = cells[2].get_text(strip=True) if len(cells) > 2 else ""

            # Vehicle — "2021 Porsche GTS" format
            vehicle_text = cells[3].get_text(strip=True) if len(cells) > 3 else ""
            year, make, model = "", "", ""
            vehicle_match = re.match(r"(\d{4})\s+(\S+)\s+(.*)", vehicle_text)
            if vehicle_match:
                year = vehicle_match.group(1)
                make = vehicle_match.group(2)
                model = vehicle_match.group(3)

            hometown = cells[4].get_text(strip=True) if len(cells) > 4 else ""
            sponsor = cells[5].get_text(strip=True) if len(cells) > 5 else ""

            # Photos — images in row (car photo first, driver photo second if present)
            imgs = row.find_all("img")
            car_photo_url = imgs[0]["src"] if len(imgs) > 0 else None
            driver_photo_url = imgs[1]["src"] if len(imgs) > 1 else None

            # Unique ID: car_number + sanitized name
            reg_id = f"{car_number}_{re.sub(r'[^a-z0-9]', '', name.lower())}"

            if not name or name == "#":
                continue

            registrants.append({
                "id": reg_id,
                "name": name,
                "car_class": car_class,
                "car_number": car_number,
                "year": year,
                "make": make,
                "model": model,
                "hometown": hometown,
                "sponsor": sponsor,
                "photo_url": car_photo_url,
                "driver_photo_url": driver_photo_url,
            })
        except Exception as e:
            logger.warning(f"Failed to parse registrant row: {e}")
            continue

    logger.info(f"Found {len(registrants)} registrants for {event['name']}")
    return registrants
