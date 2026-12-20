#!/usr/bin/env python3
"""
Twitter AI Agent - Installation and Getting Started

Run this script for an interactive setup experience.
"""

def print_welcome():
    print("\n" + "="*70)
    print(" "*15 + "🚀 TWITTER AI AGENT - SETUP WIZARD")
    print("="*70)
    print("\nWelcome! This wizard will help you set up Twitter AI Agent.")
    print("The application automatically generates and posts tweets using")
    print("multiple accounts powered by AI.\n")

def print_features():
    print("KEY FEATURES:")
    print("  ✓ Multi-account management")
    print("  ✓ AI-powered tweet generation")
    print("  ✓ Intelligent reply generation")
    print("  ✓ Batch posting across accounts")
    print("  ✓ Easy GUI interface")
    print("  ✓ OpenAI integration")
    print()

def print_requirements():
    print("REQUIREMENTS:")
    print("  • Python 3.8 or higher")
    print("  • Internet connection")
    print("  • Twitter Developer Account (free)")
    print("  • OpenAI Account (free tier available)")
    print()

def print_quick_start():
    print("QUICK START:")
    print("  1. Run: python setup.py")
    print("  2. Edit: .env file with your credentials")
    print("  3. Run: python main.py (or python run.py)")
    print("  4. Add your Twitter accounts in the GUI")
    print("  5. Start generating posts!")
    print()

def print_file_structure():
    print("PROJECT STRUCTURE:")
    print("""
  twitter_ai_agent/
  ├── main.py                 ← Start here
  ├── run.py                  ← Alternative launcher
  ├── run.bat                 ← Windows launcher
  ├── setup.py                ← Setup script
  ├── requirements.txt        ← Dependencies
  ├── .env.example            ← Copy to .env and edit
  ├── README.md               ← Full documentation
  ├── QUICKSTART.md           ← Quick reference
  ├── CONFIGURATION.md        ← API setup guide
  ├── PROJECT_STRUCTURE.md    ← Technical details
  ├── config/                 ← Configuration module
  └── src/                    ← Application source code
      ├── main_window.py      ← Main GUI
      ├── twitter_api.py      ← Twitter integration
      ├── ai_generator.py     ← AI content generation
      ├── account_manager.py  ← Account management
      └── ...
    """)

def print_getting_started():
    print("GETTING STARTED:")
    print("\n1. Install Dependencies:")
    print("   $ pip install -r requirements.txt")
    
    print("\n2. Configure Credentials:")
    print("   $ cp .env.example .env")
    print("   Edit .env and add your API keys:")
    print("     - Twitter API keys (from developer.twitter.com)")
    print("     - OpenAI API key (from platform.openai.com)")
    
    print("\n3. Launch Application:")
    print("   Windows: run.bat or python run.py")
    print("   Mac/Linux: bash run.sh or python run.py")
    
    print("\n4. Add Twitter Accounts:")
    print("   Click 'Add Account' in the Accounts tab")
    print("   Provide your Twitter credentials")
    print()

def print_usage_guide():
    print("HOW TO USE:")
    print("\n  GENERATE POSTS:")
    print("    1. Go to 'Generate Posts' tab")
    print("    2. Enter topic/keywords")
    print("    3. Select tone (professional, casual, etc)")
    print("    4. Click 'Generate Tweet'")
    print("    5. Click 'Post with All Accounts'")
    
    print("\n  GENERATE REPLIES:")
    print("    1. Go to 'Generate Replies' tab")
    print("    2. Enter search query")
    print("    3. Click 'Search Tweets'")
    print("    4. Select a tweet")
    print("    5. Click 'Generate Comments for Selected Tweet'")
    print("    6. Click 'Post All Comments'")
    
    print("\n  MANAGE ACCOUNTS:")
    print("    1. Go to 'Accounts' tab")
    print("    2. Click 'Add Account' to add new account")
    print("    3. Select account and press Delete to remove")
    
    print("\n  CONFIGURE AI:")
    print("    1. Go to 'Settings' tab")
    print("    2. Enter OpenAI API key")
    print("    3. Select model (gpt-3.5-turbo or gpt-4)")
    print("    4. Adjust temperature for creativity")
    print()

def print_troubleshooting():
    print("TROUBLESHOOTING:")
    print("\n  Issue: ModuleNotFoundError")
    print("  Solution: Run 'pip install -r requirements.txt'")
    
    print("\n  Issue: Invalid Twitter credentials")
    print("  Solution: Verify API keys in .env and Twitter permissions")
    
    print("\n  Issue: OpenAI API error")
    print("  Solution: Check API key and account credits")
    
    print("\n  Issue: Application won't start")
    print("  Solution: Ensure Python 3.8+, check .env file exists")
    
    print("\n  Issue: Tweet exceeds 280 characters")
    print("  Solution: AI generates tweets under limit, check your edits")
    print()

def print_security():
    print("SECURITY TIPS:")
    print("  ⚠️  Never share your .env file")
    print("  ⚠️  Keep API keys confidential")
    print("  ⚠️  Add .env to .gitignore")
    print("  ⚠️  Rotate credentials periodically")
    print("  ⚠️  Use strong passwords")
    print()

def print_resources():
    print("USEFUL RESOURCES:")
    print("  • Twitter Developer Portal: https://developer.twitter.com/")
    print("  • OpenAI Platform: https://platform.openai.com/")
    print("  • Python Documentation: https://docs.python.org/3/")
    print("  • Tweepy Library: https://docs.tweepy.org/")
    print()

def print_faq():
    print("FREQUENTLY ASKED QUESTIONS:")
    print("\nQ: Is this free?")
    print("A: The app is free. Twitter and OpenAI have free tiers.")
    
    print("\nQ: Can I use multiple accounts?")
    print("A: Yes! Add as many accounts as you want.")
    
    print("\nQ: Can I schedule posts?")
    print("A: Current version posts immediately. Scheduling coming soon.")
    
    print("\nQ: What models does it support?")
    print("A: gpt-3.5-turbo (fast, cheap) and gpt-4 (advanced)")
    
    print("\nQ: Can I customize AI responses?")
    print("A: Yes, adjust temperature in Settings tab.")
    
    print("\nQ: Is my data safe?")
    print("A: Yes, credentials stored locally, never shared.")
    print()

def print_contact():
    print("SUPPORT & FEEDBACK:")
    print("  • Check README.md for detailed documentation")
    print("  • See CONFIGURATION.md for API setup help")
    print("  • Review QUICKSTART.md for quick reference")
    print("  • Check PROJECT_STRUCTURE.md for technical details")
    print()

def print_footer():
    print("="*70)
    print("Ready to get started? Run: python main.py")
    print("="*70 + "\n")

def main():
    """Run setup wizard"""
    print_welcome()
    print_features()
    print_requirements()
    print_quick_start()
    print_file_structure()
    print_getting_started()
    print_usage_guide()
    print_troubleshooting()
    print_security()
    print_resources()
    print_faq()
    print_contact()
    print_footer()

if __name__ == "__main__":
    main()
