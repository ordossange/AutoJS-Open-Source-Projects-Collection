import os
import asyncio
import logging
import time
from datetime import datetime, timedelta
from typing import Dict, List, Optional, Any

from telethon import TelegramClient, events, Button
from telethon.tl.types import User, Channel, Message
from telethon.errors import FloodWaitError, ChannelPrivateError

from config import ADMIN_USER_IDS, BROADCAST_DELAY
from database_factory import get_database
from utils import (
    safe_send_message, safe_send_file, format_user_info, 
    format_channel_info, time_ago, create_progress_bar,
    create_table, create_stats_chart, escape_markdown
)

logger = logging.getLogger(__name__)

class AdminBot:
    """Admin-facing bot functionality"""
    
    def __init__(self, client: TelegramClient, db, user_bot):
        self.client = client
        self.db = db
        self.user_bot = user_bot  # Reference to user bot for control
        
        # Admin state tracking
        self.awaiting_broadcast: Dict[int, Dict] = {}
        self.awaiting_user_action: Dict[int, Dict] = {}
        self.awaiting_system_setting: Dict[int, Dict] = {}
        
        # Bot status
        self.maintenance_mode = False
    
    def is_admin(self, user_id: int) -> bool:
        """Check if user is admin"""
        return user_id in ADMIN_USER_IDS
    
    def register_handlers(self):
        """Register admin event handlers"""
        self.client.add_event_handler(self.handle_admin_commands, events.NewMessage(pattern='/admin'))
        self.client.add_event_handler(self.handle_admin_callback, events.CallbackQuery(data=lambda x: x.startswith(b'admin_')))
    
    async def handle_admin_commands(self, event):
        """Handle admin commands"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            return
        
        command = event.text.lower()
        
        if command == '/admin':
            await self.handle_admin_panel(event)
    
    async def handle_admin_callback(self, event):
        """Handle admin button callbacks"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        data = event.data.decode('utf-8')
        
        if data == 'admin_panel':
            await self.handle_admin_panel(event)
        elif data == 'admin_manage_users':
            await self.handle_manage_users(event)
        elif data == 'admin_view_stats':
            await self.handle_view_stats(event)
        elif data == 'admin_broadcast':
            await self.handle_broadcast_menu(event)
        elif data == 'admin_broadcast_all':
            await self.handle_broadcast_all(event)
        elif data == 'admin_broadcast_active':
            await self.handle_broadcast_active(event)
        elif data == 'admin_broadcast_inactive':
            await self.handle_broadcast_inactive(event)
        elif data == 'admin_broadcast_specific':
            await self.handle_broadcast_specific(event)
        elif data == 'admin_schedule_broadcast':
            await self.handle_schedule_broadcast(event)
        elif data == 'admin_broadcast_history':
            await self.handle_broadcast_history(event)
        elif data == 'admin_system_settings':
            await self.handle_system_settings(event)
        elif data == 'admin_toggle_maintenance':
            await self.handle_toggle_maintenance(event)
        elif data == 'admin_force_sub':
            await self.handle_force_subscribe(event)
        elif data == 'admin_reports':
            await self.handle_reports(event)
        elif data == 'admin_backup':
            await self.handle_backup(event)
        elif data == 'admin_create_backup':
            await self.handle_create_backup(event)
        elif data == 'admin_backup_history':
            await self.handle_backup_history(event)
        elif data == 'admin_restore_backup':
            await self.handle_restore_backup(event)
        elif data == 'admin_search_user':
            await self.handle_search_user(event)
        elif data == 'admin_delete_user':
            await self.handle_delete_user(event)
        elif data == 'admin_user_stats':
            await self.handle_user_stats(event)
        elif data == 'admin_stop_user_forwarding':
            await self.handle_stop_user_forwarding(event)
        elif data == 'admin_send_broadcast':
            await self.send_broadcast(event)
        elif data == 'admin_edit_broadcast':
            await self.edit_broadcast(event)
        elif data == 'admin_cancel_broadcast':
            await self.cancel_broadcast(event)
        elif data.startswith('set_source_'):
            channel_index = int(data.split('_')[2])
            await self.user_bot.handle_channel_selection(event, 'source', channel_index)
        elif data.startswith('add_target_'):
            channel_index = int(data.split('_')[2])
            await self.user_bot.handle_channel_selection(event, 'target', channel_index)
        elif data.startswith('remove_target_'):
            target_index = int(data.split('_')[2])
            await self.user_bot.confirm_remove_target(event, target_index)
        elif data.startswith('set_delay_'):
            delay = int(data.split('_')[2])
            await self.user_bot.set_delay(event, delay)
        elif data.startswith('set_limit_'):
            limit = int(data.split('_')[2])
            await self.user_bot.set_limit(event, limit)
        elif data.startswith('toggle_'):
            setting = data.split('_', 1)[1]
            await self.user_bot.toggle_setting(event, setting)
        elif data == 'show_help':
            await self.user_bot.handle_help(event)
        elif data == 'show_dashboard':
            await self.user_bot.show_dashboard(event)
        elif data == 'show_settings':
            await self.user_bot.show_settings(event)
        elif data == 'show_channels_source':
            await self.user_bot.show_channels_source(event)
        elif data == 'show_channels_target':
            await self.user_bot.show_channels_target(event)
        elif data == 'view_targets':
            await self.user_bot.view_targets(event)
        elif data == 'remove_target_channel':
            await self.user_bot.remove_target_channel(event)
        elif data == 'show_word_replacements':
            await self.user_bot.show_word_replacements(event)
        elif data == 'show_link_replacements':
            await self.user_bot.show_link_replacements(event)
        elif data == 'set_auto_caption':
            await self.user_bot.set_auto_caption(event)
        elif data == 'start_forwarding':
            await self.user_bot.start_forwarding(event)
        elif data == 'stop_forwarding':
            await self.user_bot.stop_forwarding(event)
        elif data == 'quick_start':
            await self.user_bot.quick_start(event)
        elif data == 'show_statistics':
            await self.user_bot.show_statistics(event)
        elif data == 'upgrade_premium':
            await self.user_bot.upgrade_premium(event)
        elif data == 'premium_info':
            await self.user_bot.premium_info(event)
        elif data == 'share_referral':
            await self.user_bot.share_referral(event)
        elif data == 'referral_stats':
            await self.user_bot.referral_stats(event)
        elif data == 'resend_code':
            await self.user_bot.resend_code(event)
        elif data == 'cancel_login':
            await self.user_bot.cancel_login(event)
        elif data.startswith('watch_ad_'):
            user_id = int(data.split('_')[2])
            await self.user_bot.watch_ad(event, user_id)
        elif data.startswith('skip_ad_'):
            user_id = int(data.split('_')[2])
            await self.user_bot.skip_ad(event, user_id)
        else:
            await event.answer("Unknown action", alert=True)
    
    # ==================== ADMIN COMMANDS ====================
    
    async def handle_admin_panel(self, event):
        """Handle admin panel command"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.reply("❌ Access denied. This command is for admins only.")
            return
        
        # Get system statistics
        stats = self.db.get_system_stats()
        
        # Get force subscribe channel
        force_sub_channel = self.db.get_system_setting('force_sub_channel')
        
        admin_text = f"""
🔧 **Admin Panel**

📊 **System Statistics:**
• Total Users: {stats.get('total_users', 0)}
• Active Users: {stats.get('active_users', 0)}
• Active Forwarding: {stats.get('active_forwarding', 0)}
• Weekly Messages: {stats.get('weekly_messages', 0)}
• Weekly Media: {stats.get('weekly_media', 0)}
• Weekly Errors: {stats.get('weekly_errors', 0)}

⚙️ **System Status:**
• Maintenance Mode: {'🟢 ON' if self.maintenance_mode else '🔴 OFF'}
• Bot Status: 🟢 Running
• Force Subscribe Channel: {force_sub_channel or 'Not set'}
        """
        
        buttons = [
            [Button.inline("👥 Manage Users", b"admin_manage_users"),
             Button.inline("📊 View Statistics", b"admin_view_stats")],
            [Button.inline("📢 Broadcast System", b"admin_broadcast"),
             Button.inline("🔧 System Settings", b"admin_system_settings")],
            [Button.inline("📋 User Reports", b"admin_reports"),
             Button.inline("💾 Backup & Restore", b"admin_backup")],
            [Button.inline("🔄 Maintenance Mode", b"admin_toggle_maintenance"),
             Button.inline("🔙 Back", b"main_menu")]
        ]
        
        await event.reply(admin_text, buttons=buttons)
    
    async def handle_broadcast_menu(self, event):
        """Handle broadcast menu"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get user counts
        conn, cursor = self.db.get_connection()
        
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in'")
        total_users = cursor.fetchone()['count']
        
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND last_active >= date('now', '-7 days')")
        active_users = cursor.fetchone()['count']
        
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND (last_active < date('now', '-7 days') OR last_active IS NULL)")
        inactive_users = cursor.fetchone()['count']
        
        conn.close()
        
        broadcast_text = f"""
📢 **Broadcast System**

Send messages to all bot users or specific groups:

**User Counts:**
• Total Users: {total_users}
• Active Users (7 days): {active_users}
• Inactive Users: {inactive_users}

**Options:**
• Send to all users
• Send to active users only
• Send to inactive users only
• Send to specific users
• Schedule broadcast
        """
        
        buttons = [
            [Button.inline("📢 Broadcast to All", b"admin_broadcast_all"),
             Button.inline("👥 Broadcast to Active", b"admin_broadcast_active")],
            [Button.inline("😴 Broadcast to Inactive", b"admin_broadcast_inactive"),
             Button.inline("🎯 Broadcast to Specific", b"admin_broadcast_specific")],
            [Button.inline("📅 Schedule Broadcast", b"admin_schedule_broadcast"),
             Button.inline("📊 Broadcast History", b"admin_broadcast_history")],
            [Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(broadcast_text, buttons=buttons)
    
    async def handle_broadcast_all(self, event):
        """Initiate broadcast to all users"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Check if there's an active broadcast session
        if user.id in self.awaiting_broadcast:
            await event.answer("❌ You already have an active broadcast session", alert=True)
            return
        
        # Get user count
        conn, cursor = self.db.get_connection()
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in'")
        total_users = cursor.fetchone()['count']
        conn.close()
        
        broadcast_text = f"""
📢 **Broadcast to All Users**

Total users: {total_users}

Please send the message you want to broadcast. You can include:

• Text with formatting (bold, italic, etc.)
• Images (send with caption)
• Videos (send with caption)
• Documents (send with caption)

**Commands:**
• `/cancel` - Cancel broadcast
• `/preview` - Preview message before sending

Send your message now:
        """
        
        self.awaiting_broadcast[user.id] = {
            'type': 'all',
            'message': None,
            'media': None,
            'preview': False
        }
        
        await event.edit(broadcast_text)
    
    async def handle_broadcast_active(self, event):
        """Initiate broadcast to active users only"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get active user count
        conn, cursor = self.db.get_connection()
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND last_active >= date('now', '-7 days')")
        active_users = cursor.fetchone()['count']
        conn.close()
        
        broadcast_text = f"""
📢 **Broadcast to Active Users**

Active users (last 7 days): {active_users}

Please send the message you want to broadcast to active users only.

Send your message now:
        """
        
        self.awaiting_broadcast[user.id] = {
            'type': 'active',
            'message': None,
            'media': None,
            'preview': False
        }
        
        await event.edit(broadcast_text)
    
    async def handle_broadcast_inactive(self, event):
        """Initiate broadcast to inactive users only"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get inactive user count
        conn, cursor = self.db.get_connection()
        cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND (last_active < date('now', '-7 days') OR last_active IS NULL)")
        inactive_users = cursor.fetchone()['count']
        conn.close()
        
        broadcast_text = f"""
📢 **Broadcast to Inactive Users**

Inactive users: {inactive_users}

Please send the message you want to broadcast to inactive users only.

Send your message now:
        """
        
        self.awaiting_broadcast[user.id] = {
            'type': 'inactive',
            'message': None,
            'media': None,
            'preview': False
        }
        
        await event.edit(broadcast_text)
    
    async def handle_broadcast_specific(self, event):
        """Initiate broadcast to specific users"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        broadcast_text = """
📢 **Broadcast to Specific Users**

Please send the user IDs (separated by commas) of the users you want to broadcast to.

Example: `123456789,987654321`

After sending user IDs, you'll be prompted to send the message.
        """
        
        self.awaiting_broadcast[user.id] = {
            'type': 'specific',
            'user_ids': None,
            'message': None,
            'media': None,
            'preview': False
        }
        
        await event.edit(broadcast_text)
    
    async def handle_schedule_broadcast(self, event):
        """Schedule a broadcast for later"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        broadcast_text = """
📅 **Schedule Broadcast**

Please send the schedule details in this format:

`YYYY-MM-DD HH:MM | Broadcast Type | Message`

Example: `2023-12-25 10:00 | all | Merry Christmas!`

**Broadcast Types:**
• `all` - All users
• `active` - Active users only
• `inactive` - Inactive users only
        """
        
        self.awaiting_broadcast[user.id] = {
            'type': 'schedule',
            'scheduled_time': None,
            'broadcast_type': None,
            'message': None
        }
        
        await event.edit(broadcast_text)
    
    async def handle_broadcast_history(self, event):
        """Show broadcast history"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get broadcast history from database
        broadcasts = self.db.get_broadcast_history(10)
        
        if not broadcasts:
            await event.edit("📊 **Broadcast History**\n\nNo broadcasts sent yet.")
            return
        
        history_text = "📊 **Broadcast History**\n\n"
        
        for broadcast in broadcasts:
            history_text += f"**ID:** {broadcast['id']}\n"
            history_text += f"**Type:** {broadcast['broadcast_type']}\n"
            history_text += f"**Message:** {broadcast['message'][:50]}{'...' if len(broadcast['message']) > 50 else ''}\n"
            history_text += f"**Sent:** {broadcast['success_count']}/{broadcast['sent_count']}\n"
            history_text += f"**Errors:** {broadcast['error_count']}\n"
            history_text += f"**Date:** {broadcast['created_at']}\n\n"
        
        buttons = [
            [Button.inline("🔄 Refresh", b"admin_broadcast_history"),
             Button.inline("🔙 Back", b"admin_broadcast")]
        ]
        
        await event.edit(history_text, buttons=buttons)
    
    async def handle_manage_users(self, event):
        """Show user management for admins"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get users from database
        users = self.db.get_all_users(20)
        
        if not users:
            await event.edit("❌ No users found.")
            return
        
        users_text = "👥 **User Management**\n\nRecent users:\n\n"
        
        for u in users[:10]:  # Show only first 10 for UI
            user_id = u['user_id']
            first_name = u['first_name'] or 'Unknown'
            username = u['username'] or 'N/A'
            last_active = u['last_active'] or 'Never'
            status = u['status']
            
            users_text += f"• **{first_name}** (@{username}) - ID: {user_id}\n"
            users_text += f"  Status: {status} | Last Active: {time_ago(last_active)}\n\n"
        
        users_text += "\nSelect an action:"
        
        buttons = [
            [Button.inline("🔍 Search User", b"admin_search_user"),
             Button.inline("🗑️ Delete User Data", b"admin_delete_user")],
            [Button.inline("📊 View User Stats", b"admin_user_stats"),
             Button.inline("⏸️ Stop User Forwarding", b"admin_stop_user_forwarding")],
            [Button.inline("🔄 Refresh", b"admin_manage_users"),
             Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(users_text, buttons=buttons)
    
    async def handle_view_stats(self, event):
        """Show system statistics for admins"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get statistics from database
        stats = self.db.get_system_stats()
        
        # Create statistics chart
        chart_data = {
            "Messages": stats.get('weekly_messages', 0),
            "Media": stats.get('weekly_media', 0),
            "Errors": stats.get('weekly_errors', 0)
        }
        
        stats_text = f"""
📊 **System Statistics**

👥 **Users:**
• Total Users: {stats.get('total_users', 0)}
• Active Users: {stats.get('active_users', 0)}
• Active Forwarding: {stats.get('active_forwarding', 0)}

📈 **Last 7 Days:**
• Messages Forwarded: {stats.get('weekly_messages', 0)}
• Media Forwarded: {stats.get('weekly_media', 0)}
• Errors: {stats.get('weekly_errors', 0)}

📈 **Last 30 Days:**
• Messages Forwarded: {stats.get('monthly_messages', 0)}
• Media Forwarded: {stats.get('monthly_media', 0)}
• Errors: {stats.get('monthly_errors', 0)}
        """
        
        stats_text += f"\n\n{create_stats_chart(chart_data, 'Weekly Activity')}"
        
        buttons = [
            [Button.inline("🔄 Refresh", b"admin_view_stats"),
             Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(stats_text, buttons=buttons)
    
    async def handle_system_settings(self, event):
        """Show system settings for admins"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get system settings
        maintenance_mode = self.db.get_system_setting('maintenance_mode')
        maintenance_mode = bool(int(maintenance_mode)) if maintenance_mode else False
        
        force_sub_channel = self.db.get_system_setting('force_sub_channel')
        
        settings_text = f"""
🔧 **System Settings**

⚙️ **Current Settings:**
• Maintenance Mode: {'🟢 ON' if maintenance_mode else '🔴 OFF'}
• Force Subscribe Channel: {force_sub_channel or 'Not set'}

Select an option to change:
        """
        
        buttons = [
            [Button.inline(f"🔄 Maintenance Mode: {'ON' if maintenance_mode else 'OFF'}", b"admin_toggle_maintenance"),
             Button.inline(f"📢 Force Subscribe: {force_sub_channel or 'Not set'}", b"admin_force_sub")],
            [Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(settings_text, buttons=buttons)
    
    async def handle_toggle_maintenance(self, event):
        """Toggle maintenance mode"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get current setting
        maintenance_mode = self.db.get_system_setting('maintenance_mode')
        maintenance_mode = bool(int(maintenance_mode)) if maintenance_mode else False
        
        # Toggle setting
        new_mode = not maintenance_mode
        self.maintenance_mode = new_mode
        self.db.set_system_setting('maintenance_mode', str(int(new_mode)))
        
        status = "enabled" if new_mode else "disabled"
        await event.answer(f"✅ Maintenance mode {status}", alert=True)
        
        # Refresh settings
        await self.handle_system_settings(event)
    
    async def handle_force_subscribe(self, event):
        """Handle force subscribe channel setting"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        self.awaiting_system_setting[user.id] = {
            'setting': 'force_sub_channel',
            'step': 'waiting_input'
        }
        
        current_channel = self.db.get_system_setting('force_sub_channel')
        
        instructions = f"""
📢 **Set Force Subscribe Channel**

This channel will be required for users to join before using the bot.

**Current Channel:** {current_channel or 'Not set'}

Please send the new channel username (e.g., @YourChannel) or send 'disable' to disable force subscribe:

Send now or type 'cancel' to abort:
        """
        
        await event.edit(instructions)
    
    async def handle_system_setting_input(self, event):
        """Handle system setting input"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_system_setting:
            return
        
        setting_data = self.awaiting_system_setting[user.id]
        setting = setting_data['setting']
        input_text = event.text.strip()
        
        if input_text.lower() == 'cancel':
            del self.awaiting_system_setting[user.id]
            await event.reply("❌ Setting update cancelled.")
            return
        
        if setting == 'force_sub_channel':
            if input_text.lower() == 'disable':
                # Disable force subscribe
                self.db.set_system_setting('force_sub_channel', '')
                await event.reply("✅ Force subscribe channel disabled.")
            else:
                # Validate channel format
                if not input_text.startswith('@'):
                    await event.reply("❌ Invalid channel format. Please use @username format.")
                    return
                
                # Update force subscribe channel
                self.db.set_system_setting('force_sub_channel', input_text)
                await event.reply(f"✅ Force subscribe channel set to {input_text}")
            
            del self.awaiting_system_setting[user.id]
            await self.handle_system_settings(event)
    
    async def handle_reports(self, event):
        """Show user reports"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get pending reports
        reports = self.db.get_reports('pending')
        
        if not reports:
            await event.edit("📋 **User Reports**\n\nNo pending reports.")
            return
        
        reports_text = "📋 **User Reports**\n\n"
        
        for report in reports[:5]:  # Show only first 5 for UI
            report_id = report['id']
            user_id = report['user_id']
            report_type = report['report_type']
            message = report['message'][:50] + ('...' if len(report['message']) > 50 else '')
            created_at = report['created_at']
            
            reports_text += f"**Report ID:** {report_id}\n"
            reports_text += f"**User ID:** {user_id}\n"
            reports_text += f"**Type:** {report_type}\n"
            reports_text += f"**Message:** {message}\n"
            reports_text += f"**Date:** {created_at}\n\n"
        
        reports_text += "\nSelect an action:"
        
        buttons = [
            [Button.inline("📝 View Report Details", b"admin_view_report"),
             Button.inline("✅ Mark as Resolved", b"admin_resolve_report")],
            [Button.inline("🔄 Refresh", b"admin_reports"),
             Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(reports_text, buttons=buttons)
    
    async def handle_backup(self, event):
        """Show backup options"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        backup_text = """
💾 **Backup & Restore**

**Backup Options:**
• Create Database Backup
• View Backup History
• Restore from Backup

**Warning:** Restoring from backup will overwrite current data.
        """
        
        buttons = [
            [Button.inline("💾 Create Backup", b"admin_create_backup"),
             Button.inline("📋 View Backup History", b"admin_backup_history")],
            [Button.inline("🔄 Restore from Backup", b"admin_restore_backup"),
             Button.inline("🔙 Back", b"admin_panel")]
        ]
        
        await event.edit(backup_text, buttons=buttons)
    
    async def handle_create_backup(self, event):
        """Create database backup"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Create backup
        success = self.db.create_backup()
        
        if success:
            await event.answer("✅ Backup created successfully", alert=True)
        else:
            await event.answer("❌ Error creating backup", alert=True)
        
        await self.handle_backup(event)
    
    async def handle_backup_history(self, event):
        """Show backup history"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get backup history
        backups = self.db.get_backup_history()
        
        if not backups:
            await event.edit("📋 **Backup History**\n\nNo backups found.")
            return
        
        history_text = "📋 **Backup History**\n\n"
        
        for backup in backups:
            history_text += f"**ID:** {backup['id']}\n"
            history_text += f"**Filename:** {backup['filename']}\n"
            history_text += f"**Size:** {backup['size']}\n"
            history_text += f"**Date:** {backup['created_at']}\n\n"
        
        buttons = [
            [Button.inline("🔄 Refresh", b"admin_backup_history"),
             Button.inline("🔙 Back", b"admin_backup")]
        ]
        
        await event.edit(history_text, buttons=buttons)
    
    async def handle_restore_backup(self, event):
        """Restore from backup"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        # Get backup history
        backups = self.db.get_backup_history()
        
        if not backups:
            await event.edit("📋 **Backup History**\n\nNo backups found.")
            return
        
        history_text = "🔄 **Restore from Backup**\n\nSelect a backup to restore:\n\n"
        
        for backup in backups:
            history_text += f"**ID:** {backup['id']} - {backup['created_at']}\n"
        
        history_text += "\n**Warning:** This will overwrite all current data!"
        
        buttons = []
        
        for backup in backups:
            buttons.append([Button.inline(f"Restore {backup['id']}", f"restore_backup_{backup['id']}")])
        
        buttons.append([Button.inline("🔙 Back", b"admin_backup")])
        
        await event.edit(history_text, buttons=buttons)
    
    async def handle_search_user(self, event):
        """Search for a user"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        self.awaiting_user_action[user.id] = {
            'action': 'search',
            'step': 'waiting_input'
        }
        
        await event.edit("🔍 **Search User**\n\nPlease send the user ID or username to search:")
    
    async def handle_delete_user(self, event):
        """Delete user data"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        self.awaiting_user_action[user.id] = {
            'action': 'delete',
            'step': 'waiting_input'
        }
        
        await event.edit("🗑️ **Delete User Data**\n\nPlease send the user ID to delete all data for that user:")
    
    async def handle_user_stats(self, event):
        """View user statistics"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        self.awaiting_user_action[user.id] = {
            'action': 'stats',
            'step': 'waiting_input'
        }
        
        await event.edit("📊 **View User Stats**\n\nPlease send the user ID to view statistics for that user:")
    
    async def handle_stop_user_forwarding(self, event):
        """Stop user forwarding"""
        user = await event.get_sender()
        
        if not self.is_admin(user.id):
            await event.answer("❌ Access denied", alert=True)
            return
        
        self.awaiting_user_action[user.id] = {
            'action': 'stop_forwarding',
            'step': 'waiting_input'
        }
        
        await event.edit("⏸️ **Stop User Forwarding**\n\nPlease send the user ID to stop forwarding for that user:")
    
    # ==================== BROADCAST HANDLING ====================
    
    async def handle_broadcast_message(self, event):
        """Handle broadcast message input"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_broadcast:
            return
        
        broadcast_data = self.awaiting_broadcast[user.id]
        
        # Handle specific user IDs input
        if broadcast_data['type'] == 'specific' and not broadcast_data.get('user_ids'):
            user_ids_text = event.text.strip()
            
            try:
                # Parse user IDs
                user_ids = [int(uid.strip()) for uid in user_ids_text.split(',')]
                
                # Validate user IDs
                conn, cursor = self.db.get_connection()
                placeholders = ','.join(['%s'] * len(user_ids))
                cursor.execute(f"SELECT user_id FROM users WHERE user_id IN ({placeholders}) AND status = 'logged_in'", user_ids)
                valid_users = [row['user_id'] for row in cursor.fetchall()]
                conn.close()
                
                if not valid_users:
                    await event.reply("❌ No valid users found with the provided IDs.")
                    return
                
                broadcast_data['user_ids'] = valid_users
                
                await event.reply(f"✅ Found {len(valid_users)} valid users. Now send the message you want to broadcast.")
                return
                
            except ValueError:
                await event.reply("❌ Invalid user IDs format. Please use comma-separated numbers.")
                return
        
        # Handle scheduled broadcast input
        if broadcast_data['type'] == 'schedule':
            schedule_text = event.text.strip()
            
            try:
                # Parse schedule: "YYYY-MM-DD HH:MM | type | message"
                parts = schedule_text.split('|', 2)
                if len(parts) != 3:
                    await event.reply("❌ Invalid format. Please use: `YYYY-MM-DD HH:MM | type | message`")
                    return
                
                time_part = parts[0].strip()
                broadcast_type = parts[1].strip().lower()
                message = parts[2].strip()
                
                # Validate broadcast type
                if broadcast_type not in ['all', 'active', 'inactive']:
                    await event.reply("❌ Invalid broadcast type. Use: all, active, or inactive")
                    return
                
                # Parse and validate time
                try:
                    scheduled_time = datetime.strptime(time_part, "%Y-%m-%d %H:%M")
                    if scheduled_time <= datetime.now():
                        await event.reply("❌ Scheduled time must be in the future.")
                        return
                except ValueError:
                    await event.reply("❌ Invalid time format. Use: YYYY-MM-DD HH:MM")
                    return
                
                # Save to database
                conn, cursor = self.db.get_connection()
                cursor.execute("""
                    INSERT INTO scheduled_broadcasts 
                    (admin_id, scheduled_time, broadcast_type, message, created_at)
                    VALUES (%s, %s, %s, %s, %s)
                """, (user.id, scheduled_time.isoformat(), broadcast_type, message, datetime.now().isoformat()))
                conn.commit()
                conn.close()
                
                # Remove from awaiting state
                del self.awaiting_broadcast[user.id]
                
                await event.reply(f"✅ Broadcast scheduled for {scheduled_time.strftime('%Y-%m-%d %H:%M')}")
                return
                
            except Exception as e:
                logger.error(f"Error scheduling broadcast: {e}")
                await event.reply("❌ Error scheduling broadcast. Please check your format.")
                return
        
        # Handle preview command
        if event.text and event.text.lower() == '/preview':
            if broadcast_data.get('message') or broadcast_data.get('media'):
                await self.show_broadcast_preview(user.id, event)
            else:
                await event.reply("❌ No message to preview. Send a message first.")
            return
        
        # Handle cancel command
        if event.text and event.text.lower() == '/cancel':
            del self.awaiting_broadcast[user.id]
            await event.reply("❌ Broadcast cancelled.")
            return
        
        # Store message content
        if event.message.media:
            broadcast_data['media'] = event.message.media
            broadcast_data['message'] = event.message.message or ""
        else:
            broadcast_data['message'] = event.text or ""
        
        # Show preview and confirmation
        await self.show_broadcast_preview(user.id, event)
    
    async def show_broadcast_preview(self, admin_id: int, event):
        """Show broadcast preview and confirmation"""
        broadcast_data = self.awaiting_broadcast[admin_id]
        
        preview_text = """
📋 **Broadcast Preview**

Your message will look like this:

---
        """
        
        if broadcast_data.get('media'):
            preview_text += "[Media with caption]\n"
        
        if broadcast_data.get('message'):
            preview_text += broadcast_data['message']
        
        preview_text += "\n---"
        
        # Get recipient count
        conn, cursor = self.db.get_connection()
        
        if broadcast_data['type'] == 'all':
            cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in'")
            recipient_count = cursor.fetchone()['count']
        elif broadcast_data['type'] == 'active':
            cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND last_active >= date('now', '-7 days')")
            recipient_count = cursor.fetchone()['count']
        elif broadcast_data['type'] == 'inactive':
            cursor.execute("SELECT COUNT(*) FROM users WHERE status = 'logged_in' AND (last_active < date('now', '-7 days') OR last_active IS NULL)")
            recipient_count = cursor.fetchone()['count']
        elif broadcast_data['type'] == 'specific':
            recipient_count = len(broadcast_data['user_ids'])
        else:
            recipient_count = 0
        
        conn.close()
        
        preview_text += f"\n\n**Recipients:** {recipient_count} users"
        preview_text += "\n\nDo you want to send this broadcast?"
        
        buttons = [
            [Button.inline("✅ Send Now", b"admin_send_broadcast"),
             Button.inline("✏️ Edit Message", b"admin_edit_broadcast")],
            [Button.inline("❌ Cancel", b"admin_cancel_broadcast")]
        ]
        
        await event.edit(preview_text, buttons=buttons)
    
    async def send_broadcast(self, event):
        """Send the broadcast"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_broadcast:
            await event.answer("❌ No active broadcast session", alert=True)
            return
        
        broadcast_data = self.awaiting_broadcast[user.id]
        
        # Get recipients
        conn, cursor = self.db.get_connection()
        
        if broadcast_data['type'] == 'all':
            cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in'")
            recipients = [row['user_id'] for row in cursor.fetchall()]
        elif broadcast_data['type'] == 'active':
            cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in' AND last_active >= date('now', '-7 days')")
            recipients = [row['user_id'] for row in cursor.fetchall()]
        elif broadcast_data['type'] == 'inactive':
            cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in' AND (last_active < date('now', '-7 days') OR last_active IS NULL)")
            recipients = [row['user_id'] for row in cursor.fetchall()]
        elif broadcast_data['type'] == 'specific':
            recipients = broadcast_data['user_ids']
        else:
            recipients = []
        
        conn.close()
        
        if not recipients:
            await event.edit("❌ No recipients found.")
            return
        
        # Initialize counters
        success_count = 0
        error_count = 0
        
        # Create broadcast history entry
        message_preview = broadcast_data['message'][:100] + ('...' if len(broadcast_data['message']) > 100 else '')
        broadcast_id = self.db.save_broadcast(
            user.id, 
            broadcast_data['type'], 
            message_preview,
            len(recipients),
            0,
            0
        )
        
        # Send progress message
        progress_text = f"📢 **Sending Broadcast**\n\nTotal recipients: {len(recipients)}\n\nProgress: 0/{len(recipients)}"
        progress_message = await event.edit(progress_text)
        
        # Send broadcast
        for i, recipient_id in enumerate(recipients):
            try:
                if broadcast_data.get('media'):
                    await safe_send_file(
                        self.client,
                        recipient_id,
                        broadcast_data['media'],
                        caption=broadcast_data['message']
                    )
                else:
                    await safe_send_message(
                        self.client,
                        recipient_id,
                        broadcast_data['message']
                    )
                
                success_count += 1
                
                # Update progress every 10 messages
                if (i + 1) % 10 == 0 or i == len(recipients) - 1:
                    progress_text = f"📢 **Sending Broadcast**\n\nTotal recipients: {len(recipients)}\n\nProgress: {i + 1}/{len(recipients)}\n\n✅ Success: {success_count}\n❌ Errors: {error_count}"
                    progress_text += f"\n\n{create_progress_bar(i + 1, len(recipients))}"
                    await progress_message.edit(progress_text)
                
                # Rate limiting
                await asyncio.sleep(BROADCAST_DELAY)
                
            except Exception as e:
                logger.error(f"Error sending broadcast to {recipient_id}: {e}")
                error_count += 1
        
        # Update broadcast history
        conn, cursor = self.db.get_connection()
        cursor.execute("""
            UPDATE broadcast_history 
            SET success_count = %s, error_count = %s
            WHERE id = %s
        """, (success_count, error_count, broadcast_id))
        conn.commit()
        conn.close()
        
        # Show final results
        result_text = f"""
✅ **Broadcast Completed**

**Results:**
• Total recipients: {len(recipients)}
• Successfully sent: {success_count}
• Failed: {error_count}
• Success rate: {(success_count/len(recipients)*100):.1f}%

Broadcast ID: {broadcast_id}
        """
        
        buttons = [
            [Button.inline("📊 View Details", b"admin_broadcast_details"),
             Button.inline("🔙 Back to Menu", b"admin_broadcast")]
        ]
        
        await progress_message.edit(result_text, buttons=buttons)
        
        # Clean up
        del self.awaiting_broadcast[user.id]
    
    async def edit_broadcast(self, event):
        """Edit broadcast message"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_broadcast:
            await event.answer("❌ No active broadcast session", alert=True)
            return
        
        broadcast_data = self.awaiting_broadcast[user.id]
        
        # Reset message
        broadcast_data['message'] = None
        broadcast_data['media'] = None
        
        await event.edit("✏️ **Edit Message**\n\nPlease send the new message:")
    
    async def cancel_broadcast(self, event):
        """Cancel broadcast"""
        user = await event.get_sender()
        
        if user.id in self.awaiting_broadcast:
            del self.awaiting_broadcast[user.id]
        
        await self.handle_broadcast_menu(event)
    
    # ==================== USER ACTION HANDLING ====================
    
    async def handle_user_action_input(self, event):
        """Handle user action input"""
        user = await event.get_sender()
        
        if user.id not in self.awaiting_user_action:
            return
        
        action_data = self.awaiting_user_action[user.id]
        action = action_data['action']
        input_text = event.text.strip()
        
        if action == 'search':
            # Search for user
            try:
                # Check if input is a user ID or username
                if input_text.isdigit():
                    user_id = int(input_text)
                    user_info = self.db.get_user_session(user_id)
                elif input_text.startswith('@'):
                    username = input_text[1:]
                    # Search by username in database
                    conn, cursor = self.db.get_connection()
                    cursor.execute("SELECT * FROM users WHERE username = %s", (username,))
                    user_data = cursor.fetchone()
                    conn.close()
                    
                    if user_data:
                        user_info = dict(user_data)
                    else:
                        user_info = None
                else:
                    await event.reply("❌ Please provide a valid user ID or username.")
                    return
                
                if user_info:
                    info_text = format_user_info(user_info)
                    await event.reply(info_text)
                else:
                    await event.reply("❌ User not found.")
                
            except Exception as e:
                logger.error(f"Error searching for user: {e}")
                await event.reply("❌ Error searching for user.")
            
            del self.awaiting_user_action[user.id]
        
        elif action == 'delete':
            # Delete user data
            try:
                user_id = int(input_text)
                
                # Check if user exists
                user_info = self.db.get_user_session(user_id)
                if not user_info:
                    await event.reply("❌ User not found.")
                    return
                
                # Stop forwarding if active
                if user_id in self.user_bot.auto_forwarding and self.user_bot.auto_forwarding[user_id]:
                    await self.user_bot.stop_forwarding(user_id)
                
                # Disconnect user client
                if user_id in self.user_bot.user_clients:
                    try:
                        await self.user_bot.user_clients[user_id].disconnect()
                    except:
                        pass
                    del self.user_bot.user_clients[user_id]
                
                # Remove from memory
                if user_id in self.user_bot.user_sessions:
                    del self.user_bot.user_sessions[user_id]
                
                # Delete from database
                success = self.db.delete_user_data(user_id)
                
                if success:
                    await event.reply(f"✅ All data for user {user_id} has been deleted.")
                else:
                    await event.reply("❌ Error deleting user data.")
                
            except ValueError:
                await event.reply("❌ Please provide a valid user ID.")
            except Exception as e:
                logger.error(f"Error deleting user data: {e}")
                await event.reply("❌ Error deleting user data.")
            
            del self.awaiting_user_action[user.id]
        
        elif action == 'stats':
            # View user statistics
            try:
                user_id = int(input_text)
                
                # Check if user exists
                user_info = self.db.get_user_session(user_id)
                if not user_info:
                    await event.reply("❌ User not found.")
                    return
                
                # Get statistics
                stats = self.db.get_statistics(user_id, 30)
                
                if not stats:
                    await event.reply("📊 **User Statistics**\n\nNo statistics available for this user.")
                    return
                
                # Calculate totals
                total_messages = sum(stat['messages_forwarded'] for stat in stats)
                total_media = sum(stat['media_forwarded'] for stat in stats)
                total_errors = sum(stat['errors'] for stat in stats)
                
                # Create statistics text
                stats_text = f"📊 **User Statistics for {user_info['first_name'] or 'Unknown'}**\n\n"
                stats_text += f"**User ID:** {user_id}\n"
                stats_text += f"**Username:** @{user_info['username'] or 'N/A'}\n"
                stats_text += f"**Status:** {user_info['status']}\n\n"
                
                stats_text += f"**Summary (Last 30 Days):**\n"
                stats_text += f"• Messages Forwarded: {total_messages}\n"
                stats_text += f"• Media Forwarded: {total_media}\n"
                stats_text += f"• Errors: {total_errors}\n"
                stats_text += f"• Success Rate: {((total_messages + total_media) / (total_messages + total_media + total_errors) * 100):.1f}%\n\n"
                
                stats_text += f"**Daily Statistics (Last 7 Days):**\n"
                
                for stat in stats[:7]:  # Show last 7 days
                    date = stat['date']
                    messages = stat['messages_forwarded']
                    media = stat['media_forwarded']
                    errors = stat['errors']
                    
                    stats_text += f"📅 {date}: {messages} messages, {media} media, {errors} errors\n"
                
                await event.reply(stats_text)
                
            except ValueError:
                await event.reply("❌ Please provide a valid user ID.")
            except Exception as e:
                logger.error(f"Error viewing user statistics: {e}")
                await event.reply("❌ Error viewing user statistics.")
            
            del self.awaiting_user_action[user.id]
        
        elif action == 'stop_forwarding':
            # Stop user forwarding
            try:
                user_id = int(input_text)
                
                # Check if user exists
                user_info = self.db.get_user_session(user_id)
                if not user_info:
                    await event.reply("❌ User not found.")
                    return
                
                # Stop forwarding
                if user_id in self.user_bot.auto_forwarding and self.user_bot.auto_forwarding[user_id]:
                    await self.user_bot.stop_forwarding(user_id)
                    await event.reply(f"✅ Forwarding stopped for user {user_id}.")
                else:
                    await event.reply(f"ℹ️ User {user_id} is not currently forwarding.")
                
            except ValueError:
                await event.reply("❌ Please provide a valid user ID.")
            except Exception as e:
                logger.error(f"Error stopping user forwarding: {e}")
                await event.reply("❌ Error stopping user forwarding.")
            
            del self.awaiting_user_action[user.id]
    
    # ==================== SCHEDULED BROADCASTS ====================
    
    async def check_scheduled_broadcasts(self):
        """Check and send scheduled broadcasts"""
        while True:
            try:
                conn, cursor = self.db.get_connection()
                
                # Get pending scheduled broadcasts
                cursor.execute("""
                    SELECT * FROM scheduled_broadcasts 
                    WHERE sent = FALSE AND scheduled_time <= %s
                    ORDER BY scheduled_time ASC
                """, (datetime.now().isoformat(),))
                
                scheduled = cursor.fetchall()
                
                for broadcast in scheduled:
                    # Get broadcast details
                    broadcast_id = broadcast['id']
                    admin_id = broadcast['admin_id']
                    scheduled_time = broadcast['scheduled_time']
                    broadcast_type = broadcast['broadcast_type']
                    message = broadcast['message']
                    
                    # Get recipients based on type
                    if broadcast_type == 'all':
                        cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in'")
                        recipients = [row['user_id'] for row in cursor.fetchall()]
                    elif broadcast_type == 'active':
                        cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in' AND last_active >= date('now', '-7 days')")
                        recipients = [row['user_id'] for row in cursor.fetchall()]
                    elif broadcast_type == 'inactive':
                        cursor.execute("SELECT user_id FROM users WHERE status = 'logged_in' AND (last_active < date('now', '-7 days') OR last_active IS NULL)")
                        recipients = [row['user_id'] for row in cursor.fetchall()]
                    else:
                        recipients = []
                    
                    # Send broadcast
                    success_count = 0
                    error_count = 0
                    
                    for recipient_id in recipients:
                        try:
                            await safe_send_message(self.client, recipient_id, message)
                            success_count += 1
                            await asyncio.sleep(BROADCAST_DELAY)
                        except Exception as e:
                            logger.error(f"Error sending scheduled broadcast to {recipient_id}: {e}")
                            error_count += 1
                    
                    # Update database
                    cursor.execute("""
                        UPDATE scheduled_broadcasts 
                        SET sent = TRUE 
                        WHERE id = %s
                    """, (broadcast_id,))
                    
                    # Add to history
                    self.db.save_broadcast(
                        admin_id,
                        broadcast_type,
                        message[:100] + ('...' if len(message) > 100 else ''),
                        len(recipients),
                        success_count,
                        error_count
                    )
                    
                    # Notify admin
                    try:
                        await safe_send_message(
                            self.client,
                            admin_id,
                            f"✅ **Scheduled Broadcast Sent**\n\n"
                            f"Type: {broadcast_type}\n"
                            f"Recipients: {len(recipients)}\n"
                            f"Success: {success_count}\n"
                            f"Errors: {error_count}"
                        )
                    except:
                        pass
                
                conn.commit()
                conn.close()
                
                # Check every minute
                await asyncio.sleep(60)
                
            except Exception as e:
                logger.error(f"Error checking scheduled broadcasts: {e}")
                await asyncio.sleep(60)
