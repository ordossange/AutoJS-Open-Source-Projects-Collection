import os
import logging
from database import SQLiteDatabase
from postgres_adapter import PostgreSQLDatabase

logger = logging.getLogger(__name__)

def get_database():
    """Get the appropriate database instance based on environment"""
    database_url = os.environ.get('DATABASE_URL', '')
    
    if database_url.startswith('postgresql://'):
        logger.info("Using PostgreSQL database")
        return PostgreSQLDatabase()
    else:
        logger.info("Using SQLite database")
        return SQLiteDatabase()
