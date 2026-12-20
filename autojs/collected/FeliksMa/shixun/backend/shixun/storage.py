"""SQLite schema 1. Runtime data stays outside the source tree by default."""
import sqlite3
from pathlib import Path

SCHEMA = '''
CREATE TABLE IF NOT EXISTS messages(key TEXT PRIMARY KEY, account TEXT NOT NULL,
 source TEXT NOT NULL, conversation TEXT NOT NULL, event_time REAL NOT NULL,
 body TEXT NOT NULL, fingerprint TEXT NOT NULL, processed INTEGER NOT NULL DEFAULT 0,
 decision TEXT, analyzer TEXT);
CREATE TABLE IF NOT EXISTS tasks(key TEXT PRIMARY KEY, account TEXT NOT NULL,
 source TEXT NOT NULL, conversation TEXT NOT NULL, body TEXT NOT NULL,
 event_time REAL NOT NULL, event_id TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS changes(seq INTEGER PRIMARY KEY AUTOINCREMENT,
 account TEXT NOT NULL, task_key TEXT NOT NULL, body TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS metadata(key TEXT PRIMARY KEY, value TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS outbox(id TEXT PRIMARY KEY, account TEXT NOT NULL,
 body TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'pending', attempts INTEGER NOT NULL DEFAULT 0,
 next_attempt REAL NOT NULL DEFAULT 0, lease_until REAL NOT NULL DEFAULT 0, error TEXT);
CREATE TABLE IF NOT EXISTS raw_reports(id TEXT PRIMARY KEY, account TEXT NOT NULL,
 body BLOB NOT NULL, status TEXT NOT NULL DEFAULT 'needs_parser');
CREATE INDEX IF NOT EXISTS pending_messages ON messages(processed,account,event_time);
CREATE INDEX IF NOT EXISTS account_changes ON changes(account,seq);
'''

def connect(path):
    path=Path(path);path.parent.mkdir(parents=True,exist_ok=True)
    db=sqlite3.connect(path,check_same_thread=False,timeout=10)
    db.row_factory=sqlite3.Row
    version=db.execute('PRAGMA user_version').fetchone()[0]
    if version not in (0,1): db.close();raise ValueError('unsupported database version')
    db.execute('PRAGMA journal_mode=WAL')
    db.executescript(SCHEMA)
    db.execute('PRAGMA user_version=1');db.commit()
    return db
