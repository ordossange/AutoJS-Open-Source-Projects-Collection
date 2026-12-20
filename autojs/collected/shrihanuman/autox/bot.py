import os
import asyncio
import logging
import signal
import sys
import threading
from datetime import datetime
from flask import Flask, jsonify

from telethon import TelegramClient, events
from apscheduler.schedulers.background import BackgroundScheduler

from config import API_ID, API_HASH, BOT_TOKEN, WEB_HOST, WEB_PORT
from database_factory import get_database
from main import UserBot
from admin import AdminBot
from utils import log_error

# Configure logging
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.FileHandler('bot.log', encoding='utf-8'),
        logging.StreamHandler()
    ]
)
logger = logging.getLogger(__name__)

class AutoForwardBot:
    """Main bot class that coordinates user and admin functionality"""
    
    def __init__(self):
        self.client = TelegramClient('auto_forward_bot', API_ID, API_HASH)
        self.db = get_database()
        self.user_bot = None
        self.admin_bot = None
        self.is_running = True
        
        # Setup signal handlers for graceful shutdown
        signal.signal(signal.SIGINT, self.signal_handler)
        signal.signal(signal.SIGTERM, self.signal_handler)
    
    def signal_handler(self, sig, frame):
        """Handle shutdown signals"""
        logger.info("Shutting down gracefully...")
        self.is_running = False
        sys.exit(0)
    
    async def initialize(self):
        """Initialize the bot"""
        try:
            logger.info("Starting bot...")
            await self.client.start(bot_token=BOT_TOKEN)
            logger.info("Bot started successfully!")
            
            # Initialize user and admin bots
            self.user_bot = UserBot(self.client, self.db)
            self.admin_bot = AdminBot(self.client, self.db, self.user_bot)
            
            # Initialize user bot
            await self.user_bot.initialize()
            
            # Register handlers
            self.register_handlers()
            
            # Start background tasks
            await self.start_background_tasks()
            
            logger.info("Bot fully initialized!")
                
        except Exception as e:
            log_error(e, "bot initialization")
            # Retry initialization after delay
            await asyncio.sleep(5)
            await self.initialize()
    
    def register_handlers(self):
        """Register all event handlers"""
        # Register user handlers
        self.user_bot.register_handlers()
        
        # Register admin handlers
        self.admin_bot.register_handlers()
        
        logger.info("All event handlers registered")
    
    async def start_background_tasks(self):
        """Start background tasks for maintenance"""
        # Task to check scheduled broadcasts
        asyncio.create_task(self.admin_bot.check_scheduled_broadcasts())
        
        # Task to create daily backups
        scheduler = BackgroundScheduler()
        scheduler.add_job(self.db.create_backup, 'cron', hour=2, minute=0)
        scheduler.start()
        
        logger.info("Background tasks started")
    
    async def run(self):
        """Run the bot"""
        await self.initialize()
        
        # Keep bot running
        while self.is_running:
            await asyncio.sleep(1)

# Create Flask app for web service
app = Flask(__name__)

@app.route('/')
def index():
    """Health check endpoint"""
    return jsonify({
        'status': 'running',
        'timestamp': datetime.now().isoformat()
    })

@app.route('/health')
def health():
    """Health check endpoint for Render"""
    return jsonify({
        'status': 'ok'
    }), 200

@app.route('/logs')
def logs():
    """View logs endpoint"""
    try:
        with open('bot.log', 'r', encoding='utf-8') as f:
            logs = f.read()
        return f"<pre>{logs[-10000:]}</pre>"  # Return last 10KB of logs
    except Exception as e:
        return f"<pre>Error reading logs: {str(e)}</pre>"

@app.route('/debug')
def debug():
    """Debug endpoint to check configuration"""
    return jsonify({
        'api_id': os.environ.get('API_ID'),
        'api_hash': os.environ.get('API_HASH', 'SET')[:10] + '...' if os.environ.get('API_HASH') else 'NOT SET',
        'bot_token': os.environ.get('BOT_TOKEN', 'NOT SET')[:10] + '...' if os.environ.get('BOT_TOKEN') else 'NOT SET',
        'admin_user_ids': os.environ.get('ADMIN_USER_IDS', 'NOT SET'),
        'api_base_url': os.environ.get('API_BASE_URL', 'NOT SET'),
        'api_id_param': os.environ.get('API_ID_PARAM', 'NOT SET'),
        'force_sub_channel': os.environ.get('FORCE_SUB_CHANNEL', 'NOT SET'),
        'ads_enabled': os.environ.get('ADS_ENABLED', 'NOT SET')
    })

# Global bot instance
bot_instance = None

def start_bot():
    """Start the bot in background"""
    global bot_instance
    
    def run_bot():
        try:
            loop = asyncio.new_event_loop()
            asyncio.set_event_loop(loop)
            
            bot_instance = AutoForwardBot()
            loop.run_until_complete(bot_instance.run())
        except Exception as e:
            logger.error(f"Error running bot: {e}")
    
    bot_thread = threading.Thread(target=run_bot)
    bot_thread.daemon = True
    bot_thread.start()
    
    logger.info("Bot started in background")

# Start the bot when the app is loaded
start_bot()

if __name__ == "__main__":
    port = int(os.environ.get('PORT', 5000))
    app.run(host='0.0.0.0', port=port)
