# INSTALLATION GUIDE - Twitter AI Agent

Complete step-by-step installation and setup guide.

## Table of Contents
1. [System Requirements](#system-requirements)
2. [Installation Steps](#installation-steps)
3. [Configuration](#configuration)
4. [Launching the Application](#launching-the-application)
5. [Verification](#verification)
6. [Troubleshooting](#troubleshooting)

## System Requirements

### Minimum Requirements
- **Operating System**: Windows 7+, macOS 10.9+, Linux (any modern distro)
- **Python**: 3.8 or higher
- **RAM**: 512 MB minimum
- **Disk Space**: 500 MB (including dependencies)
- **Internet**: Required for API access

### Recommended Requirements
- **Python**: 3.10 or higher
- **RAM**: 2 GB+
- **Internet**: Stable broadband connection

### Check Your Python Version
```bash
python --version
```

If you see `Python 3.8.x` or higher, you're good!

If not, install Python from https://www.python.org/downloads/

## Installation Steps

### Step 1: Download/Clone the Project

**Option A: Direct Download**
```bash
# The project should already be in:
# c:\Users\HP\Downloads\autoX\twitter_ai_agent
cd c:\Users\HP\Downloads\autoX\twitter_ai_agent
```

**Option B: Using Git**
```bash
git clone https://github.com/yourusername/twitter_ai_agent.git
cd twitter_ai_agent
```

### Step 2: Install Python Dependencies

#### Windows
```bash
pip install -r requirements.txt
```

#### macOS/Linux
```bash
pip3 install -r requirements.txt
```

### Step 3: Create Configuration File

```bash
# Windows
copy .env.example .env

# macOS/Linux
cp .env.example .env
```

### Step 4: Add Your API Credentials

Edit the `.env` file with your credentials:

```bash
# Windows (Notepad, VS Code, etc)
notepad .env

# Or use any text editor
```

See [CONFIGURATION.md](CONFIGURATION.md) for detailed instructions on getting credentials.

## Configuration

### Twitter API Setup

1. **Create Twitter Developer Account**
   - Visit: https://developer.twitter.com/
   - Click "Sign up for free"
   - Follow the verification process

2. **Create an App**
   - Go to Developer Portal
   - Create a new project
   - Create an app within the project

3. **Generate Credentials**
   - Go to "Keys and Tokens" tab
   - Copy API Key and API Secret Key
   - Generate and copy Access Token and Access Token Secret
   - Generate and copy Bearer Token

4. **Set Permissions**
   - Go to "App Settings"
   - Enable OAuth 1.0a
   - Set permissions to "Read and Write"
   - Save changes

### OpenAI API Setup

1. **Create OpenAI Account**
   - Visit: https://platform.openai.com/
   - Sign up for free account
   - Verify your email

2. **Generate API Key**
   - Go to API keys section
   - Click "Create new secret key"
   - Copy the key (shows only once!)
   - Add to your .env file

3. **Setup Billing** (Optional but Recommended)
   - Go to Billing → Overview
   - Set up payment method
   - Set usage limits in Billing → Usage limits

### .env File Example

```env
# Twitter API Credentials
TWITTER_API_KEY=abc123xyz789...
TWITTER_API_SECRET=def456uvw012...
TWITTER_ACCESS_TOKEN=jkl789mno345...
TWITTER_ACCESS_TOKEN_SECRET=pqr012stu678...
TWITTER_BEARER_TOKEN=AAAAAYxyz789...

# OpenAI API Key
OPENAI_API_KEY=sk-abc123def456...

# Application Settings
APP_TITLE=Twitter AI Agent
WINDOW_WIDTH=1000
WINDOW_HEIGHT=700
```

## Launching the Application

### Method 1: Windows Batch Script (Easiest)
```bash
run.bat
```

### Method 2: Python Launcher
```bash
python run.py
```

### Method 3: Direct Python
```bash
python main.py
```

### Method 4: Unix/Linux/Mac Shell Script
```bash
bash run.sh
```

## Verification

### Test Installation

Run the setup wizard:
```bash
python SETUP_WIZARD.py
```

This will:
- Display system information
- Show feature overview
- Provide quick reference
- List troubleshooting tips

### Test Application Startup

1. Run: `python main.py`
2. Wait for GUI window to open
3. Check all tabs are visible
4. Look for any error messages in console

### Test API Connectivity

1. Go to "Accounts" tab
2. Click "Add Account"
3. Enter any Twitter username (for testing)
4. Enter dummy API credentials
5. Click "Verify & Add Account"
6. Should show "Invalid credentials" (expected for dummy credentials)
7. If it works, the app can connect to Twitter

## Troubleshooting

### Issue: Python Not Found

**Error**: `'python' is not recognized as an internal or external command`

**Solution**:
1. Install Python from https://www.python.org/
2. During installation, CHECK "Add Python to PATH"
3. Restart terminal/command prompt
4. Verify: `python --version`

### Issue: pip Not Found

**Error**: `'pip' is not recognized`

**Solution**:
```bash
# Use Python's module directly
python -m pip install -r requirements.txt
```

### Issue: Module Not Found

**Error**: `ModuleNotFoundError: No module named 'tweepy'`

**Solution**:
```bash
pip install -r requirements.txt
```

Or install specific module:
```bash
pip install tweepy openai python-dotenv
```

### Issue: .env File Issues

**Error**: Application can't find API keys

**Solutions**:
1. Ensure .env is in project root directory
2. Check file is saved with UTF-8 encoding
3. Verify no quotes around values:
   - ✓ Correct: `TWITTER_API_KEY=abc123`
   - ✗ Wrong: `TWITTER_API_KEY="abc123"`

### Issue: Invalid Credentials

**Error**: "Invalid Twitter credentials"

**Solutions**:
1. **Verify keys are correct**
   - Copy from Twitter Developer Portal again
   - Ensure no extra spaces

2. **Check app permissions**
   - Go to Twitter Developer Portal
   - Select your app
   - Check "Read and Write" is selected
   - Not just "Read-only"

3. **Regenerate tokens**
   - Go to Keys and Tokens
   - Regenerate all tokens
   - Update .env file

4. **Check API access level**
   - Some endpoints require "Elevated" access
   - Apply for access if needed

### Issue: OpenAI API Errors

**Error**: "OpenAI API key invalid"

**Solutions**:
1. **Verify API key**
   - Should start with `sk-`
   - Copy from https://platform.openai.com/api-keys

2. **Check account credits**
   - Go to https://platform.openai.com/account/billing/overview
   - Ensure you have usage quota

3. **Regenerate key if needed**
   - Delete old key
   - Create new key
   - Update .env file

### Issue: Application Won't Start

**Error**: GUI window doesn't open

**Solutions**:
1. **Check .env exists**:
   ```bash
   dir .env
   ```

2. **Check Python version**:
   ```bash
   python --version  # Should be 3.8+
   ```

3. **Check dependencies installed**:
   ```bash
   pip list  # Should show tweepy, openai, python-dotenv
   ```

4. **Run with error output**:
   ```bash
   python main.py  # Watch console for errors
   ```

### Issue: Network/Connection Errors

**Error**: "Connection error" or timeout

**Solutions**:
1. Check internet connection
2. Check firewall isn't blocking
3. Try using a VPN
4. Check Twitter/OpenAI services are up
5. Check proxy settings if behind corporate firewall

### Issue: Character Encoding

**Error**: Special characters not working in .env

**Solution**:
1. Save .env with UTF-8 encoding (no BOM)
2. Use only ASCII characters in credentials
3. Remove any non-ASCII characters

## Verification Checklist

After installation, verify:

- [ ] Python 3.8+ installed
- [ ] All dependencies installed (pip list)
- [ ] .env file exists and has credentials
- [ ] Credentials are correct (no extra spaces)
- [ ] Twitter API permissions set to "Read and Write"
- [ ] OpenAI account has credits
- [ ] GUI window opens without errors
- [ ] Can add test account (with real credentials)
- [ ] Can generate tweets
- [ ] Can post tweets to account

## Next Steps

Once installed and verified:

1. **Read QUICKSTART.md** - Quick reference guide
2. **Read CONFIGURATION.md** - Detailed setup guide
3. **Read README.md** - Full documentation
4. **Run SETUP_WIZARD.py** - Interactive guide

## Getting Help

If you still have issues:

1. **Check console output** - Run `python main.py` and check error messages
2. **Review documentation** - See README.md and CONFIGURATION.md
3. **Verify credentials** - Test in Twitter/OpenAI dashboards directly
4. **Check firewall** - Some systems block API access
5. **Check Python installation** - Run `python --version`

## Uninstallation

To completely remove the application:

```bash
# Delete the project folder
rm -r twitter_ai_agent

# Or on Windows:
rmdir /s twitter_ai_agent
```

To remove Python packages:
```bash
pip uninstall tweepy openai python-dotenv requests pillow
```

---

You're now ready to use Twitter AI Agent! 🚀

Start with: `python main.py`
