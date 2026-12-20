#!/bin/bash
# Twitter AI Agent - Unix/Linux/Mac Launcher

echo "======================================"
echo "Twitter AI Agent - Launcher"
echo "======================================"
echo

# Check if Python is installed
if ! command -v python3 &> /dev/null; then
    echo "Error: Python 3 is not installed"
    echo "Please install Python 3.8+ from https://www.python.org/"
    exit 1
fi

# Check Python version
python3 --version

echo
echo "Checking dependencies..."

python3 -c "import tweepy" 2>/dev/null
if [ $? -ne 0 ]; then
    echo "Installing dependencies..."
    pip install -r requirements.txt
fi

echo
echo "Launching Twitter AI Agent..."
echo

python3 main.py

read -p "Press Enter to exit..."
