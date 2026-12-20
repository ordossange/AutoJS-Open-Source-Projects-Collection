-- База D1 сервера: напоминания при закрытом приложении и общий график с коллегами.
-- Применить: npx wrangler d1 execute shifts-db --remote --file=schema.sql
CREATE TABLE IF NOT EXISTS push_subs(uid TEXT PRIMARY KEY, endpoint TEXT NOT NULL, p256dh TEXT NOT NULL, auth TEXT NOT NULL, updated INTEGER NOT NULL);
CREATE TABLE IF NOT EXISTS reminders(uid TEXT NOT NULL, at INTEGER NOT NULL, title TEXT NOT NULL, body TEXT NOT NULL, PRIMARY KEY(uid, at));
CREATE INDEX IF NOT EXISTS reminders_at ON reminders(at);
CREATE TABLE IF NOT EXISTS shares(uid TEXT PRIMARY KEY, code TEXT NOT NULL UNIQUE, data TEXT NOT NULL, updated INTEGER NOT NULL);
