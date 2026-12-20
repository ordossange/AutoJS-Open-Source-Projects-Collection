import os
import time
import random
import string
import asyncio
import logging
import hashlib
import json
import aiohttp
from datetime import datetime, timedelta
from typing import Dict, List, Optional, Any, Union
from telethon.tl.types import User, Channel, Message
from telethon.errors import FloodWaitError, ChannelPrivateError

from config import API_BASE_URL, API_ID_PARAM, ADS_ENABLED, ADS_URL, ADS_TIMEOUT
from telethon import Button

logger = logging.getLogger(__name__)

class RateLimiter:
    """Rate limiter for user actions"""
    
    def __init__(self, cooldown: float = 1.0):
        self.cooldown = cooldown
        self.user_last_action: Dict[int, float] = {}
    
    def check(self, user_id: int) -> bool:
        """Check if user can perform action"""
        current_time = time.time()
        if user_id in self.user_last_action:
            if current_time - self.user_last_action[user_id] < self.cooldown:
                return False
        self.user_last_action[user_id] = current_time
        return True

class Cache:
    """Simple in-memory cache with optional Redis backend"""
    
    def __init__(self, redis_client=None):
        self.redis_client = redis_client
        self.memory_cache = {}
    
    def get(self, key: str) -> Optional[Any]:
        """Get value from cache"""
        if self.redis_client:
            try:
                value = self.redis_client.get(key)
                if value:
                    return json.loads(value)
            except:
                pass
        return self.memory_cache.get(key)
    
    def set(self, key: str, value: Any, expire: int = 3600) -> bool:
        """Set value in cache"""
        if self.redis_client:
            try:
                return self.redis_client.setex(key, expire, json.dumps(value))
            except:
                pass
        self.memory_cache[key] = value
        return True
    
    def delete(self, key: str) -> bool:
        """Delete value from cache"""
        if self.redis_client:
            try:
                return self.redis_client.delete(key)
            except:
                pass
        if key in self.memory_cache:
            del self.memory_cache[key]
        return True

class APIClient:
    """Client for interacting with external API"""
    
    def __init__(self, base_url: str = None, api_id: str = None):
        self.base_url = base_url or API_BASE_URL
        self.api_id = api_id or API_ID_PARAM
        self.session = None
    
    async def __aenter__(self):
        self.session = aiohttp.ClientSession()
        return self
    
    async def __aexit__(self, exc_type, exc_val, exc_tb):
        if self.session:
            await self.session.close()
    
    async def add_user(self, user_id: int) -> bool:
        """Add user to API"""
        if not self.session:
            self.session = aiohttp.ClientSession()
        
        try:
            url = f"{self.base_url}?id={self.api_id}&action=addUser&user={user_id}"
            async with self.session.get(url, timeout=10) as response:
                if response.status == 200:
                    logger.info(f"User {user_id} added to API successfully")
                    return True
                else:
                    logger.error(f"Failed to add user {user_id} to API: {response.status}")
                    return False
        except Exception as e:
            logger.error(f"Error adding user {user_id} to API: {e}")
            return False
    
    async def update_user(self, user_id: int) -> bool:
        """Update user status in API"""
        if not self.session:
            self.session = aiohttp.ClientSession()
        
        try:
            url = f"{self.base_url}?id={self.api_id}&action=Update&user={user_id}"
            async with self.session.get(url, timeout=10) as response:
                if response.status == 200:
                    logger.info(f"User {user_id} updated in API successfully")
                    return True
                else:
                    logger.error(f"Failed to update user {user_id} in API: {response.status}")
                    return False
        except Exception as e:
            logger.error(f"Error updating user {user_id} in API: {e}")
            return False

async def api_add_user(user_id: int) -> bool:
    """Add user to API"""
    try:
        async with APIClient() as api:
            return await api.add_user(user_id)
    except Exception as e:
        logger.error(f"Error in api_add_user: {e}")
        return False

async def api_update_user(user_id: int) -> bool:
    """Update user status in API"""
    try:
        async with APIClient() as api:
            return await api.update_user(user_id)
    except Exception as e:
        logger.error(f"Error in api_update_user: {e}")
        return False

def generate_random_string(length: int = 10) -> str:
    """Generate random string"""
    return ''.join(random.choices(string.ascii_letters + string.digits, k=length))

def generate_session_key(user_id: int) -> str:
    """Generate session key for user"""
    timestamp = str(int(time.time()))
    return hashlib.md5(f"{user_id}{timestamp}".encode()).hexdigest()

def format_bytes(bytes_value: int) -> str:
    """Format bytes to human readable format"""
    if bytes_value < 1024:
        return f"{bytes_value} B"
    elif bytes_value < 1024 * 1024:
        return f"{bytes_value / 1024:.2f} KB"
    elif bytes_value < 1024 * 1024 * 1024:
        return f"{bytes_value / (1024 * 1024):.2f} MB"
    else:
        return f"{bytes_value / (1024 * 1024 * 1024):.2f} GB"

def format_duration(seconds: int) -> str:
    """Format seconds to human readable duration"""
    if seconds < 60:
        return f"{seconds} seconds"
    elif seconds < 3600:
        return f"{seconds // 60} minutes"
    elif seconds < 86400:
        return f"{seconds // 3600} hours"
    else:
        return f"{seconds // 86400} days"

def format_number(number: int) -> str:
    """Format number with commas"""
    return "{:,}".format(number)

def truncate_text(text: str, max_length: int = 100) -> str:
    """Truncate text to maximum length"""
    if len(text) <= max_length:
        return text
    return text[:max_length-3] + "..."

def escape_markdown(text: str) -> str:
    """Escape markdown special characters"""
    escape_chars = ['_', '*', '[', ']', '(', ')', '~', '`', '>', '#', '+', '-', '=', '|', '{', '}', '.', '!']
    for char in escape_chars:
        text = text.replace(char, f'\\{char}')
    return text

def extract_urls(text: str) -> List[str]:
    """Extract URLs from text"""
    import re
    url_pattern = re.compile(r'http[s]?://(?:[a-zA-Z]|[0-9]|[$-_@.&+]|[!*\\(\\),]|(?:%[0-9a-fA-F][0-9a-fA-F]))+')
    return url_pattern.findall(text)

def extract_usernames(text: str) -> List[str]:
    """Extract usernames from text"""
    import re
    username_pattern = re.compile(r'@([a-zA-Z0-9_]{5,})')
    return username_pattern.findall(text)

def is_valid_phone_number(phone: str) -> bool:
    """Check if phone number is valid"""
    import re
    pattern = r'^\+[0-9]{10,15}$'
    return bool(re.match(pattern, phone))

def is_valid_username(username: str) -> bool:
    """Check if username is valid"""
    import re
    pattern = r'^[a-zA-Z0-9_]{5,}$'
    return bool(re.match(pattern, username))

def calculate_age(birth_date: str) -> int:
    """Calculate age from birth date"""
    try:
        birth = datetime.strptime(birth_date, "%Y-%m-%d")
        today = datetime.now()
        age = today.year - birth.year - ((today.month, today.day) < (birth.month, birth.day))
        return age
    except:
        return 0

def time_ago(timestamp: str) -> str:
    """Calculate time ago from timestamp"""
    try:
        time_format = "%Y-%m-%d %H:%M:%S"
        if 'T' in timestamp:
            time_format = "%Y-%m-%dT%H:%M:%S"
        
        past_time = datetime.strptime(timestamp, time_format)
        current_time = datetime.now()
        
        difference = current_time - past_time
        
        if difference.days > 0:
            return f"{difference.days} days ago"
        elif difference.seconds > 3600:
            hours = difference.seconds // 3600
            return f"{hours} hours ago"
        elif difference.seconds > 60:
            minutes = difference.seconds // 60
            return f"{minutes} minutes ago"
        else:
            return "Just now"
    except:
        return "Unknown"

async def safe_send_message(client, user_id: int, message: str, **kwargs) -> bool:
    """Safely send message with error handling"""
    try:
        await client.send_message(user_id, message, **kwargs)
        return True
    except FloodWaitError as e:
        logger.warning(f"Flood wait for user {user_id}: {e.seconds} seconds")
        await asyncio.sleep(e.seconds)
        return await safe_send_message(client, user_id, message, **kwargs)
    except Exception as e:
        logger.error(f"Error sending message to {user_id}: {e}")
        return False

async def safe_send_file(client, user_id: int, file, caption: str = None, **kwargs) -> bool:
    """Safely send file with error handling"""
    try:
        await client.send_file(user_id, file, caption=caption, **kwargs)
        return True
    except FloodWaitError as e:
        logger.warning(f"Flood wait for user {user_id}: {e.seconds} seconds")
        await asyncio.sleep(e.seconds)
        return await safe_send_file(client, user_id, file, caption, **kwargs)
    except Exception as e:
        logger.error(f"Error sending file to {user_id}: {e}")
        return False

async def get_user_info(client, user_id: int) -> Optional[Dict]:
    """Get user information"""
    try:
        user = await client.get_entity(user_id)
        return {
            'id': user.id,
            'first_name': user.first_name,
            'last_name': user.last_name,
            'username': user.username,
            'phone': getattr(user, 'phone', None),
            'verified': getattr(user, 'verified', False),
            'premium': getattr(user, 'premium', False),
            'bot': getattr(user, 'bot', False)
        }
    except Exception as e:
        logger.error(f"Error getting user info for {user_id}: {e}")
        return None

async def get_channel_info(client, channel_id: int) -> Optional[Dict]:
    """Get channel information"""
    try:
        channel = await client.get_entity(channel_id)
        return {
            'id': channel.id,
            'title': channel.title,
            'username': getattr(channel, 'username', None),
            'type': 'channel' if getattr(channel, 'broadcast', False) else 'supergroup',
            'participants_count': getattr(channel, 'participants_count', 0),
            'verified': getattr(channel, 'verified', False),
            'restricted': getattr(channel, 'restricted', False)
        }
    except Exception as e:
        logger.error(f"Error getting channel info for {channel_id}: {e}")
        return None

async def get_user_channels(client, user_id: int, limit: int = 30) -> List[Dict]:
    """Get user's channels with caching"""
    try:
        dialogs = await client.get_dialogs(limit=limit)
        
        channels = []
        for dialog in dialogs:
            if hasattr(dialog, 'entity') and dialog.entity:
                entity = dialog.entity
                if hasattr(entity, 'title') and entity.title:
                    # Check if it's a channel or supergroup
                    is_channel = hasattr(entity, 'broadcast') and entity.broadcast
                    is_supergroup = hasattr(entity, 'megagroup') and entity.megagroup
                    
                    if is_channel or is_supergroup:
                        channels.append({
                            'id': entity.id,
                            'name': entity.title,
                            'username': getattr(entity, 'username', None),
                            'participants_count': getattr(entity, 'participants_count', 0),
                            'type': 'channel' if is_channel else 'supergroup'
                        })
        
        return channels[:10]  # Return top 10 channels
    except Exception as e:
        logger.error(f"Error getting user channels: {e}")
        return []

def create_progress_bar(current: int, total: int, length: int = 10) -> str:
    """Create a progress bar"""
    if total == 0:
        return "[░░░░░░░░░░] 0%"
    
    filled = int(length * current / total)
    bar = "█" * filled + "░" * (length - filled)
    percentage = int(100 * current / total)
    return f"[{bar}] {percentage}%"

def create_stats_chart(data: Dict[str, int], title: str = "Statistics") -> str:
    """Create a simple text chart from data"""
    if not data:
        return f"📊 {title}\n\nNo data available."
    
    max_value = max(data.values()) if data else 1
    chart = f"📊 {title}\n\n"
    
    for key, value in data.items():
        bar_length = int(20 * value / max_value) if max_value > 0 else 0
        bar = "█" * bar_length
        chart += f"{key}: {bar} {value}\n"
    
    return chart

def create_table(headers: List[str], rows: List[List[str]]) -> str:
    """Create a simple text table"""
    if not rows:
        return "No data available."
    
    # Calculate column widths
    col_widths = [len(header) for header in headers]
    for row in rows:
        for i, cell in enumerate(row):
            if i < len(col_widths):
                col_widths[i] = max(col_widths[i], len(str(cell)))
    
    # Create table
    table = ""
    
    # Header row
    header_row = "│ "
    for i, header in enumerate(headers):
        header_row += f"{header.ljust(col_widths[i])} │ "
    table += header_row + "\n"
    
    # Separator row
    separator_row = "├─"
    for width in col_widths:
        separator_row += "─" * width + "─┼─"
    separator_row = separator_row[:-2] + "┤\n"
    table += separator_row
    
    # Data rows
    for row in rows:
        data_row = "│ "
        for i, cell in enumerate(row):
            if i < len(col_widths):
                data_row += f"{str(cell).ljust(col_widths[i])} │ "
        table += data_row + "\n"
    
    return table

def parse_time_string(time_str: str) -> Optional[datetime]:
    """Parse time string to datetime"""
    formats = [
        "%Y-%m-%d %H:%M:%S",
        "%Y-%m-%d %H:%M",
        "%Y-%m-%d",
        "%H:%M:%S",
        "%H:%M"
    ]
    
    for fmt in formats:
        try:
            return datetime.strptime(time_str, fmt)
        except ValueError:
            continue
    
    return None

def calculate_next_run_time(interval: str) -> Optional[datetime]:
    """Calculate next run time from interval string"""
    now = datetime.now()
    
    if interval.endswith('m'):
        minutes = int(interval[:-1])
        return now + timedelta(minutes=minutes)
    elif interval.endswith('h'):
        hours = int(interval[:-1])
        return now + timedelta(hours=hours)
    elif interval.endswith('d'):
        days = int(interval[:-1])
        return now + timedelta(days=days)
    elif interval == 'daily':
        return now.replace(hour=9, minute=0, second=0, microsecond=0) + timedelta(days=1)
    elif interval == 'weekly':
        return now + timedelta(weeks=1)
    elif interval == 'monthly':
        return now + timedelta(days=30)
    
    return None

def validate_api_credentials(api_id: int, api_hash: str) -> bool:
    """Validate API credentials"""
    if not isinstance(api_id, int) or api_id <= 0:
        return False
    
    if not isinstance(api_hash, str) or len(api_hash) != 32:
        return False
    
    return True

def validate_bot_token(token: str) -> bool:
    """Validate bot token"""
    if not isinstance(token, str):
        return False
    
    parts = token.split(':')
    if len(parts) != 2:
        return False
    
    try:
        int(parts[0])
        if len(parts[1]) < 20:
            return False
        return True
    except:
        return False

def generate_backup_filename() -> str:
    """Generate backup filename with timestamp"""
    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
    return f"bot_data_backup_{timestamp}.db"

def extract_message_info(message: Message) -> Dict:
    """Extract information from a message"""
    info = {
        'id': message.id,
        'date': message.date.isoformat() if message.date else None,
        'text': message.text or "",
        'has_media': bool(message.media),
        'message_type': 'text'
    }
    
    if message.media:
        if hasattr(message.media, 'photo'):
            info['message_type'] = 'photo'
        elif hasattr(message.media, 'document'):
            info['message_type'] = 'document'
        elif hasattr(message.media, 'video'):
            info['message_type'] = 'video'
        elif hasattr(message.media, 'audio'):
            info['message_type'] = 'audio'
        elif hasattr(message.media, 'voice'):
            info['message_type'] = 'voice'
        elif hasattr(message.media, 'video_note'):
            info['message_type'] = 'video_note'
        elif hasattr(message.media, 'sticker'):
            info['message_type'] = 'sticker'
        elif hasattr(message.media, 'animation'):
            info['message_type'] = 'animation'
    
    return info

def process_message_text(text: str, replacements: Dict[str, str], 
                        remove_usernames: bool = False, 
                        remove_links: bool = False) -> str:
    """Process message text with replacements and filters"""
    if not text:
        return ""
    
    # Apply word replacements
    for original, replacement in replacements.items():
        text = text.replace(original, replacement)
    
    # Remove usernames if requested
    if remove_usernames:
        usernames = extract_usernames(text)
        for username in usernames:
            text = text.replace(f"@{username}", "")
    
    # Remove links if requested
    if remove_links:
        urls = extract_urls(text)
        for url in urls:
            text = text.replace(url, "")
    
    return text.strip()

def create_user_report(user_id: int, report_type: str, message: str) -> Dict:
    """Create a user report dictionary"""
    return {
        'user_id': user_id,
        'report_type': report_type,
        'message': message,
        'timestamp': datetime.now().isoformat(),
        'status': 'pending'
    }

def create_broadcast_report(admin_id: int, broadcast_type: str, message: str, 
                           total_recipients: int, success_count: int, 
                           error_count: int) -> Dict:
    """Create a broadcast report dictionary"""
    return {
        'admin_id': admin_id,
        'broadcast_type': broadcast_type,
        'message': message,
        'total_recipients': total_recipients,
        'success_count': success_count,
        'error_count': error_count,
        'success_rate': (success_count / total_recipients * 100) if total_recipients > 0 else 0,
        'timestamp': datetime.now().isoformat()
    }

def format_user_info(user_info: Dict) -> str:
    """Format user information for display"""
    if not user_info:
        return "User information not available."
    
    info = f"👤 **User Information**\n\n"
    info += f"**ID:** {user_info.get('id', 'N/A')}\n"
    info += f"**Name:** {user_info.get('first_name', '')} {user_info.get('last_name', '')}\n"
    
    if user_info.get('username'):
        info += f"**Username:** @{user_info['username']}\n"
    
    if user_info.get('phone'):
        info += f"**Phone:** {user_info['phone']}\n"
    
    badges = []
    if user_info.get('verified'):
        badges.append("✅ Verified")
    if user_info.get('premium'):
        badges.append("⭐ Premium")
    if user_info.get('bot'):
        badges.append("🤖 Bot")
    
    if badges:
        info += f"**Badges:** {' '.join(badges)}\n"
    
    return info

def format_channel_info(channel_info: Dict) -> str:
    """Format channel information for display"""
    if not channel_info:
        return "Channel information not available."
    
    info = f"📢 **Channel Information**\n\n"
    info += f"**ID:** {channel_info.get('id', 'N/A')}\n"
    info += f"**Name:** {channel_info.get('name', 'N/A')}\n"
    info += f"**Type:** {channel_info.get('type', 'N/A')}\n"
    
    if channel_info.get('username'):
        info += f"**Username:** @{channel_info['username']}\n"
    
    if channel_info.get('participants_count'):
        info += f"**Members:** {format_number(channel_info['participants_count'])}\n"
    
    badges = []
    if channel_info.get('verified'):
        badges.append("✅ Verified")
    if channel_info.get('restricted'):
        badges.append("🔒 Restricted")
    
    if badges:
        info += f"**Status:** {' '.join(badges)}\n"
    
    return info

def create_error_report(error: Exception, context: str = "") -> Dict:
    """Create an error report dictionary"""
    return {
        'error_type': type(error).__name__,
        'error_message': str(error),
        'context': context,
        'timestamp': datetime.now().isoformat()
    }

def log_error(error: Exception, context: str = ""):
    """Log error with context"""
    error_report = create_error_report(error, context)
    logger.error(f"Error in {context}: {error_report['error_type']}: {error_report['error_message']}")

async def show_ads(client, user_id: int) -> bool:
    """Show ads to user"""
    if not ADS_ENABLED:
        return True
    
    try:
        # Create an inline keyboard with the ad
        buttons = [
            [Button.inline("📺 Watch Ad", f"watch_ad_{user_id}")],
            [Button.inline("⏭️ Skip (Limited)", f"skip_ad_{user_id}")]
        ]
        
        # Send the ad message
        await client.send_message(
            user_id,
            "📢 **Advertisement**\n\nPlease watch this short ad to continue using the bot. This helps us keep the bot running for free.\n\nClick the button below to watch the ad:",
            buttons=buttons
        )
        
        return True
    except Exception as e:
        logger.error(f"Error showing ads to user {user_id}: {e}")
        return False

async def check_ad_status(user_id: int, db) -> bool:
    """Check if user needs to watch ads"""
    if not ADS_ENABLED:
        return False
    
    # Check if user needs to watch ads
    return db.check_user_ad_status(user_id)
