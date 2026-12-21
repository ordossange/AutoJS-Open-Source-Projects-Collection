@echo off
echo Installing required packages...
pip install -r requirements.txt

echo Building EXE...
python -m PyInstaller --noconsole --onefile --name "ColorPicker" ColorPicker.py

echo Build completed!
pause
