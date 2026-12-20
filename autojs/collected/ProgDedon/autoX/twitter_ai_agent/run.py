#!/usr/bin/env python3
"""
Quick start guide and launcher for Twitter AI Agent
"""

import subprocess
import sys
import os
from pathlib import Path

def print_header():
    """Print welcome header"""
    print("\n" + "=" * 60)
    print("🚀 TWITTER AI AGENT - Quick Start")
    print("=" * 60)

def check_env():
    """Check if .env file exists and has credentials"""
    env_file = Path('.env')
    
    if not env_file.exists():
        print("\n❌ .env file not found!")
        print("Please run: python setup.py")
        return False
    
    with open(env_file, 'r') as f:
        content = f.read()
        
    if 'your_' in content or content.count('=') < 2:
        print("\n⚠️  .env file exists but credentials are not filled in")
        print("Please edit .env and add your API credentials:")
        print("   - Twitter API credentials")
        print("   - OpenAI API key")
        print("\nEdit .env file and try again")
        return False
    
    return True

def launch_app():
    """Launch the application"""
    print("\n🎯 Starting Twitter AI Agent...")
    try:
        subprocess.run([sys.executable, 'main.py'], check=False)
    except KeyboardInterrupt:
        print("\n\n👋 Application closed by user")
    except Exception as e:
        print(f"\n❌ Error launching application: {e}")
        return False
    
    return True

def main():
    """Main launcher function"""
    print_header()
    
    # Check Python version
    if sys.version_info < (3, 8):
        print("❌ Python 3.8+ required!")
        sys.exit(1)
    
    print(f"✓ Python {sys.version_info.major}.{sys.version_info.minor}")
    
    # Check if dependencies are installed
    print("\nChecking dependencies...")
    try:
        import tweepy
        import openai
        import dotenv
        print("✓ All dependencies installed")
    except ImportError as e:
        print(f"❌ Missing dependency: {e}")
        print("Run: pip install -r requirements.txt")
        sys.exit(1)
    
    # Check .env file
    print("\nChecking configuration...")
    if not check_env():
        sys.exit(1)
    
    print("✓ Configuration ready")
    
    # Launch application
    print("\n" + "-" * 60)
    launch_app()
    print("\n" + "=" * 60)

if __name__ == "__main__":
    main()
