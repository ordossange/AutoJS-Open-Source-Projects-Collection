# Configuration Guide - Twitter AI Agent

## Environment Variables (.env)

The application uses a `.env` file to store sensitive credentials. Follow this guide to set up your configuration.

### Step 1: Create .env File

```bash
# Windows
copy .env.example .env

# Linux/Mac
cp .env.example .env
```

### Step 2: Get Your Credentials

#### Twitter API Credentials

1. **Visit Twitter Developer Portal**
   - Go to: https://developer.twitter.com/
   - Sign in with your Twitter account

2. **Create a Project**
   - Click "Create Project"
   - Name your project (e.g., "Twitter AI Agent")
   - Select "Automated Posted content" as use case
   - Agree to terms

3. **Create an App**
   - Select your project
   - Click "Create an App"
   - Name your app

4. **Generate Keys and Tokens**
   - Go to "Keys and Tokens" tab
   - Copy these values to your `.env`:
     - **API Key** → `TWITTER_API_KEY`
     - **API Secret Key** → `TWITTER_API_SECRET`

5. **Generate Access Tokens**
   - Click "Generate" under "Access Token & Secret"
   - Copy to `.env`:
     - **Access Token** → `TWITTER_ACCESS_TOKEN`
     - **Access Token Secret** → `TWITTER_ACCESS_TOKEN_SECRET`

6. **Get Bearer Token**
   - Scroll to "Bearer Token" section
   - Copy to `.env`:
     - **Bearer Token** → `TWITTER_BEARER_TOKEN`

7. **Set App Permissions**
   - Go to "App Settings"
   - Under "Authentication settings":
     - Enable "OAuth 1.0a"
     - Enable "3-legged OAuth"
   - Under "App Permissions":
     - Select "Read and Write"
   - Save changes

#### OpenAI API Key

1. **Visit OpenAI Platform**
   - Go to: https://platform.openai.com/
   - Sign up or log in

2. **Create API Key**
   - Go to "API keys" section
   - Click "Create new secret key"
   - Copy the key (you won't be able to see it again!)
   - Paste into `.env`:
     - **API Key** → `OPENAI_API_KEY`

3. **Set Usage Limits** (Optional but Recommended)
   - Go to "Usage limits"
   - Set monthly usage quota
   - Set rate limits

### Step 3: Configure .env File

Edit your `.env` file and fill in all values:

```env
# Twitter API Credentials (from developer.twitter.com)
TWITTER_API_KEY=your_api_key_here
TWITTER_API_SECRET=your_api_secret_here
TWITTER_ACCESS_TOKEN=your_access_token_here
TWITTER_ACCESS_TOKEN_SECRET=your_token_secret_here
TWITTER_BEARER_TOKEN=your_bearer_token_here

# OpenAI API Key (from platform.openai.com)
OPENAI_API_KEY=your_openai_api_key_here

# Application Settings (Optional)
APP_TITLE=Twitter AI Agent
WINDOW_WIDTH=1000
WINDOW_HEIGHT=700
```

### Step 4: Verify Configuration

Run the application to verify all credentials are correct:

```bash
python main.py
```

The application will automatically validate:
- Twitter API connection
- OpenAI API key validity
- Account credentials when adding accounts

## Troubleshooting Configuration Issues

### "Invalid Twitter Credentials"

**Problem**: Application says credentials are invalid

**Solutions**:
1. **Verify API Keys**
   - Double-check you copied keys exactly (no extra spaces)
   - Regenerate keys if needed in developer.twitter.com

2. **Check App Permissions**
   - Ensure app has "Read and Write" permission
   - Not just "Read-only"

3. **Verify Bearer Token**
   - Bearer token is different from access token
   - Don't use access token as bearer token

4. **Check .env File**
   - Ensure no quotes around values
   - Example: `TWITTER_API_KEY=abc123` (not `TWITTER_API_KEY="abc123"`)

### "OpenAI API Key Invalid"

**Problem**: Can't generate content

**Solutions**:
1. **Verify API Key**
   - Copy exactly from OpenAI dashboard
   - Should start with `sk-`

2. **Check Account Status**
   - Ensure account has credits
   - Check https://platform.openai.com/account/usage

3. **Verify Key Not Revoked**
   - Check key status in API keys section
   - Delete and create a new one if needed

### ".env File Not Found"

**Problem**: Application can't find .env file

**Solutions**:
1. Run `setup.py` to create it:
   ```bash
   python setup.py
   ```

2. Or create manually:
   ```bash
   cp .env.example .env
   ```

3. Ensure .env is in the project root directory

### Character Encoding Issues

**Problem**: Special characters in .env not working

**Solutions**:
1. Save .env with UTF-8 encoding
2. Use only ASCII characters in credentials
3. Remove any BOM (Byte Order Mark)

## Security Best Practices

### 1. Protect Your Credentials
```bash
# Add to .gitignore (if using Git)
.env
*.pem
*.key
accounts.json
```

### 2. Use Different Keys for Testing
- Create separate apps for development and production
- Use different accounts for testing

### 3. Rotate Credentials Regularly
- Regenerate Twitter API keys periodically
- Rotate OpenAI API keys
- Delete unused keys

### 4. Limit API Permissions
- Use minimum required scopes
- Set rate limits in OpenAI
- Monitor usage patterns

### 5. Never Share Credentials
- Don't commit .env to version control
- Don't share screenshots with credentials
- Use environment variables for CI/CD

## Advanced Configuration

### Custom Window Size
```env
WINDOW_WIDTH=1200
WINDOW_HEIGHT=800
```

### AI Model Selection
Modify `config/config.py`:
```python
AI_MODEL = "gpt-4"  # or "gpt-3.5-turbo"
```

### Temperature Adjustment
For more creative responses:
```python
TEMPERATURE = 0.9  # Default: 0.7
```

For more consistent responses:
```python
TEMPERATURE = 0.3  # Default: 0.7
```

## Environment Detection

The application supports multiple environments:

### Development
- Add `ENV=development` to .env
- Console output enabled
- Debug mode active

### Production
- Add `ENV=production` to .env
- Error logging enabled
- Debug mode disabled

## Multi-Account Setup

The application stores multiple accounts in `accounts.json`:

```json
{
  "account_1": {
    "username": "account1_username",
    "is_active": true
  },
  "account_2": {
    "username": "account2_username",
    "is_active": false
  }
}
```

Each account can have:
- Different credentials
- Different status (active/inactive)
- Independent operation

## Resetting Configuration

To reset to default configuration:

```bash
# Delete .env
rm .env

# Delete stored accounts
rm accounts.json

# Copy from example
cp .env.example .env

# Run setup again
python setup.py
```

## Getting Help

If you encounter issues:

1. **Check logs** - Application logs to console
2. **Verify credentials** - Test in API dashboards
3. **Check internet connection** - Required for API access
4. **Review documentation** - See README.md
5. **Check firewall/proxy** - May block API calls

## Next Steps

After configuration:

1. Run `python main.py`
2. Go to "Accounts" tab
3. Click "Add Account"
4. Fill in your Twitter username and select credentials
5. Click "Verify & Add Account"
6. Start generating posts!

---

For more help, see README.md and QUICKSTART.md
