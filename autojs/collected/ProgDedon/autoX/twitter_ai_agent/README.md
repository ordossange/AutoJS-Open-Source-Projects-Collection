# Twitter AI Agent - GUI Application

An AI-powered desktop application that automatically generates and replies to Twitter posts using multiple accounts.

## Features

- **Multi-Account Management**: Add and manage multiple Twitter accounts
- **AI-Powered Content Generation**: Uses OpenAI to generate relevant tweets and comments
- **Automatic Replies**: Generate and post comments on tweets
- **User-Friendly GUI**: Intuitive interface built with tkinter
- **Credential Management**: Securely store and manage Twitter API credentials

## Requirements

- Python 3.8+
- Twitter Developer Account with API access
- OpenAI API key

## Installation

1. Clone or download the project
2. Install dependencies:
   ```bash
   pip install -r requirements.txt
   ```

3. Create a `.env` file in the project root:
   ```bash
   cp .env.example .env
   ```

4. Add your credentials to the `.env` file:
   - Twitter API credentials (from https://developer.twitter.com/)
   - OpenAI API key (from https://platform.openai.com/)

## Running the Application

```bash
python main.py
```

## Usage

1. **Add Twitter Accounts**: Click "Add Account" to register new Twitter accounts
2. **Configure AI Settings**: Set up the OpenAI model and generation parameters
3. **Generate Posts**: Enter a topic and click "Generate Post" to create AI-generated tweets
4. **Post Replies**: Select tweets and generate replies with comments from multiple accounts
5. **Monitor Activity**: View the status of posted tweets and comments

## API Setup Guide

### Twitter API
1. Go to https://developer.twitter.com/
2. Create a new project and app
3. Generate API keys and tokens
4. Enable "Read and Write" permissions
5. Copy credentials to `.env` file

### OpenAI API
1. Go to https://platform.openai.com/
2. Create an account and API key
3. Copy the key to `.env` file

## Security Notes

- Never commit `.env` files to version control
- Keep your API keys and tokens confidential
- Rotate credentials regularly
- Use environment variables for sensitive data

## Architecture

- `main.py` - Application entry point
- `src/gui/` - GUI components and windows
- `src/api/` - Twitter and OpenAI API integrations
- `src/models/` - Data models for accounts and posts
- `config/` - Configuration management

## License

MIT
