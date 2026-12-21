#!/usr/bin/env node

/**
 * License Tool - RSA Key Generation and License Management CLI
 *
 * A command-line tool for generating RSA keys and managing licenses
 * for 七七多点找色助手.
 *
 * Usage:
 *   node license-tool.js <command> [options]
 */

const { Command } = require('commander');
const fs = require('fs');
const crypto = require('crypto');

const VERSION = '1.0.0';

// RSA public key embedded in the application (for verification)
// IMPORTANT: This must match src-tauri/keys/public.pem
const RSA_PUBLIC_KEY = `-----BEGIN PUBLIC KEY-----
MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlcfste6D2x12S6QHSUvx
/auoLYchT+G7rif4XBiVeHxBEkjFQtP6Y98iaQvet+VWduUtKTKo0NxTQVVPUeMy
cEapSl/Vy+7YYfr0/hEW0R3n1RyHuJKERHE664yNvP1RUuX5PzoyUiHKPBqPnYZK
o3iS022JAje8Q7jNucbQHcPpwUy4tkGlU6lqpH77WYYvsq0aHrH0koqhyySnmkVM
Jcb2JJNXtl3J2VLaSdvutw5zDSAUXYBHJRPj2dvFq/Zxf1rgOFSy1ZM+Bjr5nz2m
Dtm8QNJXAe2UtFIz/hSHpwUkOPubjeuDc0SN5Vb+37i5oWqqtpoZ+5jYub8nQwT9
DwIDAQAB
-----END PUBLIC KEY-----`;

class LicenseTool {
  constructor() {
    this.program = new Command();
    this.setupProgram();
  }

  setupProgram() {
    this.program
      .name('license-tool')
      .description('RSA Key Generation and License Management CLI')
      .version(VERSION);

    // Add usage examples to help output
    this.program.addHelpText('afterAll', `
Examples:
  # View help
  npm run license -- --help

  # Generate key pair
  npm run license -- generate-key -o private.pem

  # Derive public key
  npm run license -- derive-public -k private.pem -o public.pem

  # Generate license with default 1-day duration
  npm run license -- generate -k private.pem -d <device-id> -o license.lic

  # Generate license with 1-month duration
  npm run license -- generate -k private.pem -d <device-id> --duration 1month

  # Generate license with 1-year duration
  npm run license -- generate -k private.pem -d <device-id> --duration 1year

  # Verify license
  npm run license -- verify -d <device-id> -l <license-string>

  # Interactive mode
  npm run license -- interactive
`);

    // Generate key pair command
    this.program
      .command('generate-key')
      .description('Generate a new RSA-2048 private key')
      .option('-o, --output <path>', 'Output file path for private key', 'private.pem')
      .action((options) => {
        this.generateKey(options.output);
      });

    // Derive public key command
    this.program
      .command('derive-public')
      .description('Derive public key from a private key')
      .requiredOption('-k, --private <path>', 'Path to private key file')
      .option('-o, --output <path>', 'Output file path for public key', 'public.pem')
      .option('-w, --write-code', 'Write public key to Rust source code (license.rs)')
      .action((options) => {
        this.derivePublicKey(options.private, options.output, options.writeCode);
      });

    // Generate license command
    this.program
      .command('generate')
      .description('Generate a license for a device ID')
      .requiredOption('-k, --private <path>', 'Path to private key file')
      .requiredOption('-d, --device-id <id>', 'Device ID to generate license for')
      .option('-o, --output <path>', 'Output file path for license', 'license.lic')
      .option('--duration <duration>', 'License duration: 1min, 1hour, 3days, 1day, 1quarter, 1month, 6months, 1year (default: 1day)', '1day')
      .action((options) => {
        this.generateLicense(options.private, options.deviceId, options.output, options.duration);
      });

    // Verify license command
    this.program
      .command('verify')
      .description('Verify a license against a device ID')
      .requiredOption('-d, --device-id <id>', 'Device ID to verify against')
      .requiredOption('-l, --license <license>', 'License string to verify')
      .action((options) => {
        this.verifyLicense(options.deviceId, options.license);
      });

    // Interactive mode
    this.program
      .command('interactive')
      .description('Start interactive license generation mode')
      .action(() => {
        this.interactiveMode();
      });
  }

  /**
   * Generate a new RSA-2048 private key
   */
  generateKey(outputPath) {
    // Check if file already exists
    if (fs.existsSync(outputPath)) {
      const readline = require('readline');
      const rl = readline.createInterface({
        input: process.stdin,
        output: process.stdout
      });

      return new Promise((resolve) => {
        rl.question(`⚠️  File "${outputPath}" already exists. Overwrite? (y/N): `, (answer) => {
          rl.close();
          if (answer.toLowerCase() !== 'y') {
            console.log('❌ Aborted: File was NOT overwritten.');
            resolve();
            return;
          }
          this.doGenerateKey(outputPath);
          resolve();
        });
      });
    }

    this.doGenerateKey(outputPath);
  }

  /**
   * Actually generate the key (after confirmation)
   */
  doGenerateKey(outputPath) {
    console.log('🔐 Generating RSA-2048 private key...');

    const { privateKey } = crypto.generateKeyPairSync('rsa', {
      modulusLength: 2048,
      publicKeyEncoding: {
        type: 'spki',
        format: 'pem'
      },
      privateKeyEncoding: {
        type: 'pkcs8',
        format: 'pem'
      }
    });

    fs.writeFileSync(outputPath, privateKey);
    console.log(`✅ Private key saved to: ${outputPath}`);
    console.log('');
    console.log('⚠️  IMPORTANT: Keep this private key secure! Anyone with access to');
    console.log('   this key can generate valid licenses for your software.');
  }

  /**
   * Derive public key from private key
   */
  derivePublicKey(privateKeyPath, outputPath, writeCode) {
    console.log(`📖 Reading private key from: ${privateKeyPath}`);

    if (!fs.existsSync(privateKeyPath)) {
      console.error(`❌ Error: Private key file not found: ${privateKeyPath}`);
      process.exit(1);
    }

    const privateKeyPem = fs.readFileSync(privateKeyPath, 'utf8');
    const publicKeyPem = crypto
      .createPublicKey(privateKeyPem)
      .export({ type: 'spki', format: 'pem' });

    // Write to file if output path is specified
    if (outputPath) {
      fs.writeFileSync(outputPath, publicKeyPem);
      console.log(`✅ Public key saved to: ${outputPath}`);
    }

    // Write to keys directory if -w flag is set
    if (writeCode) {
      this.writePublicKeyToKeys(publicKeyPem);
    }
  }

  /**
   * Write public key to keys/public.pem
   */
  writePublicKeyToKeys(publicKeyPem) {
    const keysDir = 'src-tauri/keys';
    const keysFilePath = `${keysDir}/public.pem`;

    // Ensure keys directory exists
    if (!fs.existsSync(keysDir)) {
      fs.mkdirSync(keysDir, { recursive: true });
    }

    fs.writeFileSync(keysFilePath, publicKeyPem);
    console.log(`✅ Public key written to: ${keysFilePath}`);

    // Auto build after writing public key
    console.log('');
    console.log('🔨 Building Rust project...');
    const { execSync } = require('child_process');

    try {
      execSync('cargo build', {
        cwd: 'src-tauri',
        stdio: 'inherit'
      });
      console.log('✅ Build completed successfully');
    } catch (error) {
      console.error('❌ Build failed');
      process.exit(1);
    }
  }

  /**
   * Parse duration string to seconds
   * Supported formats: 1hour, 1min, 1day, 1month, 6months, 1year, 30days, 365days
   */
  parseDuration(durationStr) {
    if (!durationStr) return 86400; // Default 1 day in seconds

    const lower = durationStr.toLowerCase().trim();

    if (lower === '1min' || lower === '1minute') return 60; // 1 minute in seconds
    if (lower === '1hour' || lower === '1h') return 3600; // 1 hour in seconds
    if (lower === '3days' || lower === '3d') return 3 * 86400; // 3 days in seconds
    if (lower === '1day' || lower === '1d') return 86400; // 1 day in seconds
    if (lower === '1quarter' || lower === '3months' || lower === '3m') return 90 * 86400; // 3 months (quarter) in seconds
    if (lower === '1month' || lower === '1m') return 30 * 86400; // 1 month in seconds
    if (lower === '6months' || lower === '6m') return 180 * 86400; // 6 months in seconds
    if (lower === '1year' || lower === '1y') return 365 * 86400; // 1 year in seconds

    // Try parsing as number of seconds
    const num = parseInt(lower.replace(/s$/, ''), 10);
    if (!isNaN(num) && num > 0) return num;

    return 86400; // Default 1 day in seconds
  }

  /**
   * Format duration in human readable form
   */
  formatDuration(seconds) {
    if (seconds === 60) return '1 minute';
    if (seconds === 3600) return '1 hour';
    if (seconds === 3 * 86400) return '3 days';
    if (seconds === 86400) return '1 day';
    if (seconds === 90 * 86400) return '3 months (quarter)';
    if (seconds === 30 * 86400) return '1 month';
    if (seconds === 180 * 86400) return '6 months';
    if (seconds === 365 * 86400) return '1 year';
    return `${seconds} seconds`;
  }

  /**
   * Generate a license for a device ID with expiry
   */
  generateLicense(privateKeyPath, deviceId, outputPath, duration) {
    console.log(`📖 Reading private key from: ${privateKeyPath}`);
    console.log(`🔑 Generating license for device ID: ${deviceId}`);

    if (!fs.existsSync(privateKeyPath)) {
      console.error(`❌ Error: Private key file not found: ${privateKeyPath}`);
      process.exit(1);
    }

    const privateKey = fs.readFileSync(privateKeyPath, 'utf8');

    // Parse duration and calculate expiry
    const durationSecs = this.parseDuration(duration);
    const createTimestamp = Math.floor(Date.now() / 1000); // Unix timestamp in seconds
    const expiryTimestamp = createTimestamp + durationSecs;

    console.log(`📅 License duration: ${this.formatDuration(durationSecs)}`);
    console.log(`   Created: ${new Date(createTimestamp * 1000).toISOString()}`);
    console.log(`   Expires: ${new Date(expiryTimestamp * 1000).toISOString()}`);

    // Sign the device ID + create timestamp + duration
    // Format: device_id:create_timestamp:duration
    const message = `${deviceId}:${createTimestamp}:${durationSecs}`;
    console.log(`📝 Signing message: ${message}`);

    const sign = crypto.createSign('RSA-SHA256');
    sign.update(message);
    const signature = sign.sign(privateKey);

    const license = signature.toString('base64');

    if (outputPath) {
      fs.writeFileSync(outputPath, license);
      console.log(`✅ License saved to: ${outputPath}`);
    }

    console.log('');
    console.log('📋 License string:');
    console.log('─'.repeat(60));
    console.log(license);
    console.log('─'.repeat(60));
    console.log('');
    console.log('💡 Copy the above license string and use it to activate the software.');
  }

  /**
   * Verify a license against a device ID
   */
  verifyLicense(deviceId, license) {
    console.log(`🔍 Verifying license for device ID: ${deviceId}`);
    console.log('');

    try {
      const signature = Buffer.from(license, 'base64');
      const verify = crypto.createVerify('RSA-SHA256');
      verify.update(deviceId);

      // For verification, we use the public key embedded in the app
      const publicKey = crypto.createPublicKey(RSA_PUBLIC_KEY);
      const result = verify.verify(publicKey, signature);

      if (result) {
        console.log('✅ License verification: SUCCESS');
        console.log('');
        console.log('The license is valid for this device ID.');
      } else {
        console.log('❌ License verification: FAILED');
        console.log('');
        console.log('The license is NOT valid for this device ID.');
        process.exit(1);
      }
    } catch (error) {
      console.log('❌ License verification: FAILED');
      console.log(`Error: ${error.message}`);
      process.exit(1);
    }
  }

  /**
   * Interactive mode for license generation
   */
  async interactiveMode() {
    const readline = require('readline');

    const rl = readline.createInterface({
      input: process.stdin,
      output: process.stdout
    });

    const question = (prompt) => new Promise((resolve) => rl.question(prompt, resolve));

    console.log('');
    console.log('╔════════════════════════════════════════════════════════════╗');
    console.log('║       Multi-Point Color Finder License Generation Tool    ║');
    console.log('╚════════════════════════════════════════════════════════════╝');
    console.log('');

    // Generate key
    const generateNew = await question('Generate new RSA key pair? (y/n): ');
    let privateKeyPath = 'private.pem';
    let publicKeyPath = 'public.pem';

    if (generateNew.toLowerCase() === 'y') {
      privateKeyPath = await question('Output path for private key (default: private.pem): ') || 'private.pem';
      this.generateKey(privateKeyPath);
      publicKeyPath = privateKeyPath.replace('.pem', '-public.pem');
      this.derivePublicKey(privateKeyPath, publicKeyPath);
    } else {
      privateKeyPath = await question('Enter path to existing private key: ');
      if (!fs.existsSync(privateKeyPath)) {
        console.error(`❌ Error: Private key file not found: ${privateKeyPath}`);
        rl.close();
        process.exit(1);
      }
    }

    console.log('');

    // Get device ID
    const deviceId = await question('Enter device ID: ');
    if (!deviceId) {
      console.error('❌ Error: Device ID is required');
      rl.close();
      process.exit(1);
    }

    console.log('');

    // Get duration
    console.log('Available durations: 1min, 1hour, 3days, 1day, 1quarter, 1month, 6months, 1year');
    const duration = await question('Enter license duration (default: 1day): ') || '1day';

    console.log('');

    // Generate license
    const outputPath = await question('Output path for license (default: license.lic): ') || 'license.lic';
    this.generateLicense(privateKeyPath, deviceId, outputPath, duration);

    // Offer to verify
    console.log('');
    const verify = await question('Verify the license? (y/n): ');
    if (verify.toLowerCase() === 'y') {
      const license = fs.readFileSync(outputPath, 'utf8').trim();
      this.verifyLicense(deviceId, license);
    }

    rl.close();
    console.log('');
    console.log('👋 Goodbye!');
  }

  /**
   * Run the CLI
   */
  run() {
    this.program.parse(process.argv);
  }
}

// Run the CLI
const tool = new LicenseTool();
tool.run();
