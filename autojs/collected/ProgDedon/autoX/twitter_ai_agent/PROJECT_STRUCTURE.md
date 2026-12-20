# Project Structure - Twitter AI Agent

```
twitter_ai_agent/
│
├── main.py                      # Application entry point
├── run.py                       # Python launcher with checks
├── run.bat                      # Windows batch launcher
├── run.sh                       # Unix/Linux/Mac launcher
├── setup.py                     # Setup and dependency installer
│
├── requirements.txt             # Python dependencies
├── .env.example                 # Example environment variables
├── .env                         # (Auto-created) Environment configuration
├── accounts.json                # (Auto-created) Stored accounts
│
├── README.md                    # Full documentation
├── QUICKSTART.md                # Quick start guide
├── PROJECT_STRUCTURE.md         # This file
│
├── config/
│   ├── __init__.py
│   └── config.py                # Configuration management
│
├── src/
│   ├── __init__.py
│   ├── models.py                # Data models (TwitterAccount, Tweet, etc.)
│   ├── utils.py                 # Utility functions
│   ├── account_manager.py       # Account management logic
│   ├── twitter_api.py           # Twitter API wrapper (tweepy)
│   ├── ai_generator.py          # AI content generation (OpenAI)
│   ├── main_window.py           # Main GUI window
│   └── add_account_window.py    # Add account dialog
│
└── docs/
    └── (Future: Additional documentation)
```

## Module Descriptions

### Core Application Files

- **main.py**: Application entry point that imports and runs the GUI
- **run.py**: Python launcher that performs startup checks
- **run.bat**: Windows batch script for easy launching
- **run.sh**: Unix/Linux/Mac shell script for launching
- **setup.py**: Initial setup script for dependencies

### Configuration (`config/`)

- **config.py**: Centralized configuration management
  - API keys and tokens from environment variables
  - Window dimensions and application settings
  - AI model parameters (temperature, tokens, etc.)

### Source Code (`src/`)

#### Models (`models.py`)
- **TwitterAccount**: Stores account credentials
- **Tweet**: Represents a tweet with metadata
- **GeneratedContent**: Stores AI-generated content

#### Account Management (`account_manager.py`)
- Load/save accounts from JSON
- Add/remove accounts
- Validate credentials
- Get active/all accounts

#### Twitter API Integration (`twitter_api.py`)
- Wrapper around Tweepy library
- Tweet posting and retrieval
- Reply functionality
- Search capabilities
- Like/retweet operations

#### AI Content Generation (`ai_generator.py`)
- OpenAI integration
- Tweet generation
- Comment/reply generation
- Multiple comment generation with different styles

#### GUI Components

- **main_window.py**: Main application window with tabs
  - Accounts management tab
  - Post generation tab
  - Reply generation tab
  - Settings tab
  
- **add_account_window.py**: Modal dialog for adding accounts
  - Form validation
  - Credential verification
  - User feedback

#### Utilities (`utils.py`)
- Tweet validation
- Text cleaning and formatting
- Hashtag/mention extraction
- Statistics formatting
- Logging functions

## Data Flow

```
User Input (GUI)
    ↓
Account Manager (Credentials)
    ↓
AI Generator (OpenAI)
    ↓
Twitter API (Tweepy)
    ↓
Twitter Platform
```

## File Dependencies

```
main.py
  └─→ src/main_window.py
        ├─→ config/config.py
        ├─→ src/account_manager.py
        ├─→ src/twitter_api.py
        ├─→ src/ai_generator.py
        └─→ src/add_account_window.py

setup.py
  ├─→ requirements.txt
  └─→ .env.example
```

## Configuration Files

### `.env` (Environment Variables)
```
TWITTER_API_KEY=...
TWITTER_API_SECRET=...
TWITTER_ACCESS_TOKEN=...
TWITTER_ACCESS_TOKEN_SECRET=...
TWITTER_BEARER_TOKEN=...
OPENAI_API_KEY=...
WINDOW_WIDTH=1000
WINDOW_HEIGHT=700
```

### `accounts.json` (Stored Accounts)
```json
{
  "account_1": {
    "id": "account_1",
    "username": "user1",
    "api_key": "...",
    "api_secret": "...",
    "access_token": "...",
    "access_token_secret": "...",
    "bearer_token": "...",
    "is_active": true
  }
}
```

## Dependencies

### External Libraries
- **tweepy**: Twitter API client
- **openai**: OpenAI API client
- **python-dotenv**: Environment variable management
- **requests**: HTTP library (auto-installed)
- **pillow**: Image processing (optional, for future features)

### Built-in Libraries
- **tkinter**: GUI framework
- **json**: Account storage
- **threading**: Async operations
- **os**: File and environment operations

## Development Notes

### Adding New Features
1. Create appropriate module in `src/`
2. Update imports in `main_window.py`
3. Add UI components if needed
4. Update documentation

### Extending Account Features
1. Modify `TwitterAccount` in `models.py`
2. Update `account_manager.py` save/load logic
3. Update `accounts.json` schema
4. Update GUI forms

### Adding AI Features
1. Add methods to `AIContentGenerator`
2. Update prompt templates
3. Add UI controls in relevant tab
4. Test with different models/parameters

## Security Considerations

- API keys stored in `.env` (not in version control)
- Passwords masked in GUI entry fields
- Credentials verified before saving
- No hardcoded sensitive information
- Account data encrypted optional (future enhancement)

## Performance Notes

- Background threading for API calls
- No blocking GUI operations
- Rate limiting from Twitter API
- OpenAI API token management
- Efficient account loading/saving

## Future Enhancements

- [ ] Scheduled post scheduling
- [ ] Analytics dashboard
- [ ] Image attachment support
- [ ] Thread/conversation support
- [ ] Advanced filtering
- [ ] Proxy support
- [ ] Database for accounts
- [ ] WebSocket for real-time updates
- [ ] Multi-language support
- [ ] Credential encryption

---

For more information, see README.md and QUICKSTART.md
