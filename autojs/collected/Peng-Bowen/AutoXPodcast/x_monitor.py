"""Monitor X (Twitter) user profiles for new highlights/posts.

Uses the twikit library to fetch posts from monitored X users.
"""

import asyncio
import json
import logging
import os
from datetime import datetime, timezone

import config
from history import get_processed_ids, mark_seen

logger = logging.getLogger(__name__)

async def _get_client():
    """Initialize and log in to X client using cookies."""
    from twikit import Client
    
    client = Client('en-US')
    
    if not config.X_COOKIES_JSON:
        logger.warning("X_COOKIES_JSON not configured. Monitoring X will likely fail.")
        return None

    try:
        cookies_raw = json.loads(config.X_COOKIES_JSON)
        
        # twikit expects a dict of {name: value}, but EditThisCookie exports a list of dicts.
        # Auto-convert if it's a list.
        if isinstance(cookies_raw, list):
            cookies = {}
            for c in cookies_raw:
                if 'name' in c and 'value' in c:
                    cookies[c['name']] = c['value']
        else:
            cookies = cookies_raw
            
        client.set_cookies(cookies)
        return client
    except Exception as e:
        logger.error("Failed to load X cookies: %s", e)
        return None

async def _fetch_user_highlights(
    username: str,
    client,
    count: int = 5,
    require_media: bool = True,
) -> list[dict]:
    """Fetch the latest posts from an X user's profile."""
    try:
        user = await client.get_user_by_screen_name(username)
        # Fetch from the "Highlights" tab specifically, as requested by the user
        tweets = await client.get_user_highlights_tweets(user.id, count=count)
        
        results = []
        for tweet in tweets:
            # Check if it has media (Video or Audio)
            # Twikit Tweet object has media attribute
            has_video = not require_media
            if require_media and hasattr(tweet, 'media') and tweet.media:
                for m in tweet.media:
                    media_type = (
                        m.get('type') if isinstance(m, dict) else getattr(m, 'type', None)
                    )
                    if media_type in ('video', 'animated_gif'):
                        has_video = True
                        break

            if require_media and not has_video:
                logger.debug("Skipping text-only tweet: %s", tweet.id)
                continue
            
            tweet_id = tweet.id
            results.append({
                "video_id": f"x:{tweet_id}",
                "tweet_id": tweet_id,
                "title": (tweet.text[:100] + "...") if len(tweet.text) > 100 else tweet.text,
                "published_at": tweet.created_at,
                "description": tweet.text,
                "channel": username,
                "source": "x",
                "platform": "x",
                "url": f"https://x.com/{username}/status/{tweet_id}"
            })
        return results
    except Exception as e:
        logger.error("Failed to fetch posts for X user %s: %s", username, e)
        return []

def initialize(mark_existing: bool = True) -> None:
    """First-run setup: mark existing X posts as seen."""
    if not config.X_ENABLED or not config.X_USERS:
        return

    if os.path.exists(config.PROCESSED_VIDEOS_FILE):
        # Already initialized if file exists
        return

    if not mark_existing:
        # Caller explicitly wants to treat latest posts as "new"
        return

    logger.info("X first run — marking existing posts as seen...")
    client = asyncio.run(_get_client())
    if not client:
        return

    for username in config.X_USERS:
        try:
            posts = asyncio.run(_fetch_user_highlights(username, client, count=5))
            for p in posts:
                mark_seen(p["video_id"])
            logger.info("X user %s: marked %d existing post(s) as seen", username, len(posts))
        except Exception:
            logger.exception("Error initializing X user %s", username)

def get_new_videos(include_seen: bool = False) -> list[dict]:
    """Return X posts from monitored users.

    When include_seen is True, the latest posts are returned even if they
    were previously marked as processed.
    """
    if not config.X_ENABLED:
        return []

    if not config.X_USERS:
        logger.debug("X enabled but no users configured")
        return []

    initialize(mark_existing=not include_seen)

    client = asyncio.run(_get_client())
    if not client:
        return []

    processed = set() if include_seen else get_processed_ids()
    all_new = []

    for username in config.X_USERS:
        try:
            posts = asyncio.run(
                _fetch_user_highlights(
                    username,
                    client,
                    require_media=not include_seen,
                )
            )
            new_posts = [p for p in posts if include_seen or p["video_id"] not in processed]
            all_new.extend(new_posts)
            logger.info("X user %s: %d new post(s)", username, len(new_posts))
        except Exception:
            logger.exception("Error checking X user %s", username)

    logger.info("X total: %d new post(s) from %d user(s)", len(all_new), len(config.X_USERS))
    return all_new
