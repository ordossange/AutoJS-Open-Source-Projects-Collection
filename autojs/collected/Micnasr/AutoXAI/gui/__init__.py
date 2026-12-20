"""
GUI package for the X bot application.
"""

from gui.main_window import MainWindow

# Function to run the GUI application
def main():
    import sys
    import os
    from PyQt5.QtWidgets import QApplication
    from PyQt5.QtGui import QFont, QIcon
    
    app = QApplication(sys.argv)
    
    # Set application name and organization
    app.setApplicationName("AutoXAI")
    app.setOrganizationName("AutoXAI")
    
    # Set the app icon
    icon_path = os.path.join(os.path.dirname(os.path.dirname(__file__)), 'resources', 'icon.png')
    if os.path.exists(icon_path):
        app_icon = QIcon(icon_path)
        app.setWindowIcon(app_icon)
        
        # For Windows taskbar icon
        try:
            import ctypes
            myappid = 'mycompany.autoxai.twitter.1.0'
            ctypes.windll.shell32.SetCurrentProcessExplicitAppUserModelID(myappid)
        except:
            pass
    
    window = MainWindow()
    window.show()
    sys.exit(app.exec_()) 