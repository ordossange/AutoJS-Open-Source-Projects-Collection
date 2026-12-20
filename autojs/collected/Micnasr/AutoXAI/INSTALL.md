# Installation Guide for AutoXAI

This document provides detailed instructions for installing and setting up the AutoXAI application.

## Prerequisites

Before installing AutoXAI, ensure you have the following:

- **Operating System**: Windows 10 or 11
- **Python**: Version 3.7 or higher
- **Google Chrome**: Latest version
- **Gemini API Key**: You'll need an API key from Google's Gemini AI platform

## Installation Steps

### 1. Clone or Download the Repository

```bash
git clone https://github.com/Micnasr/AutoXAI.git
cd AutoXAI
```

Alternatively, download and extract the ZIP file from the GitHub repository.

### 2. Set Up Using the Automatic Launcher

The simplest way to set up AutoXAI is using the built-in launcher script, which handles the virtual environment and dependencies automatically:

```bash
python run_gui.py
```

The script will:
- Create a virtual environment if it doesn't exist
- Install all required dependencies listed in `requirements.txt`
- Launch the application

### 3. Manual Setup (Alternative Method)

If you prefer more control over the installation process:

#### 3.1 Create a Virtual Environment (Recommended)

```bash
# Create a virtual environment
python -m venv venv

# Activate the virtual environment
# On Windows:
venv\Scripts\activate
```

#### 3.2 Install Dependencies

```bash
pip install -r requirements.txt
```

#### 3.3 Configure the API Key

Create a file named `api_key.txt` in the root directory of the project and paste your Gemini API key into this file. This file should contain only your API key, with no additional text.

```bash
echo YOUR_GEMINI_API_KEY > api_key.txt
```

Replace `YOUR_GEMINI_API_KEY` with your actual Gemini API key.

## Configuration

All settings are stored in `config.py`. You can modify this file directly or use the Settings tab in the GUI after launching the application.

Key configuration options include:

- Browser settings (headless mode, undetected mode)
- Content scraping parameters
- Tweet selection criteria
- Posting frequency settings

## Running the Application

### GUI Mode (Recommended)

To start the application with the GUI interface:

```bash
python run_gui.py
```

### Command Line Mode

For command-line operation:

```bash
python main.py [options]
```

Available options:
- `--testing`: Run in testing mode (generates responses without posting)
- `--cycles N`: Run for N cycles then stop (0 = run indefinitely)
- `--verbose`: Show detailed debug logs

Example:
```bash
python main.py --testing --cycles 5
```

## Troubleshooting

### Chrome Issues

If you encounter browser-related errors:
1. Ensure Chrome is properly installed
2. Try running in non-headless mode for debugging (`HEADLESS = False` in config.py)
3. Check that your Chrome version is compatible with the chromedriver version

### API Key Problems

If facing API authentication issues:
1. Verify your API key is correct
2. Ensure the `api_key.txt` file contains only the key with no extra spaces or characters
3. Check the API key's permissions and rate limits

### Dependency Issues

If you encounter errors with dependencies:
1. Try reinstalling with: `pip install -r requirements.txt --force-reinstall`
2. Ensure you're using a compatible Python version (3.7+)

## Updating

To update to the latest version:

```bash
git pull
python run_gui.py
```

The launcher will automatically install any new dependencies.

---

If you encounter any issues not covered in this guide, please open an issue on the GitHub repository. 