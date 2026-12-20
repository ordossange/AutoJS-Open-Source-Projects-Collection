"""
PLXT - 数据库连接和初始化
"""
import sqlite3
import os
import json
from contextlib import contextmanager

DATABASE_PATH = None
CONFIG = None

def load_config():
    """加载配置文件"""
    global CONFIG
    config_path = os.path.join(os.path.dirname(__file__), 'config.json')
    with open(config_path, 'r', encoding='utf-8') as f:
        CONFIG = json.load(f)
    return CONFIG

def init_database():
    """初始化数据库"""
    global DATABASE_PATH
    config = load_config()
    DATABASE_PATH = config['database_path']

    # 确保数据目录存在
    db_dir = os.path.dirname(DATABASE_PATH)
    if db_dir and not os.path.exists(db_dir):
        os.makedirs(db_dir)

    with get_connection() as conn:
        cursor = conn.cursor()

        # 版本表
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS versions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                version TEXT NOT NULL,
                download_path TEXT,
                force_update INTEGER DEFAULT 0,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')

        # 脚本版本表（热更新）
        cursor.execute('''
            CREATE TABLE IF NOT EXISTS script_versions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                version TEXT NOT NULL,
                script_url TEXT NOT NULL,
                script_size INTEGER DEFAULT 0,
                script_md5 TEXT DEFAULT '',
                force_update INTEGER DEFAULT 0,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        ''')

        # 初始化默认数据
        cursor.execute('SELECT COUNT(*) FROM versions')
        if cursor.fetchone()[0] == 0:
            cursor.execute(
                'INSERT INTO versions (version, download_path, force_update) VALUES (?, ?, ?)',
                ('1.0.0', '', 0)
            )

        conn.commit()

@contextmanager
def get_connection():
    """获取数据库连接"""
    conn = sqlite3.connect(DATABASE_PATH)
    conn.row_factory = sqlite3.Row
    try:
        yield conn
    finally:
        conn.close()

def get_config():
    """获取配置"""
    global CONFIG
    if CONFIG is None:
        load_config()
    return CONFIG
