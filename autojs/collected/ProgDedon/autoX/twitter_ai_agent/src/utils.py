"""
Twitter AI Agent - Utility Functions

Provides helper functions for the application.
"""

import re
from typing import List, Optional

def validate_tweet_length(text: str) -> bool:
    """Validate if tweet is within 280 characters"""
    return len(text.strip()) <= 280

def validate_api_key(key: str) -> bool:
    """Validate API key format"""
    return bool(key) and len(key) > 10

def extract_hashtags(text: str) -> List[str]:
    """Extract hashtags from text"""
    return re.findall(r'#\w+', text)

def extract_mentions(text: str) -> List[str]:
    """Extract mentions from text"""
    return re.findall(r'@\w+', text)

def truncate_text(text: str, max_length: int = 280) -> str:
    """Truncate text to max length"""
    if len(text) <= max_length:
        return text
    return text[:max_length-3] + "..."

def clean_text(text: str) -> str:
    """Clean text for posting"""
    # Remove extra whitespace
    text = ' '.join(text.split())
    # Remove special characters but keep mentions and hashtags
    text = re.sub(r'[^\w\s@#]', '', text)
    return text.strip()

def is_valid_username(username: str) -> bool:
    """Validate Twitter username format"""
    return bool(re.match(r'^[a-zA-Z0-9_]{1,15}$', username))

def format_tweet_stats(retweets: int, likes: int) -> str:
    """Format tweet statistics for display"""
    if retweets >= 1000000:
        rt_str = f"{retweets/1000000:.1f}M"
    elif retweets >= 1000:
        rt_str = f"{retweets/1000:.1f}K"
    else:
        rt_str = str(retweets)
    
    if likes >= 1000000:
        l_str = f"{likes/1000000:.1f}M"
    elif likes >= 1000:
        l_str = f"{likes/1000:.1f}K"
    else:
        l_str = str(likes)
    
    return f"♻️ {rt_str} ❤️ {l_str}"

def extract_tweet_id_from_url(url: str) -> Optional[str]:
    """Extract tweet ID from Twitter post URL"""
    # Pattern: https://twitter.com/username/status/1234567890
    # or: https://x.com/username/status/1234567890
    pattern = r'(?:twitter\.com|x\.com)/\w+/status/(\d+)'
    match = re.search(pattern, url)
    if match:
        return match.group(1)
    return None

def validate_twitter_link(url: str) -> bool:
    """Validate if URL is a valid Twitter post link"""
    return bool(extract_tweet_id_from_url(url))

def log_action(action: str, details: str = "") -> None:
    """Log action for debugging"""
    from datetime import datetime
    timestamp = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    message = f"[{timestamp}] {action}"
    if details:
        message += f": {details}"
    print(message)
