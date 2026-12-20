import os
import sqlite3
import logging
from datetime import datetime, timedelta
from typing import Dict, List, Optional, Any
from config import FORCE_SUB_CHANNEL

logger = logging.getLogger(__name__)

class SQLiteDatabase:
    """Enhanced SQLite Database System"""
    
    def __init__(self, db_path: str = "bot_data.db"):
        self.db_path = db_path
        self.init_database()
        self.setup_backup_system()
    
    def init_database(self):
        """Initialize database tables"""
        conn = sqlite3.connect(self.db_path)
        cursor = conn.cursor()
        
        # Users table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS users (
                user_id INTEGER PRIMARY KEY,
                phone_number TEXT,
                first_name TEXT,
                username TEXT,
                login_time TEXT,
                last_active TEXT,
                status TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                api_id INTEGER,
                api_hash TEXT,
                session_file TEXT,
                last_ad_viewed TEXT,
                ads_watched INTEGER DEFAULT 0
            )
        ''')
        
        # Source channels table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS source_channels (
                user_id INTEGER PRIMARY KEY,
                channel_id INTEGER,
                channel_name TEXT,
                username TEXT,
                set_time TEXT,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Target channels table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS target_channels (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                channel_id INTEGER,
                channel_name TEXT,
                username TEXT,
                added_time TEXT,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Settings table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS user_settings (
                user_id INTEGER PRIMARY KEY,
                hide_header BOOLEAN DEFAULT 0,
                forward_media BOOLEAN DEFAULT 1,
                url_previews BOOLEAN DEFAULT 1,
                remove_usernames BOOLEAN DEFAULT 0,
                remove_links BOOLEAN DEFAULT 0,
                delay_seconds INTEGER DEFAULT 1,
                forward_limit INTEGER DEFAULT 100,
                auto_caption TEXT,
                watermark TEXT,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Auto forwarding status
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS auto_forwarding (
                user_id INTEGER PRIMARY KEY,
                is_active BOOLEAN DEFAULT 0,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Word replacements table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS word_replacements (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                original_word TEXT,
                replacement_word TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Link replacements table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS link_replacements (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                original_link TEXT,
                replacement_link TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Statistics table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS statistics (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                date TEXT,
                messages_forwarded INTEGER DEFAULT 0,
                media_forwarded INTEGER DEFAULT 0,
                errors INTEGER DEFAULT 0,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Admin table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS admins (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE,
                password_hash TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        
        # System settings table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS system_settings (
                key TEXT PRIMARY KEY,
                value TEXT,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        
        # Broadcast history table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS broadcast_history (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                admin_id INTEGER,
                broadcast_type TEXT,
                message TEXT,
                sent_count INTEGER,
                success_count INTEGER,
                error_count INTEGER,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        
        # Scheduled broadcasts table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS scheduled_broadcasts (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                admin_id INTEGER,
                scheduled_time TEXT,
                broadcast_type TEXT,
                message TEXT,
                sent BOOLEAN DEFAULT 0,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        
        # User reports table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS user_reports (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                report_type TEXT,
                message TEXT,
                status TEXT DEFAULT 'pending',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users (user_id)
            )
        ''')
        
        # Backup history table
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS backup_history (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                filename TEXT,
                size INTEGER,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        
        # Create default admin if not exists
        from config import ADMIN_USERNAME, ADMIN_PASSWORD
        from werkzeug.security import generate_password_hash
        
        cursor.execute("SELECT * FROM admins WHERE username = ?", (ADMIN_USERNAME,))
        if not cursor.fetchone():
            password_hash = generate_password_hash(ADMIN_PASSWORD)
            cursor.execute("INSERT INTO admins (username, password_hash) VALUES (?, ?)", 
                          (ADMIN_USERNAME, password_hash))
        
        # Create default system settings
        cursor.execute("SELECT * FROM system_settings WHERE key = 'maintenance_mode'")
        if not cursor.fetchone():
            cursor.execute("INSERT INTO system_settings (key, value) VALUES (?, ?)", 
                          ('maintenance_mode', 'false'))
        
        # Create default force subscribe channel setting
        cursor.execute("SELECT * FROM system_settings WHERE key = 'force_sub_channel'")
        if not cursor.fetchone():
            cursor.execute("INSERT INTO system_settings (key, value) VALUES (?, ?)", 
                          ('force_sub_channel', FORCE_SUB_CHANNEL))
        
        conn.commit()
        conn.close()
        logger.info("Database initialized successfully")
    
    def setup_backup_system(self):
        """Setup automatic backup system"""
        os.makedirs("backups", exist_ok=True)
        logger.info("Backup system initialized")
    
    def create_backup(self):
        """Create database backup"""
        try:
            timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
            backup_path = f"backups/bot_data_{timestamp}.db"
            
            conn = sqlite3.connect(self.db_path)
            backup_conn = sqlite3.connect(backup_path)
            conn.backup(backup_conn)
            backup_conn.close()
            conn.close()
            
            # Get file size
            file_size = os.path.getsize(backup_path)
            
            # Save backup info to database
            conn = sqlite3.connect(self.db_path)
            cursor = conn.cursor()
            cursor.execute("INSERT INTO backup_history (filename, size) VALUES (?, ?)", 
                          (backup_path, file_size))
            conn.commit()
            conn.close()
            
            # Keep only last 7 backups
            backups = sorted([f for f in os.listdir("backups") if f.startswith("bot_data_")])
            if len(backups) > 7:
                for old_backup in backups[:-7]:
                    os.remove(f"backups/{old_backup}")
            
            logger.info(f"Backup created: {backup_path}")
            return True
        except Exception as e:
            logger.error(f"Error creating backup: {e}")
            return False
    
    def get_backup_history(self):
        """Get backup history"""
        try:
            conn = sqlite3.connect(self.db_path)
            cursor = conn.cursor()
            cursor.execute("SELECT * FROM backup_history ORDER BY created_at DESC")
            backups = cursor.fetchall()
            conn.close()
            
            return [{'id': b[0], 'filename': b[1], 'size': b[2], 'created_at': b[3]} for b in backups]
        except Exception as e:
            logger.error(f"Error getting backup history: {e}")
            return []
    
    def get_connection(self):
        """Get database connection"""
        try:
            conn = sqlite3.connect(self.db_path, timeout=30.0)
            conn.row_factory = sqlite3.Row
            return conn
        except Exception as e:
            logger.error(f"Database connection error: {e}")
            raise
    
    # User operations
    def save_user_session(self, user_id: int, user_data: Dict) -> bool:
        """Save user session to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT OR REPLACE INTO users 
                (user_id, phone_number, first_name, username, login_time, last_active, status)
                VALUES (?, ?, ?, ?, ?, ?, ?)
            ''', (
                user_id, 
                user_data.get('phone_number'),
                user_data.get('first_name'),
                user_data.get('username'),
                user_data.get('login_time'),
                datetime.now().isoformat(),
                user_data.get('status', 'logged_in')
            ))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving user session: {e}")
            return False
    
    def get_user_session(self, user_id: int) -> Optional[Dict]:
        """Get user session from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT * FROM users WHERE user_id = ?", (user_id,))
            user_data = cursor.fetchone()
            
            conn.close()
            
            if user_data:
                return dict(user_data)
            return None
        except Exception as e:
            logger.error(f"Error getting user session: {e}")
            return None
    
    def update_user_activity(self, user_id: int) -> bool:
        """Update user last activity"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "UPDATE users SET last_active = ? WHERE user_id = ?",
                (datetime.now().isoformat(), user_id)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error updating user activity: {e}")
            return False
    
    def update_user_ad_status(self, user_id: int) -> bool:
        """Update user ad viewing status"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "UPDATE users SET last_ad_viewed = ?, ads_watched = ads_watched + 1 WHERE user_id = ?",
                (datetime.now().isoformat(), user_id)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error updating user ad status: {e}")
            return False
    
    def check_user_ad_status(self, user_id: int) -> bool:
        """Check if user needs to watch ads"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT last_ad_viewed FROM users WHERE user_id = ?", (user_id,))
            result = cursor.fetchone()
            
            conn.close()
            
            if not result or not result[0]:
                return True  # User hasn't watched any ads yet
            
            last_ad_time = datetime.fromisoformat(result[0])
            current_time = datetime.now()
            
            # Check if 24 hours have passed since last ad
            return (current_time - last_ad_time).total_seconds() > 86400
        except Exception as e:
            logger.error(f"Error checking user ad status: {e}")
            return True  # Default to showing ads if there's an error
    
    def delete_user_data(self, user_id: int) -> bool:
        """Delete all user data from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("DELETE FROM users WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM source_channels WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM target_channels WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM user_settings WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM auto_forwarding WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM word_replacements WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM link_replacements WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM statistics WHERE user_id = ?", (user_id,))
            cursor.execute("DELETE FROM user_reports WHERE user_id = ?", (user_id,))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error deleting user data: {e}")
            return False
    
    # Channel operations
    def save_source_channel(self, user_id: int, channel_data: Dict) -> bool:
        """Save source channel to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT OR REPLACE INTO source_channels 
                (user_id, channel_id, channel_name, username, set_time)
                VALUES (?, ?, ?, ?, ?)
            ''', (
                user_id,
                channel_data.get('id'),
                channel_data.get('name'),
                channel_data.get('username'),
                channel_data.get('set_time')
            ))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving source channel: {e}")
            return False
    
    def get_source_channel(self, user_id: int) -> Optional[Dict]:
        """Get source channel from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT * FROM source_channels WHERE user_id = ?", (user_id,))
            channel_data = cursor.fetchone()
            
            conn.close()
            
            if channel_data:
                return dict(channel_data)
            return None
        except Exception as e:
            logger.error(f"Error getting source channel: {e}")
            return None
    
    def save_target_channel(self, user_id: int, channel_data: Dict) -> bool:
        """Save target channel to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT INTO target_channels 
                (user_id, channel_id, channel_name, username, added_time)
                VALUES (?, ?, ?, ?, ?)
            ''', (
                user_id,
                channel_data.get('id'),
                channel_data.get('name'),
                channel_data.get('username'),
                channel_data.get('added_time')
            ))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving target channel: {e}")
            return False
    
    def get_target_channels(self, user_id: int) -> List[Dict]:
        """Get target channels from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT * FROM target_channels WHERE user_id = ?", (user_id,))
            channels_data = cursor.fetchall()
            
            conn.close()
            
            return [dict(channel) for channel in channels_data]
        except Exception as e:
            logger.error(f"Error getting target channels: {e}")
            return []
    
    def delete_target_channel(self, user_id: int, channel_id: int) -> bool:
        """Delete target channel from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "DELETE FROM target_channels WHERE user_id = ? AND channel_id = ?",
                (user_id, channel_id)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error deleting target channel: {e}")
            return False
    
    # Settings operations
    def save_user_settings(self, user_id: int, settings: Dict) -> bool:
        """Save user settings to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT OR REPLACE INTO user_settings 
                (user_id, hide_header, forward_media, url_previews, remove_usernames, 
                remove_links, delay_seconds, forward_limit, auto_caption, watermark)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            ''', (
                user_id,
                int(settings.get('hide_header', False)),
                int(settings.get('forward_media', True)),
                int(settings.get('url_previews', True)),
                int(settings.get('remove_usernames', False)),
                int(settings.get('remove_links', False)),
                settings.get('delay_seconds', 1),
                settings.get('forward_limit', 100),
                settings.get('auto_caption', ''),
                settings.get('watermark', '')
            ))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving user settings: {e}")
            return False
    
    def get_user_settings(self, user_id: int) -> Dict:
        """Get user settings from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT * FROM user_settings WHERE user_id = ?", (user_id,))
            settings_data = cursor.fetchone()
            
            conn.close()
            
            if settings_data:
                return dict(settings_data)
            return {}
        except Exception as e:
            logger.error(f"Error getting user settings: {e}")
            return {}
    
    # Auto forwarding operations
    def save_auto_forwarding(self, user_id: int, is_active: bool) -> bool:
        """Save auto forwarding status to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT OR REPLACE INTO auto_forwarding 
                (user_id, is_active)
                VALUES (?, ?)
            ''', (user_id, int(is_active)))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving auto forwarding: {e}")
            return False
    
    def get_auto_forwarding(self, user_id: int) -> bool:
        """Get auto forwarding status from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT is_active FROM auto_forwarding WHERE user_id = ?", (user_id,))
            result = cursor.fetchone()
            
            conn.close()
            
            if result:
                return bool(result[0])
            return False
        except Exception as e:
            logger.error(f"Error getting auto forwarding: {e}")
            return False
    
    # Word replacement operations
    def save_word_replacement(self, user_id: int, original: str, replacement: str) -> bool:
        """Save word replacement to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT INTO word_replacements 
                (user_id, original_word, replacement_word)
                VALUES (?, ?, ?)
            ''', (user_id, original, replacement))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving word replacement: {e}")
            return False
    
    def get_word_replacements(self, user_id: int) -> Dict[str, str]:
        """Get word replacements from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT original_word, replacement_word FROM word_replacements WHERE user_id = ?", (user_id,))
            replacements_data = cursor.fetchall()
            
            conn.close()
            
            return {original: replacement for original, replacement in replacements_data}
        except Exception as e:
            logger.error(f"Error getting word replacements: {e}")
            return {}
    
    def delete_word_replacement(self, user_id: int, original: str) -> bool:
        """Delete word replacement from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "DELETE FROM word_replacements WHERE user_id = ? AND original_word = ?",
                (user_id, original)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error deleting word replacement: {e}")
            return False
    
    # Link replacement operations
    def save_link_replacement(self, user_id: int, original: str, replacement: str) -> bool:
        """Save link replacement to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT INTO link_replacements 
                (user_id, original_link, replacement_link)
                VALUES (?, ?, ?)
            ''', (user_id, original, replacement))
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error saving link replacement: {e}")
            return False
    
    def get_link_replacements(self, user_id: int) -> Dict[str, str]:
        """Get link replacements from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT original_link, replacement_link FROM link_replacements WHERE user_id = ?", (user_id,))
            replacements_data = cursor.fetchall()
            
            conn.close()
            
            return {original: replacement for original, replacement in replacements_data}
        except Exception as e:
            logger.error(f"Error getting link replacements: {e}")
            return {}
    
    def delete_link_replacement(self, user_id: int, original: str) -> bool:
        """Delete link replacement from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "DELETE FROM link_replacements WHERE user_id = ? AND original_link = ?",
                (user_id, original)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error deleting link replacement: {e}")
            return False
    
    # Statistics operations
    def update_statistics(self, user_id: int, messages: int = 0, media: int = 0, errors: int = 0) -> bool:
        """Update user statistics"""
        try:
            today = datetime.now().strftime("%Y-%m-%d")
            
            conn = self.get_connection()
            cursor = conn.cursor()
            
            # Check if today's stats exist
            cursor.execute(
                "SELECT id FROM statistics WHERE user_id = ? AND date = ?",
                (user_id, today)
            )
            
            if not cursor.fetchone():
                # Create new stats entry
                cursor.execute(
                    "INSERT INTO statistics (user_id, date, messages_forwarded, media_forwarded, errors) VALUES (?, ?, ?, ?, ?)",
                    (user_id, today, messages, media, errors)
                )
            else:
                # Update existing stats
                cursor.execute(
                    "UPDATE statistics SET messages_forwarded = messages_forwarded + ?, media_forwarded = media_forwarded + ?, errors = errors + ? WHERE user_id = ? AND date = ?",
                    (messages, media, errors, user_id, today)
                )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error updating statistics: {e}")
            return False
    
    def get_statistics(self, user_id: int, days: int = 7) -> List[Dict]:
        """Get user statistics for the last N days"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "SELECT * FROM statistics WHERE user_id = ? ORDER BY date DESC LIMIT ?",
                (user_id, days)
            )
            stats_data = cursor.fetchall()
            
            conn.close()
            
            return [dict(stat) for stat in stats_data]
        except Exception as e:
            logger.error(f"Error getting statistics: {e}")
            return []
    
    # Admin operations
    def get_all_users(self, limit: int = 50) -> List[Dict]:
        """Get all users from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT * FROM users ORDER BY last_active DESC LIMIT ?", (limit,))
            users_data = cursor.fetchall()
            
            conn.close()
            
            return [dict(user) for user in users_data]
        except Exception as e:
            logger.error(f"Error getting all users: {e}")
            return []
    
    def get_system_stats(self) -> Dict:
        """Get system statistics"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            # User statistics
            cursor.execute("SELECT COUNT(*) FROM users")
            total_users = cursor.fetchone()[0]
            
            cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in'")
            active_users = cursor.fetchone()[0]
            
            # Forwarding statistics
            cursor.execute("SELECT COUNT(*) FROM auto_forwarding WHERE is_active = 1")
            active_forwarding = cursor.fetchone()[0]
            
            # Message statistics
            cursor.execute("SELECT SUM(messages_forwarded), SUM(media_forwarded), SUM(errors) FROM statistics WHERE date >= date('now', '-7 days')")
            weekly_stats = cursor.fetchone()
            
            cursor.execute("SELECT SUM(messages_forwarded), SUM(media_forwarded), SUM(errors) FROM statistics WHERE date >= date('now', '-30 days')")
            monthly_stats = cursor.fetchone()
            
            conn.close()
            
            return {
                'total_users': total_users,
                'active_users': active_users,
                'active_forwarding': active_forwarding,
                'weekly_messages': weekly_stats[0] or 0,
                'weekly_media': weekly_stats[1] or 0,
                'weekly_errors': weekly_stats[2] or 0,
                'monthly_messages': monthly_stats[0] or 0,
                'monthly_media': monthly_stats[1] or 0,
                'monthly_errors': monthly_stats[2] or 0
            }
        except Exception as e:
            logger.error(f"Error getting system stats: {e}")
            return {}
    
    def get_system_setting(self, key: str) -> Optional[str]:
        """Get system setting from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute("SELECT value FROM system_settings WHERE key = ?", (key,))
            result = cursor.fetchone()
            
            conn.close()
            
            if result:
                return result[0]
            return None
        except Exception as e:
            logger.error(f"Error getting system setting: {e}")
            return None
    
    def set_system_setting(self, key: str, value: str) -> bool:
        """Set system setting in database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "INSERT OR REPLACE INTO system_settings (key, value) VALUES (?, ?)",
                (key, value)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error setting system setting: {e}")
            return False
    
    # Broadcast operations
    def save_broadcast(self, admin_id: int, broadcast_type: str, message: str, 
                      sent_count: int, success_count: int, error_count: int) -> int:
        """Save broadcast to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute('''
                INSERT INTO broadcast_history 
                (admin_id, broadcast_type, message, sent_count, success_count, error_count)
                VALUES (?, ?, ?, ?, ?, ?)
            ''', (admin_id, broadcast_type, message, sent_count, success_count, error_count))
            
            broadcast_id = cursor.lastrowid
            conn.commit()
            conn.close()
            
            return broadcast_id
        except Exception as e:
            logger.error(f"Error saving broadcast: {e}")
            return 0
    
    def get_broadcast_history(self, limit: int = 10) -> List[Dict]:
        """Get broadcast history from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "SELECT * FROM broadcast_history ORDER BY created_at DESC LIMIT ?",
                (limit,)
            )
            broadcasts_data = cursor.fetchall()
            
            conn.close()
            
            return [dict(broadcast) for broadcast in broadcasts_data]
        except Exception as e:
            logger.error(f"Error getting broadcast history: {e}")
            return []
    
    # Report operations
    def save_report(self, user_id: int, report_type: str, message: str) -> int:
        """Save user report to database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "INSERT INTO user_reports (user_id, report_type, message) VALUES (?, ?, ?)",
                (user_id, report_type, message)
            )
            
            report_id = cursor.lastrowid
            conn.commit()
            conn.close()
            
            return report_id
        except Exception as e:
            logger.error(f"Error saving report: {e}")
            return 0
    
    def get_reports(self, status: str = 'pending') -> List[Dict]:
        """Get reports from database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "SELECT * FROM user_reports WHERE status = ? ORDER BY created_at DESC",
                (status,)
            )
            reports_data = cursor.fetchall()
            
            conn.close()
            
            return [dict(report) for report in reports_data]
        except Exception as e:
            logger.error(f"Error getting reports: {e}")
            return []
    
    def update_report_status(self, report_id: int, status: str) -> bool:
        """Update report status in database"""
        try:
            conn = self.get_connection()
            cursor = conn.cursor()
            
            cursor.execute(
                "UPDATE user_reports SET status = ? WHERE id = ?",
                (status, report_id)
            )
            
            conn.commit()
            conn.close()
            return True
        except Exception as e:
            logger.error(f"Error updating report status: {e}")
            return False
