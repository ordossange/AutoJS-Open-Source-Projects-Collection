#!/usr/bin/env python3
"""
Verification Script - Twitter AI Agent

Checks if all components are properly installed and configured.
Run this to verify the setup before running the application.
"""

import os
import sys
from pathlib import Path

def check_python_version():
    """Check if Python version is compatible"""
    version = sys.version_info
    if version < (3, 8):
        print(f"❌ Python {version.major}.{version.minor} detected (need 3.8+)")
        return False
    print(f"✓ Python {version.major}.{version.minor}.{version.micro}")
    return True

def check_project_files():
    """Check if all project files exist"""
    required_files = [
        'main.py',
        'setup.py',
        'requirements.txt',
        '.env.example',
        'README.md',
        'QUICKSTART.md',
        'CONFIGURATION.md',
        'INSTALLATION.md'
    ]
    
    required_dirs = [
        'src',
        'config'
    ]
    
    required_src_files = [
        'main_window.py',
        'twitter_api.py',
        'ai_generator.py',
        'account_manager.py',
        'models.py',
        'utils.py'
    ]
    
    all_good = True
    
    # Check files
    for file in required_files:
        if Path(file).exists():
            print(f"✓ {file}")
        else:
            print(f"❌ {file} (missing)")
            all_good = False
    
    # Check directories
    for dir_name in required_dirs:
        if Path(dir_name).exists():
            print(f"✓ {dir_name}/")
        else:
            print(f"❌ {dir_name}/ (missing)")
            all_good = False
    
    # Check src files
    for file in required_src_files:
        filepath = Path('src') / file
        if filepath.exists():
            print(f"✓ src/{file}")
        else:
            print(f"❌ src/{file} (missing)")
            all_good = False
    
    return all_good

def check_dependencies():
    """Check if required packages are installed"""
    required_packages = {
        'tweepy': 'Twitter API client',
        'openai': 'OpenAI API client',
        'dotenv': 'Environment variables',
    }
    
    all_good = True
    for package, description in required_packages.items():
        try:
            __import__(package)
            print(f"✓ {package} - {description}")
        except ImportError:
            print(f"❌ {package} - {description} (not installed)")
            all_good = False
    
    return all_good

def check_env_file():
    """Check if .env file exists and has content"""
    if Path('.env').exists():
        with open('.env', 'r') as f:
            content = f.read()
        
        if len(content.strip()) > 0:
            # Check if it has actual values
            if 'your_' not in content.lower():
                print("✓ .env file exists and has values")
                return True
            else:
                print("⚠ .env file exists but needs credentials")
                return False
        else:
            print("⚠ .env file is empty")
            return False
    else:
        print("⚠ .env file not found")
        print("  Run: copy .env.example .env")
        return False

def check_tkinter():
    """Check if tkinter is available"""
    try:
        import tkinter
        print("✓ tkinter - GUI framework")
        return True
    except ImportError:
        print("❌ tkinter - GUI framework (not installed)")
        return False

def print_summary(results):
    """Print verification summary"""
    checks = [
        ("Python Version", results.get('python')),
        ("Project Files", results.get('files')),
        ("Dependencies", results.get('deps')),
        ("GUI Framework", results.get('tkinter')),
        ("Configuration", results.get('env'))
    ]
    
    print("\n" + "="*50)
    print("VERIFICATION SUMMARY")
    print("="*50)
    
    all_passed = True
    for check_name, passed in checks:
        status = "✓ PASS" if passed else "✗ FAIL"
        print(f"{check_name:.<40} {status}")
        if not passed:
            all_passed = False
    
    print("="*50)
    
    if all_passed:
        print("\n✓ All checks passed! Ready to run:")
        print("  python main.py")
    else:
        print("\n⚠ Some checks failed. See above for details.")
    
    return all_passed

def print_next_steps():
    """Print next steps"""
    print("\nNEXT STEPS:")
    print("1. If checks failed, follow instructions above")
    print("2. Run: python main.py")
    print("3. Add Twitter accounts in the GUI")
    print("4. Start generating tweets!")
    print()

def main():
    """Run verification"""
    print("\n" + "="*50)
    print("TWITTER AI AGENT - VERIFICATION")
    print("="*50 + "\n")
    
    results = {}
    
    # Run checks
    print("Checking Python version...")
    results['python'] = check_python_version()
    
    print("\nChecking project files...")
    results['files'] = check_project_files()
    
    print("\nChecking GUI framework...")
    results['tkinter'] = check_tkinter()
    
    print("\nChecking dependencies...")
    results['deps'] = check_dependencies()
    
    print("\nChecking configuration...")
    results['env'] = check_env_file()
    
    # Print summary
    all_passed = print_summary(results)
    
    # Print next steps
    print_next_steps()
    
    return 0 if all_passed else 1

if __name__ == "__main__":
    sys.exit(main())
