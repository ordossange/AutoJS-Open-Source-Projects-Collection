@echo off
setlocal

REM Adjust VENV_DIR if your virtual environment lives elsewhere
set "VENV_DIR=%~dp0venv"

if exist ".\venv\Scripts\activate" (
    call ".\venv\Scripts\activate"
) else (
    echo Virtual environment not found at %VENV_DIR%. ^(
    echo Create one with: python -m venv venv
    echo ^) Continuing without activation...
)

pip install --upgrade pip
pip install flask playwright requests
python -m playwright install chromium

endlocal
