/**
 * Migration Script - Migrate from original server to enhanced server
 *
 * This script helps migrate the existing server setup to the enhanced version
 * with backward compatibility and rollback capability.
 */

const fs = require('fs');
const path = require('path');

const BACKUP_SUFFIX = '.backup';
const ORIGINAL_SERVER = 'server.js';
const ENHANCED_SERVER = 'server-enhanced.js';
const CONFIG_FILE = 'server-config.json';

console.log('╔════════════════════════════════════════════════════════╗');
console.log('║   Enhanced Bridge Server Migration Script             ║');
console.log('╚════════════════════════════════════════════════════════╝\n');

/**
 * Check if file exists
 */
function fileExists(filePath) {
  return fs.existsSync(filePath);
}

/**
 * Backup file
 */
function backupFile(filePath) {
  if (!fileExists(filePath)) {
    return false;
  }

  const backupPath = filePath + BACKUP_SUFFIX;
  fs.copyFileSync(filePath, backupPath);
  console.log(`✓ Backed up: ${path.basename(filePath)} → ${path.basename(backupPath)}`);
  return true;
}

/**
 * Restore file from backup
 */
function restoreFile(filePath) {
  const backupPath = filePath + BACKUP_SUFFIX;

  if (!fileExists(backupPath)) {
    console.error(`✗ Backup not found: ${backupPath}`);
    return false;
  }

  fs.copyFileSync(backupPath, filePath);
  console.log(`✓ Restored: ${path.basename(backupPath)} → ${path.basename(filePath)}`);
  return true;
}

/**
 * Migrate to enhanced server
 */
function migrateToEnhanced() {
  console.log('\n[MIGRATION] Starting migration to enhanced server...\n');

  // Step 1: Check if enhanced server exists
  if (!fileExists(ENHANCED_SERVER)) {
    console.error(`✗ Enhanced server not found: ${ENHANCED_SERVER}`);
    console.error('  Please ensure all enhanced server files are present.');
    return false;
  }

  // Step 2: Check required modules
  const requiredModules = [
    'event-bus.js',
    'connection-manager.js',
    'test-orchestrator.js',
    'fallback-coordinator.js'
  ];

  for (const module of requiredModules) {
    if (!fileExists(module)) {
      console.error(`✗ Required module not found: ${module}`);
      return false;
    }
  }
  console.log('✓ All required modules found');

  // Step 3: Backup original server
  if (fileExists(ORIGINAL_SERVER)) {
    backupFile(ORIGINAL_SERVER);
  } else {
    console.warn('⚠ Original server.js not found, creating new one');
  }

  // Step 4: Create config file if not exists
  if (!fileExists(CONFIG_FILE)) {
    const defaultConfig = {
      server: {
        port: 3000,
        wsPort: 8080,
        host: 'localhost'
      },
      connection: {
        keepaliveInterval: 30000,
        keepaliveTimeout: 10000,
        maxReconnectAttempts: 3
      },
      orchestrator: {
        maxConcurrentTests: 5,
        testTimeout: 120000
      },
      fallback: {
        preferredExecutor: 'extension',
        fallbackTimeout: 5000
      },
      cleanup: {
        enabled: true,
        interval: 3600000,
        maxTestAge: 3600000
      },
      logging: {
        level: 'info',
        enableEventHistory: true
      }
    };

    fs.writeFileSync(CONFIG_FILE, JSON.stringify(defaultConfig, null, 2));
    console.log(`✓ Created configuration file: ${CONFIG_FILE}`);
  } else {
    console.log(`✓ Configuration file exists: ${CONFIG_FILE}`);
  }

  // Step 5: Copy enhanced server to server.js
  fs.copyFileSync(ENHANCED_SERVER, ORIGINAL_SERVER);
  console.log(`✓ Deployed enhanced server: ${ENHANCED_SERVER} → ${ORIGINAL_SERVER}`);

  console.log('\n[SUCCESS] Migration completed successfully!\n');
  console.log('Next steps:');
  console.log('  1. Review configuration in server-config.json');
  console.log('  2. Test the server: node server.js');
  console.log('  3. If issues occur, rollback with: node migrate-to-enhanced.js --rollback\n');

  return true;
}

/**
 * Rollback to original server
 */
function rollbackToOriginal() {
  console.log('\n[ROLLBACK] Rolling back to original server...\n');

  const backupPath = ORIGINAL_SERVER + BACKUP_SUFFIX;

  if (!fileExists(backupPath)) {
    console.error(`✗ Backup not found: ${backupPath}`);
    console.error('  Cannot rollback without backup file.');
    return false;
  }

  restoreFile(ORIGINAL_SERVER);

  console.log('\n[SUCCESS] Rollback completed successfully!\n');
  console.log('Original server restored. Enhanced server files remain in place for future migration.\n');

  return true;
}

/**
 * Show status
 */
function showStatus() {
  console.log('\n[STATUS] Current server status:\n');

  const hasOriginal = fileExists(ORIGINAL_SERVER);
  const hasEnhanced = fileExists(ENHANCED_SERVER);
  const hasBackup = fileExists(ORIGINAL_SERVER + BACKUP_SUFFIX);
  const hasConfig = fileExists(CONFIG_FILE);

  console.log(`  server.js:         ${hasOriginal ? '✓ Present' : '✗ Missing'}`);
  console.log(`  server-enhanced.js: ${hasEnhanced ? '✓ Present' : '✗ Missing'}`);
  console.log(`  server.js.backup:  ${hasBackup ? '✓ Present' : '✗ Missing'}`);
  console.log(`  server-config.json: ${hasConfig ? '✓ Present' : '✗ Missing'}`);

  console.log('\n  Required modules:');
  const modules = [
    'event-bus.js',
    'connection-manager.js',
    'test-orchestrator.js',
    'fallback-coordinator.js'
  ];

  modules.forEach(module => {
    const exists = fileExists(module);
    console.log(`    ${module}: ${exists ? '✓' : '✗'}`);
  });

  console.log('');
}

/**
 * Main execution
 */
function main() {
  const args = process.argv.slice(2);
  const command = args[0];

  switch (command) {
    case '--rollback':
      rollbackToOriginal();
      break;

    case '--status':
      showStatus();
      break;

    case '--help':
      console.log('\nUsage: node migrate-to-enhanced.js [command]\n');
      console.log('Commands:');
      console.log('  (none)      - Migrate to enhanced server');
      console.log('  --rollback  - Rollback to original server');
      console.log('  --status    - Show current status');
      console.log('  --help      - Show this help message\n');
      break;

    default:
      migrateToEnhanced();
      break;
  }
}

// Run if executed directly
if (require.main === module) {
  main();
}

module.exports = {
  migrateToEnhanced,
  rollbackToOriginal,
  showStatus
};
