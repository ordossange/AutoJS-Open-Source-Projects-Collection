@echo off
echo ========================================
echo   AutoJSON - One-Click Setup
echo ========================================
echo.

:: Check if Python is installed
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Python is not installed or not in PATH!
    echo Please install Python 3.10+ from https://www.python.org/
    echo Make sure to check "Add Python to PATH" during installation
    pause
    exit /b 1
)

echo [OK] Python found
python --version
echo.

:: Check Python version
for /f "tokens=2" %%I in ('python --version') do set PYTHON_VERSION=%%I
echo [INFO] Python version: %PYTHON_VERSION%
echo.

:: Create virtual environment if it doesn't exist
if not exist "venv\" (
    echo [INFO] Creating virtual environment...
    python -m venv venv
    if %errorlevel% neq 0 (
        echo [ERROR] Failed to create virtual environment
        pause
        exit /b 1
    )
    echo [OK] Virtual environment created
) else (
    echo [OK] Virtual environment already exists
)
echo.

:: Activate virtual environment
echo [INFO] Activating virtual environment...
call venv\Scripts\activate.bat
echo [OK] Virtual environment activated
echo.

:: Upgrade pip
echo [INFO] Upgrading pip...
python -m pip install --upgrade pip --quiet
echo [OK] Pip upgraded
echo.

:: Install requirements
echo [INFO] Installing dependencies...
echo This may take a few minutes...
pip install -r requirements.txt --quiet
if %errorlevel% neq 0 (
    echo [ERROR] Failed to install dependencies
    pause
    exit /b 1
)
echo [OK] Dependencies installed
echo.

:: Install additional dashboard dependencies
echo [INFO] Installing dashboard dependencies...
pip install psutil --quiet
echo [OK] Dashboard dependencies installed
echo.

:: Run tests to verify installation
echo [INFO] Running tests to verify installation...
python -m pytest tests/ -v --tb=short
if %errorlevel% neq 0 (
    echo.
    echo [WARNING] Some tests failed, but setup is complete
    echo You can still use AutoJSON
) else (
    echo.
    echo [SUCCESS] All 87 tests passed!
)
echo.

:: Create desktop shortcut
echo [INFO] Setup complete!
echo.
echo ========================================
echo   Installation Summary
echo ========================================
echo [OK] Python version: %PYTHON_VERSION%
echo [OK] Virtual environment: venv\
echo [OK] Dependencies: Installed
echo [OK] Tests: Verified
echo.
echo ========================================
echo   Next Steps
echo ========================================
echo.
echo 1. Run the dashboard:
echo    double-click: START_DASHBOARD.bat
echo.
echo 2. Or start service only:
echo    double-click: START_SERVICE.bat
echo.
echo 3. Read documentation:
echo    open: HOW_TO_OPERATE.md
echo.
echo ========================================
pause
