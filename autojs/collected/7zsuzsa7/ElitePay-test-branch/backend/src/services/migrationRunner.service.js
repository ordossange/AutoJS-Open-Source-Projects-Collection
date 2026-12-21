'use strict';

/**
 * Auto migration runner
 *
 * On startup: scans migrations/ for .sql files not yet recorded in
 * schema_migrations, executes them in filename order, records each success.
 * Aborts on first error so a broken migration never leaves the DB half-applied.
 */

const fs   = require('fs');
const path = require('path');

const MIGRATIONS_DIR = path.join(__dirname, '../migrations');

const CREATE_TRACKING_TABLE = `
  CREATE TABLE IF NOT EXISTS schema_migrations (
    id          INT          NOT NULL AUTO_INCREMENT,
    filename    VARCHAR(255) NOT NULL,
    executed_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uq_filename (filename)
  ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
`;

/**
 * Split a SQL file into individual statements.
 * Correctly handles semicolons inside string literals and -- comments,
 * so COMMENT 'foo; bar' does not split the statement.
 */
function splitStatements(sql) {
  const stmts = [];
  let current = '';
  let inString = false;
  let stringChar = '';
  let i = 0;

  while (i < sql.length) {
    const ch = sql[i];

    // Inside a string literal — only exit on matching unescaped quote
    if (inString) {
      current += ch;
      if (ch === stringChar && sql[i - 1] !== '\\') inString = false;
      i++;
      continue;
    }

    // Start of -- line comment: skip to end of line
    if (ch === '-' && sql[i + 1] === '-') {
      while (i < sql.length && sql[i] !== '\n') i++;
      continue;
    }

    // Start of string literal
    if (ch === "'" || ch === '"' || ch === '`') {
      inString = true;
      stringChar = ch;
      current += ch;
      i++;
      continue;
    }

    // Statement terminator
    if (ch === ';') {
      const stmt = current.trim();
      if (stmt) stmts.push(stmt);
      current = '';
      i++;
      continue;
    }

    current += ch;
    i++;
  }

  // Trailing statement without semicolon
  const last = current.trim();
  if (last) stmts.push(last);

  return stmts;
}

// MySQL/MariaDB error numbers that mean "this object already exists".
// Safe to skip — the schema is already in the desired state.
const ALREADY_EXISTS_ERRORS = new Set([
  1050, // Table already exists
  1060, // Duplicate column name
  1061, // Duplicate key name
  1826, // Duplicate foreign key constraint name (MySQL)
]);

function isAlreadyExists(err) {
  if (ALREADY_EXISTS_ERRORS.has(err.errno)) return true;
  // MariaDB reports duplicate FK constraint as errno 1005 (ER_CANT_CREATE_TABLE)
  // with InnoDB sub-error "(errno: 121)" in the message.
  if (err.errno === 1005 && err.sqlMessage && err.sqlMessage.includes('errno: 121')) return true;
  return false;
}

/**
 * Run all pending migrations.
 * @param {import('mysql2/promise').Pool} pool
 */
async function runMigrations(pool) {
  // Use query() (text protocol) throughout — MariaDB does not support
  // preparing DDL statements (CREATE TABLE, ALTER TABLE) via execute().
  await pool.query(CREATE_TRACKING_TABLE);

  const [done] = await pool.query(
    'SELECT filename FROM schema_migrations ORDER BY filename'
  );
  const executed = new Set(done.map(r => r.filename));

  const files = fs.readdirSync(MIGRATIONS_DIR)
    .filter(f => f.endsWith('.sql'))
    .sort()
    .filter(f => !executed.has(f));

  if (!files.length) {
    console.log('[migrations] all up to date');
    return;
  }

  console.log(`[migrations] ${files.length} pending: ${files.join(', ')}`);

  for (const filename of files) {
    const filepath = path.join(MIGRATIONS_DIR, filename);
    const sql      = fs.readFileSync(filepath, 'utf8');
    const stmts    = splitStatements(sql);

    console.log(`[migrations] running ${filename} (${stmts.length} statement(s))`);

    for (const stmt of stmts) {
      try {
        await pool.query(stmt);
      } catch (err) {
        if (isAlreadyExists(err)) {
          console.warn(`[migrations]   skip (already exists): ${err.sqlMessage}`);
        } else {
          throw err; // real error → abort
        }
      }
    }

    await pool.query(
      'INSERT INTO schema_migrations (filename) VALUES (?)',
      [filename]
    );
    console.log(`[migrations] ✓ ${filename}`);
  }

  console.log('[migrations] done');
}

module.exports = { runMigrations, splitStatements };   // splitStatements 导出供迁移可重入测试使用(它是引号感知的,COMMENT 里带分号也不会被切错)
