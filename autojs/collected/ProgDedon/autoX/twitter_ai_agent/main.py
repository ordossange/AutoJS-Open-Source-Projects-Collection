#!/usr/bin/env python3
"""
Twitter AI Agent - Main Entry Point

A GUI application that automatically generates and replies to Twitter posts
using multiple accounts powered by AI.
"""

import sys
import os

# Add the current directory to the path
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from src.main_window import MainWindow

def main():
    """Main entry point"""
    try:
        app = MainWindow()
        app.mainloop()
    except Exception as e:
        print(f"Error starting application: {e}")
        sys.exit(1)

if __name__ == "__main__":
    main()
