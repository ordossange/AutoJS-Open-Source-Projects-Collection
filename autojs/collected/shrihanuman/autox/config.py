import os
from dotenv import load_dotenv

load_dotenv()

# Bot Configuration
API_ID = int(os.environ.get('API_ID', 12345))
API_HASH = os.environ.get('API_HASH', 'your_api_hash_here')
BOT_TOKEN = os.environ.get('BOT_TOKEN', 'your_bot_token_here')

# Admin Configuration
ADMIN_USER_IDS = [int(id) for id in os.environ.get('ADMIN_USER_IDS', '123456789').split(',')]
ADMIN_USERNAME = os.environ.get('ADMIN_USERNAME', 'admin')
ADMIN_PASSWORD = os.environ.get('ADMIN_PASSWORD', 'secure_password_123')

# Database Configuration
DATABASE_URL = os.environ.get('DATABASE_URL', 'sqlite:///bot_data.db')

# Bot Settings
FORCE_SUB_CHANNEL = os.environ.get('FORCE_SUB_CHANNEL', '@YourChannel')
MAX_TARGET_CHANNELS = int(os.environ.get('MAX_TARGET_CHANNELS', 10))
MAX_WORD_REPLACEMENTS = int(os.environ.get('MAX_WORD_REPLACEMENTS', 20))
MAX_LINK_REPLACEMENTS = int(os.environ.get('MAX_LINK_REPLACEMENTS', 20))

# Rate Limiting
ACTION_COOLDOWN = float(os.environ.get('ACTION_COOLDOWN', 1.0))
BROADCAST_DELAY = float(os.environ.get('BROADCAST_DELAY', 0.5))

# Web Service Configuration
WEB_HOST = '0.0.0.0'
WEB_PORT = int(os.environ.get('PORT', 5000))
SECRET_KEY = os.environ.get('SECRET_KEY', 'your-secret-key-here-change-in-production')

# Redis Configuration (optional)
REDIS_HOST = os.environ.get('REDIS_HOST', 'localhost')
REDIS_PORT = int(os.environ.get('REDIS_PORT', 6379))
REDIS_PASSWORD = os.environ.get('REDIS_PASSWORD', None)

# Logging
LOG_LEVEL = os.environ.get('LOG_LEVEL', 'INFO')

# API Configuration
API_BASE_URL = os.environ.get('API_BASE_URL', 'https://adverse.trd.cc.nf/Api/bots.php')
API_ID_PARAM = os.environ.get('API_ID_PARAM', '66')

# Ads Configuration
ADS_ENABLED = os.environ.get('ADS_ENABLED', 'true').lower() == 'true'
ADS_URL = os.environ.get('ADS_URL', 'https://example.com/ads')
ADS_TIMEOUT = int(os.environ.get('ADS_TIMEOUT', 30))  # seconds
