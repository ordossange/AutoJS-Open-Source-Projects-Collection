import os
from dotenv import load_dotenv

load_dotenv()

class Config:
    """Application configuration"""
    
    # Twitter API
    TWITTER_API_KEY = os.getenv('TWITTER_API_KEY', '')
    TWITTER_API_SECRET = os.getenv('TWITTER_API_SECRET', '')
    TWITTER_ACCESS_TOKEN = os.getenv('TWITTER_ACCESS_TOKEN', '')
    TWITTER_ACCESS_TOKEN_SECRET = os.getenv('TWITTER_ACCESS_TOKEN_SECRET', '')
    TWITTER_BEARER_TOKEN = os.getenv('TWITTER_BEARER_TOKEN', '')
    
    # Gemini AI
    GEMINI_API_KEY = os.getenv('GEMINI_API_KEY', '')
    
    # GUI
    APP_TITLE = os.getenv('APP_TITLE', 'Twitter AI Agent')
    WINDOW_WIDTH = int(os.getenv('WINDOW_WIDTH', 1000))
    WINDOW_HEIGHT = int(os.getenv('WINDOW_HEIGHT', 700))
    
    # AI Settings
    AI_MODEL = "gemini-1.5-flash"
    MAX_TOKENS = 280  # Twitter character limit
    TEMPERATURE = 0.7
