/**
 * One-time script: set initial admin password.
 * Usage: node backend/scripts/seed-admin.js [password]
 * Default password: Admin@123
 */
require('dotenv').config({ path: require('path').join(__dirname, '../.env') });
const bcrypt = require('bcryptjs');
const db = require('../src/config/db');

const password = process.argv[2] || 'Admin@123';

(async () => {
  try {
    const hash = await bcrypt.hash(password, 12);
    const [result] = await db.query(
      `INSERT INTO gateway_admin_users (username, password_hash, role, status)
       VALUES ('admin', ?, 'admin', 'active')
       ON DUPLICATE KEY UPDATE password_hash = ?`,
      [hash, hash]
    );
    console.log('✓ Admin user seeded. username=admin  password=' + password);
    process.exit(0);
  } catch (e) {
    console.error('✗', e.message);
    process.exit(1);
  }
})();
