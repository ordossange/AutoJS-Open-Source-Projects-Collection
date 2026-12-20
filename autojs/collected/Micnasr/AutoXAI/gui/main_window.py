"""
Main window for the X Bot GUI application.
"""

import sys
import os
from PyQt5.QtWidgets import (QMainWindow, QWidget, QVBoxLayout, QHBoxLayout, 
                           QLabel, QTabWidget, QStatusBar, QFrame)
from PyQt5.QtCore import Qt, QSize
from PyQt5.QtGui import QFont, QIcon, QPalette, QColor

from gui.components.bot_control_tab import BotControlTab
from gui.components.tweet_log import TweetLogTable
from gui.components.config_tab import ConfigTab

class MainWindow(QMainWindow):
    """Main window for the X bot GUI application."""
    
    def __init__(self):
        super().__init__()
        self.setup_ui()
    
    def setup_ui(self):
        """Set up the UI for the main window."""
        # Set window title and size
        self.setWindowTitle("AutoXAI")
        self.setMinimumSize(900, 650)
        
        # Set window icon
        icon_path = os.path.join(os.path.dirname(os.path.dirname(__file__)), 'resources', 'icon.png')
        if os.path.exists(icon_path):
            app_icon = QIcon(icon_path)
            self.setWindowIcon(app_icon)
            
            # For Windows taskbar icon
            try:
                import ctypes
                myappid = 'mycompany.autoxai.twitter.1.0' # arbitrary string
                ctypes.windll.shell32.SetCurrentProcessExplicitAppUserModelID(myappid)
            except:
                pass
        
        # Set up the main central widget
        self.central_widget = QWidget()
        self.setCentralWidget(self.central_widget)
        
        # Main layout
        main_layout = QVBoxLayout(self.central_widget)
        main_layout.setContentsMargins(0, 0, 0, 0)
        main_layout.setSpacing(0)
        
        # Add header with title
        header = QWidget()
        header.setStyleSheet("background-color: #F5F5F7;")
        header_layout = QHBoxLayout(header)
        header_layout.setContentsMargins(20, 15, 20, 15)
        
        # Title label
        title_label = QLabel("AutoXAI")
        title_label.setStyleSheet("font-size: 18px; font-weight: bold; color: #1D1D1F;")
        header_layout.addWidget(title_label)
        
        main_layout.addWidget(header)
        
        # Add separator line
        separator = QFrame()
        separator.setFrameShape(QFrame.HLine)
        separator.setFrameShadow(QFrame.Sunken)
        separator.setStyleSheet("border-top: 1px solid #E0E0E0;")
        main_layout.addWidget(separator)
        
        # Create tab widget for different sections
        self.tab_widget = QTabWidget()
        self.tab_widget.setStyleSheet("""
            QTabWidget::pane {
                border: none;
                background-color: #F5F5F7;
            }
            QTabBar::tab {
                background-color: #F5F5F7;
                color: #666666;
                padding: 12px 25px;
                min-width: 120px;
                min-height: 30px;
                border: none;
                font-size: 13px;
            }
            QTabBar::tab:hover {
                color: #333333;
            }
            QTabBar::tab:selected {
                color: #0071e3;
                border-bottom: 2px solid #0071e3;
            }
            QTabBar::tab:disabled {
                color: #AAAAAA;
            }
        """)
        
        # Make the tabs accessible to the control tab for tweet updates
        self.control_tab = BotControlTab(self)
        self.tweet_tab = TweetLogTable()
        self.config_tab = ConfigTab()
        
        # Add tabs
        self.tab_widget.addTab(self.control_tab, "AI Control")
        self.tab_widget.addTab(self.tweet_tab, "Post History")
        self.tab_widget.addTab(self.config_tab, "Settings")
        
        # Create a lock icon for settings tab
        self.settings_lock_icon = None
        
        main_layout.addWidget(self.tab_widget)
        
        # Set up status bar
        self.status_bar = QStatusBar()
        self.status_bar.setStyleSheet("background-color: #F5F5F7; color: #666666;")
        self.status_bar.showMessage("Ready")
        self.setStatusBar(self.status_bar)
        
        # Set the fusion style with light, modern colors
        self.set_application_style()
        
    def set_settings_tab_locked(self, locked):
        """Set the settings tab locked or unlocked state with visual indicator."""
        settings_tab_index = self.tab_widget.indexOf(self.config_tab)
        if settings_tab_index != -1:
            self.tab_widget.setTabEnabled(settings_tab_index, not locked)
            
            if locked:
                # Create lock icon if we don't already have one
                if self.settings_lock_icon is None:
                    self.settings_lock_icon = QLabel("🔒")
                    self.settings_lock_icon.setStyleSheet("color: #FF9500; font-size: 14px; margin-left: 5px;")
                    
                # Get the tab bar
                tab_bar = self.tab_widget.tabBar()
                
                # We'll use a simpler approach - just rename the tab to include the lock icon
                tab_bar.setTabText(settings_tab_index, "Settings 🔒")
                tab_bar.setTabTextColor(settings_tab_index, QColor("#AAAAAA"))
            else:
                # Reset to normal text tab when unlocked
                tab_bar = self.tab_widget.tabBar()
                tab_bar.setTabText(settings_tab_index, "Settings")
                tab_bar.setTabTextColor(settings_tab_index, QColor("#666666"))
    
    def set_application_style(self):
        """Apply a modern light style to the application."""
        # Set the style to fusion which is a good base for customization
        QApplication = sys.modules['PyQt5.QtWidgets'].QApplication
        QApplication.setStyle("Fusion")
        
        # Set up a modern color palette inspired by Apple design
        palette = QPalette()
        
        # Window colors (light grey background)
        palette.setColor(QPalette.Window, QColor(245, 245, 247))
        palette.setColor(QPalette.WindowText, QColor(29, 29, 31))
        palette.setColor(QPalette.Base, QColor(255, 255, 255))
        palette.setColor(QPalette.AlternateBase, QColor(247, 247, 247))
        
        # Text colors
        palette.setColor(QPalette.Text, QColor(29, 29, 31))
        palette.setColor(QPalette.ToolTipBase, QColor(255, 255, 255))
        palette.setColor(QPalette.ToolTipText, QColor(29, 29, 31))
        
        # Button colors
        palette.setColor(QPalette.Button, QColor(240, 240, 240))
        palette.setColor(QPalette.ButtonText, QColor(29, 29, 31))
        
        # Highlight colors
        palette.setColor(QPalette.Highlight, QColor(0, 122, 255))
        palette.setColor(QPalette.HighlightedText, QColor(255, 255, 255))
        
        # Link color
        palette.setColor(QPalette.Link, QColor(0, 122, 255))
        
        # Apply the palette
        QApplication.setPalette(palette)
        
    def closeEvent(self, event):
        """Handle window close event to ensure clean shutdown."""
        # Stop the bot if it's running to prevent thread issues
        if hasattr(self, 'control_tab'):
            if hasattr(self.control_tab, 'bot_running') and self.control_tab.bot_running:
                self.control_tab.stop_bot()
                
                # Give it a moment to clean up
                import time
                time.sleep(0.5)
                
        # Accept the close event
        event.accept() 