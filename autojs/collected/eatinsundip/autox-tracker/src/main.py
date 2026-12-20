import logging
import os
import time

import schedule

from scraper import login, get_registered_events, get_registrants
from notifier import send_registration_notification
from state import load_state, save_state, get_new_registrants

logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s [%(levelname)s] %(name)s: %(message)s",
)
logger = logging.getLogger(__name__)

MSR_USERNAME = os.environ["MSR_USERNAME"]
MSR_PASSWORD = os.environ["MSR_PASSWORD"]
DISCORD_WEBHOOK_URL = os.environ["DISCORD_WEBHOOK_URL"]
CHECK_INTERVAL_HOURS = int(os.environ.get("CHECK_INTERVAL_HOURS", "6"))
STATE_PATH = os.environ.get("STATE_PATH", "/config/state.json")


def run_check(seed_only: bool = False) -> None:
    """Run one full check cycle.

    If seed_only=True, update state but do not send Discord notifications.
    Used on first run to avoid flooding Discord with existing registrants.
    """
    logger.info("Starting registration check cycle")
    try:
        session = login(MSR_USERNAME, MSR_PASSWORD)
    except Exception as e:
        logger.error(f"Login failed, skipping cycle: {e}")
        return

    events = []
    try:
        events = get_registered_events(session)
    except Exception as e:
        logger.error(f"Failed to fetch registered events: {e}")
        return

    state = load_state(STATE_PATH)
    state_updated = False

    for event in events:
        try:
            registrants = get_registrants(session, event)
        except Exception as e:
            logger.warning(f"Failed to fetch registrants for {event['name']}: {e}")
            continue

        new_registrants = get_new_registrants(event["id"], registrants, state)

        if not seed_only:
            for registrant in new_registrants:
                try:
                    send_registration_notification(
                        webhook_url=DISCORD_WEBHOOK_URL,
                        event_name=event["name"],
                        event_date=event["date"],
                        event_url=event["url"],
                        registrant=registrant,
                    )
                    logger.info(f"Notified: {registrant['name']} → {event['name']}")
                except Exception as e:
                    logger.error(f"Failed to notify for {registrant['name']}: {e}")
                    # Do not update state for this registrant — retry next cycle
                    registrants = [r for r in registrants if r["id"] != registrant["id"]]

        # Update state with successfully processed registrants
        state[event["id"]] = [r["id"] for r in registrants]
        state_updated = True

    if state_updated:
        save_state(state, STATE_PATH)

    if seed_only:
        logger.info("First run complete — state seeded, no notifications sent")
    else:
        logger.info("Check cycle complete")


def main():
    logger.info(f"AutoX Tracker starting — checking every {CHECK_INTERVAL_HOURS} hours")

    # First run: seed state without notifying
    run_check(seed_only=True)

    # Schedule recurring checks
    schedule.every(CHECK_INTERVAL_HOURS).hours.do(run_check)

    while True:
        schedule.run_pending()
        time.sleep(60)


if __name__ == "__main__":
    main()
