# QUICKSTART GUIDE - Twitter AI Agent

## 🚀 Getting Started in 5 Minutes

### Step 1: Install Dependencies
```bash
pip install -r requirements.txt
```

### Step 2: Get Your API Credentials

#### Twitter API
1. Go to https://developer.twitter.com/
2. Create a new project
3. Create an app within the project
4. Go to Keys and tokens tab
5. Generate API key, API secret, Access token, and Access token secret
6. Copy these to your `.env` file

#### OpenAI API
1. Go to https://platform.openai.com/
2. Sign up/login to your account
3. Go to API keys section
4. Create a new API key
5. Copy the key to `.env` file

### Step 3: Configure Your Credentials
1. Copy `.env.example` to `.env`:
   ```bash
   cp .env.example .env
   ```

2. Edit `.env` and add your credentials:
   ```
   TWITTER_API_KEY=your_api_key
   TWITTER_API_SECRET=your_api_secret
   TWITTER_ACCESS_TOKEN=your_access_token
   TWITTER_ACCESS_TOKEN_SECRET=your_token_secret
   TWITTER_BEARER_TOKEN=your_bearer_token
   OPENAI_API_KEY=your_openai_key
   ```

### Step 4: Run the Application
```bash
python main.py
```

Or use the launcher:
```bash
python run.py
```

## 📋 Features Overview

### 1. **Accounts Tab**
   - Add multiple Twitter accounts
   - View all connected accounts
   - Manage account status
   - Delete accounts

### 2. **Generate Posts Tab**
   - Enter topic/keywords
   - Choose tone (professional, casual, witty, inspirational)
   - Generate AI-powered tweets
   - Post to one or all accounts
   - Copy tweets to clipboard

### 3. **Generate Replies Tab**
   - Search for relevant tweets
   - Generate comments for found tweets
   - Multiple comment styles
   - Post replies from all accounts

### 4. **Settings Tab**
   - Configure OpenAI API key
   - Select AI model
   - Adjust temperature settings
   - View application info

## 🎯 Usage Examples

### Example 1: Generate and Post a Tweet
1. Go to "Generate Posts" tab
2. Enter topic: "Artificial Intelligence"
3. Choose tone: "Professional"
4. Click "Generate Tweet"
5. Click "Post with All Accounts"

### Example 2: Generate Comments for a Tweet
1. Go to "Generate Replies" tab
2. Enter search query: "machine learning"
3. Click "Search Tweets"
4. Select a tweet from results
5. Click "Generate Comments for Selected Tweet"
6. Click "Post All Comments"

## 🔐 Security Tips

- **Never share your .env file** - It contains sensitive credentials
- **Keep your API keys confidential** - Add .env to .gitignore
- **Rotate credentials regularly** - For better security
- **Use strong passwords** - When setting up Twitter and OpenAI accounts
- **Limit API permissions** - Use minimal required scopes

## 🚨 Troubleshooting

### "Invalid Twitter credentials"
- Double-check your API keys in .env
- Ensure your app has "Read and Write" permissions
- Regenerate tokens if needed

### "OpenAI API key invalid"
- Verify your API key in .env
- Check that your OpenAI account has credits
- Ensure the key hasn't expired

### "Tweet exceeds 280 characters"
- AI will generate tweets under 280 characters
- If manual edit exceeds limit, it won't post

### Application won't start
- Ensure Python 3.8+: `python --version`
- Install dependencies: `pip install -r requirements.txt`
- Check that .env file exists with credentials

## 📚 Advanced Usage

### Batch Operations
- Post the same tweet to multiple accounts
- Generate multiple comment styles for responses
- Schedule posts across different times

### AI Model Selection
- gpt-3.5-turbo: Faster, cheaper (default)
- gpt-4: More advanced, expensive

### Temperature Settings
- Lower (0.3): More focused, consistent
- Higher (0.8): More creative, diverse

## 💡 Tips for Best Results

1. **Be specific with topics** - "Climate change impact on AI" vs "Climate"
2. **Match tone to audience** - Professional for B2B, casual for community
3. **Monitor engagement** - Check retweet/like counts
4. **Vary comment styles** - Different accounts should sound different
5. **Use hashtags** - AI adds relevant ones automatically

## 📞 Support

- Check README.md for full documentation
- Review code comments for technical details
- Test with sample credentials first
- Start with one account before scaling

## 🎓 Learning Resources

- [Twitter API Documentation](https://developer.twitter.com/en/docs)
- [OpenAI API Documentation](https://platform.openai.com/docs)
- [Tweepy Documentation](https://docs.tweepy.org/)
- [Python tkinter Guide](https://docs.python.org/3/library/tkinter.html)

---

**Happy tweeting! 🐦**
