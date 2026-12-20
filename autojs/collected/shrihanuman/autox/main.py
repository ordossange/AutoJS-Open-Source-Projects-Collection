import os
import asyncio
import logging
import re
import time
from datetime import datetime
from typing import Dict, List, Optional, Any

from telethon import TelegramClient, events, Button
from telethon.tl.types import User, Channel, Message
from telethon.tl.functions.auth import SendCodeRequest, SignInRequest
from telethon.errors import SessionPasswordNeededError, FloodWaitError, ChannelPrivateError

from config import API_ID, API_HASH, BOT_TOKEN, FORCE_SUB_CHANNEL, MAX_TARGET_CHANNELS, ADS_ENABLED, ADS_URL, ADS_TIMEOUT
from utils import (
    RateLimiter, Cache, safe_send_message, safe_send_file,
    get_user_channels, process_message_text, format_user_info,
    format_channel_info, time_ago, create_progress_bar,
    is_valid_phone_number, escape_markdown, api_add_user, 
    api_update_user, show_ads, check_ad_status
)

logger = logging.getLogger(__name__)

class UserBot:
    """User-facing bot functionality"""
    
    def __init__(self, client: TelegramClient, db):
        self.client = client
        self.db = db
        
        # Runtime storage
        self.user_sessions: Dict[int, Dict] = {}
        self.user_clients: Dict[int, TelegramClient] = {}
        self.source_channel: Dict[int, Dict] = {}
        self.target_channels: Dict[int, List] = {}
        self.forward_settings: Dict[int, Dict] = {}
        self.auto_forwarding: Dict[int, bool] = {}
        self.word_replacements: Dict[int, Dict] = {}
        self.link_replacements: Dict[int, Dict] = {}
        
        # State tracking
        self.login_attempts: Dict[int, Dict] = {}
        self.awaiting_channel_selection: Dict[int, Dict] = {}
        self.awaiting_word_replacement: Dict[int, Dict] = {}
        self.awaiting_link_replacement: Dict[int, Dict] = {}
        self.message_handlers: Dict[int, Any] = {}
        self.awaiting_ad_confirmation: Dict[int, Dict] = {}
        self.awaiting_caption: Dict[int, bool] = {}
        
        # Rate limiting
        self.rate_limiter = RateLimiter()
        
        # Default settings
        self.default_settings = {
            'hide_header': False,
            'forward_media': True,
            'url_previews': True,
            'remove_usernames': False,
            'remove_links': False,
            'delay_seconds': 1,
            'forward_limit': 100,
            'auto_caption': '',
            'watermark': ''
        }
    
    def register_handlers(self):
        """Register user event handlers"""
        self.client.add_event_handler(self.handle_start, events.NewMessage(pattern='/start'))
        self.client.add_event_handler(self.handle_help, events.NewMessage(pattern='/help'))
        self.client.add_event_handler(self.handle_login, events.NewMessage(pattern='/login'))
        self.client.add_event_handler(self.handle_logout, events.NewMessage(pattern='/logout'))
        self.client.add_event_handler(self.handle_dashboard, events.NewMessage(pattern='/dashboard'))
        self.client.add_event_handler(self.handle_settings, events.NewMessage(pattern='/settings'))
        self.client.add_event_handler(self.handle_stats, events.NewMessage(pattern='/stats'))
        self.client.add_event_handler(self.handle_report, events.NewMessage(pattern='/report'))
        self.client.add_event_handler(self.handle_premium, events.NewMessage(pattern='/premium'))
        self.client.add_event_handler(self.handle_referral, events.NewMessage(pattern='/referral'))
        self.client.add_event_handler(self.handle_code_verification, events.NewMessage)
        self.client.add_event_handler(self.handle_caption_input, events.NewMessage)
        self.client.add_event_handler(self.handle_user_action_input, events.NewMessage)
        self.client.add_event_handler(self.handle_system_setting_input, events.NewMessage)
        self.client.add_event_handler(self.handle_broadcast_message, events.NewMessage)
        self.client.add_event_handler(self.handle_callback, events.CallbackQuery)
    
    async def handle_callback(self, event):
        """Handle button callbacks"""
        data = event.data.decode('utf-8')
        
        if data == 'quick_start':
            await self.quick_start(event)
        elif data == 'show_help':
            await self.handle_help(event)
        elif data == 'show_dashboard':
            await self.show_dashboard(event)
        elif data == 'show_settings':
            await self.show_settings(event)
        elif data == 'show_channels_source':
            await self.show_channels_source(event)
        elif data == 'show_channels_target':
            await self.show_channels_target(event)
        elif data == 'view_targets':
            await self.view_targets(event)
        elif data == 'remove_target_channel':
            await self.remove_target_channel(event)
        elif data == 'show_word_replacements':
            await self.show_word_replacements(event)
        elif data == 'show_link_replacements':
            await self.show_link_replacements(event)
        elif data == 'set_auto_caption':
            await self.set_auto_caption(event)
        elif data == 'start_forwarding':
            await self.start_forwarding(event)
        elif data == 'stop_forwarding':
            await self.stop_forwarding(event)
        elif data == 'show_statistics':
            await self.show_statistics(event)
        elif data == 'upgrade_premium':
            await self.upgrade_premium(event)
        elif data == 'premium_info':
            await self.premium_info(event)
        elif data == 'share_referral':
            await self.share_referral(event)
        elif data == 'referral_stats':
            await self.referral_stats(event)
        elif data == 'resend_code':
            await self.resend_code(event)
        elif data == 'cancel_login':
            await self.cancel_login(event)
        elif data.startswith('watch_ad_'):
            user_id = int(data.split('_')[2])
            await self.watch_ad(event, user_id)
        elif data.startswith('skip_ad_'):
            user_id = int(data.split('_')[2])
            await self.skip_ad(event, user_id)
        elif data.startswith('set_source_'):
            channel_index = int(data.split('_')[2])
            await self.handle_channel_selection(event, 'source', channel_index)
        elif data.startswith('add_target_'):
            channel_index = int(data.split('_')[2])
            await self.handle_channel_selection(event, 'target', channel_index)
        elif data.startswith('remove_target_'):
            target_index = int(data.split('_')[2])
            await self.confirm_remove_target(event, target_index)
        elif data.startswith('set_delay_'):
            delay = int(data.split('_')[2])
            await self.set_delay(event, delay)
        elif data.startswith('set_limit_'):
            limit = int(data.split('_')[2])
            await self.set_limit(event, limit)
        elif data.startswith('toggle_'):
            setting = data.split('_', 1)[1]
            await self.toggle_setting(event, setting)
        else:
            await event.answer("Unknown action", alert=True)
    
    async def initialize(self):
        """Initialize user bot"""
        await self.load_all_data()
        await self.start_all_message_listeners()
        logger.info("User bot initialized")
    
    async def load_all_data(self):
        """Load all data from database"""
        try:
            # Load users
            conn = self.db.get_connection()
            cursor = conn.cursor()
            cursor.execute("SELECT * FROM users WHERE status = 'logged_in'")
            users = cursor.fetchall()
            
            for user in users:
                user_id = user['user_id']
                self.user_sessions[user_id] = {
                    'phone_number': user['phone_number'],
                    'first_name': user['first_name'],
                    'username': user['username'],
                    'login_time': user['login_time'],
                    'status': user['status']
                }
            
            # Load source channels
            cursor.execute("SELECT * FROM source_channels")
            sources = cursor.fetchall()
            for source in sources:
                user_id = source['user_id']
                self.source_channel[user_id] = {
                    'id': source['channel_id'],
                    'name': source['channel_name'],
                    'username': source['username'],
                    'set_time': source['set_time']
                }
            
            # Load target channels
            cursor.execute("SELECT * FROM target_channels")
            targets = cursor.fetchall()
            for target in targets:
                user_id = target['user_id']
                if user_id not in self.target_channels:
                    self.target_channels[user_id] = []
                self.target_channels[user_id].append({
                    'id': target['channel_id'],
                    'name': target['channel_name'],
                    'username': target['username'],
                    'added_time': target['added_time']
                })
            
            # Load settings
            cursor.execute("SELECT * FROM user_settings")
            settings = cursor.fetchall()
            for setting in settings:
                user_id = setting['user_id']
                self.forward_settings[user_id] = {
                    'hide_header': bool(setting['hide_header']),
                    'forward_media': bool(setting['forward_media']),
                    'url_previews': bool(setting['url_previews']),
                    'remove_usernames': bool(setting['remove_usernames']),
                    'remove_links': bool(setting['remove_links']),
                    'delay_seconds': setting['delay_seconds'],
                    'forward_limit': setting['forward_limit'],
                    'auto_caption': setting['auto_caption'] or '',
                    'watermark': setting['watermark'] or ''
                }
            
            # Load auto forwarding status
            cursor.execute("SELECT * FROM auto_forwarding WHERE is_active = 1")
            active_forwarding = cursor.fetchall()
            for forwarding in active_forwarding:
                user_id = forwarding['user_id']
                self.auto_forwarding[user_id] = bool(forwarding['is_active'])
            
            # Load word replacements
            cursor.execute("SELECT * FROM word_replacements")
            word_reps = cursor.fetchall()
            for rep in word_reps:
                user_id = rep['user_id']
                if user_id not in self.word_replacements:
                    self.word_replacements[user_id] = {}
                self.word_replacements[user_id][rep['original_word']] = rep['replacement_word']
            
            # Load link replacements
            cursor.execute("SELECT * FROM link_replacements")
            link_reps = cursor.fetchall()
            for rep in link_reps:
                user_id = rep['user_id']
                if user_id not in self.link_replacements:
                    self.link_replacements[user_id] = {}
                self.link_replacements[user_id][rep['original_link']] = rep['replacement_link']
            
            conn.close()
            logger.info(f"Loaded data: {len(self.user_sessions)} users, {len(self.source_channel)} sources")
            
        except Exception as e:
            logger.error(f"Error loading data: {e}")
    
    async def start_all_message_listeners(self):
        """Start message listeners for all users with active forwarding"""
        for user_id in self.auto_forwarding:
            if self.auto_forwarding[user_id] and user_id in self.source_channel:
                await self.start_message_listener(user_id)
    
    async def start_message_listener(self, user_id: int):
        """Start listening to messages from source channel for a user"""
        try:
            if user_id not in self.user_clients or user_id not in self.source_channel:
                return
            
            # Remove existing handler if any
            if user_id in self.message_handlers:
                self.user_clients[user_id].remove_event_handler(self.message_handlers[user_id])
                del self.message_handlers[user_id]
            
            source_channel_id = self.source_channel[user_id]['id']
            user_client = self.user_clients[user_id]
            
            @user_client.on(events.NewMessage(chats=source_channel_id))
            async def message_handler(event):
                await self.process_and_forward_message(user_id, event.message)
            
            self.message_handlers[user_id] = message_handler
            logger.info(f"Started message listener for user {user_id}")
            
        except Exception as e:
            logger.error(f"Error starting message listener for user {user_id}: {e}")
    
    async def stop_message_listener(self, user_id: int):
        """Stop listening to messages from source channel for a user"""
        try:
            if user_id in self.message_handlers and user_id in self.user_clients:
                self.user_clients[user_id].remove_event_handler(self.message_handlers[user_id])
                del self.message_handlers[user_id]
                logger.info(f"Stopped message listener for user {user_id}")
        except Exception as e:
            logger.error(f"Error stopping message listener for user {user_id}: {e}")
    
    async def check_user_logged_in(self, user_id: int, event) -> bool:
        """Check if user is logged in"""
        if user_id not in self.user_sessions:
            await event.respond("❌ You need to login first. Use /login to continue.")
            return False
        
        # Check if user client is still connected
        if user_id not in self.user_clients:
            try:
                session_name = f"sessions/user_{user_id}"
                if os.path.exists(session_name + ".session"):
                    user_client = TelegramClient(session_name, API_ID, API_HASH)
                    await user_client.connect()
                    self.user_clients[user_id] = user_client
                else:
                    await event.respond("❌ Session not found. Please login again.")
                    return False
            except Exception as e:
                logger.error(f"Error reconnecting user client: {e}")
                await event.respond("❌ Error connecting to your account. Please login again.")
                return False
        
        return True
    
    async def check_force_subscribe(self, user_id: int) -> bool:
        """Check if user is subscribed to force sub channel"""
        try:
            # Get force subscribe channel from database
            force_sub_channel = self.db.get_system_setting('force_sub_channel')
            
            if not force_sub_channel or force_sub_channel == "@YourChannel":
                return True
            
            channel_entity = await self.client.get_entity(force_sub_channel)
            participants = await self.client.get_participants(channel_entity, limit=100)
            user_ids = [participant.id for participant in participants]
            return user_id in user_ids
        except Exception as e:
            logger.error(f"Error checking force subscribe: {e}")
            return True
    
    async def check_ads_required(self, user_id: int, event) -> bool:
        """Check if user needs to watch ads"""
        if not ADS_ENABLED:
            return False
        
        # Check if user needs to watch ads
        if await check_ad_status(user_id, self.db):
            # Show ads to user
            await show_ads(self.client, user_id)
            
            # Set waiting state
            self.awaiting_ad_confirmation[user_id] = {
                'command': event.text,
                'timestamp': time.time()
            }
            
            return True
        
        return False
    
    # ==================== COMMAND HANDLERS ====================
    
    async def handle_start(self, event):
        """Handle /start command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_force_subscribe(user.id):
            await self.show_force_subscribe(event)
            return
        
        welcome_text = f"""
🤖 **Auto Forward Bot**

Welcome, {user.first_name or 'User'}!

This bot can automatically forward messages from one channel to multiple target channels.

**Features:**
• Auto-forward messages from source to targets
• Support for text and media messages
• Word and link replacements
• Customizable forwarding settings
• Statistics and monitoring
• 24/7 uptime with automatic recovery

**Commands:**
• `/login` - Login with your Telegram account
• `/help` - Show this help message
• `/dashboard` - Show your dashboard
• `/settings` - Show forwarding settings
• `/stats` - Show your statistics
• `/report` - Report an issue

Click the button below to get started:
        """
        
        buttons = [
            [Button.inline("🚀 Get Started", b"quick_start")],
            [Button.inline("❓ Help", b"show_help")]
        ]
        
        await event.reply(welcome_text, buttons=buttons)
    
    async def handle_help(self, event):
        """Handle /help command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        help_text = """
❓ **Help & Support**

**Commands:**
• `/start` - Show main menu
• `/login` - Login with your Telegram account
• `/logout` - Logout from your account
• `/dashboard` - Show your dashboard
• `/settings` - Show forwarding settings
• `/stats` - Show your statistics
• `/help` - Show this help message
• `/report` - Report an issue

**Features:**
• Auto-forward messages from source to targets
• Support for text and media messages
• Word and link replacements
• Customizable forwarding settings
• Statistics and monitoring
• Advanced filtering options
• Automatic recovery system

**How to use:**
1. Login with your Telegram account using `/login`
2. Set a source channel to forward messages from
3. Add target channels to forward messages to
4. Configure your forwarding settings
5. Start auto-forwarding

**Advanced Features:**
• Set custom delays between forwards
• Add watermarks to forwarded messages
• Replace words and links automatically
• Filter messages by content
• Schedule forwarding for specific times

**Need Help?**
If you need assistance, please contact our support team using the /report command.
        """
        
        buttons = [
            [Button.inline("🚀 Get Started", b"quick_start"),
             Button.inline("📊 Dashboard", b"show_dashboard")]
        ]
        
        await event.reply(help_text, buttons=buttons)
    
    async def handle_login(self, event):
        """Handle /login command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_force_subscribe(user.id):
            await self.show_force_subscribe(event)
            return
        
        if user.id in self.user_sessions:
            await event.reply("✅ You are already logged in! Use `/logout` first if you want to re-login.")
            return
        
        message_text = event.text.replace('/login', '').strip()
        
        if message_text and is_valid_phone_number(message_text):
            phone_number = message_text
            await self.start_telegram_login(user, phone_number, event)
        else:
            login_text = """
🔐 **Login Process**

Please send your phone number in international format:

**Example:** `+919876543210`

You can send it now or use: `/login +919876543210`

**Note:** You may need to watch an advertisement before proceeding.
            """
            self.login_attempts[user.id] = {'step': 'waiting_phone'}
            await event.reply(login_text)
    
    async def handle_logout(self, event):
        """Handle /logout command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if user.id not in self.user_sessions:
            await event.reply("❌ You are not logged in.")
            return
        
        # Stop forwarding if active
        if self.auto_forwarding.get(user.id, False):
            await self.stop_forwarding(user.id)
        
        # Disconnect user client
        if user_id in self.user_clients:
            try:
                await self.user_clients[user_id].disconnect()
            except:
                pass
            del self.user_clients[user_id]
        
        # Remove from memory
        if user.id in self.user_sessions:
            del self.user_sessions[user.id]
        
        # Delete from database
        self.db.delete_user_data(user.id)
        
        await event.reply("✅ You have been logged out successfully. Use /login to login again.")
    
    async def handle_dashboard(self, event):
        """Handle /dashboard command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        await self.show_dashboard(event)
    
    async def handle_settings(self, event):
        """Handle /settings command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        await self.show_settings(event)
    
    async def handle_stats(self, event):
        """Handle /stats command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        await self.show_statistics(event)
    
    async def handle_report(self, event):
        """Handle /report command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        message_text = event.text.replace('/report', '').strip()
        
        if not message_text:
            await event.reply("📝 **Report an Issue**\n\nPlease describe the issue you're experiencing:\n\n`/report Your issue description here`")
            return
        
        # Save report to database
        report_id = self.db.save_report(user.id, 'user_report', message_text)
        
        if report_id:
            await event.reply(f"✅ Your report has been submitted (ID: {report_id}). We'll get back to you soon.")
        else:
            await event.reply("❌ Failed to submit your report. Please try again later.")
    
    async def handle_premium(self, event):
        """Handle /premium command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        premium_text = """
⭐ **Premium Features**

Upgrade to Premium for advanced features:

**Premium Benefits:**
• Unlimited target channels (instead of 10)
• No ads
• Priority support
• Advanced filtering options
• Custom message templates
• Scheduled forwarding
• Detailed analytics
• Export statistics

**Pricing:**
• Monthly: $4.99
• Yearly: $49.99 (Save 17%)

Click the button below to upgrade:
        """
        
        buttons = [
            [Button.inline("💳 Upgrade to Premium", b"upgrade_premium")],
            [Button.inline("ℹ️ More Info", b"premium_info")],
            [Button.inline("🔙 Back", b"show_dashboard")]
        ]
        
        await event.reply(premium_text, buttons=buttons)
    
    async def handle_referral(self, event):
        """Handle /referral command"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        # Generate referral link
        referral_code = f"{user.id}"
        referral_link = f"https://t.me/{(await self.client.get_me()).username}?start={referral_code}"
        
        referral_text = f"""
🔗 **Referral Program**

Invite your friends to use the bot and earn rewards!

**Your Referral Link:**
`{referral_link}`

**Rewards:**
• 1 week of Premium for each friend who upgrades
• 30 days of Premium for 5 friends
• 90 days of Premium for 10 friends

**How it works:**
1. Share your referral link with friends
2. When they sign up using your link, they become your referral
3. When they upgrade to Premium, you get rewards

**Statistics:**
• Total Referrals: 0
• Active Referrals: 0
• Premium Rewards: 0

Click the button below to share your referral link:
        """
        
        buttons = [
            [Button.inline("📤 Share Referral Link", b"share_referral")],
            [Button.inline("📊 Referral Statistics", b"referral_stats")],
            [Button.inline("🔙 Back", b"show_dashboard")]
        ]
        
        await event.reply(referral_text, buttons=buttons)
    
    # ==================== LOGIN SYSTEM ====================
    
    async def start_telegram_login(self, user, phone_number, event):
        """Start Telegram login process"""
        try:
            session_name = f"sessions/user_{user.id}"
            os.makedirs("sessions", exist_ok=True)
            
            user_client = TelegramClient(session_name, API_ID, API_HASH)
            await user_client.connect()
            sent_code = await user_client.send_code_request(phone_number)
            
            self.login_attempts[user.id] = {
                'step': 'waiting_code',
                'phone_number': phone_number,
                'phone_code_hash': sent_code.phone_code_hash,
                'user_client': user_client,
                'attempt_time': datetime.now().isoformat()
            }
            
            login_text = f"""
📱 **Verification Code Sent!**

**Phone:** `{phone_number}`

Please check your Telegram app for the verification code.

**Send the code in format:** `AUTOX123456`

Replace 123456 with your actual code.
            """
            
            buttons = [
                [Button.inline("🔄 Resend Code", b"resend_code")],
                [Button.inline("❌ Cancel", b"cancel_login")]
            ]
            
            await event.reply(login_text, buttons=buttons)
            
        except FloodWaitError as e:
            wait_time = e.seconds
            await event.reply(f"⏱️ Too many attempts. Please wait {wait_time} seconds before trying again.")
        except Exception as e:
            logger.error(f"Error starting login: {e}")
            error_msg = "❌ Error sending verification code. Please check the phone number format."
            await event.reply(error_msg)
            if user.id in self.login_attempts:
                del self.login_attempts[user.id]
    
    async def handle_code_verification(self, event):
        """Handle verification code input"""
        user = await event.get_sender()
        
        if user.id not in self.login_attempts or self.login_attempts[user.id].get('step') != 'waiting_code':
            return
        
        code_text = event.text.strip().upper()
        
        if not code_text.startswith('AUTOX'):
            await event.reply("❌ Please use format: `AUTOX123456` (replace 123456 with your actual code)")
            return
        
        code = code_text[5:]  # Remove AUTOX prefix
        
        if not code.isdigit() or len(code) < 5:
            await event.reply("❌ Invalid code format. Please enter like: `AUTOX123456`")
            return
        
        login_data = self.login_attempts[user.id]
        
        try:
            await login_data['user_client'].sign_in(
                phone=login_data['phone_number'],
                code=code,
                phone_code_hash=login_data['phone_code_hash']
            )
            
            user_entity = await login_data['user_client'].get_me()
            
            # Store user client for channel access
            self.user_clients[user.id] = login_data['user_client']
            
            user_data = {
                'phone_number': login_data['phone_number'],
                'first_name': user_entity.first_name,
                'username': user_entity.username,
                'user_id': user_entity.id,
                'login_time': datetime.now().isoformat(),
                'status': 'logged_in'
            }
            
            self.user_sessions[user.id] = user_data
            self.db.save_user_session(user.id, user_data)
            
            # Add user to API
            await api_add_user(user.id)
            
            if user.id not in self.forward_settings:
                self.forward_settings[user.id] = self.default_settings.copy()
                self.db.save_user_settings(user.id, self.forward_settings[user.id])
            
            # Don't disconnect - keep client active for channel access
            del self.login_attempts[user.id]
            
            success_text = f"""
✅ **Login Successful!**

Welcome, {user_entity.first_name or 'User'}!

Now you can set up auto-forwarding!
            """
            
            buttons = [
                [Button.inline("📥 Set Source Channel", b"show_channels_source"),
                 Button.inline("📤 Add Target Channel", b"show_channels_target")],
                [Button.inline("🚀 Quick Start", b"quick_start"),
                 Button.inline("📊 Dashboard", b"show_dashboard")]
            ]
            
            await event.reply(success_text, buttons=buttons)
            
        except SessionPasswordNeededError:
            await event.reply("🔒 Your account has 2FA enabled. This bot doesn't support 2FA accounts yet.")
        except FloodWaitError as e:
            wait_time = e.seconds
            await event.reply(f"⏱️ Too many attempts. Please wait {wait_time} seconds before trying again.")
        except Exception as e:
            logger.error(f"Error during code verification: {e}")
            error_msg = "❌ Invalid verification code. Please check and try again."
            await event.reply(error_msg)
    
    async def resend_code(self, event):
        """Resend verification code"""
        user = await event.get_sender()
        
        if user.id not in self.login_attempts:
            await event.answer("❌ No active login session", alert=True)
            return
        
        login_data = self.login_attempts[user.id]
        
        # Check if enough time has passed since last resend
        last_resend = login_data.get('last_resend', 0)
        if time.time() - last_resend < 60:  # 1 minute cooldown
            await event.answer("⏱️ Please wait before requesting another code", alert=True)
            return
        
        try:
            sent_code = await login_data['user_client'].send_code_request(login_data['phone_number'])
            login_data['phone_code_hash'] = sent_code.phone_code_hash
            login_data['last_resend'] = time.time()
            
            await event.answer("✅ Verification code resent! Please check your Telegram app.", alert=True)
        except FloodWaitError as e:
            wait_time = e.seconds
            await event.answer(f"⏱️ Too many attempts. Please wait {wait_time} seconds.", alert=True)
        except Exception as e:
            logger.error(f"Error resending code: {e}")
            await event.answer("❌ Error resending code. Please try again.", alert=True)
    
    async def cancel_login(self, event):
        """Cancel login process"""
        user = await event.get_sender()
        
        if user.id in self.login_attempts:
            try:
                await self.login_attempts[user.id]['user_client'].disconnect()
            except:
                pass
            del self.login_attempts[user.id]
        
        await event.edit("❌ Login cancelled. Use /login to try again.")
    
    # ==================== CHANNEL MANAGEMENT ====================
    
    async def show_channels_source(self, event):
        """Show channels for source selection"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        if not self.rate_limiter.check(user.id):
            await event.answer("⏱️ Please wait a moment before trying again.", alert=True)
            return
        
        # Try to get user client first
        if user.id not in self.user_clients:
            try:
                session_name = f"sessions/user_{user.id}"
                if os.path.exists(session_name + ".session"):
                    user_client = TelegramClient(session_name, API_ID, API_HASH)
                    await user_client.connect()
                    self.user_clients[user.id] = user_client
                else:
                    await event.edit("❌ Session not found. Please login again.")
                    return
            except Exception as e:
                await event.edit("❌ Error connecting to your account. Please login again.")
                return
        
        channels = await get_user_channels(self.user_clients[user.id], user.id)
        
        if not channels:
            await event.edit("❌ No channels/groups found in your account. Please make sure you have channels or groups.")
            return
        
        selection_text = "📥 **Select Source Channel**\n\nYour channels and groups:\n\n"
        
        for i, channel in enumerate(channels, 1):
            selection_text += f"{i}. **{channel['name']}** ({channel['type']})\n"
        
        selection_text += "\nClick the number to set as source channel:"
        
        buttons = []
        for i in range(1, len(channels) + 1):
            if i % 2 == 1:
                row = []
            row.append(Button.inline(f"{i}", f"set_source_{i}"))
            if i % 2 == 0 or i == len(channels):
                buttons.append(row)
        
        buttons.append([Button.inline("🔄 Refresh List", b"show_channels_source")])
        buttons.append([Button.inline("🔙 Back", b"show_dashboard")])
        
        # Store channel data for selection
        self.awaiting_channel_selection[user.id] = {
            'type': 'source',
            'channels': channels
        }
        
        await event.edit(selection_text, buttons=buttons)
    
    async def show_channels_target(self, event):
        """Show channels for target selection"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        if not self.rate_limiter.check(user.id):
            await event.answer("⏱️ Please wait a moment before trying again.", alert=True)
            return
        
        if user.id not in self.user_clients:
            try:
                session_name = f"sessions/user_{user.id}"
                if os.path.exists(session_name + ".session"):
                    user_client = TelegramClient(session_name, API_ID, API_HASH)
                    await user_client.connect()
                    self.user_clients[user.id] = user_client
                else:
                    await event.edit("❌ Session not found. Please login again.")
                    return
            except Exception as e:
                await event.edit("❌ Error connecting to your account. Please login again.")
                return
        
        channels = await get_user_channels(self.user_clients[user.id], user.id)
        
        if not channels:
            await event.edit("❌ No channels/groups found in your account. Please make sure you have channels or groups.")
            return
        
        selection_text = "📤 **Add Target Channel**\n\nYour channels and groups:\n\n"
        
        for i, channel in enumerate(channels, 1):
            selection_text += f"{i}. **{channel['name']}** ({channel['type']})\n"
        
        selection_text += "\nClick the number to add as target channel:"
        
        buttons = []
        for i in range(1, len(channels) + 1):
            if i % 2 == 1:
                row = []
            row.append(Button.inline(f"{i}", f"add_target_{i}"))
            if i % 2 == 0 or i == len(channels):
                buttons.append(row)
        
        buttons.append([Button.inline("📋 View Current Targets", b"view_targets")])
        buttons.append([Button.inline("🔄 Refresh List", b"show_channels_target")])
        buttons.append([Button.inline("🔙 Back", b"show_dashboard")])
        
        # Store channel data for selection
        self.awaiting_channel_selection[user.id] = {
            'type': 'target',
            'channels': channels
        }
        
        await event.edit(selection_text, buttons=buttons)
    
    async def handle_channel_selection(self, event, selection_type: str, channel_index: int):
        """Handle channel selection from user's channels"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_channel_selection:
            await event.answer("❌ Selection expired. Please try again.", alert=True)
            return
        
        channel_data = self.awaiting_channel_selection[user.id]
        channels = channel_data['channels']
        
        if channel_index < 1 or channel_index > len(channels):
            await event.answer("❌ Invalid selection", alert=True)
            return
        
        selected_channel = channels[channel_index - 1]
        
        if selection_type == 'source':
            await self.set_source_channel(user.id, selected_channel, event)
        else:
            await self.add_target_channel(user.id, selected_channel, event)
    
    async def set_source_channel(self, user_id: int, channel_info: Dict, event):
        """Set source channel"""
        try:
            source_data = {
                'id': channel_info['id'],
                'name': channel_info['name'],
                'username': channel_info.get('username'),
                'set_time': datetime.now().isoformat()
            }
            
            self.source_channel[user_id] = source_data
            self.db.save_source_channel(user_id, source_data)
            
            if user_id in self.awaiting_channel_selection:
                del self.awaiting_channel_selection[user_id]
            
            success_text = f"""
✅ **Source Channel Set Successfully!**

**Channel:** {channel_info['name']}
**Type:** {channel_info['type']}

Now add target channels to start forwarding!
            """
            
            buttons = [
                [Button.inline("📤 Add Target Channel", b"show_channels_target"),
                 Button.inline("🚀 Start Forwarding", b"start_forwarding")],
                [Button.inline("📊 Dashboard", b"show_dashboard")]
            ]
            
            await event.edit(success_text, buttons=buttons)
            
        except Exception as e:
            logger.error(f"Error setting source channel: {e}")
            await event.edit("❌ Error setting source channel. Please try again.")
    
    async def add_target_channel(self, user_id: int, channel_info: Dict, event):
        """Add target channel"""
        try:
            # Check if user has reached the maximum number of target channels
            if user_id in self.target_channels and len(self.target_channels[user_id]) >= MAX_TARGET_CHANNELS:
                await event.edit(f"❌ You have reached the maximum number of target channels ({MAX_TARGET_CHANNELS}). Upgrade to Premium for unlimited channels.")
                return
            
            target_data = {
                'id': channel_info['id'],
                'name': channel_info['name'],
                'username': channel_info.get('username'),
                'added_time': datetime.now().isoformat()
            }
            
            if user_id not in self.target_channels:
                self.target_channels[user_id] = []
            
            # Check for duplicates
            if any(ch['id'] == channel_info['id'] for ch in self.target_channels[user_id]):
                await event.edit("❌ This channel is already in your target list.")
                return
            
            self.target_channels[user_id].append(target_data)
            self.db.save_target_channel(user_id, target_data)
            
            if user_id in self.awaiting_channel_selection:
                del self.awaiting_channel_selection[user_id]
            
            success_text = f"""
✅ **Target Channel Added Successfully!**

**Channel:** {channel_info['name']}
**Type:** {channel_info['type']}

**Total target channels:** {len(self.target_channels[user_id])}
            """
            
            buttons = [
                [Button.inline("➕ Add Another Target", b"show_channels_target"),
                 Button.inline("🚀 Start Forwarding", b"start_forwarding")],
                [Button.inline("📋 View All Targets", b"view_targets")]
            ]
            
            await event.edit(success_text, buttons=buttons)
            
        except Exception as e:
            logger.error(f"Error adding target channel: {e}")
            await event.edit("❌ Error adding target channel. Please try again.")
    
    async def view_targets(self, event):
        """View all target channels"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        targets = self.target_channels.get(user.id, [])
        
        if not targets:
            await event.edit("❌ No target channels set. Add target channels first.")
            return
        
        targets_text = "📤 **Target Channels**\n\n"
        
        for i, target in enumerate(targets, 1):
            targets_text += f"{i}. **{target['name']}**\n"
        
        targets_text += "\nManage your target channels:"
        
        buttons = [
            [Button.inline("➕ Add Target Channel", b"show_channels_target"),
             Button.inline("🗑️ Remove Target Channel", b"remove_target_channel")],
            [Button.inline("🔙 Back", b"show_dashboard")]
        ]
        
        await event.edit(targets_text, buttons=buttons)
    
    async def remove_target_channel(self, event):
        """Remove a target channel"""
        user = await event.get_sender()
        
        targets = self.target_channels.get(user.id, [])
        
        if not targets:
            await event.answer("❌ No target channels to remove", alert=True)
            return
        
        # Create buttons for each target
        buttons = []
        
        for i, target in enumerate(targets):
            if i % 2 == 0:
                row = []
            row.append(Button.inline(target['name'][:15], f"remove_target_{i}"))
            if i % 2 == 1 or i == len(targets) - 1:
                buttons.append(row)
        
        buttons.append([Button.inline("🔙 Back", b"view_targets")])
        
        await event.edit("🗑️ **Remove Target Channel**\n\nSelect a channel to remove:", buttons=buttons)
    
    async def confirm_remove_target(self, event, target_index: int):
        """Confirm removal of target channel"""
        user = await event.get_sender()
        
        targets = self.target_channels.get(user.id, [])
        
        if target_index < 0 or target_index >= len(targets):
            await event.answer("❌ Invalid selection", alert=True)
            return
        
        target = targets[target_index]
        
        # Remove from memory
        self.target_channels[user.id].pop(target_index)
        
        # Remove from database
        self.db.delete_target_channel(user.id, target['id'])
        
        await self.view_targets(event)
    
    # ==================== SETTINGS MANAGEMENT ====================
    
    async def show_settings(self, event):
        """Show user settings"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        settings = self.forward_settings.get(user.id, self.default_settings)
        
        settings_text = """
⚙️ **Forwarding Settings**

Configure how messages are forwarded:
        """
        
        buttons = [
            [
                Button.inline(f"📝 Hide Header: {'✅' if settings.get('hide_header') else '❌'}", b"toggle_hide_header"),
                Button.inline(f"🖼️ Forward Media: {'✅' if settings.get('forward_media') else '❌'}", b"toggle_forward_media")
            ],
            [
                Button.inline(f"🔗 URL Previews: {'✅' if settings.get('url_previews') else '❌'}", b"toggle_url_previews"),
                Button.inline(f"👤 Remove Usernames: {'✅' if settings.get('remove_usernames') else '❌'}", b"toggle_remove_usernames")
            ],
            [
                Button.inline(f"🔗 Remove Links: {'✅' if settings.get('remove_links') else '❌'}", b"toggle_remove_links"),
                Button.inline(f"⏱️ Delay: {settings.get('delay_seconds', 1)}s", b"adjust_delay")
            ],
            [
                Button.inline(f"📊 Daily Limit: {settings.get('forward_limit', 100)}", b"adjust_limit"),
                Button.inline("📝 Auto Caption", b"set_auto_caption")
            ],
            [
                Button.inline("🔤 Word Replacements", b"show_word_replacements"),
                Button.inline("🔗 Link Replacements", b"show_link_replacements")
            ],
            [
                Button.inline("🔙 Back", b"show_dashboard")
            ]
        ]
        
        await event.edit(settings_text, buttons=buttons)
    
    async def toggle_setting(self, event, setting_name: str):
        """Toggle a boolean setting"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        # Toggle the setting
        self.forward_settings[user.id][setting_name] = not self.forward_settings[user.id][setting_name]
        
        # Save to database
        self.db.save_user_settings(user.id, self.forward_settings[user.id])
        
        # Refresh settings UI
        await self.show_settings(event)
    
    async def adjust_delay(self, event):
        """Adjust message forwarding delay"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        current_delay = self.forward_settings[user.id].get('delay_seconds', 1)
        
        # Create options for delay
        delay_options = [0, 1, 2, 3, 5, 10]
        buttons = []
        
        for i, delay in enumerate(delay_options):
            if i % 3 == 0:
                row = []
            
            if delay == current_delay:
                row.append(Button.inline(f"✅ {delay}s", f"set_delay_{delay}"))
            else:
                row.append(Button.inline(f"{delay}s", f"set_delay_{delay}"))
            
            if i % 3 == 2 or i == len(delay_options) - 1:
                buttons.append(row)
        
        buttons.append([Button.inline("🔙 Back", b"show_settings")])
        
        await event.edit("⏱️ **Set Forwarding Delay**\n\nSelect delay between forwarded messages:", buttons=buttons)
    
    async def set_delay(self, event, delay: int):
        """Set message forwarding delay"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        self.forward_settings[user.id]['delay_seconds'] = delay
        
        # Save to database
        self.db.save_user_settings(user.id, self.forward_settings[user.id])
        
        await self.show_settings(event)
    
    async def adjust_limit(self, event):
        """Adjust daily forwarding limit"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        current_limit = self.forward_settings[user.id].get('forward_limit', 100)
        
        # Create options for limit
        limit_options = [50, 100, 200, 500, 1000, 2000]
        buttons = []
        
        for i, limit in enumerate(limit_options):
            if i % 3 == 0:
                row = []
            
            if limit == current_limit:
                row.append(Button.inline(f"✅ {limit}", f"set_limit_{limit}"))
            else:
                row.append(Button.inline(f"{limit}", f"set_limit_{limit}"))
            
            if i % 3 == 2 or i == len(limit_options) - 1:
                buttons.append(row)
        
        buttons.append([Button.inline("🔙 Back", b"show_settings")])
        
        await event.edit("📊 **Set Daily Forwarding Limit**\n\nSelect maximum messages to forward per day:", buttons=buttons)
    
    async def set_limit(self, event, limit: int):
        """Set daily forwarding limit"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        self.forward_settings[user.id]['forward_limit'] = limit
        
        # Save to database
        self.db.save_user_settings(user.id, self.forward_settings[user.id])
        
        await self.show_settings(event)
    
    async def set_auto_caption(self, event):
        """Set auto caption for forwarded messages"""
        user = await event.get_sender()
        
        if user.id not in self.forward_settings:
            self.forward_settings[user.id] = self.default_settings.copy()
        
        current_caption = self.forward_settings[user.id].get('auto_caption', '')
        
        instructions = f"""
📝 **Set Auto Caption**

This caption will be added to all forwarded messages.

**Current caption:** {current_caption or 'None'}

**Variables you can use:**
• `{{source}}` - Source channel name
• `{{date}}` - Current date
• `{{time}}` - Current time

Send your new caption or use `/cancel` to abort:
        """
        
        self.awaiting_caption[user.id] = True
        await event.edit(instructions)
    
    async def handle_caption_input(self, event):
        """Handle auto caption input"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_caption:
            return
        
        text = event.text.strip()
        
        if text.lower() == '/cancel':
            del self.awaiting_caption[user.id]
            await event.reply("❌ Caption setting cancelled.")
            return
        
        # Save caption
        self.forward_settings[user.id]['auto_caption'] = text
        self.db.save_user_settings(user.id, self.forward_settings[user.id])
        
        del self.awaiting_caption[user.id]
        
        await event.reply(f"✅ Auto caption set to: {text}")
    
    # ==================== WORD/LINK REPLACEMENTS ====================
    
    async def show_word_replacements(self, event):
        """Show word replacements management"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        user_replacements = self.word_replacements.get(user.id, {})
        
        replacements_text = "🔤 **Word Replacements**\n\n"
        
        if user_replacements:
            replacements_text += "**Current Replacements:**\n"
            for original, replacement in user_replacements.items():
                replacements_text += f"• `{original}` → `{replacement}`\n"
        else:
            replacements_text += "No word replacements set.\n"
        
        replacements_text += "\nManage your word replacements:"
        
        buttons = [
            [Button.inline("➕ Add Replacement", b"add_word_replacement"),
             Button.inline("🗑️ Remove Replacement", b"remove_word_replacement")],
            [Button.inline("🔙 Back", b"show_settings")]
        ]
        
        await event.edit(replacements_text, buttons=buttons)
    
    async def show_link_replacements(self, event):
        """Show link replacements management"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        user_replacements = self.link_replacements.get(user.id, {})
        
        replacements_text = "🔗 **Link Replacements**\n\n"
        
        if user_replacements:
            replacements_text += "**Current Replacements:**\n"
            for original, replacement in user_replacements.items():
                replacements_text += f"• `{original}` → `{replacement}`\n"
        else:
            replacements_text += "No link replacements set.\n"
        
        replacements_text += "\nManage your link replacements:"
        
        buttons = [
            [Button.inline("➕ Add Replacement", b"add_link_replacement"),
             Button.inline("🗑️ Remove Replacement", b"remove_link_replacement")],
            [Button.inline("🔙 Back", b"show_settings")]
        ]
        
        await event.edit(replacements_text, buttons=buttons)
    
    # ==================== DASHBOARD ====================
    
    async def show_dashboard(self, event):
        """Show user dashboard"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        # Get user statistics
        stats = self.db.get_statistics(user.id, 7)
        
        # Calculate totals
        total_messages = sum(stat['messages_forwarded'] for stat in stats)
        total_media = sum(stat['media_forwarded'] for stat in stats)
        total_errors = sum(stat['errors'] for stat in stats)
        
        # Get forwarding status
        is_forwarding = self.auto_forwarding.get(user.id, False)
        
        # Get source and target channels
        source_channel = self.source_channel.get(user.id, {})
        target_channels = self.target_channels.get(user.id, [])
        
        dashboard_text = f"""
📊 **Dashboard**

👋 Welcome, {user.first_name or 'User'}!

📈 **Statistics (Last 7 Days):**
• Messages Forwarded: {total_messages}
• Media Forwarded: {total_media}
• Errors: {total_errors}

⚙️ **Forwarding Status:**
• Status: {'🟢 Active' if is_forwarding else '🔴 Inactive'}
• Source Channel: {source_channel.get('name', 'Not set')}
• Target Channels: {len(target_channels)} set
        """
        
        buttons = [
            [Button.inline("📥 Set Source Channel", b"show_channels_source"),
             Button.inline("📤 Add Target Channel", b"show_channels_target")],
            [Button.inline("⚙️ Settings", b"show_settings"),
             Button.inline("📈 Statistics", b"show_statistics")],
            [Button.inline("🚀 " + ("Stop Forwarding" if is_forwarding else "Start Forwarding"), 
                          b"stop_forwarding" if is_forwarding else b"start_forwarding")]
        ]
        
        await event.edit(dashboard_text, buttons=buttons)
    
    async def show_statistics(self, event):
        """Show user statistics"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        # Get user statistics
        stats = self.db.get_statistics(user.id, 30)
        
        if not stats:
            await event.edit("📊 **Statistics**\n\nNo statistics available yet.")
            return
        
        # Calculate totals
        total_messages = sum(stat['messages_forwarded'] for stat in stats)
        total_media = sum(stat['media_forwarded'] for stat in stats)
        total_errors = sum(stat['errors'] for stat in stats)
        
        # Create statistics text
        stats_text = f"""
📊 **Statistics (Last 30 Days)**

📈 **Summary:**
• Messages Forwarded: {total_messages}
• Media Forwarded: {total_media}
• Errors: {total_errors}
• Success Rate: {((total_messages + total_media) / (total_messages + total_media + total_errors) * 100):.1f}%

📅 **Daily Statistics:**
        """
        
        for stat in stats[:7]:  # Show last 7 days
            date = stat['date']
            messages = stat['messages_forwarded']
            media = stat['media_forwarded']
            errors = stat['errors']
            
            stats_text += f"\n📅 {date}: {messages} messages, {media} media, {errors} errors"
        
        buttons = [
            [Button.inline("🔄 Refresh", b"show_statistics"),
             Button.inline("🔙 Back", b"show_dashboard")]
        ]
        
        await event.edit(stats_text, buttons=buttons)
    
    # ==================== FORWARDING CONTROL ====================
    
    async def start_forwarding(self, event):
        """Start auto forwarding"""
        user = await event.get_sender()
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        # Check if source channel is set
        if user.id not in self.source_channel:
            await event.answer("❌ Please set a source channel first", alert=True)
            return
        
        # Check if target channels are set
        if user.id not in self.target_channels or not self.target_channels[user.id]:
            await event.answer("❌ Please add at least one target channel first", alert=True)
            return
        
        # Start forwarding
        self.auto_forwarding[user.id] = True
        self.db.save_auto_forwarding(user.id, True)
        
        # Start message listener
        await self.start_message_listener(user.id)
        
        await self.show_dashboard(event)
        await event.answer("✅ Auto forwarding started", alert=True)
    
    async def stop_forwarding(self, event):
        """Stop auto forwarding"""
        user = await event.get_sender()
        
        if not await self.check_user_logged_in(user.id, event):
            return
        
        # Stop forwarding
        self.auto_forwarding[user.id] = False
        self.db.save_auto_forwarding(user.id, False)
        
        # Stop message listener
        await self.stop_message_listener(user.id)
        
        await self.show_dashboard(event)
        await event.answer("✅ Auto forwarding stopped", alert=True)
    
    # ==================== MESSAGE PROCESSING ====================
    
    async def process_and_forward_message(self, user_id: int, message):
        """Process and forward a message"""
        try:
            # Get user settings
            settings = self.forward_settings.get(user_id, self.default_settings)
            
            # Check if we should forward this message
            if not settings.get('forward_media', True) and message.media:
                return
            
            # Get target channels
            target_channels = self.target_channels.get(user_id, [])
            if not target_channels:
                return
            
            # Process message text
            text = message.text or ""
            
            # Apply word replacements
            word_replacements = self.word_replacements.get(user_id, {})
            for original, replacement in word_replacements.items():
                text = text.replace(original, replacement)
            
            # Apply link replacements
            link_replacements = self.link_replacements.get(user_id, {})
            for original, replacement in link_replacements.items():
                text = text.replace(original, replacement)
            
            # Remove usernames if requested
            if settings.get('remove_usernames', False):
                import re
                text = re.sub(r'@[\w]+', '', text)
            
            # Remove links if requested
            if settings.get('remove_links', False):
                import re
                text = re.sub(r'https?://[\w./?=&-]+', '', text)
            
            # Add auto caption if set
            auto_caption = settings.get('auto_caption', '')
            if auto_caption:
                # Replace variables
                source_channel = self.source_channel.get(user_id, {})
                auto_caption = auto_caption.replace('{{source}}', source_channel.get('name', 'Unknown'))
                auto_caption = auto_caption.replace('{{date}}', datetime.now().strftime('%Y-%m-%d'))
                auto_caption = auto_caption.replace('{{time}}', datetime.now().strftime('%H:%M:%S'))
                
                if text:
                    text = f"{text}\n\n{auto_caption}"
                else:
                    text = auto_caption
            
            # Add watermark if set
            watermark = settings.get('watermark', '')
            if watermark:
                if text:
                    text = f"{text}\n\n{watermark}"
                else:
                    text = watermark
            
            # Forward to all target channels
            for target in target_channels:
                try:
                    if message.media:
                        await safe_send_file(
                            self.user_clients[user_id],
                            target['id'],
                            message.media,
                            caption=text
                        )
                    else:
                        await safe_send_message(
                            self.user_clients[user_id],
                            target['id'],
                            text
                        )
                    
                    # Update statistics
                    self.db.update_statistics(
                        user_id,
                        messages=1 if not message.media else 0,
                        media=1 if message.media else 0
                    )
                    
                    # Apply delay
                    await asyncio.sleep(settings.get('delay_seconds', 1))
                    
                except Exception as e:
                    logger.error(f"Error forwarding message to {target['id']}: {e}")
                    self.db.update_statistics(user_id, errors=1)
        
        except Exception as e:
            logger.error(f"Error processing message: {e}")
            self.db.update_statistics(user_id, errors=1)
    
    # ==================== UTILITY METHODS ====================
    
    async def quick_start(self, event):
        """Quick start guide"""
        user = await event.get_sender()
        
        # Update user status in API
        await api_update_user(user.id)
        
        # Check if user is logged in
        if user.id not in self.user_sessions:
            await self.handle_login(event)
            return
        
        # Check if source channel is set
        if user.id not in self.source_channel:
            await self.show_channels_source(event)
            return
        
        # Check if target channels are set
        if user.id not in self.target_channels or not self.target_channels[user.id]:
            await self.show_channels_target(event)
            return
        
        # Check if forwarding is active
        if not self.auto_forwarding.get(user.id, False):
            await self.start_forwarding(event)
            return
        
        # Show dashboard
        await self.show_dashboard(event)
    
    async def show_force_subscribe(self, event):
        """Show force subscribe message"""
        force_sub_channel = self.db.get_system_setting('force_sub_channel')
        
        force_text = f"""
🔒 **Subscription Required**

You need to join our channel to use this bot.

**Channel:** {force_sub_channel}

Please join the channel and try again.
        """
        
        buttons = [
            [Button.url("📢 Join Channel", f"https://t.me/{force_sub_channel[1:]}")]
        ]
        
        await event.reply(force_text, buttons=buttons)
    
    async def upgrade_premium(self, event):
        """Handle premium upgrade"""
        await event.answer("Premium feature coming soon!", alert=True)
    
    async def premium_info(self, event):
        """Show premium information"""
        await event.answer("Premium feature coming soon!", alert=True)
    
    async def share_referral(self, event):
        """Share referral link"""
        await event.answer("Referral feature coming soon!", alert=True)
    
    async def referral_stats(self, event):
        """Show referral statistics"""
        await event.answer("Referral feature coming soon!", alert=True)
    
    async def watch_ad(self, event, user_id):
        """Handle ad watching"""
        # Mark ad as watched
        self.db.update_user_ad_status(user_id)
        
        # Remove from waiting state
        if user_id in self.awaiting_ad_confirmation:
            command = self.awaiting_ad_confirmation[user_id].get('command', '/start')
            del self.awaiting_ad_confirmation[user_id]
            
            # Execute the original command
            if command == '/start':
                await self.handle_start(event)
            elif command == '/dashboard':
                await self.show_dashboard(event)
            elif command == '/settings':
                await self.show_settings(event)
            elif command == '/stats':
                await self.show_statistics(event)
            else:
                await self.handle_start(event)
        
        await event.answer("✅ Thank you for watching the ad!", alert=True)
    
    async def skip_ad(self, event, user_id):
        """Handle ad skipping"""
        # Remove from waiting state
        if user_id in self.awaiting_ad_confirmation:
            del self.awaiting_ad_confirmation[user_id]
        
        await event.answer("⏭️ Ad skipped. You can continue using the bot.", alert=True)
