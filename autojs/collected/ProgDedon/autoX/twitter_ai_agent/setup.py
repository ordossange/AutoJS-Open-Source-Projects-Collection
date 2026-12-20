#!/usr/bin/env python3
"""
Setup script for Twitter AI Agent

This script helps with initial setup and configuration.
"""

import os
import sys
import shutil
from pathlib import Path

def check_python_version():
    """Check if Python version is compatible"""
    if sys.version_info < (3, 8):
        print("❌ Python 3.8 or higher is required")
        sys.exit(1)
    print(f"✓ Python {sys.version_info.major}.{sys.version_info.minor} detected")

def check_dependencies():
    """Check if required packages are installed"""
    required = ['tweepy', 'openai', 'python-dotenv']
    missing = []
    
    for package in required:
        try:
            __import__(package)
            print(f"✓ {package} is installed")
        except ImportError:
            missing.append(package)
            print(f"❌ {package} is NOT installed")
    
    return missing

def create_env_file():
    """Create .env file from example if it doesn't exist"""
    env_file = Path('.env')
    env_example = Path('.env.example')
    
    if env_file.exists():
        print("✓ .env file already exists")
        return
    
    if env_example.exists():
        shutil.copy(env_example, env_file)
        print("✓ Created .env from .env.example")
        print("⚠ Please edit .env and add your API credentials")
    else:
        print("⚠ .env.example not found")

def install_dependencies():
    """Install required dependencies"""
    import subprocess
    
    print("\nInstalling dependencies...")
    try:
        subprocess.check_call([sys.executable, '-m', 'pip', 'install', '-r', 'requirements.txt'])
        print("✓ Dependencies installed successfully")
    except subprocess.CalledProcessError:
        print("❌ Failed to install dependencies")
        sys.exit(1)

def main():
    """Main setup function"""
    print("=" * 50)
    print("Twitter AI Agent - Setup")
    print("=" * 50)
    
    # Check Python version
    print("\n[1/4] Checking Python version...")
    check_python_version()
    
    # Check dependencies
    print("\n[2/4] Checking dependencies...")
    missing = check_dependencies()
    
    if missing:
        print(f"\n❌ Missing packages: {', '.join(missing)}")
        install = input("\nWould you like to install missing packages? (y/n): ").lower()
        if install == 'y':
            install_dependencies()
        else:
            print("⚠ Please install dependencies manually:")
            print(f"   pip install {' '.join(missing)}")
    
    # Create .env file
    print("\n[3/4] Setting up configuration...")
    create_env_file()
    
    # Summary
    print("\n[4/4] Setup Summary")
    print("=" * 50)
    print("✓ Setup completed!")
    print("\nNext steps:")
    print("1. Edit .env file with your credentials:")
    print("   - Twitter API keys")
    print("   - OpenAI API key")
    print("2. Run the application: python main.py")
    print("3. Add your Twitter accounts in the GUI")
    print("4. Start generating posts!")
    print("\nFor help, see README.md")
    print("=" * 50)

if __name__ == "__main__":
    main()
